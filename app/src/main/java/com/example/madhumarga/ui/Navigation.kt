package com.example.madhumarga.ui

sealed class Screen(val route: String) {
    object HiveList : Screen("hive_list")
    object AddHive : Screen("add_hive")
    object HiveDetail : Screen("hive_detail/{hiveId}") {
        fun createRoute(hiveId: Int) = "hive_detail/$hiveId"
    }
    object Suggestions : Screen("suggestions/{hiveId}") {
        fun createRoute(hiveId: Int) = "suggestions/$hiveId"
    }
}
