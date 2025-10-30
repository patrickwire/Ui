package de.patrickwire.myapplication.ui

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class XmlDemoActivity : Activity() {
    private var clickCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_xml_demo)

        val textView = findViewById<TextView>(R.id.labelText)
        val button = findViewById<Button>(R.id.clickButton)

        button.setOnClickListener {
            clickCount++
            textView.text = "Button clicked $clickCount times"
        }
    }
}
