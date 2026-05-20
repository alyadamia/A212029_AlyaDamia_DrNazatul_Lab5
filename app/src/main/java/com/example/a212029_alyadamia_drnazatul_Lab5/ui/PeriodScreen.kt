package com.example.a212029_alyadamia_drnazatul_Lab5.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.interaction.MutableInteractionSource
import com.example.a212029_alyadamia_drnazatul_Lab5.R

@Composable
fun MainScreen(
    onAddClick: () -> Unit,
    onCalendarClick: () -> Unit,
    onSymptomsClick: () -> Unit,
    onInsightsClick: () -> Unit,
    viewModel: PeriodViewModel,
) {
    val allPeriods by viewModel.allPeriodsState.collectAsState()
    val latestActivePeriod = allPeriods.firstOrNull { it.actualEndDate == null }

    // --- BAHAGIAN PENGIRAAN ---
    var displayDays = "NO ACTIVE PERIOD"
    var displaySubText = "Tap + to start"

    if (latestActivePeriod != null) {
        try {
            val formatter = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
            val today = java.time.LocalDate.now()
            val estimatedEnd = java.time.LocalDate.parse(latestActivePeriod.estimatedEndDate, formatter)

            // Kira baki hari
            val diff = java.time.temporal.ChronoUnit.DAYS.between(today, estimatedEnd)

            displayDays = if (diff >= 0) "$diff DAYS LEFT" else "LATE ${Math.abs(diff)} DAYS"
            displaySubText = "Estimate End: ${latestActivePeriod.estimatedEndDate}"
        } catch (e: Exception) {
            displayDays = "DATE ERROR"
        }
    } else {
        // Jika period dah habis, tunjuk anggaran bulan depan
        val lastFinished = allPeriods.firstOrNull { it.actualEndDate != null }
        if (lastFinished?.nextPeriodEstimate != null) {
            displayDays = "PERIOD ENDED"
            displaySubText = "Next cycle: ${lastFinished.nextPeriodEstimate}"
        }
    }
    // ---------------------------

    var isFinished by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current

    Scaffold(
        bottomBar = {
            BottomNavigationBar(onAddClick = onAddClick, onCalendarClick = onCalendarClick)
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.bg_app),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds,
                alpha = 0.4f
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                TopHeader(onInsightsClick = onInsightsClick)
                Spacer(modifier = Modifier.height(20.dp))

                // PANGGIL MAIN INFO DENGAN DATA BARU
                MainInfo(daysLeft = displayDays, subText = displaySubText)

                Spacer(modifier = Modifier.height(20.dp))

                ButtonBox(onButtonClick = {
                    if (latestActivePeriod != null) {
                        val today = java.time.LocalDate.now()
                            .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                        viewModel.finalizePeriod(latestActivePeriod, today)
                        isFinished = true
                    }
                    focusManager.clearFocus()
                })

                if (isFinished || latestActivePeriod == null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (latestActivePeriod == null && !isFinished)
                            "No active period. Please add a new record."
                        else "Congratulations, period updated!",
                        color = if (latestActivePeriod == null && !isFinished) Color.Red else Color(0xFF4CAF50),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))
                AverageSection(onSymptomsClick = onSymptomsClick)
                Spacer(modifier = Modifier.height(30.dp))
                FeelingCard(viewModel = viewModel)
                Spacer(modifier = Modifier.height(50.dp))
            }
        }
    }
}