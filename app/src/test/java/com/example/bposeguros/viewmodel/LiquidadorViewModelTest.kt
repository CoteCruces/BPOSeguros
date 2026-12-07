package com.example.bposeguros.viewmodel

import android.app.Application
import com.example.bposeguros.model.DialogoLiquidador
import com.example.bposeguros.model.Rol
import com.example.bposeguros.model.Usuario
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LiquidadorViewModelTest {

    private lateinit var viewModel: LiquidadorViewModel
    private val paulina = Usuario(id = 9L, nombre = "Paulina Fernández", rolId = Rol.ID_LIQUIDADOR)

    @Before
    fun preparar() {
        viewModel = LiquidadorViewModel(Application())
    }

    // ---------- estado inicial ----------

    @Test
    fun alPartir_noHayCasosNiBusquedaNiDialogo() {
        assertTrue(viewModel.casos.value.isEmpty())
        assertEquals("", viewModel.busqueda.value)
        assertNull(viewModel.acciones.value.dialogo)
        assertNull(viewModel.detalle.value.siniestro)
    }

    @Test
    fun limpiar_dejaLaBusquedaYLosCasosVacios() {
        viewModel.limpiar()

        assertEquals("", viewModel.busqueda.value)
        assertTrue(viewModel.casos.value.isEmpty())
    }

    // ---------- diálogos ----------

    @Test
    fun abrirDialogo_guardaElDialogoElegido() {
        viewModel.abrirDialogo(DialogoLiquidador.CIERRE)

        assertEquals(DialogoLiquidador.CIERRE, viewModel.acciones.value.dialogo)
    }

    @Test
    fun abrirDialogo_reiniciaLosCamposAnteriores() {
        viewModel.onDescripcionGestion("algo escrito antes")

        viewModel.abrirDialogo(DialogoLiquidador.GESTION)

        assertEquals("", viewModel.acciones.value.descripcionGestion)
    }

    @Test
    fun cerrarDialogo_quitaElDialogo() {
        viewModel.abrirDialogo(DialogoLiquidador.SOLICITUD)

        viewModel.cerrarDialogo()

        assertNull(viewModel.acciones.value.dialogo)
    }

    // ---------- campos de texto y selección ----------

    @Test
    fun onDescripcionGestion_guardaElTexto() {
        viewModel.onDescripcionGestion("Llamé al asegurado")

        assertEquals("Llamé al asegurado", viewModel.acciones.value.descripcionGestion)
    }

    @Test
    fun onDescripcionGestion_conTextoLargo_loCortaEn300() {
        viewModel.onDescripcionGestion("a".repeat(350))

        assertEquals(300, viewModel.acciones.value.descripcionGestion.length)
    }

    @Test
    fun onDocumentoElegido_guardaLaPosicion() {
        viewModel.onDocumentoElegido(1)

        assertEquals(1, viewModel.acciones.value.documentoElegido)
    }

    @Test
    fun onComentarioSolicitud_conTextoLargo_loCortaEn300() {
        viewModel.onComentarioSolicitud("a".repeat(350))

        assertEquals(300, viewModel.acciones.value.comentarioSolicitud.length)
    }

    @Test
    fun onResultadoElegido_guardaLaPosicion() {
        viewModel.onResultadoElegido(0)

        assertEquals(0, viewModel.acciones.value.resultadoElegido)
    }

    @Test
    fun onMensajeCierre_conTextoLargo_loCortaEn500() {
        viewModel.onMensajeCierre("a".repeat(600))

        assertEquals(500, viewModel.acciones.value.mensajeCierre.length)
    }

    @Test
    fun mensajeMostrado_dejaElMensajeNulo() {
        viewModel.mensajeMostrado()

        assertNull(viewModel.acciones.value.mensaje)
    }

    // ---------- validarCierre ----------

    @Test
    fun validarCierre_sinNada_devuelveFalseYMuestraLosErrores() {
        val valido = viewModel.validarCierre()

        assertFalse(valido)
        assertEquals("Elige el resultado", viewModel.acciones.value.errorResultado)
        assertEquals("Escribe un mensaje para el asegurado", viewModel.acciones.value.errorMensaje)
    }

    @Test
    fun validarCierre_sinResultado_soloPideElResultado() {
        viewModel.onMensajeCierre("Su caso fue resuelto correctamente")

        val valido = viewModel.validarCierre()

        assertFalse(valido)
        assertEquals("Elige el resultado", viewModel.acciones.value.errorResultado)
        assertNull(viewModel.acciones.value.errorMensaje)
    }

    @Test
    fun validarCierre_conMensajeCorto_pideMasTexto() {
        viewModel.onResultadoElegido(0)
        viewModel.onMensajeCierre("Aprobado")

        val valido = viewModel.validarCierre()

        assertFalse(valido)
        assertNull(viewModel.acciones.value.errorResultado)
        assertEquals("Explica un poco más (mínimo 15 caracteres)", viewModel.acciones.value.errorMensaje)
    }

    @Test
    fun validarCierre_conTodoCorrecto_devuelveTrue() {
        viewModel.onResultadoElegido(0)
        viewModel.onMensajeCierre("Su caso fue resuelto correctamente")

        assertTrue(viewModel.validarCierre())
    }

    // ---------- acciones sin siniestro cargado (no hacen nada) ----------

    @Test
    fun registrarGestion_sinDetalleCargado_noMuestraError() {
        viewModel.registrarGestion(paulina)

        assertNull(viewModel.acciones.value.errorGestion)
    }

    @Test
    fun solicitarDocumento_sinDetalleCargado_noMuestraError() {
        viewModel.solicitarDocumento(paulina)

        assertNull(viewModel.acciones.value.errorDocumento)
    }

    @Test
    fun avanzarEtapa_sinDetalleCargado_noMuestraMensaje() {
        viewModel.avanzarEtapa(paulina)

        assertNull(viewModel.acciones.value.mensaje)
    }

    @Test
    fun cerrarCaso_sinDetalleCargado_noMuestraErrores() {
        viewModel.cerrarCaso(paulina)

        assertNull(viewModel.acciones.value.errorResultado)
        assertNull(viewModel.acciones.value.errorMensaje)
    }
}
