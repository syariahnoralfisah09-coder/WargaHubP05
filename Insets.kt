package id.antasari.p05.wargahub.ui

import android.app.Activity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

fun Activity.aturInsets() {
    ViewCompat.setOnApplyWindowInsetsListener(
        window.decorView
    ) { view, insets ->
        val systemBars = insets.getInsets(
            WindowInsetsCompat.Type.systemBars()
        )

        view.setPadding(
            systemBars.left,
            systemBars.top,
            systemBars.right,
            systemBars.bottom
        )

        insets
    }
}