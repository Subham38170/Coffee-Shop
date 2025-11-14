package com.example.coffeeshop.presentation.navigation

import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    object SplashScreen: Routes()

    @Serializable
    object HomeScreen: Routes()


    @Serializable
    object CartScreen: Routes()

    @Serializable
    object MyOrderScreen: Routes()

    @Serializable
    object ProfileScreen: Routes()

    @Serializable
    object WhishListScreen: Routes()

}