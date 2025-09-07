package com.example.joyride7.ui.components

import androidx.annotation.DrawableRes

data class NavItem<T : Any>(
    val label: String,
    val route: T,
    @DrawableRes val inactiveIcon: Int,
    @DrawableRes val activeIcon: Int = inactiveIcon
)