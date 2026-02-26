package com.example.rustore

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageInstaller
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AppInstaller(private val context: Context) {

    suspend fun installApp(apkResId: Int) = withContext(Dispatchers.IO) {
        var session: PackageInstaller.Session? = null
        try {
            val packageInstaller = context.packageManager.packageInstaller
            val params = PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL)

            val sessionId = packageInstaller.createSession(params)
            session = packageInstaller.openSession(sessionId)

            context.resources.openRawResource(apkResId).use { inputStream ->
                session.openWrite("package", 0, -1).use { outputStream ->
                    inputStream.copyTo(outputStream)
                    session.fsync(outputStream)
                }
            }

            val intent = Intent(context, InstallReceiver::class.java)
            val pendingIntent = PendingIntent.getBroadcast(
                context,
                sessionId,
                intent,
                PendingIntent.FLAG_MUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )

            session.commit(pendingIntent.intentSender)
            Log.d("AppInstaller", "Сессия закоммичена из ресурсов, ждем окно")

        } catch (e: Exception) {
            Log.e("AppInstaller", "Ошибка локальной установки: ${e.message}")
        } finally {
            session?.close()
        }
    }
}