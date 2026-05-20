package com.example.a212029_alyadamia_drnazatul_Lab5.data

data class PeriodUiState(
    val startDate: String = "",
    val endDate: String = "",
    val feelings: List<String> = emptyList(),
    val selectedSymptoms: List<String> = emptyList()
)