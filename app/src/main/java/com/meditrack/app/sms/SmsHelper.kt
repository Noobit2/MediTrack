package com.meditrack.app.sms

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.telephony.SmsManager
import android.util.Log
import androidx.core.content.ContextCompat
import com.meditrack.app.data.EmergencyContact

object SmsHelper {
    private const val TAG = "SmsHelper"
    const val EXTRA_CONTACT_NAME = "contact_name"
    const val EXTRA_CONTACT_PHONE = "contact_phone"

    fun hasPermission(context: Context): Boolean =
        ContextCompat.checkSelfPermission(context, Manifest.permission.SEND_SMS) ==
                PackageManager.PERMISSION_GRANTED

    @Suppress("DEPRECATION")
    private fun smsManager(context: Context): SmsManager =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            context.getSystemService(SmsManager::class.java)
        } else {
            SmsManager.getDefault()
        }

    /** One PendingIntent per message part so Android reports the real send result. */
    private fun sentIntent(context: Context, contact: EmergencyContact, part: Int): PendingIntent {
        val intent = Intent(context, SmsSentReceiver::class.java).apply {
            putExtra(EXTRA_CONTACT_NAME, contact.name)
            putExtra(EXTRA_CONTACT_PHONE, contact.phone)
        }
        // Mutable: the system adds the result extras. Safe because the intent is explicit.
        return PendingIntent.getBroadcast(
            context,
            contact.phone.hashCode() * 31 + part,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
        )
    }

    fun send(context: Context, contacts: List<EmergencyContact>, message: String): Int =
        send(context, contacts) { message }

    fun send(
        context: Context,
        contacts: List<EmergencyContact>,
        messageFor: (EmergencyContact) -> String
    ): Int {
        if (!hasPermission(context) || contacts.isEmpty()) return 0
        val sms = smsManager(context)
        var queued = 0
        contacts.forEach { contact ->
            try {
                val parts = sms.divideMessage(messageFor(contact))
                val sentIntents = ArrayList<PendingIntent>(
                    parts.indices.map { sentIntent(context, contact, it) }
                )
                sms.sendMultipartTextMessage(contact.phone, null, parts, sentIntents, null)
                queued++
            } catch (e: Exception) {
                Log.e(TAG, "SMS to ${contact.name} failed", e)
                com.meditrack.app.notification.NotificationHelper.showSmsFailed(
                    context, contact.name, contact.phone, e.message ?: "unexpected error"
                )
            }
        }
        return queued
    }
}
