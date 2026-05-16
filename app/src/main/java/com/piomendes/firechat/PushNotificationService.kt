package com.piomendes.firechat

import android.os.Handler
import android.os.Looper
import android.widget.Toast
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class PushNotificationService: FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        //Update server with new token
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        //Respond to received messages

        val messageBody = message.notification?.body ?: message.data["body"] ?: "Nova mensagem recebida!"
        Handler(Looper.getMainLooper()).post {
            Toast.makeText(
                baseContext,
                messageBody,
                Toast.LENGTH_LONG
            ).show()
        }
    }
}