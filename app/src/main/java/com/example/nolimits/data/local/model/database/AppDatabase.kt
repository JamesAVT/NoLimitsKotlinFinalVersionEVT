// Ruta: app/src/main/java/com/example/nolimits/data/local/model/database/AppDatabase.kt
package com.example.nolimits.data.local.model.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.nolimits.data.local.dao.AppUserDao
import com.example.nolimits.data.local.dao.UserDao
import com.example.nolimits.data.local.model.AppUser
import com.example.nolimits.data.local.model.User

/**
 * AppDatabase
 *
 * Clase principal de Room para nuestra base de datos local.
 *
 * Responsabilidades:
 *  - Declarar las entidades (tablas) que se guardan en el dispositivo.
 *  - Exponer los DAO (Data Access Objects) para realizar consultas e inserciones.
 *  - Proveer una instancia única (Singleton) para evitar múltiples conexiones abiertas.
 */

@Database(
    entities = [
        AppUser::class, // Tabla para usuarios locales (ej: registro/login almacenado en el dispositivo)
        User::class     // Tabla para usuarios (según nuestro modelo
    ],
    version = 1,        // Versión del esquema de la BD (sube cuando cambian tablas/columnas)
    exportSchema = false // No exportamos el esquema a archivos (simplifica el proyecto)
)
abstract class AppDatabase : RoomDatabase() {

    /**
     * DAO asociado a la entidad AppUser.
     * Desde aquí Room genera la implementación para:
     *  - Insertar usuarios
     *  - Consultar por correo
     *  - Hacer login local, etc.
     */
    abstract fun appUserDao(): AppUserDao

    /**
     * DAO asociado a la entidad User.
     * Permite operaciones CRUD
     */
    abstract fun userDao(): UserDao

    companion object {

        /**
         * INSTANCE guarda la instancia única de la base de datos.
         *
         * @Volatile:
         *  - Garantiza que cuando un hilo cambie INSTANCE, los demás hilos vean ese cambio.
         *  - Evita que se trabaje con un valor desactualizado en concurrencia.
         */
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * getDatabase(context)
         *
         * Devuelve una instancia única de nuestra base de datos local (Singleton).
         *
         * ¿Por qué Singleton?
         *  - Evitamos crear múltiples instancias de Room (riesgo de errores).
         *  - Mantenemos una única conexión controlada a la BD en toda la app.
         *
         * synchronized(this):
         *  - Bloquea la creación para que, si varios hilos intentan crear la BD a la vez,
         *    solo uno lo haga y los demás reutilicen la misma instancia.
         */
        fun getDatabase(context: Context): AppDatabase {
            // Si INSTANCE ya existe, se devuelve.
            // Si no existe, se crea dentro de un bloque sincronizado.
            return INSTANCE ?: synchronized(this) {

                // Crea la BD usando Room.databaseBuilder:
                //  - applicationContext: usamos el contexto de la aplicación para evitar fugas de memoria
                //  - AppDatabase::class.java: nuestra clase de base de datos
                //  - "nolimits.db": nombre del archivo físico de la BD en el dispositivo
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nolimits.db"
                )
                    /**
                     * fallbackToDestructiveMigration()
                     *
                     * Si cambiamos el esquema (version) y NO definimos migraciones,
                     * Room eliminará la BD anterior y creará una nueva desde cero.
                     *
                     * Ventajas:
                     *  - Muy útil en desarrollo y pruebas para avanzar rápido.
                     *
                     * Desventajas:
                     *  - Se pierden los datos locales si hay cambios de versión.
                     */
                    .fallbackToDestructiveMigration()
                    .build()

                // Guardamos la instancia creada para reutilizarla en futuros llamados.
                INSTANCE = instance

                // Retornamos la instancia ya creada.
                instance
            }
        }

        /**
         * Alias de compatibilidad.
         *
         * Si en algún punto del código se usa AppDatabase.getInstance(context),
         * este método redirige al mismo flujo de getDatabase(context).
         */
        fun getInstance(context: Context): AppDatabase = getDatabase(context)
    }
}