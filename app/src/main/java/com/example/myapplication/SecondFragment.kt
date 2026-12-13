package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.FragmentSecondBinding

class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null
    private val binding get() = _binding!!

    private var questions: List<Question> = emptyList()
    private var currentIndex = 0
    private var score = 0
    private var isAnswered = false
    private var isGameFinished = false
    private var currentOptions: List<String> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (savedInstanceState != null) {
            val savedIds = savedInstanceState.getIntArray("QUESTION_IDS") ?: intArrayOf()
            val allMap = QuizRepository.getQuestions().associateBy { it.id }
            questions = savedIds.toList().mapNotNull { allMap[it] }
            currentIndex = savedInstanceState.getInt("CURRENT_INDEX", 0)
            score = savedInstanceState.getInt("SCORE", 0)
            isAnswered = savedInstanceState.getBoolean("IS_ANSWERED", false)
            isGameFinished = savedInstanceState.getBoolean("IS_FINISHED", false)
            currentOptions = savedInstanceState.getStringArrayList("CURRENT_OPTIONS") ?: emptyList()
        } else {
            questions = QuizRepository.getQuestions().shuffled()
            prepareCurrentOptions()
        }

        val optionButtons = listOf(
            binding.btnOption1,
            binding.btnOption2,
            binding.btnOption3,
            binding.btnOption4
        )

        if (isGameFinished) {
            showFinalResult(optionButtons)
        } else {
            showQuestion(optionButtons)
        }

        optionButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                if (!isAnswered && !isGameFinished) {
                    checkAnswer(index, optionButtons)
                }
            }
        }

        binding.btnNext.setOnClickListener {
            if (isGameFinished) {
                findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
                return@setOnClickListener
            }

            currentIndex++
            if (currentIndex < questions.size) {
                isAnswered = false
                prepareCurrentOptions()
                showQuestion(optionButtons)
            } else {
                GameStorage.saveBestScore(requireContext(), score)
                showFinalResult(optionButtons)
            }
        }
    }

    private fun prepareCurrentOptions() {
        val q = questions[currentIndex]
        currentOptions = (q.wrongOptions + q.animalName).shuffled()
    }

    private fun showQuestion(buttons: List<Button>) {
        val question = questions[currentIndex]
        val unlockedCount = QuizRepository.getQuestions().count { GameStorage.isUnlocked(requireContext(), it.id) }

        binding.tvProgress.text = "Вопрос ${currentIndex + 1}/${questions.size} | Верно: $score | В коллекции: $unlockedCount/${questions.size}"
        binding.tvFact.text = question.factText

        if (isAnswered) {
            binding.ivAnimal.setImageResource(question.imageResId)
            binding.tvExplanation.text = "Добавлено в энциклопедию!\n${question.explanation}"
            binding.tvExplanation.visibility = View.VISIBLE
            binding.btnNext.text = if (currentIndex == questions.size - 1) "Завершить" else "Следующий вопрос"
            binding.btnNext.visibility = View.VISIBLE
        } else {
            binding.ivAnimal.setImageResource(android.R.drawable.ic_menu_help)
            binding.tvExplanation.visibility = View.GONE
            binding.btnNext.visibility = View.GONE
        }

        buttons.forEachIndexed { index, button ->
            button.visibility = View.VISIBLE
            button.text = currentOptions[index]
            if (isAnswered && currentOptions[index] == question.animalName) {
                button.setBackgroundColor(Color.parseColor("#2E7D32"))
            } else {
                button.setBackgroundColor(Color.parseColor("#6200EE"))
            }
            button.setTextColor(Color.WHITE)
        }
    }

    private fun checkAnswer(selectedIndex: Int, buttons: List<Button>) {
        isAnswered = true
        val question = questions[currentIndex]
        val selectedText = currentOptions[selectedIndex]

        if (selectedText == question.animalName) {
            score++
            GameStorage.unlockAnimal(requireContext(), question.id)
            buttons[selectedIndex].setBackgroundColor(Color.parseColor("#2E7D32"))
            binding.tvExplanation.text = "Верно! Животное «${question.animalName}» добавлено в энциклопедию!\n\n${question.explanation}"
        } else {
            buttons[selectedIndex].setBackgroundColor(Color.parseColor("#C62828"))
            val correctIdx = currentOptions.indexOf(question.animalName)
            if (correctIdx >= 0) {
                buttons[correctIdx].setBackgroundColor(Color.parseColor("#2E7D32"))
            }
            binding.tvExplanation.text = "Неверно! Это ${question.animalName}.\n\n${question.explanation}"
        }

        binding.ivAnimal.setImageResource(question.imageResId)
        binding.tvExplanation.visibility = View.VISIBLE
        binding.btnNext.text = if (currentIndex == questions.size - 1) "Завершить" else "Следующий вопрос"
        binding.btnNext.visibility = View.VISIBLE
    }

    private fun showFinalResult(buttons: List<Button>) {
        isGameFinished = true
        buttons.forEach { it.visibility = View.GONE }
        binding.ivAnimal.visibility = View.GONE
        binding.tvExplanation.visibility = View.GONE

        val unlockedCount = QuizRepository.getQuestions().count { GameStorage.isUnlocked(requireContext(), it.id) }
        binding.tvProgress.text = "Игра окончена!"
        binding.tvFact.text = "Правильных ответов: $score из ${questions.size}\nСобрано в энциклопедии: $unlockedCount из ${questions.size}"
        binding.btnNext.text = "Вернуться в меню"
        binding.btnNext.visibility = View.VISIBLE
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putIntArray("QUESTION_IDS", questions.map { it.id }.toIntArray())
        outState.putInt("CURRENT_INDEX", currentIndex)
        outState.putInt("SCORE", score)
        outState.putBoolean("IS_ANSWERED", isAnswered)
        outState.putBoolean("IS_FINISHED", isGameFinished)
        outState.putStringArrayList("CURRENT_OPTIONS", ArrayList(currentOptions))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
