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

    private val questions = QuizRepository.getQuestions()
    private var currentIndex = 0
    private var score = 0
    private var isAnswered = false
    private var isGameFinished = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val optionButtons = listOf(
            binding.btnOption1,
            binding.btnOption2,
            binding.btnOption3,
            binding.btnOption4
        )

        showQuestion(optionButtons)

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
                showQuestion(optionButtons)
            } else {
                showFinalResult(optionButtons)
            }
        }
    }

    private fun showQuestion(buttons: List<Button>) {
        isAnswered = false
        val question = questions[currentIndex]

        binding.tvProgress.text = "Вопрос ${currentIndex + 1} из ${questions.size}"
        binding.tvFact.text = question.factText
        binding.ivAnimal.setImageResource(question.imageResId)
        binding.tvExplanation.visibility = View.GONE
        binding.btnNext.visibility = View.GONE

        buttons.forEachIndexed { index, button ->
            button.visibility = View.VISIBLE
            button.text = question.options[index]
            button.setBackgroundColor(Color.parseColor("#6200EE"))
            button.setTextColor(Color.WHITE)
        }
    }

    private fun checkAnswer(selectedIndex: Int, buttons: List<Button>) {
        isAnswered = true
        val question = questions[currentIndex]

        if (selectedIndex == question.correctAnswerIndex) {
            score++
            buttons[selectedIndex].setBackgroundColor(Color.parseColor("#2E7D32"))
        } else {
            buttons[selectedIndex].setBackgroundColor(Color.parseColor("#C62828"))
            buttons[question.correctAnswerIndex].setBackgroundColor(Color.parseColor("#2E7D32"))
        }

        binding.tvExplanation.text = question.explanation
        binding.tvExplanation.visibility = View.VISIBLE
        binding.btnNext.text = if (currentIndex == questions.size - 1) "Завершить" else "Следующий вопрос"
        binding.btnNext.visibility = View.VISIBLE
    }

    private fun showFinalResult(buttons: List<Button>) {
        isGameFinished = true
        buttons.forEach { it.visibility = View.GONE }
        binding.ivAnimal.visibility = View.GONE
        binding.tvExplanation.visibility = View.GONE

        binding.tvProgress.text = "Игра окончена!"
        binding.tvFact.text = "Ваш результат: $score из ${questions.size} правильных ответов!"
        binding.btnNext.text = "Вернуться в меню"
        binding.btnNext.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
