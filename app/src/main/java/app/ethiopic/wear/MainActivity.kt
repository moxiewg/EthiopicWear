package app.ethiopic.wear

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

/** Only explains how to add the tile and the complication. */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(TextView(this).apply {
            text = getString(R.string.help)
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        })
    }
}
