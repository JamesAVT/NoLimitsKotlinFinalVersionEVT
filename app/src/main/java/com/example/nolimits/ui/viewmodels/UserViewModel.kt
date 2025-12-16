package com.example.nolimits.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nolimits.data.local.dao.UserDao
import com.example.nolimits.data.local.model.User
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/*
    Este ViewModel trabaja con Room:
    - Guarda usuarios en la base de datos.
    - Lee usuarios desde Room.
    - Expone un StateFlow con la lista de usuarios.
    - Maneja lógica CRUD real (persistencia).

    Maneja la lógica del perfil de usuario.
    Editar datos.
    Validaciones.
    Actualizar en repositorio.
    Recuperar sesión guardada.
*/

class UserViewModel(private val dao: UserDao) : ViewModel() {

    /**
     * users
     *
     * Flujo reactivo que expone la lista de usuarios almacenados en Room.
     *
     * - dao.getAllUsers() devuelve un Flow<List<User>>.
     * - stateIn convierte ese Flow en un StateFlow.
     *
     * stateIn:
     *  - viewModelScope:
     *    El flujo se mantiene activo mientras el ViewModel exista.
     *
     *  - SharingStarted.WhileSubscribed(5000):
     *    El flujo permanece activo mientras haya observadores,
     *    con un retraso de 5 segundos antes de detenerse.
     *
     *  - emptyList():
     *    Estado inicial emitido antes de recibir datos reales.
     *
     * Este StateFlow es observado por la UI para renderizar
     * automáticamente los cambios en la lista de usuarios.
     */
    val users = dao.getAllUsers()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )


    /**
     * Agrega un nuevo usuario a la base de datos local.
     *
     * Nombre del usuario.
     * Edad del usuario.
     *
     * La operación:
     *  - Se ejecuta en una corrutina.
     *  - Respeta el ciclo de vida del ViewModel.
     *  - Persiste los datos usando Room.
     */
    fun addUser(name: String, age: Int) {
        viewModelScope.launch {
            dao.addUser(
                User(
                    name = name,
                    age = age
                )
            )
        }
    }
}