package Util

import android.content.Context
import android.content.Intent
import java.util.UUID
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class Util {
    companion object {
        fun openActivity(context: Context, objClass: Class<*>) {
            val intent = Intent(context, objClass)
            context.startActivity(intent)
        }

        fun generateId(): String {
            return UUID.randomUUID().toString()
        }

        fun formatDate(date: Date): String {
            val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            return formatter.format(date)
        }
    }
}
