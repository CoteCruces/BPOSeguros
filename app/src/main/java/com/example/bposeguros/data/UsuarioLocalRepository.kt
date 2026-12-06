package com.example.bposeguros.data

import android.content.Context
import android.database.sqlite.SQLiteException
import com.example.bposeguros.data.local.BpoDatabase
import com.example.bposeguros.data.local.aEntidad
import com.example.bposeguros.data.local.aModelo
import com.example.bposeguros.model.Usuario


class UsuarioLocalRepository(contexto: Context) {

    private val dao = BpoDatabase.obtener(contexto).usuarioDao()

    suspend fun usuario(id: Long): Usuario? = dao.buscarPorId(id)?.aModelo()


    suspend fun guardar(usuario: Usuario): Usuario {
        try {
            dao.guardar(usuario.aEntidad())
        } catch (e: SQLiteException) {
        }
        return usuario
    }
}
