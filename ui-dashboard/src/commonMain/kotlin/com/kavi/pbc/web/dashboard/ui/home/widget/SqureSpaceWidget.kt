package com.kavi.pbc.web.dashboard.ui.home.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.kavi.pbc.web.common.ui.theme.MainWebDark
import com.kavi.pbc.web.common.ui.theme.MainWebLight
import com.kavi.pbc.web.dashboard.ui.home.DashboardEventSliderComponent
import com.kavi.pbc.web.dashboard.ui.home.HomeViewModel

@Composable
fun UpcomingOrRecentEventsWidget(navController: NavController, backgroundMode: String = "light") {
    val viewModel: HomeViewModel = viewModel { HomeViewModel() }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(color = if (backgroundMode == "light") MainWebLight else MainWebDark),
        contentAlignment = Alignment.Center
    ) {
        DashboardEventSliderComponent(
            viewModel = viewModel,
            navController =  navController,
            intervalMillis = 6000,
            isWidget = true
        )
    }
}