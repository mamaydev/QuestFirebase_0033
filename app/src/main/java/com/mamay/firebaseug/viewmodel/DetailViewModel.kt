package com.mamay.firebaseug.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mamay.firebaseug.modeldata.Siswa
import com.mamay.firebaseug.repositori.RepositorySiswa
import com.mamay.firebaseug.view.route.DestinasiDetail
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

sealed interface StatusUIDetail {
    data class Success(val satusiswa: Siswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}

internal suspend fun RepositorySiswa.loadDetail(idSiswa: Long?): StatusUIDetail {
    if (idSiswa == null) return StatusUIDetail.Error
    return try {
        val siswa = getSatuSiswa(idSiswa) ?: return StatusUIDetail.Error
        StatusUIDetail.Success(satusiswa = siswa)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        StatusUIDetail.Error
    }
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    private val idSiswa = savedStateHandle.get<String>(DestinasiDetail.itemIdArg)?.toLongOrNull()
    var statusUIDetail: StatusUIDetail by mutableStateOf(StatusUIDetail.Loading)
        private set

    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading
            statusUIDetail = repositorySiswa.loadDetail(idSiswa)
        }
    }

    suspend fun hapusSatuSiswa(): Boolean {
        if (idSiswa == null || statusUIDetail !is StatusUIDetail.Success) return false
        return try {
            repositorySiswa.hapusSatuSiswa(idSiswa)
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            false
        }
    }
}
