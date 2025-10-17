package com.example.filmstest.utils

import android.util.Log

object SafeExecutor {
    
    inline fun <T> safeExecute(
        tag: String,
        operation: () -> T,
        onError: (Exception) -> T
    ): T {
        return try {
            operation()
        } catch (e: Exception) {
            Log.e(tag, "Error executing operation", e)
            onError(e)
        }
    }
    
    inline fun safeExecute(
        tag: String,
        operation: () -> Unit
    ) {
        try {
            operation()
        } catch (e: Exception) {
            Log.e(tag, "Error executing operation", e)
        }
    }
}
