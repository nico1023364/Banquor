package com.banquor.ui.restaurantes.data

import com.banquor.R
import com.banquor.ui.principal.model.busqueda.FiltrosBusqueda
import com.banquor.ui.restaurantes.model.CategoriaFiltro
import com.banquor.ui.restaurantes.model.FotoRestaurante
import com.banquor.ui.restaurantes.model.PlatoMenu
import com.banquor.ui.restaurantes.model.Resena
import com.banquor.ui.restaurantes.model.Restaurante

object RestauranteRepository {

    private val restaurantes = mutableListOf(
        Restaurante(
            id = 1, nombre = "La Trattoria",
            subtitulo = "Cocina italiana · \$\$\$",
            cocina = "Italiana", rangoPrecio = "\$\$\$",
            rating = 4.8, totalResenas = 128,
            distancia = "1.2 km", distanciaKm = 1.2,
            telefono = "+52 55 1234 5678",
            direccion = "Av. Culinaria 123, Distrito Gastronómico, CDMX",
            abierto = true, imagenPortadaRes = R.drawable.post_pizza,
            latitud = 19.4350, longitud = -99.1380,
            caracteristicas = listOf("Wi-Fi", "Terraza")
        ),
        Restaurante(
            id = 2, nombre = "Sweet Tooth",
            subtitulo = "Postres y café · \$\$",
            cocina = "Postres", rangoPrecio = "\$\$",
            rating = 4.6, totalResenas = 84,
            distancia = "0.8 km", distanciaKm = 0.8,
            telefono = "+52 55 9876 5432",
            direccion = "Calle Dulce 45, Roma Norte, CDMX",
            abierto = true, imagenPortadaRes = R.drawable.post_dessert,
            latitud = 19.4280, longitud = -99.1450,
            caracteristicas = listOf("Wi-Fi", "Pet-friendly")
        ),
        Restaurante(
            id = 3, nombre = "Casa de Pasta",
            subtitulo = "Italiana · \$\$",
            cocina = "Italiana", rangoPrecio = "\$\$",
            rating = 4.5, totalResenas = 56,
            distancia = "0.8 km", distanciaKm = 0.8,
            telefono = "+52 55 5555 1111",
            direccion = "Av. Roma 200, Roma Norte, CDMX",
            abierto = true, imagenPortadaRes = R.drawable.post_pizza,
            latitud = 19.4400, longitud = -99.1300,
            caracteristicas = listOf("Wi-Fi", "Estacionamiento")
        ),
        Restaurante(
            id = 4, nombre = "Sushi Zen",
            subtitulo = "Japonesa · \$\$\$",
            cocina = "Japonesa", rangoPrecio = "\$\$\$",
            rating = 4.8, totalResenas = 92,
            distancia = "2.3 km", distanciaKm = 2.3,
            telefono = "+52 55 5555 2222",
            direccion = "Calle Tokio 88, Condesa, CDMX",
            abierto = false, imagenPortadaRes = R.drawable.post_pizza,
            latitud = 19.4310, longitud = -99.1500,
            caracteristicas = listOf("Wi-Fi", "Delivery")
        ),
        Restaurante(
            id = 5, nombre = "Taco Loco",
            subtitulo = "Mexicana · \$",
            cocina = "Mexicana", rangoPrecio = "\$",
            rating = 4.5, totalResenas = 210,
            distancia = "0.8 km", distanciaKm = 0.8,
            telefono = "+52 55 5555 3333",
            direccion = "Insurgentes Sur 50, Roma, CDMX",
            abierto = true, imagenPortadaRes = R.drawable.post_dessert,
            latitud = 19.4250, longitud = -99.1280,
            caracteristicas = listOf("Pet-friendly", "Delivery")
        )
    )

    private val categoriasMenu = listOf(
        CategoriaFiltro("entradas", "Entradas", true),
        CategoriaFiltro("principales", "Principales"),
        CategoriaFiltro("postres", "Postres"),
        CategoriaFiltro("bebidas", "Bebidas")
    )

    private val categoriasFotos = listOf(
        CategoriaFiltro("todas", "Todas", true),
        CategoriaFiltro("comida", "Comida"),
        CategoriaFiltro("interior", "Interior"),
        CategoriaFiltro("exterior", "Exterior")
    )

    private val platos = mutableListOf(
        PlatoMenu(1, 1, "entradas", "Bruschetta Clásica",
            "Pan tostado con tomate, albahaca y aceite de oliva",
            "\$85", R.drawable.post_dessert),
        PlatoMenu(2, 1, "principales", "Pizza Margarita",
            "Pizza tradicional italiana con tomate y mozzarella",
            "\$145", R.drawable.post_pizza),
        PlatoMenu(3, 2, "postres", "Cheesecake de Frutos Rojos",
            "Pastel cremoso con salsa de frutos rojos",
            "\$95", R.drawable.post_dessert),
        PlatoMenu(4, 2, "bebidas", "Capuccino Vainilla",
            "Café espumoso con toque de vainilla", "\$40", null)
    )

    private val fotos = mutableListOf(
        FotoRestaurante(1, 1, "comida", R.drawable.post_pizza),
        FotoRestaurante(2, 1, "interior", R.drawable.post_pizza),
        FotoRestaurante(3, 1, "exterior", R.drawable.post_pizza),
        FotoRestaurante(4, 2, "comida", R.drawable.post_dessert),
        FotoRestaurante(5, 2, "interior", R.drawable.post_dessert),
        FotoRestaurante(6, 2, "exterior", R.drawable.post_dessert)
    )

    private val resenas = mutableListOf(
        Resena(1, 1, "Sarah Jenkins", R.drawable.user_profile_placeholder, 5,
            "Me encantó la pasta. El ambiente es acogedor y el servicio fue impecable.",
            "2 días", 24, fotosRes = listOf(R.drawable.post_pizza, R.drawable.post_dessert)),
        Resena(2, 1, "Alex Chen", R.drawable.user_profile_placeholder, 4,
            "Excelente lugar para cenar. Recomiendo mucho el tiramisú de postre.",
            "1 semana", 18),
        Resena(3, 1, "María López", R.drawable.user_profile_placeholder, 5,
            "Una experiencia gastronómica espectacular. La pizza margarita estaba perfecta.",
            "2 semanas", 31, fotosRes = listOf(R.drawable.post_pizza)),
        Resena(4, 1, "Diego Ramírez", R.drawable.user_profile_placeholder, 4,
            "Muy buena comida, aunque tardaron un poco en atender. Volveré sin duda.",
            "3 semanas", 12),
        Resena(5, 2, "Laura Pérez", R.drawable.user_profile_placeholder, 5,
            "Los postres son una delicia. El cheesecake es mi favorito.",
            "5 días", 22, fotosRes = listOf(R.drawable.post_dessert))
    )

    // ---------- LECTURA ----------

    fun obtenerTodosRestaurantes(): List<Restaurante> = restaurantes.toList()

    fun obtenerRestaurante(restauranteId: Int): Restaurante {
        return restaurantes.firstOrNull { it.id == restauranteId }
            ?: Restaurante(id = restauranteId, nombre = "Restaurante no encontrado",
                subtitulo = "Sin información")
    }

    fun obtenerCategoriasMenu(): MutableList<CategoriaFiltro> =
        categoriasMenu.map { it.copy() }.toMutableList()

    fun obtenerCategoriasFotos(): MutableList<CategoriaFiltro> =
        categoriasFotos.map { it.copy() }.toMutableList()

    fun obtenerPlatos(restauranteId: Int, categoriaId: String): List<PlatoMenu> =
        platos.filter { it.restauranteId == restauranteId && it.categoriaId == categoriaId }

    fun obtenerFotos(restauranteId: Int, categoriaId: String): List<FotoRestaurante> =
        fotos.filter {
            it.restauranteId == restauranteId &&
                    (categoriaId == "todas" || it.categoriaId == categoriaId)
        }

    fun obtenerResenas(restauranteId: Int): List<Resena> =
        resenas.filter { it.restauranteId == restauranteId }
            .sortedByDescending { it.id }

    fun obtenerResenasPreview(restauranteId: Int, limite: Int = 2): List<Resena> =
        obtenerResenas(restauranteId).take(limite)

    fun obtenerDistribucionRating(restauranteId: Int): Map<Int, Int> {
        val resenasRestaurante = obtenerResenas(restauranteId)
        val distribucion = mutableMapOf(5 to 0, 4 to 0, 3 to 0, 2 to 0, 1 to 0)
        resenasRestaurante.forEach { resena ->
            distribucion[resena.rating] = (distribucion[resena.rating] ?: 0) + 1
        }
        return distribucion
    }

    // ---------- BÚSQUEDA Y FILTROS ----------

    fun buscarRestaurantes(query: String = "", filtros: FiltrosBusqueda = FiltrosBusqueda()): List<Restaurante> {
        val q = query.trim().lowercase()
        return restaurantes.filter { r ->
            val matchQuery = q.isBlank() ||
                    r.nombre.lowercase().contains(q) ||
                    r.cocina.lowercase().contains(q) ||
                    r.subtitulo.lowercase().contains(q)

            val matchCocina = filtros.cocinas.isEmpty() ||
                    filtros.cocinas.any { it.equals(r.cocina, ignoreCase = true) }

            val matchPrecio = filtros.rangosPrecio.isEmpty() ||
                    filtros.rangosPrecio.contains(r.rangoPrecio)

            val matchDistancia = r.distanciaKm <= filtros.distanciaMaximaKm

            val matchRating = r.rating >= filtros.calificacionMinima

            val matchCaracts = filtros.caracteristicas.isEmpty() ||
                    filtros.caracteristicas.all { r.caracteristicas.contains(it) }

            val matchAbierto = !filtros.soloAbiertos || r.abierto

            matchQuery && matchCocina && matchPrecio && matchDistancia &&
                    matchRating && matchCaracts && matchAbierto
        }
    }

    // ---------- ESCRITURA ----------

    fun agregarResena(resena: Resena): Resena {
        val nuevoId = (resenas.maxOfOrNull { it.id } ?: 0) + 1
        val resenaConId = resena.copy(id = nuevoId)
        resenas.add(resenaConId)
        val idx = restaurantes.indexOfFirst { it.id == resena.restauranteId }
        if (idx >= 0) {
            val r = restaurantes[idx]
            restaurantes[idx] = r.copy(totalResenas = r.totalResenas + 1)
        }
        return resenaConId
    }

    fun agregarRestaurante(restaurante: Restaurante): Restaurante {
        val nuevoId = (restaurantes.maxOfOrNull { it.id } ?: 0) + 1
        val restauranteConId = restaurante.copy(id = nuevoId)
        restaurantes.add(restauranteConId)
        return restauranteConId
    }
}