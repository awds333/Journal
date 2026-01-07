package com.fedchanka.journal.presentation

import kotlinx.serialization.Serializable

interface NavigationDestinations {
    @Serializable
    data object Catalogue : NavigationDestinations

    @Serializable
    data object Recording : NavigationDestinations
}
