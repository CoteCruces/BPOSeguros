package com.example.bposeguros.ui.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SeguridadTest {

    @Test
    fun huella_deAbc_esElSha256Conocido() {
        assertEquals(
            "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
            Seguridad.huella("abc")
        )
    }

    @Test
    fun huella_deTextoVacio_esElSha256Conocido() {
        assertEquals(
            "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855",
            Seguridad.huella("")
        )
    }

    @Test
    fun huella_siempreTiene64Caracteres() {
        assertEquals(64, Seguridad.huella("Clave#2026").length)
    }

    @Test
    fun huella_mismaClave_daLaMismaHuella() {
        assertEquals(Seguridad.huella("Clave#2026"), Seguridad.huella("Clave#2026"))
    }

    @Test
    fun huella_clavesDistintas_danHuellasDistintas() {
        assertNotEquals(Seguridad.huella("Clave#2026"), Seguridad.huella("Clave#2027"))
    }

    @Test
    fun claveTemporal_tiene12Caracteres() {
        assertEquals(12, Seguridad.claveTemporal().length)
    }

    @Test
    fun claveTemporal_incluyeMayusculaMinusculaNumeroYEspecial() {
        repeat(20) {
            val clave = Seguridad.claveTemporal()

            assertTrue(clave.any { it.isUpperCase() })
            assertTrue(clave.any { it.isLowerCase() })
            assertTrue(clave.any { it.isDigit() })
            assertTrue(clave.any { !it.isLetterOrDigit() })
        }
    }

    @Test
    fun claveTemporal_noUsaCaracteresQueSeConfunden() {
        repeat(20) {
            val clave = Seguridad.claveTemporal()

            assertTrue(clave.none { it in "IOlo01" })
        }
    }

    @Test
    fun claveTemporal_dosLlamadasDanClavesDistintas() {
        assertNotEquals(Seguridad.claveTemporal(), Seguridad.claveTemporal())
    }
}
