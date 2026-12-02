package com.kavi.pbc.web.event.ui.list.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.kavi.pbc.web.common.ui.theme.MainWebDark
import com.kavi.pbc.web.common.ui.theme.MainWebLight
import com.kavi.pbc.web.common.ui.util.ScreenType
import com.kavi.pbc.web.common.ui.util.UIUtil
import com.kavi.pbc.web.event.ui.common.EventItem
import com.kavi.pbc.web.event.ui.list.EventListViewModel
import com.kavi.pbc.web.event.ui.list.PhonePastEvents
import com.kavi.pbc.web.event.ui.list.PhoneRecurringEvents
import com.kavi.pbc.web.event.ui.list.PhoneUpcomingEvents
import com.kavi.pbc.web.event.ui.list.WebPastEvents
import com.kavi.pbc.web.event.ui.list.WebRecurringEvents
import com.kavi.pbc.web.event.ui.list.WebUpcomingEvents
import com.kavi.pbc.web.parent.navigation.EventPath

@Composable
fun UpcomingEventWidget(navController: NavController, backgroundMode: String = "light") {

    val viewModel: EventListViewModel = viewModel { EventListViewModel() }

    LaunchedEffect(Unit) {
        viewModel.fetchUpcomingEvents()
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(color = if (backgroundMode == "light") MainWebLight else MainWebDark),
        contentAlignment = Alignment.Center
    ) {
        val maxWidth = this.maxWidth

        when (UIUtil.screenType(maxWidth)) {
            ScreenType.PHONE -> PhoneUpcomingEvents(
                navController = navController,
                viewModel = viewModel,
                maxWidth = maxWidth,
                isWidget = true
            )
            ScreenType.TABLET, ScreenType.COMPUTER -> WebUpcomingEvents(
                navController = navController,
                viewModel = viewModel,
                maxWidth = maxWidth,
                isWidget = true
            )
        }
    }
}

@Composable
fun RecurringEventWidget(navController: NavController, backgroundMode: String = "light") {

    val viewModel: EventListViewModel = viewModel { EventListViewModel() }

    LaunchedEffect(Unit) {
        viewModel.fetchRecurringEvents()
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(color = if (backgroundMode == "light") MainWebLight else MainWebDark),
        contentAlignment = Alignment.Center
    ) {
        val maxWidth = this.maxWidth

        when (UIUtil.screenType(maxWidth)) {
            ScreenType.PHONE -> PhoneRecurringEvents(
                navController = navController,
                viewModel = viewModel,
                isWidget = true
            )
            ScreenType.TABLET, ScreenType.COMPUTER -> WebRecurringEvents(
                navController = navController,
                viewModel = viewModel,
                isWidget = true
            )
        }
    }
}

@Composable
fun PastEventWidget(navController: NavController, backgroundMode: String = "light") {
    val viewModel: EventListViewModel = viewModel { EventListViewModel() }

    LaunchedEffect(Unit) {
        viewModel.fetchPastEventsWithLimit()
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(color = if (backgroundMode == "light") MainWebLight else MainWebDark),
        contentAlignment = Alignment.Center
    ) {
        when (UIUtil.screenType(maxWidth)) {
            ScreenType.PHONE -> PhonePastEvents(
                navController = navController,
                viewModel = viewModel,
                maxWidth = maxWidth,
                isWidget = true
            )
            ScreenType.TABLET, ScreenType.COMPUTER -> WebPastEvents(
                navController = navController,
                viewModel = viewModel,
                isWidget = true
            )
        }
    }
}