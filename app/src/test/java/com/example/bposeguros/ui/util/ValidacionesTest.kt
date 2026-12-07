package com.example.bposeguros.ui.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidacionesTest {


    @Test
    fun limpiarRut_quitaPuntosYGuion() {
        assertEquals("158423715", Validaciones.limpiarRut("15.842.371-5"))
    }

    @Test
    fun limpiarRut_pasaLaKAMayuscula() {
        assertEquals("10000013K", Validaciones.limpiarRut("10.000.013-k"))
    }

    @Test
    fun limpiarRut_quitaEspaciosDeLosExtremos() {
        assertEquals("158423715", Validaciones.limpiarRut("  15.842.371-5  "))
    }

    // ---------- formatearRut ----------

    @Test
    fun formatearRut_agregaPuntosYGuion() {
        assertEquals("15.842.371-5", Validaciones.formatearRut("158423715"))
    }

    @Test
    fun formatearRut_conRutCorto_loDejaIgual() {
        assertEquals("5", Validaciones.formatearRut("5"))
    }

    // ---------- rutValido ----------

    @Test
    fun rutValido_conRutCorrecto_devuelveTrue() {
        assertTrue(Validaciones.rutValido("15.842.371-5"))
    }

    @Test
    fun rutValido_sinPuntosNiGuion_devuelveTrue() {
        assertTrue(Validaciones.rutValido("123456785"))
    }

    @Test
    fun rutValido_conDigitoVerificadorK_devuelveTrue() {
        assertTrue(Validaciones.rutValido("10.000.013-K"))
    }

    @Test
    fun rutValido_conDigitoVerificadorKEnMinuscula_devuelveTrue() {
        assertTrue(Validaciones.rutValido("10.000.013-k"))
    }

    @Test
    fun rutValido_conDigitoVerificadorCero_devuelveTrue() {
        assertTrue(Validaciones.rutValido("10.000.004-0"))
    }

    @Test
    fun rutValido_conDigitoVerificadorIncorrecto_devuelveFalse() {
        assertFalse(Validaciones.rutValido("11.111.111-2"))
    }

    @Test
    fun rutValido_conMuyPocosDigitos_devuelveFalse() {
        assertFalse(Validaciones.rutValido("1-9"))
    }

    @Test
    fun rutValido_conMasDeNueveCaracteres_devuelveFalse() {
        assertFalse(Validaciones.rutValido("1234567890"))
    }

    @Test
    fun rutValido_conLetrasEnElCuerpo_devuelveFalse() {
        assertFalse(Validaciones.rutValido("ABCDEFGH-1"))
    }

    @Test
    fun rutValido_vacio_devuelveFalse() {
        assertFalse(Validaciones.rutValido(""))
    }

    // ---------- errorCorreo ----------

    @Test
    fun errorCorreo_conCorreoValido_devuelveNull() {
        assertNull(Validaciones.errorCorreo("camila@correo.cl"))
    }

    @Test
    fun errorCorreo_conSubdominio_devuelveNull() {
        assertNull(Validaciones.errorCorreo("paulina.fernandez@andes.ejemplo.cl"))
    }

    @Test
    fun errorCorreo_vacio_dicePorQueEsObligatorio() {
        assertEquals("El correo es obligatorio", Validaciones.errorCorreo(""))
    }

    @Test
    fun errorCorreo_soloEspacios_dicePorQueEsObligatorio() {
        assertEquals("El correo es obligatorio", Validaciones.errorCorreo("   "))
    }

    @Test
    fun errorCorreo_sinArroba_pideUnCorreoValido() {
        assertEquals(
            "Ingresa un correo válido (ejemplo: usuario@dominio.com)",
            Validaciones.errorCorreo("camila.correo.cl")
        )
    }

    @Test
    fun errorCorreo_sinExtension_pideUnCorreoValido() {
        assertEquals(
            "Ingresa un correo válido (ejemplo: usuario@dominio.com)",
            Validaciones.errorCorreo("camila@correo")
        )
    }

    // ---------- errorNombreCompleto ----------

    @Test
    fun errorNombreCompleto_conNombreYApellido_devuelveNull() {
        assertNull(Validaciones.errorNombreCompleto("Paulina Fernández"))
    }

    @Test
    fun errorNombreCompleto_vacio_dicePorQueEsObligatorio() {
        assertEquals("El nombre es obligatorio", Validaciones.errorNombreCompleto(""))
    }

    @Test
    fun errorNombreCompleto_conNumeros_muestraError() {
        assertEquals(
            "El nombre no puede tener números ni símbolos",
            Validaciones.errorNombreCompleto("Paulina 123")
        )
    }

    @Test
    fun errorNombreCompleto_conUnaSolaPalabra_pideNombreYApellido() {
        assertEquals("Escribe nombre y apellido", Validaciones.errorNombreCompleto("Paulina"))
    }

    @Test
    fun errorNombreCompleto_conUnaPalabraDeUnaLetra_pideAlMenosDosLetras() {
        assertEquals(
            "Cada palabra debe tener al menos 2 letras",
            Validaciones.errorNombreCompleto("Ana B")
        )
    }

    @Test
    fun errorNombreCompleto_conMasDeCienCaracteres_muestraError() {
        val nombreLargo = "Paulina " + "a".repeat(100)

        assertEquals(
            "El nombre es demasiado largo (máximo 100 caracteres)",
            Validaciones.errorNombreCompleto(nombreLargo)
        )
    }
}
