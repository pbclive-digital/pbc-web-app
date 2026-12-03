package com.kavi.pbc.web.event

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.kavi.pbc.web.event.ui.admin.EventAdminUI
import com.kavi.pbc.web.event.ui.list.EventListUI
import com.kavi.pbc.web.event.ui.list.widget.RecurringEventWidget
import com.kavi.pbc.web.parent.contract.model.EventContract

class EventModule: EventContract {
    @Composable
    override fun GetEventListUI(navController: NavController) {
        EventListUI(navController = navController)
    }

    @Composable
    override fun GetEventAdminUI(navController: NavController) {
        EventAdminUI(navController = navController)
    }

    @Composable
    override fun GetRecurringEventWidget(navController: NavController, backgroundMode: String) {
        RecurringEventWidget(navController = navController, backgroundMode = backgroundMode)
    }

}