package com.kavi.pbc.web.parent.navigation

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

object EventPath {
    const val ROUTE = "event"

    @Serializable
    @SerialName("${ROUTE}/event-list-ui")
    object EventList

    @Serializable
    @SerialName("${ROUTE}/event-selected")
    data class EventDetails(
        val eventId: String
    )

    @Serializable
    @SerialName("${ROUTE}/widget/upcoming")
    data class UpcomingEventWidget(
        val backgroundMode: String
    )

    @Serializable
    @SerialName("${ROUTE}/widget/recurring")
    data class RecurringEventWidget(
        val backgroundMode: String
    )

    @Serializable
    @SerialName("${ROUTE}/widget/past")
    data class PastEventWidget(
        val backgroundMode: String
    )
}