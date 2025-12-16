package com.example.nolimits.ui.mappers

import com.example.nolimits.R

/**
 * ProductImageMapper
 *
 * Mapper responsable de asociar productos con imágenes locales.
 *
 * Su función principal es:
 *  - Traducir un ID de producto (dato lógico / backend)
 *    a un recurso drawable de Android (dato visual / UI).
 *
 * Este mapper actúa como una capa intermedia entre:
 *  - Datos recibidos desde la API o BD
 *  - Representación visual en la interfaz de usuario
 *
 * De esta forma:
 *  - Se evita lógica de UI dispersa en la aplicación.
 *  - Se centraliza la relación ID -> imagen.
 *  - Se facilita el mantenimiento y escalabilidad.
 */
object ProductImageMapper {

    /**
     * Mapa de imágenes asociadas a productos.
     *
     * La clave (Int):
     *  - Representa el ID del producto.
     *
     * El valor (Int):
     *  - Representa el recurso drawable asociado al producto.
     *
     * Las imágenes están agrupadas por tipo
     * para facilitar lectura y mantenimiento.
     */
    val images = mapOf(
        // Películas
        57 to R.drawable.pspiderman1,
        58 to R.drawable.pspiderman2,
        59 to R.drawable.pspiderman3,

        // Videojuegos
        1 to R.drawable.vgspiderman1,
        61 to R.drawable.vgspiderman2,
        60 to R.drawable.vgspidermanmm,

        // Accesorios
        63 to R.drawable.accspiderman1,
        64 to R.drawable.accspiderman2,
        65 to R.drawable.accspiderman3
    )

    /**
     * Obtiene el recurso drawable asociado a un producto.
     *
     * @param id
     * Identificador del producto.
     *
     * @return
     *  - El drawable correspondiente al producto si existe en el mapa.
     *  - Un drawable por defecto si el ID no está registrado.
     *
     * El uso de una imagen por defecto:
     *  - Evita errores o pantallas vacías en la UI.
     *  - Garantiza una experiencia visual consistente.
     */
    fun getImage(id: Int): Int {
        // Se busca el ID en el mapa.
        // Si no existe, se retorna el logo por defecto de NoLimits.
        return images[id] ?: R.drawable.nolimitslogo
    }
}