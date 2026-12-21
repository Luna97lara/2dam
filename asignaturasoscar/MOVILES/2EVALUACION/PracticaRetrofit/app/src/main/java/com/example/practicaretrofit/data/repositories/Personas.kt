package com.example.practicaretrofit.data.repositories

import com.example.practicaretrofit.domain.model.Libro
import com.example.practicaretrofit.domain.model.Persona

object Personas {
    private var personas = listOf(
        Persona(
            id = 1,
            nombre = "Lucía",
            libros = listOf(
                Libro(
                    titulo = "El nombre del viento",
                    autor = "Patrick Rothfuss",
                    genero = "Fantasía",
                    leido = true,
                ),
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                ),
            ),
        ),
        Persona(
            id = 2,
            nombre = "Marco",
            libros = listOf(
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                ),
                Libro(
                    titulo = "El libro del desasosiego",
                    autor = "Fernando Pessoa",
                    genero = "Lírica",
                    leido = true,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                ),
            ),
        ),
        Persona(
            id = 3,
            nombre = "Sofía",
            libros = listOf(
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                ),
                Libro(
                    titulo = "El libro del desasosiego",
                    autor = "Fernando Pessoa",
                    genero = "Lírica",
                    leido = true,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                ),
            )
        ),
        Persona(
            id = 4,
            nombre = "Daniel",
            libros = listOf(
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                ),
                Libro(
                    titulo = "El libro del desasosiego",
                    autor = "Fernando Pessoa",
                    genero = "Lírica",
                    leido = true,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                ),
            )
        ),
        Persona(
            id = 5,
            nombre = "Elena",
            libros = listOf(
                Libro(
                    titulo = "Dune",
                    autor = "Frank Herbert",
                    genero = "Ciencia ficción",
                    leido = false,
                ),
                Libro(
                    titulo = "El libro del desasosiego",
                    autor = "Fernando Pessoa",
                    genero = "Lírica",
                    leido = true,
                ),
                Libro(
                    titulo = "Fundacion",
                    autor = "Isaac Asimov",
                    genero = "Aventura",
                    leido = true,
                ),
                Libro(
                    titulo = "El Hobbit",
                    autor = "J.R.R. Tolkien",
                    genero = "Fantasía",
                    leido = false,
                ),
                Libro(
                    titulo = "Neuromante",
                    autor = "William Gibson",
                    genero = "Aventura",
                    leido = true,
                ),
            ),
        ),)

    fun dameLista() = personas


    fun deletePersona(persona: Persona?): Boolean{
        var retorno = false
        persona?.let{
            if(persona.libros.isEmpty()) {
                personas = personas.filterNot { p -> p == persona } as MutableList<Persona>
                retorno = true
            }
        }
        return retorno
    }

    fun deleteLibro(libro: Libro, persona: Persona?) {
        modificarLibros(persona) { it - libro }
    }

    fun addLibro(libro: Libro, persona: Persona?) {
        modificarLibros(persona) { it + libro }
    }

    private fun modificarLibros(persona: Persona?, cambio: (List<Libro>) -> List<Libro>) {
        personas = personas.map {
            if (it.id == persona?.id) it.copy(libros = cambio(it.libros)) else it
        }
    }

    fun changeLeido(libro: Libro?, leido: Boolean, persona: Persona?) {
        personas = personas.map { p ->
            if (p.id == persona?.id)
                p.copy(libros = persona.libros.map {
                    if(it == libro)
                        it.copy(leido = leido)
                    else
                        it
                })
            else
                p
        }
    }
}