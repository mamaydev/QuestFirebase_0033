package com.mamay.firebaseug.view

import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mamay.firebaseug.R
import com.mamay.firebaseug.view.route.DestinasiEdit
import com.mamay.firebaseug.viewmodel.EditViewModel
import com.mamay.firebaseug.viewmodel.PenyediaViewModel
import com.mamay.firebaseug.viewmodel.StatusUIDetail
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditSiswaScreen(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(DestinasiEdit.titleRes),
                canNavigateBack = true,
                navigateUp = onNavigateUp
            )
        },
        modifier = modifier
    ) { innerPadding ->
        val coroutineScope = rememberCoroutineScope()
        val context = LocalContext.current
        var isSaving by remember { mutableStateOf(false) }
        val bodyModifier = Modifier.padding(innerPadding)
        when (if (isSaving) StatusUIDetail.Loading else viewModel.statusUIDetail) {
            StatusUIDetail.Loading -> LoadingScreen(bodyModifier)
            StatusUIDetail.Error -> ErrorScreen(viewModel::getSatuSiswa, bodyModifier.fillMaxSize())
            is StatusUIDetail.Success -> EntrySiswaBody(
                uiStateSiswa = viewModel.uiStateSiswa,
                onSiswaValueChange = viewModel::updateUiState,
                onSaveClick = {
                    if (!isSaving) {
                        isSaving = true
                        coroutineScope.launch {
                            if (viewModel.editSatuSiswa()) {
                                navigateBack()
                            } else {
                                isSaving = false
                                Toast.makeText(context, R.string.gagal_edit, Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                },
                modifier = bodyModifier.verticalScroll(rememberScrollState())
            )
        }
    }
}
