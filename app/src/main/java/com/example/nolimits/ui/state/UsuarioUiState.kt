package com.example.nolimits.model

import com.example.nolimits.model.UsuarioErrores

/**
 * UsuarioUiState
 *
 * Modelo de estado de la pantalla de usuario.
 *
 * Representa cómo la interfaz gráfica ve y maneja los datos del usuario
 * en un momento determinado.
 *
 * Este estado:
 *  - Es inmutable (data class).
 *  - Es observado por la UI (Compose) para renderizarse.
 *
 * Cualquier cambio en este estado provoca automáticamente
 * una recomposición de la pantalla.
 */

data class UsuarioUiState(
    val nombre: String = "",           // Nombre del usuario
    val correo: String = "",           // Correo electrónico
    val clave: String = "",            // Contraseña
    val direccion: String = "",        // Dirección del usuario
    val aceptaTerminos: Boolean = false, // Confirmación de términos
    val errores: UsuarioErrores = UsuarioErrores() // Objeto que contiene los errores por campo
)