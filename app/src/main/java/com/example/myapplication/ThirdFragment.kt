package com.example.myapplication

import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.myapplication.databinding.FragmentThirdBinding

class ThirdFragment : Fragment() {

    private var _binding: FragmentThirdBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentThirdBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val allQuestions = QuizRepository.getQuestions()
        val unlockedCount = allQuestions.count { GameStorage.isUnlocked(requireContext(), it.id) }
        binding.tvEncyclopediaStats.text = "Собрано в коллекции: $unlockedCount из ${allQuestions.size}"

        allQuestions.forEach { animal ->
            val unlocked = GameStorage.isUnlocked(requireContext(), animal.id)

            val card = LinearLayout(requireContext()).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(24, 24, 24, 24)
                setBackgroundColor(if (unlocked) Color.parseColor("#E8F5E9") else Color.parseColor("#EEEEEE"))
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.setMargins(0, 0, 0, 20)
                layoutParams = params
            }

            val icon = ImageView(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams(120, 120)
                scaleType = ImageView.ScaleType.CENTER_CROP
                setImageResource(if (unlocked) animal.imageResId else android.R.drawable.ic_lock_idle_lock)
            }

            val title = TextView(requireContext()).apply {
                text = if (unlocked) animal.animalName else "Неизвестное животное (откройте в игре)"
                textSize = 17f
                setPadding(24, 0, 0, 0)
            }

            card.addView(icon)
            card.addView(title)

            if (unlocked) {
                card.setOnClickListener {
                    showAnimalDetails(animal)
                }
            }

            binding.containerEncyclopedia.addView(card)
        }
    }

    private fun showAnimalDetails(animal: Question) {
        val dialogLayout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(40, 30, 40, 10)
        }

        val imageView = ImageView(requireContext()).apply {
            layoutParams = LinearLayout.LayoutParams(350, 350)
            scaleType = ImageView.ScaleType.CENTER_CROP
            setImageResource(animal.imageResId)
        }

        val infoText = TextView(requireContext()).apply {
            text = "${animal.factText}\n\nИнтересный факт:\n${animal.explanation}"
            textSize = 15f
            setPadding(0, 24, 0, 0)
        }

        dialogLayout.addView(imageView)
        dialogLayout.addView(infoText)

        AlertDialog.Builder(requireContext())
            .setTitle(animal.animalName)
            .setView(dialogLayout)
            .setPositiveButton("Закрыть", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
