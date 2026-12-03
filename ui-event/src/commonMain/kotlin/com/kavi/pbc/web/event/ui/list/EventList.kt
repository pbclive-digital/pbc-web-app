package com.kavi.pbc.web.event.ui.list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.kavi.pbc.web.common.ui.theme.PBCFontFamily
import com.kavi.pbc.web.event.ui.common.EventItem
import com.kavi.pbc.web.event.ui.common.EventListItem
import com.kavi.pbc.web.common.ui.util.ScreenType
import com.kavi.pbc.web.common.ui.util.UIUtil
import com.kavi.pbc.web.event.data.model.EventListUiState
import com.kavi.pbc.web.event.ui.common.RecurringEventListItem
import com.kavi.pbc.web.parent.extention.openUrl
import com.kavi.pbc.web.parent.navigation.EventPath
import org.jetbrains.compose.resources.stringResource
import pbcwebapp.ui_event.generated.resources.Res
import pbcwebapp.ui_event.generated.resources.event_label_past
import pbcwebapp.ui_event.generated.resources.event_label_recurring
import pbcwebapp.ui_event.generated.resources.event_label_upcoming
import pbcwebapp.ui_event.generated.resources.event_phrase_empty_past_events
import pbcwebapp.ui_event.generated.resources.event_phrase_empty_recurring_events
import pbcwebapp.ui_event.generated.resources.event_phrase_empty_upcoming_events
import pbcwebapp.ui_event.generated.resources.event_phrase_note_for_events
import pbcwebapp.ui_event.generated.resources.event_phrase_past
import pbcwebapp.ui_event.generated.resources.event_phrase_recurring
import pbcwebapp.ui_event.generated.resources.event_phrase_upcoming

@Composable
fun EventListUI(navController: NavController) {

    val viewModel: EventListViewModel = viewModel { EventListViewModel() }

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val maxWidth = this.maxWidth

        when (UIUtil.screenType(maxWidth)) {
            ScreenType.PHONE -> EventListPhoneUI(
                viewModel = viewModel,
                navController = navController,
                maxWidth = maxWidth
            )
            ScreenType.TABLET, ScreenType.COMPUTER -> EventListWebUI(
                viewModel = viewModel,
                navController = navController,
                maxWidth = maxWidth
            )
        }
    }
}

@Composable
private fun EventListPhoneUI(viewModel: EventListViewModel, navController: NavController, maxWidth: Dp) {

    LaunchedEffect(Unit) {
        viewModel.fetchUpcomingEvents()
        viewModel.fetchRecurringEvents()
        viewModel.fetchPastEventsWithLimit()
    }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        PhoneUpcomingEvents(viewModel = viewModel, navController = navController, maxWidth = maxWidth)

        Spacer(modifier = Modifier.height(10.dp))

        HorizontalDivider(
            modifier = Modifier.padding(2.dp),
            thickness = 2.dp
        )

        Spacer(modifier = Modifier.height(10.dp))

        PhoneRecurringEvents(viewModel = viewModel, navController = navController)

        Spacer(modifier = Modifier.height(10.dp))

        HorizontalDivider(
            modifier = Modifier.padding(2.dp),
            thickness = 2.dp
        )

        Spacer(modifier = Modifier.height(10.dp))

        PhonePastEvents(viewModel = viewModel, navController = navController, maxWidth = maxWidth)
    }
}

@Composable
private fun EventListWebUI(viewModel: EventListViewModel, navController: NavController, maxWidth: Dp) {

    LaunchedEffect(Unit) {
        viewModel.fetchUpcomingEvents()
        viewModel.fetchRecurringEvents()
        viewModel.fetchPastEventsWithLimit()
    }

    Row (
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column (
            modifier = Modifier
                .weight(.7f)
                .verticalScroll(rememberScrollState())
        ) {
            // This is for upcoming events
            WebUpcomingEvents(
                navController = navController,
                viewModel = viewModel,
                maxWidth = maxWidth
            )

            Text(
                modifier = Modifier
                    .padding(top = 24.dp, bottom = 16.dp)
                    .fillMaxWidth(),
                text = stringResource(Res.string.event_phrase_note_for_events),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Thin,
                fontFamily = PBCFontFamily,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column (
            modifier = Modifier
                .weight(.3f)
                .verticalScroll(rememberScrollState())
        ) {
            // This is for recurring events (weekly/monthly)
            WebRecurringEvents(
                modifier = Modifier.padding(top = 12.dp),
                navController = navController,
                viewModel = viewModel,
            )

            WebPastEvents(
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun WebUpcomingEvents(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: EventListViewModel,
    maxWidth: Dp,
    isWidget: Boolean = false
) {
    val upcomingEventList by viewModel.upcomingEventList.collectAsState()
    val upcomingEventListUiState by viewModel.upcomingEventListUiState.collectAsState()

    Column (modifier = modifier) {
        Text(
            modifier = Modifier
                .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
            text = stringResource(Res.string.event_label_upcoming),
            textAlign = TextAlign.Justify,
            fontWeight = FontWeight.Bold,
            fontFamily = PBCFontFamily,
            fontSize = 40.sp
        )

        Text(
            modifier = Modifier
                .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
            text = stringResource(Res.string.event_phrase_upcoming),
            textAlign = TextAlign.Start,
            fontWeight = FontWeight.Light,
            fontFamily = PBCFontFamily,
            fontSize = 22.sp
        )

        val columCount = when (UIUtil.screenType(maxWidth)) {
            ScreenType.PHONE -> 0 // This will not consider in this case
            ScreenType.TABLET -> 2
            ScreenType.COMPUTER -> 3
        }

        when(upcomingEventListUiState) {
            EventListUiState.PENDING -> {
                LoadingEventsView()
            }
            else -> {
                if (upcomingEventList.isNotEmpty()) {
                    FlowRow(
                        maxItemsInEachRow = columCount,
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalArrangement = Arrangement.Center
                    ) {
                        upcomingEventList.forEach { event ->
                            EventItem(screenMaxWidth = maxWidth, event = event, onClick = {
                                if (isWidget) {
                                    openUrl("/#event/event-selected/${event.id}")
                                } else {
                                    /**
                                     * Alternative way to do the same navigation as a path
                                     * navController.navigate("event/event-selected/${event.id}")
                                     */
                                    navController.navigate(EventPath.EventDetails(eventId = event.id!!))
                                }
                            })
                        }
                    }
                } else {
                    NoEventsView(
                        modifier = Modifier.padding(top = 16.dp),
                        message = stringResource(Res.string.event_phrase_empty_upcoming_events)
                    )
                }
            }
        }
    }
}

@Composable
fun WebRecurringEvents(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: EventListViewModel,
    isWidget: Boolean = false
) {

    val recurringEventList by viewModel.recurringEventList.collectAsState()
    val recurringEventListUiState by viewModel.recurringEventListUiState.collectAsState()

    Column (
        modifier = modifier
    ) {
        Text(
            modifier = Modifier
                .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
            text = stringResource(Res.string.event_label_recurring),
            textAlign = TextAlign.Justify,
            fontWeight = FontWeight.Bold,
            fontFamily = PBCFontFamily,
            fontSize = 40.sp
        )

        Text(
            modifier = Modifier
                .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
            text = stringResource(Res.string.event_phrase_recurring),
            textAlign = TextAlign.Start,
            fontWeight = FontWeight.Light,
            fontFamily = PBCFontFamily,
            fontSize = 22.sp
        )

        when(recurringEventListUiState) {
            EventListUiState.PENDING -> {
                LoadingEventsView()
            }
            else -> {
                if (recurringEventList.isNotEmpty()) {
                    Column(
                        modifier = Modifier
                            .padding(start = 8.dp, top = 8.dp, bottom = 12.dp, end = 8.dp),
                    ) {
                        recurringEventList.forEachIndexed { index, event ->
                            RecurringEventListItem(event = event) {
                                if (isWidget) {
                                    openUrl("/#event/event-selected/${event.id}")
                                } else {
                                    /**
                                     * Alternative way to do the same navigation as a path
                                     * navController.navigate("event/event-selected/${event.id}")
                                     */
                                    navController.navigate(EventPath.EventDetails(eventId = event.id!!))
                                }
                            }
                            if (index < recurringEventList.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.fillMaxWidth(),
                                    thickness = 1.dp,
                                    color = Color.LightGray
                                )
                            }
                        }
                    }
                } else {
                    NoEventsView(
                        modifier = Modifier.padding(top = 16.dp),
                        message = stringResource(Res.string.event_phrase_empty_recurring_events)
                    )
                }
            }
        }

        HorizontalDivider(
            modifier = Modifier
                .padding(top = 8.dp, bottom = 12.dp)
                .fillMaxWidth(),
            thickness = 2.dp,
            color = Color.LightGray
        )
    }
}

@Composable
fun WebPastEvents(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: EventListViewModel,
    isWidget: Boolean = false
) {
    val pastEventList by viewModel.pastEventList.collectAsState()
    val pastEventListUiState by viewModel.pastEventListUiState.collectAsState()

    Column (modifier = modifier) {
        Text(
            modifier = Modifier
                .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
            text = stringResource(Res.string.event_label_past),
            textAlign = TextAlign.Justify,
            fontWeight = FontWeight.Normal,
            fontFamily = PBCFontFamily,
            fontSize = 28.sp
        )

        Text(
            modifier = Modifier
                .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
            text = stringResource(Res.string.event_phrase_past),
            textAlign = TextAlign.Start,
            fontWeight = FontWeight.Light,
            fontFamily = PBCFontFamily,
            fontSize = 18.sp
        )

        when(pastEventListUiState) {
            EventListUiState.PENDING -> {
                LoadingEventsView()
            }
            else -> {
                if (pastEventList.isNotEmpty()) {
                    Column (
                        modifier = Modifier.padding(top = 8.dp),
                    ) {
                        pastEventList.forEach { event ->
                            EventListItem(event = event) {
                                if (isWidget) {
                                    openUrl("/#event/event-selected/${event.id}")
                                } else {
                                    /**
                                     * Alternative way to do the same navigation as a path
                                     * navController.navigate("event/event-selected/${event.id}")
                                     */
                                    navController.navigate(EventPath.EventDetails(eventId = event.id!!))
                                }
                            }
                        }
                    }
                } else {
                    NoEventsView(
                        modifier = Modifier.padding(top = 16.dp),
                        message = stringResource(Res.string.event_phrase_empty_past_events)
                    )
                }
            }
        }

        HorizontalDivider(
            modifier = Modifier
                .padding(top = 8.dp, bottom = 12.dp)
                .fillMaxWidth(),
            thickness = 2.dp,
            color = Color.LightGray
        )
    }
}

@Composable
fun PhoneUpcomingEvents(
    viewModel: EventListViewModel,
    navController: NavController,
    maxWidth: Dp,
    isWidget: Boolean = false
) {
    val upcomingEventList by viewModel.upcomingEventList.collectAsState()

    Column {
        Text(
            modifier = Modifier
                .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
            text = stringResource(Res.string.event_label_upcoming),
            textAlign = TextAlign.Justify,
            fontWeight = FontWeight.Bold,
            fontFamily = PBCFontFamily,
            fontSize = 22.sp
        )

        Row (
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            upcomingEventList.forEach { event ->
                EventItem(screenMaxWidth = maxWidth, event = event, onClick = {
                    if (isWidget) {
                        openUrl("/#event/event-selected/${event.id}")
                    } else {
                        /**
                         * Alternative way to do the same navigation as a path
                         * navController.navigate("event/event-selected/${event.id}")
                         */
                        navController.navigate(EventPath.EventDetails(eventId = event.id!!))
                    }
                })
            }
        }
    }
}

@Composable
fun PhoneRecurringEvents(
    viewModel: EventListViewModel,
    navController: NavController,
    isWidget: Boolean = false
) {
    val recurringEventList by viewModel.recurringEventList.collectAsState()

    Column {
        Text(
            modifier = Modifier
                .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
            text = stringResource(Res.string.event_label_recurring),
            textAlign = TextAlign.Justify,
            fontWeight = FontWeight.Bold,
            fontFamily = PBCFontFamily,
            fontSize = 22.sp
        )

        Row (
            modifier = Modifier.padding(start = 8.dp, end = 8.dp)
        ) {
            Column {
                recurringEventList.forEachIndexed { index, event ->
                    RecurringEventListItem(event = event) {
                        if (isWidget) {
                            openUrl("/#event/event-selected/${event.id}")
                        } else {
                            /**
                             * Alternative way to do the same navigation as a path
                             * navController.navigate("event/event-selected/${event.id}")
                             */
                            navController.navigate(EventPath.EventDetails(eventId = event.id!!))
                        }
                    }
                    if (index < recurringEventList.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.fillMaxWidth(),
                            thickness = 1.dp,
                            color = Color.LightGray
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PhonePastEvents(
    viewModel: EventListViewModel,
    navController: NavController,
    maxWidth: Dp,
    isWidget: Boolean = false
) {
    val pastEventList by viewModel.pastEventList.collectAsState()

    Column {
        Text(
            modifier = Modifier
                .padding(start = 8.dp, top = 12.dp, bottom = 12.dp),
            text = stringResource(Res.string.event_label_past),
            textAlign = TextAlign.Justify,
            fontWeight = FontWeight.Bold,
            fontFamily = PBCFontFamily,
            fontSize = 22.sp
        )

        Row (
            modifier = Modifier.height(600.dp)
        ) {
            val columCount = when (UIUtil.screenType(maxWidth)) {
                ScreenType.PHONE -> 1
                ScreenType.TABLET -> 2
                ScreenType.COMPUTER -> 3
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(columCount),
            ) {
                items(pastEventList) { event ->
                    EventListItem(event = event) {
                        if (isWidget) {
                            openUrl("/#event/event-selected/${event.id}")
                        } else {
                            /**
                             * Alternative way to do the same navigation as a path
                             * navController.navigate("event/event-selected/${event.id}")
                             */
                            navController.navigate(EventPath.EventDetails(eventId = event.id!!))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NoEventsView(modifier: Modifier = Modifier, message: String) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = message,
                fontFamily = PBCFontFamily,
                fontSize = 16.sp,
                lineHeight = 16.sp,
                fontWeight = FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun LoadingEventsView(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CircularProgressIndicator()
        }
    }
}