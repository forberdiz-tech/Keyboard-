package com.example.mykeyboard

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button

class MyKeyboardService : InputMethodService() {

    private var isRussian = true

    override fun onCreateInputView(): View {
        val view = layoutInflater.inflate(R.layout.keyboard, null)
        val btnA = view.findViewById<Button>(R.id.btnA)
        val btnB = view.findViewById<Button>(R.id.btnB)
        val btnC = view.findViewById<Button>(R.id.btnC)
        val btnSpace = view.findViewById<Button>(R.id.btnSpace)
        val btnLang = view.findViewById<Button>(R.id.btnLang)

        btnA.setOnClickListener { currentInputConnection.commitText(if (isRussian) "А" else "A", 1) }
        btnB.setOnClickListener { currentInputConnection.commitText(if (isRussian) "Б" else "B", 1) }
        btnC.setOnClickListener { currentInputConnection.commitText(if (isRussian) "В" else "C", 1) }
        btnSpace.setOnClickListener { currentInputConnection.commitText(" ", 1) }
        btnLang.setOnClickListener {
            isRussian = !isRussian
        }
        return view
    }
} 
