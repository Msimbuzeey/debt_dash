package com.example.joyride7.ui.screens

sealed class Screen(val  route: String){
    object HomeScreen: Screen("home_screen")
    object UserTransactionsScreen : Screen("user_transactions_list")

    fun withArgs(vararg args: String) : String {
        return buildString {
            append(route)
            args.forEach { arg ->
                append("/$arg")
            }
        }
    }
}