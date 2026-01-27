package com.example.documentocomprassap.update

import android.content.Context
import android.os.Build

//Objeto responsável por buscar no sistema atual a sua versão
object AppInfo {

    fun getVersionCode(context: Context): Long {
        val packageInfo = context.packageManager.getPackageInfo(
            context.packageName,
            0
        )

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            packageInfo.longVersionCode
        } else {
            @Suppress("DEPRECATION")
            packageInfo.versionCode.toLong()
        }
    }

    fun getVersionName(context: Context): String {
        val packageInfo = context.packageManager.getPackageInfo(
            context.packageName,
            0
        )
        return packageInfo.versionName ?: "0.0.0"
    }

}