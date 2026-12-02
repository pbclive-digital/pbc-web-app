package com.kavi.pbc.web.parent.navigation

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

object DashboardPath {
    const val ROUTE = "dashboard"

    @Serializable
    @SerialName("${ROUTE}/dashboard-ui")
    object DashboardUI

    @Serializable
    @SerialName("${ROUTE}/dashboard-ui")
    data class DashboardUIWithTab(
        val tabName: String
    )

    @Serializable
    @SerialName("${ROUTE}/widget/events")
    data class DashboardEventsWidget(
        val backgroundMode: String
    )

    @Serializable
    @SerialName("${ROUTE}/privacy-policy")
    object PrivacyPolicy

    @Serializable
    @SerialName("${ROUTE}/about-us")
    object AboutUs

    @Serializable
    @SerialName("${ROUTE}/contact-us")
    object ContactUs
}