package com.kavi.pbc.web.dashboard.ui.home.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.kavi.pbc.web.common.ui.theme.MainWebDark
import com.kavi.pbc.web.common.ui.theme.MainWebLight
import com.kavi.pbc.web.common.ui.theme.PBCFontFamily
import com.kavi.pbc.web.common.ui.util.ScreenType
import com.kavi.pbc.web.common.ui.util.UIUtil
import com.kavi.pbc.web.dashboard.ui.home.DashboardEventSliderComponent
import com.kavi.pbc.web.dashboard.ui.home.HomeViewModel
import com.kavi.pbc.web.parent.contract.ContractServiceLocator
import com.kavi.pbc.web.parent.contract.model.EventContract
import org.jetbrains.compose.resources.stringResource
import pbcwebapp.ui_dashboard.generated.resources.Res
import pbcwebapp.ui_dashboard.generated.resources.dashboard_label_widget_event
import pbcwebapp.ui_dashboard.generated.resources.dashboard_phrase_widget_event

@Composable
fun UpcomingOrRecentEventsWidget(navController: NavController, backgroundMode: String = "light") {
    val viewModel: HomeViewModel = viewModel { HomeViewModel() }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(color = if (backgroundMode == "light") MainWebLight else MainWebDark),
        contentAlignment = Alignment.Center
    ) {
        val maxWidth = this.maxWidth

        when (UIUtil.screenType(maxWidth)) {
            ScreenType.PHONE -> {
                Column {
                    Column (
                        modifier = Modifier
                            .weight(.6f)
                            .padding(8.dp)
                    ) {
                        Column (
                            modifier = Modifier.weight(.25f)
                        ) {
                            Text(
                                modifier = Modifier
                                    .padding(4.dp),
                                text = stringResource(Res.string.dashboard_label_widget_event),
                                textAlign = TextAlign.Justify,
                                fontWeight = FontWeight.Bold,
                                fontFamily = PBCFontFamily,
                                fontSize = 24.sp
                            )

                            Text(
                                modifier = Modifier
                                    .padding(4.dp),
                                text = stringResource(Res.string.dashboard_phrase_widget_event),
                                textAlign = TextAlign.Start,
                                fontWeight = FontWeight.Light,
                                fontFamily = PBCFontFamily,
                                fontSize = 16.sp
                            )
                        }

                        Box(
                            modifier = Modifier.weight(.75f)
                        ) {
                            DashboardEventSliderComponent(
                                viewModel = viewModel,
                                navController =  navController,
                                intervalMillis = 6000,
                                isWidget = true
                            )
                        }

                        ContractServiceLocator.locate(EventContract::class)
                            .GetRecurringEventWidget(navController = navController, backgroundMode = backgroundMode)
                    }
                }
            }
            ScreenType.TABLET, ScreenType.COMPUTER -> {
                Row (
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column (
                        modifier = Modifier
                            .weight(.6f)
                            .padding(8.dp)
                    ) {
                        Column (
                            modifier = Modifier.weight(.2f)
                        ) {
                            Text(
                                modifier = Modifier
                                    .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
                                text = stringResource(Res.string.dashboard_label_widget_event),
                                textAlign = TextAlign.Justify,
                                fontWeight = FontWeight.Bold,
                                fontFamily = PBCFontFamily,
                                fontSize = 40.sp
                            )

                            Text(
                                modifier = Modifier
                                    .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
                                text = stringResource(Res.string.dashboard_phrase_widget_event),
                                textAlign = TextAlign.Start,
                                fontWeight = FontWeight.Light,
                                fontFamily = PBCFontFamily,
                                fontSize = 22.sp
                            )
                        }
                        Box(
                            modifier = Modifier.weight(.8f)
                        ) {
                            DashboardEventSliderComponent(
                                viewModel = viewModel,
                                navController =  navController,
                                intervalMillis = 6000,
                                isWidget = true
                            )
                        }
                    }

                    Column (
                        modifier = Modifier
                            .weight(.4f)
                            .padding(8.dp)
                            .fillMaxHeight(),
                        verticalArrangement = Arrangement.Top
                    ) {
                        ContractServiceLocator.locate(EventContract::class)
                            .GetRecurringEventWidget(navController = navController, backgroundMode = backgroundMode)
                    }
                }
            }
        }
    }
}