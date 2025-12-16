// Product.kt
// Modelo con atributos.

package com.example.nolimits.domain

import androidx.annotation.DrawableRes

/**
 * Modelo de datos que representa un producto en nuestra app NoLimits móvil.
 *
 * Esta clase se utiliza principalmente en la capa de UI y dominio
 * para mostrar información de productos en listas, catálogos y detalle.
 */
data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val tipoProducto: String,
    @DrawableRes val imageRes: Int? = null
    /**
     * imageRes
     *
     * Identificador de recurso drawable asociado al producto.
     *
     * @DrawableRes indica que este Int debe corresponder
     * exclusivamente a un recurso de tipo drawable
     * (por ejemplo: R.drawable.producto_1).
     *
     * Esta anotación:
     *  - Ayuda a Android Studio a detectar usos incorrectos.
     *  - Mejora la legibilidad y documentación del código.
     *
     * Es nullable porque no todos los productos
     * necesariamente tienen una imagen local asociada.
     */
)