package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.Apps
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DocumentScanner
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.FolderSpecial
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.IosShare
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.TextSnippet
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.FolderPathHelper
import com.example.model.LastWorkRecord
import com.example.model.ScannedDocument
import com.example.ui.ScannerAppState
import com.example.ui.components.AsyncPageThumbnail
import com.example.ui.theme.AnsButtonHeight
import com.example.ui.theme.AnsIconSize
import com.example.ui.theme.AnsRadius
import com.example.ui.theme.AnsSpacing
import com.example.util.ArabicUtils
import java.io.File
import kotlinx.coroutines.delay

@Composable
fun HomeDashboardTab(
  state: ScannerAppState,
  pageFileProvider: (docId: String, fileName: String) -> File,
  onSearchChange: (String) -> Unit,
  onScanClick: () -> Unit,
  onImportImagesClick: () -> Unit,
  onQrScannerClick: () -> Unit,
  onOpenFilesClick: () -> Unit,
  onOcrClick: () -> Unit,
  onExportClick: () -> Unit,
  onAllToolsClick: () -> Unit,
  onHelpClick: () -> Unit,
  onOpenAdvancedSearchClick: () -> Unit,
  onQuickScanContinueClick: () -> Unit,
  onOpenDocumentByIdClick: (String) -> Unit,
  onChangeDefaultFolderClick: () -> Unit,
  onOpenAppSettingsClick: () -> Unit,
  onDismissCameraDeniedBanner: () -> Unit,
  onViewAllClick: () -> Unit,
  onDocumentClick: (ScannedDocument) -> Unit,
  onRenameDocumentClick: (ScannedDocument) -> Unit,
  onMoveDocumentClick: (ScannedDocument) -> Unit,
  onTagsDocumentClick: (ScannedDocument) -> Unit,
  onArchiveDocumentClick: (ScannedDocument) -> Unit,
  onShareDocumentClick: (ScannedDocument) -> Unit,
  onLockToggleDocumentClick: (ScannedDocument) -> Unit,
  onDeleteDocumentClick: (ScannedDocument) -> Unit,
) {
  val recent = state.recentDocuments

  // Debounced inline search directly under the Home search field
  var debouncedQuery by remember { mutableStateOf(state.searchQuery) }
  LaunchedEffect(state.searchQuery) {
    if (state.searchQuery.isBlank()) {
      debouncedQuery = ""
    } else {
      delay(220L)
      debouncedQuery = state.searchQuery
    }
  }

  val inlineMatches =
    remember(debouncedQuery, state.activeDocuments, state.sessionUnlockedDocIds) {
      val trimmed = debouncedQuery.trim()
      if (trimmed.isEmpty()) {
        emptyList()
      } else {
        val normQuery = ArabicUtils.normalizeForFullTextSearch(trimmed)
        state.activeDocuments
          .filter { doc ->
            val nameHit = ArabicUtils.normalizeForFullTextSearch(doc.name).contains(normQuery)
            val folderHit =
              doc.folder?.let { ArabicUtils.normalizeForFullTextSearch(it).contains(normQuery) } ==
                true
            val tagHit =
              doc.tags.any { ArabicUtils.normalizeForFullTextSearch(it).contains(normQuery) }
            val ocrHit =
              !state.isEffectivelyLocked(doc) &&
                doc.pages.any { page ->
                  val text = page.extractedText
                  !text.isNullOrBlank() &&
                    ArabicUtils.normalizeForFullTextSearch(text).contains(normQuery)
                }
            nameHit || folderHit || tagHit || ocrHit
          }
          .sortedByDescending { it.createdAt }
      }
    }

  val lastWorkDoc =
    remember(state.latestWorkRecord?.docId, state.activeDocuments) {
      val id = state.latestWorkRecord?.docId ?: return@remember null
      state.activeDocuments.firstOrNull { it.id == id }
    }

  Column(
    modifier = Modifier.fillMaxSize(),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    // Point 2: Single thin top bar row — search field + default-folder pill + help button
    HomeThinTopBar(
      searchQuery = state.searchQuery,
      defaultFolder = state.defaultFolder,
      onSearchChange = onSearchChange,
      onChangeDefaultFolderClick = onChangeDefaultFolderClick,
      onHelpClick = onHelpClick,
      modifier = Modifier.fillMaxWidth().widthIn(max = 760.dp),
    )

    LazyColumn(
      modifier = Modifier.weight(1f).fillMaxWidth().widthIn(max = 760.dp).testTag("home_dashboard_list"),
      contentPadding =
        PaddingValues(
          start = AnsSpacing.screenHorizontal,
          end = AnsSpacing.screenHorizontal,
          top = AnsSpacing.xs,
          bottom = 104.dp,
        ),
      verticalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
    ) {
      // Point 5: Inline debounced search results directly under the top bar search field
      if (debouncedQuery.isNotBlank()) {
        item(key = "home_inline_search_results") {
          HomeInlineSearchResultsCard(
            matches = inlineMatches,
            isLockedProvider = { doc -> state.isEffectivelyLocked(doc) },
            pageFileProvider = pageFileProvider,
            onDocumentClick = onDocumentClick,
            onOpenAdvancedSearchClick = onOpenAdvancedSearchClick,
          )
        }
      }

      // Camera permission denied banner (when open-on-camera failed due to denied permission)
      state.cameraDeniedReason?.let { reason ->
        item(key = "home_camera_denied_banner") {
          Surface(
            shape = RoundedCornerShape(AnsRadius.lg),
            color = Color(0xFF3A2807),
            border = BorderStroke(1.dp, Color(0xFFFBBF24).copy(alpha = 0.55f)),
            modifier = Modifier.fillMaxWidth().testTag("home_camera_denied_banner"),
          ) {
            Column(
              modifier = Modifier.fillMaxWidth().padding(AnsSpacing.cardPadding),
              verticalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
            ) {
              Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
              ) {
                Icon(
                  imageVector = Icons.Outlined.WarningAmber,
                  contentDescription = null,
                  tint = Color(0xFFFBBF24),
                  modifier = Modifier.size(AnsIconSize.md),
                )
                Text(
                  text = reason,
                  style = MaterialTheme.typography.bodyMedium,
                  color = Color(0xFFFEF3C7),
                  modifier = Modifier.weight(1f),
                )
              }
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs, Alignment.End),
              ) {
                TextButton(
                  onClick = onDismissCameraDeniedBanner,
                  modifier = Modifier.height(AnsButtonHeight.compact).testTag("home_camera_denied_dismiss_button"),
                ) {
                  Text(stringResource(R.string.close), color = Color(0xFFFDE68A))
                }
                Button(
                  onClick = onOpenAppSettingsClick,
                  colors =
                    ButtonDefaults.buttonColors(
                      containerColor = Color(0xFFFBBF24),
                      contentColor = Color(0xFF1F1600),
                    ),
                  shape = RoundedCornerShape(AnsRadius.md),
                  modifier = Modifier.height(AnsButtonHeight.compact).testTag("home_camera_denied_settings_button"),
                ) {
                  Icon(Icons.Outlined.Settings, contentDescription = null, modifier = Modifier.size(AnsIconSize.sm))
                  Spacer(Modifier.width(6.dp))
                  Text(stringResource(R.string.open_camera_open_settings_button))
                }
              }
            }
          }
        }
      }

      // Quick one-handed «صوّر وكمّل» bar when Inspection Mode is on
      if (state.inspectionMode) {
        item(key = "home_inspection_quick_scan") {
          Button(
            onClick = onQuickScanContinueClick,
            shape = RoundedCornerShape(AnsRadius.lg),
            colors =
              ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
              ),
            modifier =
              Modifier.fillMaxWidth()
                .height(AnsButtonHeight.inspection)
                .testTag("home_inspection_quick_scan_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.PhotoCamera,
              contentDescription = null,
              modifier = Modifier.size(AnsIconSize.lg),
            )
            Spacer(modifier = Modifier.width(AnsSpacing.xs))
            Text(
              text = stringResource(R.string.inspection_quick_scan_continue),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )
          }
        }
      }

      // Point 3: Compact «آخر شغل» card with small thumbnail of last page, doc name, action, relative time, «كمّل»
      item(key = "home_last_work") {
        CompactLastWorkCard(
          latestWork = state.latestWorkRecord,
          document = lastWorkDoc,
          isLocked = lastWorkDoc?.let { state.isEffectivelyLocked(it) } == true,
          pageFileProvider = pageFileProvider,
          onOpenDocumentById = onOpenDocumentByIdClick,
        )
      }

      // Point 1: Exactly 6 main tiles + «كل الأدوات» entry button
      item(key = "home_tools_grid") {
        Column(verticalArrangement = Arrangement.spacedBy(AnsSpacing.xs)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
          ) {
            HomeToolCard(
              icon = Icons.Outlined.DocumentScanner,
              label = stringResource(R.string.tool_scan_document),
              tint = MaterialTheme.colorScheme.primary,
              bgColor = Color(0x2819C396),
              onClick = onScanClick,
              tag = "home_tool_scan",
              inspectionMode = state.inspectionMode,
              modifier = Modifier.weight(1f),
            )
            HomeToolCard(
              icon = Icons.Outlined.QrCodeScanner,
              label = stringResource(R.string.home_tile_qr),
              tint = Color(0xFF34D399),
              bgColor = Color(0x2434D399),
              onClick = onQrScannerClick,
              tag = "home_tool_qr",
              inspectionMode = state.inspectionMode,
              modifier = Modifier.weight(1f),
            )
            HomeToolCard(
              icon = Icons.Outlined.PhotoLibrary,
              label = stringResource(R.string.home_tile_import_image),
              tint = Color(0xFF60A5FA),
              bgColor = Color(0x2460A5FA),
              onClick = onImportImagesClick,
              tag = "home_tool_import",
              inspectionMode = state.inspectionMode,
              modifier = Modifier.weight(1f),
            )
          }

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
          ) {
            HomeToolCard(
              icon = Icons.Outlined.Folder,
              label = stringResource(R.string.nav_files),
              tint = Color(0xFF2DD4BF),
              bgColor = Color(0x242DD4BF),
              onClick = onOpenFilesClick,
              tag = "home_tool_files",
              inspectionMode = state.inspectionMode,
              modifier = Modifier.weight(1f),
            )
            HomeToolCard(
              icon = Icons.Outlined.TextSnippet,
              label = stringResource(R.string.home_tile_ocr),
              tint = Color(0xFFFBBF24),
              bgColor = Color(0x24FBBF24),
              onClick = onOcrClick,
              tag = "home_tool_ocr",
              inspectionMode = state.inspectionMode,
              modifier = Modifier.weight(1f),
            )
            HomeToolCard(
              icon = Icons.Outlined.IosShare,
              label = stringResource(R.string.home_tile_export),
              tint = Color(0xFFF87171),
              bgColor = Color(0x24F87171),
              onClick = onExportClick,
              tag = "home_tool_export",
              inspectionMode = state.inspectionMode,
              modifier = Modifier.weight(1f),
            )
          }

          // «كل الأدوات» card opening the full grouped AllToolsScreen
          Surface(
            onClick = onAllToolsClick,
            shape = RoundedCornerShape(AnsRadius.md),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
            modifier =
              Modifier.fillMaxWidth()
                .heightIn(min = AnsButtonHeight.primary)
                .testTag("home_all_tools_button"),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(horizontal = AnsSpacing.cardPadding, vertical = AnsSpacing.sm),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
            ) {
              Box(
                modifier =
                  Modifier.size(36.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f), RoundedCornerShape(AnsRadius.sm)),
                contentAlignment = Alignment.Center,
              ) {
                Icon(
                  imageVector = Icons.Outlined.Apps,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(AnsIconSize.md),
                )
              }
              Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(1.dp)) {
                Text(
                  text = stringResource(R.string.home_all_tools_button),
                  style = MaterialTheme.typography.titleSmall,
                  fontWeight = FontWeight.SemiBold,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                  text = stringResource(R.string.home_all_tools_subtitle),
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
              }
              Icon(
                imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(AnsIconSize.md),
              )
            }
          }
        }
      }

      // Recent header
      item(key = "home_recent_header") {
        Row(
          modifier = Modifier.fillMaxWidth().padding(top = AnsSpacing.xxs),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = stringResource(R.string.recent_documents),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
          )
          TextButton(
            onClick = onViewAllClick,
            modifier = Modifier.height(AnsButtonHeight.compact).testTag("home_view_all_button"),
          ) {
            Text(
              text = stringResource(R.string.view_all),
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.primary,
            )
          }
        }
      }

      if (!state.isLoadingLibrary && recent.isEmpty()) {
        item(key = "home_recent_empty") {
          Surface(
            shape = RoundedCornerShape(AnsRadius.lg),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.fillMaxWidth().padding(horizontal = AnsSpacing.xl, vertical = AnsSpacing.xl),
              horizontalAlignment = Alignment.CenterHorizontally,
              verticalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
            ) {
              Text(
                text =
                  stringResource(
                    if (state.searchQuery.isNotBlank()) R.string.empty_search_title
                    else R.string.empty_library_title
                  ),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
              )
              Text(
                text =
                  stringResource(
                    if (state.searchQuery.isNotBlank()) R.string.empty_search_subtitle
                    else R.string.empty_library_subtitle
                  ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
              )
            }
          }
        }
      } else {
        items(items = recent, key = { it.id }) { doc ->
          DocumentListCard(
            document = doc,
            selectionMode = false,
            isSelected = false,
            pageFileProvider = pageFileProvider,
            onClick = { onDocumentClick(doc) },
            onLongClick = { onDocumentClick(doc) },
            onRenameClick = { onRenameDocumentClick(doc) },
            onMoveClick = { onMoveDocumentClick(doc) },
            onTagsClick = { onTagsDocumentClick(doc) },
            onArchiveClick = { onArchiveDocumentClick(doc) },
            onShareClick = { onShareDocumentClick(doc) },
            onLockToggleClick = { onLockToggleDocumentClick(doc) },
            onDeleteClick = { onDeleteDocumentClick(doc) },
          )
        }
      }
    }
  }
}

@Composable
private fun HomeThinTopBar(
  searchQuery: String,
  defaultFolder: String?,
  onSearchChange: (String) -> Unit,
  onChangeDefaultFolderClick: () -> Unit,
  onHelpClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val folderLabel =
    defaultFolder?.let { FolderPathHelper.leafNameOf(it) }
      ?: stringResource(R.string.default_folder_root_label)

  Row(
    modifier =
      modifier
        .padding(horizontal = AnsSpacing.screenHorizontal, vertical = AnsSpacing.xs)
        .testTag("home_thin_top_bar"),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
  ) {
    // Compact single-line search bar
    Surface(
      shape = RoundedCornerShape(AnsRadius.md),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)),
      modifier = Modifier.weight(1f).height(AnsButtonHeight.compact),
    ) {
      Row(
        modifier = Modifier.fillMaxSize().padding(horizontal = AnsSpacing.sm),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
      ) {
        Icon(
          imageVector = Icons.Outlined.Search,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.size(AnsIconSize.sm),
        )
        Box(
          modifier = Modifier.weight(1f),
          contentAlignment = Alignment.CenterStart,
        ) {
          if (searchQuery.isEmpty()) {
            Text(
              text = stringResource(R.string.home_search_compact_placeholder),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
          BasicTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            singleLine = true,
            textStyle =
              MaterialTheme.typography.bodyMedium.copy(
                color = MaterialTheme.colorScheme.onSurface,
              ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            modifier = Modifier.fillMaxWidth().testTag("home_search_input"),
          )
        }
        if (searchQuery.isNotEmpty()) {
          IconButton(
            onClick = { onSearchChange("") },
            modifier = Modifier.testTag("home_clear_search_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Close,
              contentDescription = stringResource(R.string.clear_search),
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(AnsIconSize.sm),
            )
          }
        }
      }
    }

    // Compact default-folder chip on the same thin row
    Surface(
      onClick = onChangeDefaultFolderClick,
      shape = RoundedCornerShape(AnsRadius.md),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
      modifier = Modifier.height(AnsButtonHeight.compact).widthIn(min = 48.dp, max = 124.dp).testTag("home_default_folder_card"),
    ) {
      Row(
        modifier = Modifier.padding(horizontal = AnsSpacing.xs),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xxs),
      ) {
        Icon(
          imageVector = Icons.Outlined.FolderSpecial,
          contentDescription = stringResource(R.string.default_folder_change_button),
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(AnsIconSize.sm),
        )
        Text(
          text = folderLabel,
          style = MaterialTheme.typography.labelMedium,
          fontWeight = FontWeight.SemiBold,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.testTag("home_default_folder_text"),
        )
      }
    }

    // Help icon button (48dp touch target)
    Surface(
      shape = RoundedCornerShape(AnsRadius.md),
      color = MaterialTheme.colorScheme.surface,
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
      modifier = Modifier.size(AnsButtonHeight.compact),
    ) {
      IconButton(
        onClick = onHelpClick,
        modifier = Modifier.fillMaxSize().testTag("top_bar_help_button"),
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Outlined.HelpOutline,
          contentDescription = stringResource(R.string.help_screen_title),
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.size(AnsIconSize.md),
        )
      }
    }
  }
}

@Composable
private fun HomeInlineSearchResultsCard(
  matches: List<ScannedDocument>,
  isLockedProvider: (ScannedDocument) -> Boolean,
  pageFileProvider: (docId: String, fileName: String) -> File,
  onDocumentClick: (ScannedDocument) -> Unit,
  onOpenAdvancedSearchClick: () -> Unit,
) {
  Surface(
    shape = RoundedCornerShape(AnsRadius.lg),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
    modifier = Modifier.fillMaxWidth().testTag("home_inline_search_results"),
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = AnsSpacing.cardPadding, vertical = AnsSpacing.xs),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = stringResource(R.string.home_inline_search_count, matches.size),
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
          fontWeight = FontWeight.Bold,
        )
        TextButton(
          onClick = onOpenAdvancedSearchClick,
          modifier = Modifier.height(AnsButtonHeight.compact).testTag("home_inline_advanced_search_button"),
        ) {
          Icon(
            imageVector = Icons.Outlined.Tune,
            contentDescription = null,
            modifier = Modifier.size(AnsIconSize.sm),
          )
          Spacer(modifier = Modifier.width(AnsSpacing.xxs))
          Text(
            text = stringResource(R.string.home_inline_search_advanced),
            style = MaterialTheme.typography.labelMedium,
          )
        }
      }

      HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

      if (matches.isEmpty()) {
        Text(
          text = stringResource(R.string.home_inline_search_no_results),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier =
            Modifier.fillMaxWidth()
              .padding(AnsSpacing.md)
              .testTag("home_inline_search_empty"),
        )
      } else {
        matches.take(6).forEachIndexed { idx, doc ->
          val locked = isLockedProvider(doc)
          val firstPage = doc.pages.firstOrNull()
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .heightIn(min = 56.dp)
                .clickable { onDocumentClick(doc) }
                .padding(horizontal = AnsSpacing.cardPadding, vertical = AnsSpacing.xs)
                .testTag("home_inline_result_${doc.id}"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
          ) {
            Surface(
              shape = RoundedCornerShape(AnsRadius.sm),
              color = MaterialTheme.colorScheme.surfaceVariant,
              modifier = Modifier.size(width = 36.dp, height = 46.dp),
            ) {
              if (locked || firstPage == null) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                  Icon(
                    imageVector = if (locked) Icons.Outlined.Lock else Icons.Outlined.DocumentScanner,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(AnsIconSize.sm),
                  )
                }
              } else {
                AsyncPageThumbnail(
                  file = pageFileProvider(doc.id, firstPage.fileName),
                  rotationDegrees = firstPage.rotationDegrees,
                  filter = firstPage.effectiveFilter(doc.filter),
                  contentDescription = doc.name,
                  maxDimension = 180,
                  contentScale = ContentScale.Crop,
                  modifier = Modifier.fillMaxSize(),
                )
              }
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
              Text(
                text = doc.name,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
              val pagesText = pluralStringResource(R.plurals.pages_count, doc.pageCount, doc.pageCount)
              val meta =
                if (!doc.folder.isNullOrBlank()) "$pagesText • ${FolderPathHelper.leafNameOf(doc.folder)}"
                else pagesText
              Text(
                text = meta,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
            Icon(
              imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(AnsIconSize.sm),
            )
          }
          if (idx < matches.take(6).lastIndex) {
            HorizontalDivider(
              color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
              modifier = Modifier.padding(horizontal = AnsSpacing.cardPadding),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun CompactLastWorkCard(
  latestWork: LastWorkRecord?,
  document: ScannedDocument?,
  isLocked: Boolean,
  pageFileProvider: (docId: String, fileName: String) -> File,
  onOpenDocumentById: (String) -> Unit,
) {
  Surface(
    shape = RoundedCornerShape(AnsRadius.lg),
    color = MaterialTheme.colorScheme.surface,
    border =
      BorderStroke(
        1.dp,
        if (latestWork != null) MaterialTheme.colorScheme.primary.copy(alpha = 0.38f)
        else MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
      ),
    modifier = Modifier.fillMaxWidth().testTag("home_last_work_card"),
  ) {
    if (latestWork == null) {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .padding(horizontal = AnsSpacing.cardPadding, vertical = AnsSpacing.sm)
            .testTag("home_last_work_empty"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
      ) {
        Box(
          modifier =
            Modifier.size(AnsIconSize.tileBadge)
              .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(AnsRadius.sm)),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = Icons.Outlined.History,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(AnsIconSize.md),
          )
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Text(
            text = stringResource(R.string.last_work_empty_title),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = stringResource(R.string.last_work_empty_subtitle),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    } else {
      val lastPage = document?.pages?.lastOrNull()
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .clickable { onOpenDocumentById(latestWork.docId) }
            .padding(AnsSpacing.cardPadding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
      ) {
        // Small thumbnail of the last page
        Surface(
          shape = RoundedCornerShape(AnsRadius.sm),
          color = MaterialTheme.colorScheme.surfaceVariant,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
          modifier =
            Modifier.size(width = 46.dp, height = 58.dp)
              .clip(RoundedCornerShape(AnsRadius.sm))
              .testTag("last_work_thumbnail"),
        ) {
          if (document != null && lastPage != null && !isLocked) {
            AsyncPageThumbnail(
              file = pageFileProvider(document.id, lastPage.fileName),
              rotationDegrees = lastPage.rotationDegrees,
              filter = lastPage.effectiveFilter(document.filter),
              contentDescription = latestWork.docName,
              maxDimension = 220,
              contentScale = ContentScale.Crop,
              noteAnnotation = lastPage.noteAnnotation,
              modifier = Modifier.fillMaxSize(),
            )
          } else {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
              Icon(
                imageVector = if (isLocked) Icons.Outlined.Lock else Icons.Outlined.History,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(AnsIconSize.md),
              )
            }
          }
        }

        Column(
          modifier = Modifier.weight(1f),
          verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
          Text(
            text = stringResource(R.string.last_work_title),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = latestWork.docName,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.testTag("last_work_doc_name"),
          )
          val actionLabel = stringResource(latestWork.action.labelRes)
          val timeLabel = ArabicUtils.formatRelativeTime(latestWork.timestampEpochMs)
          Text(
            text = "$actionLabel • $timeLabel",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.testTag("last_work_meta"),
          )
        }

        Button(
          onClick = { onOpenDocumentById(latestWork.docId) },
          shape = RoundedCornerShape(AnsRadius.md),
          colors =
            ButtonDefaults.buttonColors(
              containerColor = MaterialTheme.colorScheme.primary,
              contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
          contentPadding = PaddingValues(horizontal = AnsSpacing.sm),
          modifier = Modifier.height(AnsButtonHeight.compact).testTag("last_work_continue_button"),
        ) {
          Icon(
            imageVector = Icons.Outlined.PlayArrow,
            contentDescription = null,
            modifier = Modifier.size(AnsIconSize.sm),
          )
          Spacer(modifier = Modifier.width(2.dp))
          Text(
            text = stringResource(R.string.last_work_continue_button),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@Composable
private fun HomeToolCard(
  icon: ImageVector,
  label: String,
  tint: Color,
  bgColor: Color,
  onClick: () -> Unit,
  tag: String,
  inspectionMode: Boolean = false,
  modifier: Modifier = Modifier,
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(AnsRadius.lg),
    color = MaterialTheme.colorScheme.surface,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
    modifier = modifier.height(if (inspectionMode) 114.dp else 100.dp).testTag(tag),
  ) {
    Column(
      modifier = Modifier.fillMaxSize().padding(horizontal = AnsSpacing.xs, vertical = AnsSpacing.sm),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
    ) {
      Box(
        modifier =
          Modifier.size(AnsIconSize.tileBadge)
            .background(bgColor, RoundedCornerShape(AnsRadius.sm)),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = label,
          tint = tint,
          modifier = Modifier.size(AnsIconSize.md),
        )
      }
      Spacer(modifier = Modifier.height(AnsSpacing.xs))
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurface,
        textAlign = TextAlign.Center,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}
