package com.tuapellido.aprendizaje

fun main(){
    val nombre = readLine() /*val nombre: String = "David"*/
    var edad = readLine()!!.toInt() /*var edad Int = 21*/
    val membresia = "vip"
    val dia = 3

    println(nombre)
    println(edad)

    println("Mi nombre es $nombre, y tengo $edad.")

    val colores: List<String> = listOf("Rojo","Azul", "Blanco", "Verde")
    println(colores)
    println(colores[2])

    if (edad < 18) {
        println("Soy menor de edad.")
    } else if (edad >= 18 && edad < 65) {
        println("Soy adulto.")
    } else {
        println("Soy anciano.")
    }

    when (membresia.lowercase()) {
        "basico" -> {
            println("Tienes membresía Básica: acceso limitado.")
        }
        "premium" -> {
            println("Tienes membresia Premium: acceso completo a la mayoría de funciones.")
        }
        "vip" -> {
            println("Tienes membresia VIP: beneficios exclusivos y soporte prioritario.")
        }
        "platino" -> {
            println("Tienes membresia Platino: acceso extendido y recompensas especiales.")
        }
        "diamante" -> {
            println("Tienes membresia Diamante: máximo nivel con todos los privilegios.")
        }
        else -> {
            println("No tienes membresia registrada.")
        }
    }

    when (dia) {
        1 -> {
            println("Lunes")
        }
        2 -> {
            println("Martes")
        }
        3 -> {
            println("Miércoles")
        }
        4 -> {
            println("Jueves")
        }
        5 -> {
            println("Viernes")
        }
        6 -> {
            println("Sábado")
        }
        7 -> {
            println("Domingo")
        }
        else -> {
            println("Número inválido, no corresponde a un día de la semana.")
        }
    }

    for (color in colores){
        println(color)
    }
    for (numero in 1..10){
        println(numero)
    }
    for (numero in 10 downTo 1)
        println(numero)
    }

