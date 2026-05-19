package com.banquor.util

import android.net.Uri
import android.widget.ImageView

fun ImageView.cargarFoto(uriString: String? = null, resId: Int = 0, fallbackRes: Int = 0) {
    when {
        !uriString.isNullOrBlank() -> {
            try {
                setImageURI(Uri.parse(uriString))
            } catch (e: Exception) {
                if (fallbackRes != 0) setImageResource(fallbackRes)
            }
        }
        resId != 0 -> setImageResource(resId)
        fallbackRes != 0 -> setImageResource(fallbackRes)
    }
}