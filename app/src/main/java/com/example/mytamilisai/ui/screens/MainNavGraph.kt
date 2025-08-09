package com.example.mytamilisai.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController

@Composable
fun MainNavGraph(modifier: Modifier) {
    val navController = rememberNavController()
    /*...........Authentication Graph............*/

    NavHost(navController = navController, startDestination = Screens.Authentication.route) {

        navigation(startDestination = Screens.SplashScreen.route, route = Screens.Authentication.route) {
            composable(route = Screens.SplashScreen.route){
                SplashScreen(navController)
            }
            composable(route = Screens.Login.route) {
                Login(navController,modifier)
            }
            composable(route = Screens.Register.route) {
                Register(navController)
            }
        }

        /*...........Main Graph............*/
        navigation(startDestination = Screens.Album.route, route = Screens.MainScreen.route) {
            composable(route = Screens.Album.route) {
                Album(navController)
            }
            composable(route = Screens.PlayLists.route) {
                PlayLists(navController)
            }
        }

    }

}