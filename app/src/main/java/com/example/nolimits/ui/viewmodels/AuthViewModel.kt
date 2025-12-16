package com.example.nolimits.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nolimits.data.datastore.EstadoDataStore
import com.example.nolimits.data.local.dao.AppUserDao
import com.example.nolimits.data.repository.AuthRepository
import kotlinx.coroutines.launch

/**
 * AuthViewModel
 *
 * ViewModel responsable de la lógica de autenticación.
 *
 * Maneja:
 *  - Inicio de sesión
 *  - Registro de usuarios
 *  - Recuperación de contraseña
 *
 * Este ViewModel:
 *  - Valida flujos básicos de autenticación.
 *  - Coordina llamadas al repositorio (API + Room).
 *  - Gestiona corrutinas mediante viewModelScope.
 *  - Expone resultados a la UI mediante callbacks.
 */
class AuthViewModel(
    private val appUserDao: AppUserDao
) : ViewModel() {

    // AHORA SÍ le pasamos el dao al repositorio
    private val authRepo = AuthRepository(appUserDao)

    // ------------------------
    // LOGIN
    // ------------------------
    fun iniciarSesion(
        correo: String,
        clave: String,
        dataStore: EstadoDataStore,   // ← AGREGADO
        onResult: (Boolean) -> Unit
    ) {

        // viewModelScope permite ejecutar corrutinas de forma segura dentro del ViewModel,
        // asegurando su cancelación automática y evitando fugas de memoria.
        viewModelScope.launch {

            // Llamada al repositorio para validar credenciales
            val usuarioId = authRepo.login(correo, clave)

            if (usuarioId > 0) {

                // Se guarda el ID del usuario autenticado en DataStore
                // para mantener la sesión activa
                dataStore.guardarUsuarioId(usuarioId)

                onResult(true)

            } else {
                // Credenciales inválidas
                onResult(false)
            }
        }
    }



    // ------------------------
    // REGISTRO
    // ------------------------
    fun registrarUsuario(
        nombre: String,
        apellidos: String,
        correo: String,
        telefono: String,
        direccion: String,
        clave: String,
        dataStore: EstadoDataStore,          // ← AGREGADO
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {

        // viewModelScope permite ejecutar corrutinas de forma segura dentro del ViewModel,
        // asegurando su cancelación automática y evitando fugas de memoria.
        viewModelScope.launch {

            // Verificación local para evitar correos duplicados
            val existente = appUserDao.getUserByCorreo(correo)
            if (existente != null) {
                onError("El correo ya está registrado.")
                return@launch
            }

            // Conversión segura del teléfono a tipo Long
            val telefonoLong = telefono.toLongOrNull() ?: 0L

            // Llamamos a la API → ahora devuelve el ID real
            val userId = try {
                authRepo.register(
                    nombre = nombre,
                    apellidos = apellidos,
                    correo = correo,
                    telefono = telefonoLong,
                    password = clave
                )
            } catch (e: Exception) {
                null
            }

            // Validación del resultado del registro
            if (userId == null) {
                onError("Error al registrar usuario.")
                return@launch
            }

            // Se guarda el ID real del usuario registrado en DataStore
            dataStore.guardarUsuarioId(userId)

            onSuccess()
        }
    }
    // ------------------------
    // RECUPERAR CONTRASEÑA
    // ------------------------
        fun recuperarContrasena(
            correo: String,
            onSuccess: () -> Unit,
            onError: (String) -> Unit
        ) {

            // viewModelScope permite ejecutar corrutinas de forma segura dentro del ViewModel,
            // asegurando su cancelación automática y evitando fugas de memoria.
            viewModelScope.launch {
                // Llamamos al backend para ver si el correo existe
                val existe = authRepo.emailExiste(correo)

                if (existe) {
                    onSuccess()
                } else {
                    onError("El correo no está registrado.")
                }
            }
        }
}