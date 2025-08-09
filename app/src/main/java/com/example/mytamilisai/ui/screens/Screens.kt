package com.example.mytamilisai.ui.screens

sealed class Screens(val route:String){
    object Register:Screens(route = "register")
    object Login:Screens(route = "login")
    object SplashScreen:Screens(route = "splashScreen")
    object Album:Screens(route = "album")
    object PlayLists:Screens(route = "playLists")

    object Authentication:Screens(route = "auth")
    object MainScreen:Screens(route = "mainScreen")


}