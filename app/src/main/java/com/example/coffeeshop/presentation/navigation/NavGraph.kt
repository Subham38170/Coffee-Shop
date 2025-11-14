package com.example.coffeeshop.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LineStyle
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.coffeeshop.R
import com.example.coffeeshop.presentation.cart_screen.CartScreen
import com.example.coffeeshop.presentation.home_screen.HomeScreen
import com.example.coffeeshop.presentation.order_screen.OrderScreen
import com.example.coffeeshop.presentation.profile_screen.ProfileScreen
import com.example.coffeeshop.presentation.wishlist_screen.WishListScreen


@Composable
fun NavGraph(
    navController: NavHostController
) {

    val currentDestination = navController.currentBackStackEntryAsState().value?.destination
    val myNavigationSuiteItemColors = NavigationSuiteDefaults.itemColors(
        navigationBarItemColors = NavigationBarItemDefaults.colors(
            indicatorColor = Color.Transparent,
            selectedTextColor = colorResource(id = R.color.pumpkin_orange),
            unselectedTextColor = Color.White,
            selectedIconColor = colorResource(id = R.color.pumpkin_orange),
            unselectedIconColor = Color.White
        )
    )
    val myNavigationSuiteColors = NavigationSuiteDefaults.colors(
        navigationBarContainerColor = colorResource(id = R.color.brown),
        navigationBarContentColor = Color.White
    )

    NavigationSuiteScaffold(
        containerColor = colorResource(id = R.color.darkBrown),
        navigationSuiteColors = myNavigationSuiteColors,
        navigationSuiteItems = {
            AppDestination.entries.forEach { item ->
                item(
                    selected = currentDestination?.hierarchy?.any { it.hasRoute(item.route::class) } == true,
                    icon = {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label
                        )

                    },
                    label = {
                        Text(
                            text = item.btnSpec
                        )
                    },
                    onClick = {
                        navController.navigate(item.route) {
                            popUpTo(Routes.HomeScreen) { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                    colors = myNavigationSuiteItemColors


                )

            }
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = Routes.HomeScreen
        ) {


            composable<Routes.HomeScreen> {
                HomeScreen()
            }
            composable<Routes.CartScreen> {
                CartScreen()
            }
            composable<Routes.MyOrderScreen> {
                OrderScreen()
            }

            composable<Routes.WhishListScreen> {
                WishListScreen()
            }
            composable<Routes.ProfileScreen> {
                ProfileScreen()
            }


        }

    }


}


enum class AppDestination(
    val label: String,
    val icon: ImageVector,
    val route: Routes,
    val btnSpec: String
) {
    HOME("Home", Icons.Outlined.Explore, Routes.HomeScreen, "Explorer"),
    CART("Cart", Icons.Outlined.ShoppingCart, Routes.CartScreen, "Cart"),
    WISHLIST("Wishlist", Icons.Outlined.FavoriteBorder, Routes.WhishListScreen, "Wishlist"),
    MYORDER("My Order", Icons.Outlined.LineStyle, Routes.MyOrderScreen, "My Order"),
    PROFILE("Profile", Icons.Outlined.PersonOutline, Routes.ProfileScreen, "Profile"),

}