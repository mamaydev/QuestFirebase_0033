package com.mamay.firebaseug.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mamay.firebaseug.modeldata.DetailSiswa
import com.mamay.firebaseug.modeldata.UIStateSiswa
import com.mamay.firebaseug.modeldata.toDataSiswa
import com.mamay.firebaseug.modeldata.toDetailSiswa
import com.mamay.firebaseug.repositori.RepositorySiswa
import com.mamay.firebaseug.view.route.DestinasiEdit
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set
    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set

    private val idSiswa = savedStateHandle.get<String>(DestinasiEdit.itemIdArg)?.toLongOrNull()

    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading
            val status = repositorySiswa.loadDetail(idSiswa)
            if (status is StatusUIDetail.Success) {
                updateUiState(status.satusiswa.toDetailSiswa())
            }
            statusUIDetail = status
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    private fun validasiInput(uiState: DetailSiswa): Boolean {
        return with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }
    }

    suspend fun editSatuSiswa(): Boolean {
        if (idSiswa == null || statusUIDetail !is StatusUIDetail.Success || !uiStateSiswa.isEntryValid) {
            return false
        }
        return try {
            repositorySiswa.editSatuSiswa(idSiswa, uiStateSiswa.detailSiswa.toDataSiswa())
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            false
        }
    }
}
