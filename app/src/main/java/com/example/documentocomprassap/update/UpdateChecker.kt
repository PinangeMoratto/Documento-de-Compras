package com.example.documentocomprassap.update

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class UpdateChecker(
    private val context: Context
) {

    //Aqui checa se existe atualização disponível comparando a versão do atual com a versão
    //do github
    fun checkForUpdate() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val remoteVersion = RetrofitClient.api.getLatestVersion() //Versão remota
                val localVersionCode = AppInfo.getVersionCode(context) //Versão local

                if (remoteVersion.versionCode > localVersionCode) {
                    withContext(Dispatchers.Main) {
                        showUpdateDialog(remoteVersion)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    //Aqui chama um pop-up de atualização para nova versão do aplicativo
    private fun showUpdateDialog(version: AppVersion) {
        AlertDialog.Builder(context)
            .setTitle("Atualização disponível")
            .setMessage(
                "Versão ${version.versionName}\n\n${version.changelog}"
            )
            .setPositiveButton("Atualizar") { _, _ ->
                openApk(version.apkUrl)
            }
            .setNegativeButton("Depois", null)
            .show()
    }

    //Aqui abre a URL do APK para download
    private fun openApk(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    }

}