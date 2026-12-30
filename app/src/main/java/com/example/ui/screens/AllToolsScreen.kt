package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllToolsScreen(
  hasGeminiApiKey: Boolean,
  onBackClick: () -> Unit,
  onScanClick: () -> Unit,
  onImportImagesClick: () -> Unit,
  onImportPdfPagesClick: () -> Unit,
  onFullTextSearchClick: () -> Unit,
  onQrScannerClick: () -> Unit,
  onWhiteboardClick: () -> Unit,
  onBookModeClick: () -> Unit,
  onIdCardClick: () -> Unit,
  onFlattenIlluminationClick: () -> Unit,
  onRestoreEnhanceClick: () -> Unit,
  onTranslateClick: () -> Unit,
  onSignatureClick: () -> Unit,
  onDateStampClick: () -> Unit,
  onPdfToolsClick: () -> Unit,
  onNewFolderClick: () -> Unit,
  onRedactionClick: () -> Unit,
  onCaseBundleClick: () -> Unit,
  onReceiptClick: () -> Unit,
  onStampLibraryClick: () -> Unit,
  onCompareVersionsClick: () -> Unit,
  onCorrespondenceClick: () -> Unit,
  onInspectionTemplatesClick: () -> Unit,
  onTagsClick: () -> Unit,
  onFolderTemplatesClick: () -> Unit,
  onDuplicatesClick: () -> Unit,
  onMergeSplitClick: () -> Unit,
  onPageNoteClick: () -> Unit,
  onArchiveClick: () -> Unit,
  onDewarpClick: () -> Unit,
  onTableDetectClick: () -> Unit,
  onOcrClick: () -> Unit,
  onHelpClick: () -> Unit,
) {
  BackHandler(onBack = onBackClick)

  Scaffold(
    containerColor = MaterialTheme.colorScheme.background,
    topBar = {
      TopAppBar(
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            navigationIconContentColor = MaterialTheme.colorScheme.onSurface,
          ),
        navigationIcon = {
          IconButton(
            onClick = onBackClick,
            modifier = Modifier.testTag("all_tools_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
              contentDescription = stringResource(R.string.navigate_back),
            )
          }
        },
        title = {
          Text(
            text = stringResource(R.string.all_tools_screen_title),
            style = MaterialTheme.typography.titleLarge,
          )
        },
      )
    },
  ) { innerPadding ->
    Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
      GroupedToolsList(
        hasGeminiApiKey = hasGeminiApiKey,
        listTag = "all_tools_screen_list",
        showHeaderTitle = false,
        bottomPadding = 32.dp,
        onScanClick = onScanClick,
        onImportImagesClick = onImportImagesClick,
        onImportPdfPagesClick = onImportPdfPagesClick,
        onFullTextSearchClick = onFullTextSearchClick,
        onQrScannerClick = onQrScannerClick,
        onWhiteboardClick = onWhiteboardClick,
        onBookModeClick = onBookModeClick,
        onIdCardClick = onIdCardClick,
        onFlattenIlluminationClick = onFlattenIlluminationClick,
        onRestoreEnhanceClick = onRestoreEnhanceClick,
        onTranslateClick = onTranslateClick,
        onSignatureClick = onSignatureClick,
        onDateStampClick = onDateStampClick,
        onPdfToolsClick = onPdfToolsClick,
        onNewFolderClick = onNewFolderClick,
        onRedactionClick = onRedactionClick,
        onCaseBundleClick = onCaseBundleClick,
        onReceiptClick = onReceiptClick,
        onStampLibraryClick = onStampLibraryClick,
        onCompareVersionsClick = onCompareVersionsClick,
        onCorrespondenceClick = onCorrespondenceClick,
        onInspectionTemplatesClick = onInspectionTemplatesClick,
        onTagsClick = onTagsClick,
        onFolderTemplatesClick = onFolderTemplatesClick,
        onDuplicatesClick = onDuplicatesClick,
        onMergeSplitClick = onMergeSplitClick,
        onPageNoteClick = onPageNoteClick,
        onArchiveClick = onArchiveClick,
        onDewarpClick = onDewarpClick,
        onTableDetectClick = onTableDetectClick,
        onOcrClick = onOcrClick,
        onHelpClick = onHelpClick,
      )
    }
  }
}
