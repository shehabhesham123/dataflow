package com.example.myapplication.core.presentation

interface Logger {
    fun info(message: String)
    fun error(message: String, throwable: Throwable? = null)
    fun warn(message: String)
}

object ConsoleLogger: Logger{
    override fun info(message: String) {
        println(message)
    }

    override fun error(message: String, throwable: Throwable?) {
        println(message)
        throwable?.printStackTrace()
    }

    override fun warn(message: String) {
        println(message)
    }
}