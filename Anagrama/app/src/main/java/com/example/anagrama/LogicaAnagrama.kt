package com.example.anagrama

fun sonAnagramas(palabra1: String, palabra2: String): Boolean {

    if (palabra1.equals(palabra2, ignoreCase = true)) return false

    val limpia1 = palabra1.replace(" ", "").lowercase()
    val limpia2 = palabra2.replace(" ", "").lowercase()

    return limpia1.toCharArray().sorted() == limpia2.toCharArray().sorted()
}

