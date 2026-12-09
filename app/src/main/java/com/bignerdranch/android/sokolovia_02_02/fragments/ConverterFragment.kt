package com.bignerdranch.android.sokolovia_02_02.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.bignerdranch.android.sokolovia_02_02.MainActivity
import com.bignerdranch.android.sokolovia_02_02.R
import com.bignerdranch.android.sokolovia_02_02.databinding.FragmentConverterBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.util.Locale

class ConverterFragment : Fragment() {
    private var _binding: FragmentConverterBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentConverterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Берем строки из ресурсов
        val units = arrayOf(
            getString(R.string.b),
            getString(R.string.kb),
            getString(R.string.mb),
            getString(R.string.gb)
        )

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, units)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        binding.spinnerFrom.adapter = adapter
        binding.spinnerTo.adapter = adapter
        binding.spinnerTo.setSelection(1) // По умолчанию Килобайт

        binding.btnCalculate.setOnClickListener {
            val inputStr = binding.etNumber.text.toString()
            if (inputStr.isEmpty()) {
                MaterialAlertDialogBuilder(requireContext()).setMessage("Введите число").setPositiveButton("OK", null).show()
                return@setOnClickListener
            }

            val number = inputStr.toDouble()
            val fromUnit = binding.spinnerFrom.selectedItem.toString()
            val toUnit = binding.spinnerTo.selectedItem.toString()

            val result = convertUnits(number, fromUnit, toUnit)

            // Переход на 3 экран
            val resultFragment = ResultFragment()
            val bundle = Bundle().apply {
                putString("result", String.format(Locale.US, "%.4f", result))
                putString("toUnit", toUnit)
                putString("originalNumber", number.toString())
                putString("fromUnit", fromUnit)
            }
            resultFragment.arguments = bundle

            (activity as MainActivity).supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, resultFragment)
                .addToBackStack(null)
                .commit()
        }
    }

    private fun convertUnits(value: Double, from: String, to: String): Double {
        val b = getString(R.string.b)
        val kb = getString(R.string.kb)
        val mb = getString(R.string.mb)
        val gb = getString(R.string.gb)

        val toBytes = when (from) {
            b -> 1.0
            kb -> 1024.0
            mb -> 1024.0 * 1024.0
            gb -> 1024.0 * 1024.0 * 1024.0
            else -> 1.0
        }
        val bytesValue = value * toBytes
        val fromBytes = when (to) {
            b -> 1.0
            kb -> 1024.0
            mb -> 1024.0 * 1024.0
            gb -> 1024.0 * 1024.0 * 1024.0
            else -> 1.0
        }
        return bytesValue / fromBytes
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}