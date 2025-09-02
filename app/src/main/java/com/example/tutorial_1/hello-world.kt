package com.example.tutorial_1

fun main(){

    /*
    *
    * Tambien es un comentario
    * */
    // Hola mundo
    println("Hello world a")

    // Variables

    var myString = "esto es una cadena de texto"
    myString = "Aqui cambio el valor"
    println(myString)

    var myInt = 7
    myInt = myInt + 4
    println(myInt)

    println(myInt - 1)
    println(myInt)

    // val vs var
    // val: inmutable (solo se asigna una vez)
    // var: mutable

    val nombre = "Dariel"
    var edad = 21
    edad += 1
    println("En Dariel tiene de edad ${edad +3 }")

    val age = 18
    if (age >= 18){
        println("Mayor de edad")
    }else{
        println("Eres menor")
    }


    // if como expresion
    val edadess = 20
    val mensajes = if(edadess >= 18){
        "Mayor"
    }else{
        "Menor"
    }
    println(mensajes)


    // when basico (similar a switch)
    val day = 3
    when (day){
        1-> println("Lunes")
        2->println("Martes")
        3-> println("Mierco")
        else -> println("Dia desconocido")
    }

    for (i in 1..5){
        println(i)// 12345
    }
    for(i in 5 downTo 1){
        println(i)
    }
    for (i in 0..10 step 4){
        println(i)
    }

    val frutas = listOf("Manzana", "Pera", "Fresa")
    for (futa in frutas){
        println(futa)
    }

    for ((indice, valor) in frutas.withIndex()) {
        println(" Indice $indice: $valor")

    }

    for(i in 1..10){
        println(i)
    }

    for(i in 1..20 step 2){
        println(i)
    }

    println('\n')
    var contador = 0
    while (contador<5){
        println("contador: $contador")
        contador++
    }

    var number = 0
    do{
        println("Numero: $number")
        number++
    }while (number < 3)

    for( i in 1..10){
        if (i == 5)break
        if(i%2 == 0)continue
        println(i)
    }
}