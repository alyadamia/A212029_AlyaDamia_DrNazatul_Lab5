package com.example.a212029_alyadamia_drnazatul_Lab5.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.a212029_alyadamia_drnazatul_Lab5.PeriodApplication
import com.example.a212029_alyadamia_drnazatul_Lab5.data.PeriodEntity
import com.example.a212029_alyadamia_drnazatul_Lab5.data.PeriodRepository
import com.example.a212029_alyadamia_drnazatul_Lab5.data.PeriodUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class PeriodViewModel(private val repository: PeriodRepository) : ViewModel() {

    // 1. Simpanan perasaan dan simptom dalam memori
    private val _feelings = MutableStateFlow<List<String>>(emptyList())
    private val _selectedSymptoms = MutableStateFlow<List<String>>(emptyList()) // Tambah ini

    // 2. All Periods State
    val allPeriodsState: StateFlow<List<PeriodEntity>> =
        repository.getAllPeriodsStream()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

    // 3. uiState Utama (Gabungkan repository + feelings + symptoms)
    val uiState: StateFlow<PeriodUiState> =
        combine(
            repository.getLatestPeriodStream(),
            _feelings,
            _selectedSymptoms // Tambah pemerhatian pada simptom
        ) { entity, feelings, symptoms ->
            PeriodUiState(
                startDate = entity?.startDate ?: "",
                endDate = entity?.actualEndDate ?: "",
                feelings = feelings,
                selectedSymptoms = symptoms // Pastikan ini ada dalam PeriodUiState.kt awak
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = PeriodUiState()
        )

    fun savePeriodStart(startDateString: String) {
        viewModelScope.launch {
            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            val start = LocalDate.parse(startDateString, formatter)
            val estimateEnd = start.plusDays(7).format(formatter)

            val newPeriod = PeriodEntity(
                startDate = startDateString,
                estimatedEndDate = estimateEnd
            )
            repository.insertPeriod(newPeriod)
        }
    }

    fun addFeeling(feeling: String) {
        if (feeling.isNotBlank()) {
            _feelings.value = _feelings.value + feeling
        }
    }

    fun removeFeeling(feeling: String) {
        _feelings.value = _feelings.value - feeling
    }

    // --- KEMASKINI FUNGSI INI ---
    fun updateSymptoms(name: String) {
        if (_selectedSymptoms.value.contains(name)) {
            // Kalau dah ada, kita buang (unselect)
            _selectedSymptoms.value = _selectedSymptoms.value - name
        } else {
            // Kalau belum ada, kita tambah (select)
            _selectedSymptoms.value = _selectedSymptoms.value + name
        }
    }

    fun finalizePeriod(period: PeriodEntity, actualEnd: String) {
        viewModelScope.launch {
            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            val end = LocalDate.parse(actualEnd, formatter)
            val nextEstimate = end.plusDays(28).format(formatter)

            val updatedPeriod = period.copy(
                actualEndDate = actualEnd,
                nextPeriodEstimate = nextEstimate
            )
            repository.updatePeriod(updatedPeriod)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PeriodApplication)
                val repository = application.container.periodRepository
                PeriodViewModel(repository = repository)
            }
        }
    }
}