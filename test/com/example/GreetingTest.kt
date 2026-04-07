package com.example

fun testGreeting() {
    val greeting = Greeting()
    val result = greeting.sayHello("World")
    check(result == "Hello, World!") { "Expected 'Hello, World!' but got '$result'" }
    println("Test passed!")
}
