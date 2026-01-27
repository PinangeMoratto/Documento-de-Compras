package com.example.documentocomprassap.update

//Classe construtuora para receber as informações do arquivo version.json do github
data class AppVersion (
    val versionCode: Int,
    val versionName: String,
    val changelog: String,
    val apkUrl: String
    )