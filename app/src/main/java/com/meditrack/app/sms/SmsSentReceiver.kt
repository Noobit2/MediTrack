package com.meditrack.app.sms

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.SmsManager
import android.util.Log
import com.meditrack.app.notification.NotificationHelper

/** Receives the real result Android reports for each SMS part and notifies on failure. */
class SmsSentReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val name = intent.getStringExtra(SmsHelper.EXTRA_CONTACT_NAME).orEmpty()
        val phone = intent.getStringExtra(SmsHelper.EXTRA_CONTACT_PHONE).orEmpty()
        if (resultCode == Activity.RESULT_OK) {
            Log.d("SmsSentReceiver", "SMS to $name sent")
            return
        }
        val reason = when (resultCode) {
            SmsManager.RESULT_ERROR_NO_SERVICE -> "no mobile signal"
            SmsManager.RESULT_ERROR_RADIO_OFF -> "airplane mode / radio off"
            SmsManager.RESULT_ERROR_LIMIT_EXCEEDED -> "sending limit reached"
            SmsManager.RESULT_ERROR_NULL_PDU -> "invalid message or number"
            else -> "carrier rejected it (check load / SMS SIM)"
        }
        Log.e("SmsSentReceiver", "SMS to $name failed: code=$resultCode ($reason)")
        NotificationHelper.showSmsFailed(context, name, phone, reason)
    }
}
