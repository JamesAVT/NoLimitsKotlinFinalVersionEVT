package com.example.nolimits.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nolimits.data.local.dao.AppUserDao

/**
 * AuthViewModelFactory
 *
 * Factory responsable de crear instancias de AuthViewModel
 * cuando este requiere dependencias por constructor.
 *
 * Android no permite instanciar ViewModels con parámetros
 * directamente desde la UI, por lo que se utiliza una Factory
 * para inyectar dichas dependencias de forma controlada.
 */
class AuthViewModelFactory(
    private val dao: AppUserDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        // Verifica si el ViewModel solicitado corresponde a AuthViewModel
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {

            /**
             * Se crea manualmente la instancia del ViewModel
             * inyectando el AppUserDao como dependencia.
             *
             * El cast es seguro porque ya se verificó
             * el tipo de ViewModel solicitado.
             */
            @Suppress("UNCHECKED_CAST")
            return AuthViewModel(dao) as T
        }

        // Si se solicita un ViewModel desconocido, se lanza una excepción
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}