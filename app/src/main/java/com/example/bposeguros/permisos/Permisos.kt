package com.example.bposeguros.permisos

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat

object Permisos {

    val CAMARA: String = Manifest.permission.CAMERA

    val IMAGENES: String =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) Manifest.permission.READ_MEDIA_IMAGES
        else Manifest.permission.READ_EXTERNAL_STORAGE

    val necesitaPermisoNotificaciones: Boolean =
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU

    const val NOTIFICACIONES: String = "android.permission.POST_NOTIFICATIONS"

    const val RED_LOCAL: String = "android.permission.ACCESS_LOCAL_NETWORK"

    fun necesitaRedLocal(): Boolean = Build.VERSION.SDK_INT >= 37

    fun tiene(context: Context, permiso: String): Boolean =
        ContextCompat.checkSelfPermission(context, permiso) == PackageManager.PERMISSION_GRANTED

    fun puedeNotificar(context: Context): Boolean =
        !necesitaPermisoNotificaciones || tiene(context, NOTIFICACIONES)

    fun abrirAjustes(context: Context) {
        val intent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", context.packageName, null)
        ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }
}
