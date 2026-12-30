package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.RotateLeft
import androidx.compose.material.icons.automirrored.outlined.RotateRight
import androidx.compose.material.icons.automirrored.outlined.Undo
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AddPhotoAlternate
import androidx.compose.material.icons.outlined.Approval
import androidx.compose.material.icons.outlined.Archive
import androidx.compose.material.icons.outlined.AutoFixHigh
import androidx.compose.material.icons.outlined.AutoFixOff
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Compress
import androidx.compose.material.icons.outlined.Crop
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.DocumentScanner
import androidx.compose.material.icons.outlined.Draw
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.FormatListNumbered
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.IosShare
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.LockOpen
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.PermMedia
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material.icons.outlined.Print
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.ScreenRotation
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.StickyNote2
import androidx.compose.material.icons.outlined.Straighten
import androidx.compose.material.icons.outlined.TableChart
import androidx.compose.material.icons.outlined.TextSnippet
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.UploadFile
import androidx.compose.material.icons.outlined.ViewAgenda
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material.icons.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.rounded.KeyboardArrowRight
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.MAX_DOCUMENT_PAGES
import com.example.model.ScanFilter
import com.example.model.UndoActionEntry
import com.example.ui.ActiveDraft
import com.example.ui.components.AsyncPageThumbnail
import com.example.ui.theme.AnsButtonHeight
import com.example.ui.theme.AnsIconSize
import com.example.ui.theme.AnsRadius
import com.example.ui.theme.AnsSpacing
import com.example.ui.theme.PaperBorder
import com.example.ui.theme.PaperSurface
import com.example.ui.theme.PaperWhite
import com.example.util.ArabicUtils
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DocumentViewerScreen(
  draft: ActiveDraft,
  pageIndex: Int,
  snackbarHostState: SnackbarHostState,
  pageFileProvider: (docId: String, fileName: String) -> File,
  onBackClick: () -> Unit,
  onRenameClick: () -> Unit,
  onAddPagesCameraClick: () -> Unit,
  onImportImagesClick: () -> Unit,
  onImportPdfPagesClick: () -> Unit,
  onSelectPage: (Int) -> Unit,
  onApplyDocumentFilter: (ScanFilter) -> Unit,
  onApplyPageFilter: (Int, ScanFilter?) -> Unit,
  onRotateLeft: (Int) -> Unit,
  onRotateRight: (Int) -> Unit,
  onMoveRightInRtl: (Int) -> Unit,
  onMoveLeftInRtl: (Int) -> Unit,
  onCropClick: (Int) -> Unit,
  onDeletePageRequest: (Int) -> Unit,
  onDeleteDocumentRequest: () -> Unit,
  onSaveLibraryClick: () -> Unit,
  onOcrClick: (Int) -> Unit,
  onReviewTextClick: (Int) -> Unit,
  onTranslateClick: (Int) -> Unit,
  onFlattenIlluminationClick: (Int) -> Unit,
  onUndoFlattenClick: (Int) -> Unit,
  onAutoFixOrientationClick: (Int) -> Unit,
  onUndoAutoRotateClick: (Int) -> Unit,
  onRetakePageClick: (Int) -> Unit,
  showReviewBatchBar: Boolean,
  onContinueScanClick: () -> Unit,
  onRestoreEnhanceClick: (Int) -> Unit,
  onUndoRestoreRequest: (Int) -> Unit,
  onSmartEraseClick: (Int) -> Unit,
  onUndoEraseRequest: (Int) -> Unit,
  onSignatureClick: (Int) -> Unit,
  onUndoSignatureRequest: (Int) -> Unit,
  onDateStampClick: (Int) -> Unit,
  onUndoDateStampRequest: (Int) -> Unit,
  onOverlaySheetClick: () -> Unit,
  onUndoOverlaysRequest: () -> Unit,
  onPrintClick: () -> Unit,
  onSaveAsClick: () -> Unit,
  onExportLongImageClick: () -> Unit,
  onExportToWordClick: () -> Unit,
  onExportToWordImagesClick: () -> Unit,
  onExportToExcelClick: () -> Unit,
  onLockToggleClick: () -> Unit,
  onTagsClick: () -> Unit,
  onArchiveClick: () -> Unit,
  onRedactionClick: (Int) -> Unit,
  onReceiptClick: () -> Unit,
  onStampLibraryClick: (Int) -> Unit,
  onUndoTextStampClick: (Int) -> Unit,
  onPageNoteClick: (Int) -> Unit,
  onCompressToSizeClick: () -> Unit,
  onShareClick: () -> Unit,
  onSavePdfClick: () -> Unit,
  undoHistory: List<UndoActionEntry> = emptyList(),
  inspectionMode: Boolean = false,
  onUndoActionClick: (String) -> Unit = {},
  onOpenSettingsFromIndicator: () -> Unit = {},
  onDewarpClick: (Int) -> Unit = {},
  onUndoDewarpClick: (Int) -> Unit = {},
  onTableDetectClick: (Int) -> Unit = {},
) {
  val doc = draft.document
  val canAddMore = doc.pageCount < MAX_DOCUMENT_PAGES
  val safeIndex = pageIndex.coerceIn(0, (doc.pages.size - 1).coerceAtLeast(0))
  val currentPage = doc.pages.getOrNull(safeIndex)

  var showThumbnailStrip by remember(doc.id) { mutableStateOf(doc.pages.size > 1) }
  var showEditPanel by remember { mutableStateOf(false) }
  var applyFilterToAll by remember { mutableStateOf(false) }
  var showMoreSheet by remember { mutableStateOf(false) }
  var showAddSheet by remember { mutableStateOf(false) }
  var showUndoHistoryDialog by remember { mutableStateOf(false) }

  BackHandler {
    when {
      showMoreSheet -> showMoreSheet = false
      showAddSheet -> showAddSheet = false
      showUndoHistoryDialog -> showUndoHistoryDialog = false
      showEditPanel -> showEditPanel = false
      else -> onBackClick()
    }
  }

  // Reset zoom/pan when changing pages or rotation
  var scale by remember(currentPage?.id, currentPage?.rotationDegrees) { mutableFloatStateOf(1f) }
  var offset by remember(currentPage?.id, currentPage?.rotationDegrees) { mutableStateOf(Offset.Zero) }

  val viewerBg = MaterialTheme.colorScheme.background
  val viewerBar = MaterialTheme.colorScheme.surface
  val viewerPanel = Color(0xFF25282C)
  val viewerStripBg = Color(0xFF17191C)
  val viewerAccent = MaterialTheme.colorScheme.primary
  val viewerText = MaterialTheme.colorScheme.onBackground
  val viewerMuted = MaterialTheme.colorScheme.onSurfaceVariant

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = viewerBg,
    contentWindowInsets = WindowInsets.safeDrawing,
    snackbarHost = { SnackbarHost(snackbarHostState) },
    topBar = {
      TopAppBar(
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor = viewerBar,
            titleContentColor = viewerText,
            navigationIconContentColor = viewerText,
            actionIconContentColor = viewerText,
          ),
        navigationIcon = {
          IconButton(onClick = onBackClick, modifier = Modifier.testTag("viewer_back_button")) {
            Icon(
              imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
              contentDescription = stringResource(R.string.navigate_back),
            )
          }
        },
        title = {
          Row(
            modifier =
              Modifier.clip(RoundedCornerShape(10.dp))
                .clickable(onClick = onRenameClick)
                .padding(horizontal = 4.dp, vertical = 4.dp)
                .testTag("viewer_title_rename_button"),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            if (doc.isLocked) {
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = viewerAccent.copy(alpha = 0.16f),
                modifier = Modifier.testTag("viewer_lock_badge"),
              ) {
                Box(
                  modifier = Modifier.padding(horizontal = 4.dp, vertical = 3.dp),
                  contentAlignment = Alignment.Center,
                ) {
                  Icon(
                    imageVector = Icons.Outlined.Lock,
                    contentDescription = stringResource(R.string.locked_badge_cd),
                    tint = viewerAccent,
                    modifier = Modifier.size(14.dp),
                  )
                }
              }
            }
            Text(
              text = doc.name,
              style = MaterialTheme.typography.titleMedium,
              color = viewerText,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
              modifier = Modifier.weight(1f, fill = false),
            )
            Icon(
              imageVector = Icons.Outlined.Edit,
              contentDescription = stringResource(R.string.edit_document_name),
              tint = viewerMuted,
              modifier = Modifier.size(16.dp),
            )
          }
        },
        actions = {
          IconButton(
            onClick = { showAddSheet = true },
            enabled = canAddMore,
            modifier = Modifier.testTag("viewer_top_add_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.Add,
              contentDescription = stringResource(R.string.add_pages),
            )
          }
          IconButton(
            onClick = { showThumbnailStrip = !showThumbnailStrip },
            modifier = Modifier.testTag("viewer_top_grid_toggle"),
          ) {
            Icon(
              imageVector = Icons.Outlined.GridView,
              contentDescription = stringResource(R.string.toggle_thumbnails),
              tint = if (showThumbnailStrip) viewerAccent else viewerText,
            )
          }
          IconButton(
            onClick = { showMoreSheet = true },
            modifier = Modifier.testTag("viewer_overflow_button"),
          ) {
            Icon(
              imageVector = Icons.Outlined.MoreVert,
              contentDescription = stringResource(R.string.more_options),
            )
          }
        },
      )
    },
    bottomBar = {
      Surface(
        color = viewerBar,
        contentColor = viewerText,
      ) {
        Column(modifier = Modifier.fillMaxWidth().navigationBarsPadding()) {
          // Toggleable edit controls panel (filter, rotate, reorder, delete page)
          AnimatedVisibility(
            visible = showEditPanel && currentPage != null,
            enter = expandVertically(),
            exit = shrinkVertically(),
          ) {
            if (currentPage != null) {
              val effectiveFilter = currentPage.effectiveFilter(doc.filter)
              val canMoveRight = safeIndex > 0
              val canMoveLeft = safeIndex < doc.pages.lastIndex

              Column(modifier = Modifier.fillMaxWidth().background(viewerPanel)) {
                // Header row with «تطبيق على الكل» toggle and optional reset link
                Row(
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 6.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier =
                      Modifier.clickable { applyFilterToAll = !applyFilterToAll }
                        .testTag("filter_apply_all_toggle"),
                  ) {
                    Switch(
                      checked = applyFilterToAll,
                      onCheckedChange = { applyFilterToAll = it },
                      colors =
                        SwitchDefaults.colors(
                          checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                          checkedTrackColor = viewerAccent,
                        ),
                    )
                    Text(
                      text = stringResource(R.string.filter_apply_to_all),
                      style = MaterialTheme.typography.labelLarge,
                      color = viewerText,
                    )
                  }
                  if (!applyFilterToAll && currentPage.filterOverride != null) {
                    TextButton(
                      onClick = { onApplyPageFilter(safeIndex, null) },
                      contentPadding = PaddingValues(horizontal = 6.dp),
                    ) {
                      Text(
                        text = stringResource(R.string.filter_reset_to_doc),
                        style = MaterialTheme.typography.labelSmall,
                        color = viewerAccent,
                      )
                    }
                  }
                }

                // Live-preview filter thumbnail strip
                val pageFile = pageFileProvider(doc.id, currentPage.fileName)
                LazyRow(
                  contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                  horizontalArrangement = Arrangement.spacedBy(10.dp),
                  modifier = Modifier.fillMaxWidth().testTag("viewer_filters_row"),
                ) {
                  items(items = ScanFilter.entries, key = { it.name }) { filter ->
                    val isSelected =
                      if (applyFilterToAll) doc.filter == filter else effectiveFilter == filter
                    FilterPreviewThumbnail(
                      file = pageFile,
                      rotationDegrees = currentPage.rotationDegrees,
                      filter = filter,
                      label = stringResource(filter.labelRes),
                      selected = isSelected,
                      onClick = {
                        if (applyFilterToAll) onApplyDocumentFilter(filter)
                        else onApplyPageFilter(safeIndex, filter)
                      },
                      tag = "viewer_filter_${filter.name}",
                    )
                  }
                }

                HorizontalDivider(color = Color.White.copy(alpha = 0.08f))

                // Crop / Rotate / Move / Delete row
                Row(
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp),
                  horizontalArrangement = Arrangement.SpaceEvenly,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  SmallEditControl(
                    icon = { Icon(Icons.Outlined.Crop, contentDescription = null, modifier = Modifier.size(21.dp)) },
                    label = stringResource(R.string.crop_action),
                    enabled = true,
                    tint = viewerAccent,
                    onClick = { onCropClick(safeIndex) },
                    tag = "viewer_crop_button",
                  )
                  SmallEditControl(
                    icon = { Icon(Icons.Rounded.KeyboardArrowRight, contentDescription = null, modifier = Modifier.size(22.dp)) },
                    label = stringResource(R.string.move_page_right),
                    enabled = canMoveRight,
                    onClick = { onMoveRightInRtl(safeIndex) },
                    tag = "viewer_move_right",
                  )
                  SmallEditControl(
                    icon = { Icon(Icons.AutoMirrored.Outlined.RotateRight, contentDescription = null, modifier = Modifier.size(20.dp)) },
                    label = stringResource(R.string.rotate_right),
                    enabled = true,
                    onClick = { onRotateRight(safeIndex) },
                    tag = "viewer_rotate_right",
                  )
                  SmallEditControl(
                    icon = { Icon(Icons.AutoMirrored.Outlined.RotateLeft, contentDescription = null, modifier = Modifier.size(20.dp)) },
                    label = stringResource(R.string.rotate_left),
                    enabled = true,
                    onClick = { onRotateLeft(safeIndex) },
                    tag = "viewer_rotate_left",
                  )
                  SmallEditControl(
                    icon = { Icon(Icons.Rounded.KeyboardArrowLeft, contentDescription = null, modifier = Modifier.size(22.dp)) },
                    label = stringResource(R.string.move_page_left),
                    enabled = canMoveLeft,
                    onClick = { onMoveLeftInRtl(safeIndex) },
                    tag = "viewer_move_left",
                  )
                  SmallEditControl(
                    icon = { Icon(Icons.Outlined.DeleteOutline, contentDescription = null, modifier = Modifier.size(20.dp)) },
                    label = stringResource(R.string.delete),
                    enabled = true,
                    tint = Color(0xFFFF8A80),
                    onClick = { onDeletePageRequest(safeIndex) },
                    tag = "viewer_delete_page",
                  )
                }
              }
            }
          }

          // Toggleable thumbnail strip
          AnimatedVisibility(
            visible = showThumbnailStrip && doc.pages.isNotEmpty(),
            enter = expandVertically(),
            exit = shrinkVertically(),
          ) {
            LazyRow(
              contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
              horizontalArrangement = Arrangement.spacedBy(8.dp),
              modifier = Modifier.fillMaxWidth().background(viewerStripBg).testTag("viewer_thumbnail_strip"),
            ) {
              itemsIndexed(
                items = doc.pages,
                key = { _, page -> page.id },
              ) { index, page ->
                val active = index == safeIndex
                Surface(
                  onClick = { onSelectPage(index) },
                  shape = RoundedCornerShape(12.dp),
                  border =
                    BorderStroke(
                      width = if (active) 2.5.dp else 1.dp,
                      color = if (active) viewerAccent else Color.White.copy(alpha = 0.22f),
                    ),
                  modifier = Modifier.width(54.dp).aspectRatio(0.75f).testTag("strip_thumb_${index + 1}"),
                ) {
                  Box(modifier = Modifier.fillMaxSize()) {
                    AsyncPageThumbnail(
                      file = pageFileProvider(doc.id, page.fileName),
                      rotationDegrees = page.rotationDegrees,
                      filter = page.effectiveFilter(doc.filter),
                      contentDescription = stringResource(R.string.page_thumbnail_desc, index + 1),
                      maxDimension = 220,
                      contentScale = ContentScale.Crop,
                      noteAnnotation = page.noteAnnotation,
                      modifier = Modifier.fillMaxSize(),
                    )
                    Surface(
                      shape = CircleShape,
                      color = if (active) viewerAccent else Color.Black.copy(alpha = 0.65f),
                      modifier = Modifier.align(Alignment.TopStart).padding(3.dp).size(18.dp),
                    ) {
                      Box(contentAlignment = Alignment.Center) {
                        Text(
                          text = (index + 1).toString(),
                          style = MaterialTheme.typography.labelSmall,
                          color = if (active) MaterialTheme.colorScheme.onPrimary else Color.White,
                        )
                      }
                    }
                    if (page.isSigned || page.isDateStamped) {
                      Surface(
                        shape = CircleShape,
                        color = if (page.isSigned) viewerAccent else Color(0xFF0E7A5D),
                        modifier = Modifier.align(Alignment.TopEnd).padding(3.dp).size(18.dp).testTag("thumb_badge_${index + 1}"),
                      ) {
                        Box(contentAlignment = Alignment.Center) {
                          Icon(
                            imageVector = if (page.isSigned) Icons.Outlined.Draw else Icons.Outlined.Schedule,
                            contentDescription =
                              stringResource(
                                if (page.isSigned) R.string.signature_page_signed
                                else R.string.stamp_page_stamped
                              ),
                            tint = Color(0xFF06291F),
                            modifier = Modifier.size(11.dp),
                          )
                        }
                      }
                    }
                    if (page.hasGlareWarning) {
                      Surface(
                        shape = CircleShape,
                        color = Color(0xFFF59E0B),
                        modifier =
                          Modifier.align(Alignment.BottomEnd)
                            .padding(3.dp)
                            .size(16.dp)
                            .testTag("thumb_glare_badge_${index + 1}"),
                      ) {
                        Box(contentAlignment = Alignment.Center) {
                          Icon(
                            imageVector = Icons.Outlined.WarningAmber,
                            contentDescription = stringResource(R.string.glare_thumb_badge_cd),
                            tint = Color(0xFF1F1600),
                            modifier = Modifier.size(11.dp),
                          )
                        }
                      }
                    }
                    if (!page.label.isNullOrBlank()) {
                      Surface(
                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.92f),
                        modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
                      ) {
                        Text(
                          text = page.label,
                          style = MaterialTheme.typography.labelSmall,
                          color = Color.White,
                          textAlign = TextAlign.Center,
                          maxLines = 1,
                          overflow = TextOverflow.Ellipsis,
                          modifier = Modifier.padding(horizontal = 2.dp),
                        )
                      }
                    }
                  }
                }
              }
            }
          }

          // Rapid batch scan action bar («كمّل مسح» next to «تم») or Inspection Mode quick «صوّر وكمّل»
          AnimatedVisibility(
            visible = (showReviewBatchBar || inspectionMode) && doc.pages.isNotEmpty(),
            enter = expandVertically(),
            exit = shrinkVertically(),
          ) {
            Row(
              modifier =
                Modifier.fillMaxWidth()
                  .background(Color(0xFF171A1D))
                  .padding(horizontal = 12.dp, vertical = 8.dp)
                  .testTag("viewer_review_batch_bar"),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              FilledTonalButton(
                onClick = onContinueScanClick,
                enabled = canAddMore,
                modifier =
                  Modifier.weight(1f)
                    .height(if (inspectionMode) 56.dp else 48.dp)
                    .testTag(
                      if (inspectionMode) "viewer_inspection_quick_scan_button"
                      else "viewer_review_continue_scan_button"
                    ),
              ) {
                Icon(Icons.Outlined.PhotoCamera, contentDescription = null, modifier = Modifier.size(AnsIconSize.md))
                Spacer(Modifier.width(6.dp))
                Text(
                  text =
                    stringResource(
                      if (inspectionMode) R.string.inspection_quick_scan_continue
                      else R.string.continue_scan_button
                    ),
                  maxLines = 1,
                )
              }
              if (showReviewBatchBar) {
                Button(
                  onClick = onSaveLibraryClick,
                  modifier =
                    Modifier.weight(1f)
                      .height(if (inspectionMode) AnsButtonHeight.inspection else AnsButtonHeight.compact)
                      .testTag("viewer_review_done_button"),
                ) {
                  Icon(Icons.Outlined.Check, contentDescription = null, modifier = Modifier.size(AnsIconSize.sm))
                  Spacer(Modifier.width(6.dp))
                  Text(stringResource(R.string.review_done_button), maxLines = 1)
                }
              }
            }
          }

          HorizontalDivider(color = Color.White.copy(alpha = 0.1f))

          // Point 7: Fixed 5-item bottom action bar: «فلتر», «OCR», «تصدير», «ملاحظة», «المزيد»
          val toolbarMinHeight = if (inspectionMode) AnsButtonHeight.inspection else AnsButtonHeight.compact
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .padding(horizontal = AnsSpacing.xxs, vertical = 6.dp)
                .testTag("viewer_bottom_action_bar"),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            BottomToolbarItem(
              icon = { Icon(Icons.Outlined.Tune, contentDescription = null, modifier = Modifier.size(AnsIconSize.md)) },
              label = stringResource(R.string.viewer_bar_filter),
              enabled = currentPage != null,
              active = showEditPanel,
              onClick = { showEditPanel = !showEditPanel },
              tag = "viewer_bar_filter",
              modifier = Modifier.weight(1f).heightIn(min = toolbarMinHeight),
            )
            BottomToolbarItem(
              icon = { Icon(Icons.Outlined.TextSnippet, contentDescription = null, modifier = Modifier.size(AnsIconSize.md)) },
              label = stringResource(R.string.viewer_bar_ocr_short),
              enabled = currentPage != null,
              active = false,
              onClick = { onOcrClick(safeIndex) },
              tag = "viewer_bar_ocr",
              modifier = Modifier.weight(1f).heightIn(min = toolbarMinHeight),
            )
            BottomToolbarItem(
              icon = { Icon(Icons.Outlined.IosShare, contentDescription = null, modifier = Modifier.size(AnsIconSize.md)) },
              label = stringResource(R.string.viewer_bar_export),
              enabled = doc.pages.isNotEmpty(),
              active = false,
              onClick = onShareClick,
              tag = "viewer_bar_export",
              modifier = Modifier.weight(1f).heightIn(min = toolbarMinHeight),
            )
            BottomToolbarItem(
              icon = { Icon(Icons.Outlined.StickyNote2, contentDescription = null, modifier = Modifier.size(AnsIconSize.md)) },
              label = stringResource(R.string.viewer_bar_note),
              enabled = currentPage != null,
              active = currentPage?.noteAnnotation != null,
              onClick = { onPageNoteClick(safeIndex) },
              tag = "viewer_bar_note",
              modifier = Modifier.weight(1f).heightIn(min = toolbarMinHeight),
            )
            BottomToolbarItem(
              icon = { Icon(Icons.Outlined.MoreHoriz, contentDescription = null, modifier = Modifier.size(AnsIconSize.md)) },
              label = stringResource(R.string.viewer_bar_more),
              enabled = true,
              active = showMoreSheet,
              onClick = { showMoreSheet = true },
              tag = "viewer_bar_more",
              modifier = Modifier.weight(1f).heightIn(min = toolbarMinHeight),
            )
          }
        }
      }
    },
  ) { innerPadding ->
    Column(
      modifier = Modifier.fillMaxSize().padding(innerPadding).background(viewerBg),
    ) {
      // Compact tappable indicator when Inspection Mode is active
      if (inspectionMode) {
        Surface(
          onClick = onOpenSettingsFromIndicator,
          color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f),
          modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).testTag("viewer_inspection_mode_indicator"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.TouchApp,
              contentDescription = stringResource(R.string.inspection_mode_indicator_cd),
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = stringResource(R.string.inspection_mode_indicator),
              style = MaterialTheme.typography.labelLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onPrimaryContainer,
              modifier = Modifier.weight(1f),
            )
          }
        }
      }
      // Glare warning banner (warning only — never blocks)
      if (currentPage != null && currentPage.hasGlareWarning) {
        Surface(
          color = Color(0xFF3A2807),
          modifier = Modifier.fillMaxWidth().testTag("viewer_glare_warning_banner"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector = Icons.Outlined.WarningAmber,
              contentDescription = null,
              tint = Color(0xFFFBBF24),
              modifier = Modifier.size(18.dp),
            )
            Text(
              text = stringResource(R.string.glare_warning_banner),
              style = MaterialTheme.typography.labelMedium,
              color = Color(0xFFFEF3C7),
              modifier = Modifier.weight(1f),
            )
            TextButton(
              onClick = { onRetakePageClick(safeIndex) },
              modifier = Modifier.testTag("viewer_glare_retake_button"),
            ) {
              Text(
                text = stringResource(R.string.glare_retake_button),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFBBF24),
              )
            }
          }
        }
      }

      // Illumination flattening undo banner
      if (currentPage != null && currentPage.isFlattened && currentPage.hasPreFlattenBackup) {
        Surface(
          color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f),
          modifier = Modifier.fillMaxWidth().testTag("viewer_flattened_indicator"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.WbSunny,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = stringResource(R.string.flatten_page_badge),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
              )
            }
            TextButton(
              onClick = { onUndoFlattenClick(safeIndex) },
              modifier = Modifier.testTag("viewer_undo_flatten_button"),
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Outlined.Undo,
                contentDescription = null,
                modifier = Modifier.size(15.dp),
              )
              Spacer(Modifier.width(4.dp))
              Text(
                text = stringResource(R.string.restore_undo_action),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
              )
            }
          }
        }
      }

      // Auto-orientation undo banner
      if (currentPage != null && currentPage.hasAutoRotateUndo) {
        Surface(
          color = MaterialTheme.colorScheme.surfaceVariant,
          modifier = Modifier.fillMaxWidth().testTag("viewer_auto_rotate_indicator"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.ScreenRotation,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = stringResource(R.string.auto_rotate_badge),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
            TextButton(
              onClick = { onUndoAutoRotateClick(safeIndex) },
              modifier = Modifier.testTag("viewer_undo_auto_rotate_button"),
            ) {
              Icon(Icons.AutoMirrored.Outlined.Undo, contentDescription = null, modifier = Modifier.size(15.dp))
              Spacer(Modifier.width(4.dp))
              Text(
                text = stringResource(R.string.restore_undo_action),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
              )
            }
          }
        }
      }

      // Small signed status line under the viewer toolbar for signed pages
      if (currentPage != null && currentPage.isSigned) {
        Surface(
          color = MaterialTheme.colorScheme.primaryContainer,
          modifier = Modifier.fillMaxWidth().testTag("viewer_signed_indicator"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.Draw,
                contentDescription = null,
                tint = viewerAccent,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = stringResource(R.string.signature_page_signed),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
              )
            }
            if (currentPage.hasPreSignatureBackup) {
              TextButton(
                onClick = { onUndoSignatureRequest(safeIndex) },
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                modifier = Modifier.height(48.dp).testTag("viewer_undo_signature_button"),
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Outlined.Undo,
                  contentDescription = null,
                  tint = viewerAccent,
                  modifier = Modifier.size(15.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = stringResource(R.string.signature_undo_action),
                  style = MaterialTheme.typography.labelSmall,
                  color = viewerAccent,
                )
              }
            }
          }
        }
      }

      // Small date-stamped status line under the viewer toolbar
      if (currentPage != null && currentPage.isDateStamped) {
        Surface(
          color = viewerPanel,
          modifier = Modifier.fillMaxWidth().testTag("viewer_stamped_indicator"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.Schedule,
                contentDescription = null,
                tint = viewerAccent,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = stringResource(R.string.stamp_page_stamped),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = viewerText,
              )
            }
            if (currentPage.hasPreStampBackup) {
              TextButton(
                onClick = { onUndoDateStampRequest(safeIndex) },
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                modifier = Modifier.height(48.dp).testTag("viewer_undo_stamp_button"),
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Outlined.Undo,
                  contentDescription = null,
                  tint = viewerAccent,
                  modifier = Modifier.size(15.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = stringResource(R.string.stamp_undo_action),
                  style = MaterialTheme.typography.labelSmall,
                  color = viewerAccent,
                )
              }
            }
          }
        }
      }

      // Small text-stamped status line with undo button
      if (currentPage != null && currentPage.isTextStamped && currentPage.hasPreTextStampBackup) {
        Surface(
          color = viewerPanel,
          modifier = Modifier.fillMaxWidth().testTag("viewer_text_stamp_indicator"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.Approval,
                contentDescription = null,
                tint = viewerAccent,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = stringResource(R.string.stamp_lib_page_badge),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = viewerText,
              )
            }
            TextButton(
              onClick = { onUndoTextStampClick(safeIndex) },
              contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
              modifier = Modifier.height(48.dp).testTag("viewer_undo_text_stamp_button"),
            ) {
              Icon(
                imageVector = Icons.AutoMirrored.Outlined.Undo,
                contentDescription = null,
                tint = viewerAccent,
                modifier = Modifier.size(15.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = stringResource(R.string.stamp_lib_undo_action),
                style = MaterialTheme.typography.labelSmall,
                color = viewerAccent,
              )
            }
          }
        }
      }

      // Small note-on-page status line with quick edit
      if (currentPage != null && currentPage.noteAnnotation != null) {
        Surface(
          color = viewerPanel,
          modifier = Modifier.fillMaxWidth().testTag("viewer_page_note_indicator"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
              modifier = Modifier.weight(1f),
            ) {
              Icon(
                imageVector = Icons.Outlined.StickyNote2,
                contentDescription = null,
                tint = viewerAccent,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = currentPage.noteAnnotation.text,
                style = MaterialTheme.typography.labelMedium,
                color = viewerText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
              )
            }
            TextButton(
              onClick = { onPageNoteClick(safeIndex) },
              contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
              modifier = Modifier.height(48.dp).testTag("viewer_edit_page_note_button"),
            ) {
              Text(
                text = stringResource(R.string.page_note_edit_action),
                style = MaterialTheme.typography.labelSmall,
                color = viewerAccent,
              )
            }
          }
        }
      }

      // Small restore/enhance status line with undo button
      if (currentPage != null && currentPage.isRestored) {
        Surface(
          color = viewerPanel,
          modifier = Modifier.fillMaxWidth().testTag("viewer_restored_indicator"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.AutoFixHigh,
                contentDescription = null,
                tint = viewerAccent,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = stringResource(R.string.restore_page_restored),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = viewerText,
              )
            }
            if (currentPage.hasPreRestoreBackup) {
              TextButton(
                onClick = { onUndoRestoreRequest(safeIndex) },
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                modifier = Modifier.height(48.dp).testTag("viewer_undo_restore_button"),
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Outlined.Undo,
                  contentDescription = null,
                  tint = viewerAccent,
                  modifier = Modifier.size(15.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = stringResource(R.string.restore_undo_action),
                  style = MaterialTheme.typography.labelSmall,
                  color = viewerAccent,
                )
              }
            }
          }
        }
      }

      // Small smart-erased status line with undo button
      if (currentPage != null && currentPage.isSmartErased) {
        Surface(
          color = viewerPanel,
          modifier = Modifier.fillMaxWidth().testTag("viewer_erased_indicator"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
              Icon(
                imageVector = Icons.Outlined.AutoFixOff,
                contentDescription = null,
                tint = viewerAccent,
                modifier = Modifier.size(15.dp),
              )
              Text(
                text = stringResource(R.string.erase_page_erased),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = viewerText,
              )
            }
            if (currentPage.hasPreEraseBackup) {
              TextButton(
                onClick = { onUndoEraseRequest(safeIndex) },
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                modifier = Modifier.height(48.dp).testTag("viewer_undo_erase_button"),
              ) {
                Icon(
                  imageVector = Icons.AutoMirrored.Outlined.Undo,
                  contentDescription = null,
                  tint = viewerAccent,
                  modifier = Modifier.size(15.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                  text = stringResource(R.string.erase_undo_action),
                  style = MaterialTheme.typography.labelSmall,
                  color = viewerAccent,
                )
              }
            }
          }
        }
      }

      // Point 9: Light (paper white) page reading area while all app chrome stays dark
      Box(
        modifier =
          Modifier.weight(1f)
            .fillMaxWidth()
            .background(PaperWhite)
            .testTag("viewer_paper_canvas"),
        contentAlignment = Alignment.Center,
      ) {
      if (currentPage == null) {
        Column(
          modifier = Modifier.padding(32.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
        ) {
          Icon(
            imageVector = Icons.Outlined.AddPhotoAlternate,
            contentDescription = null,
            tint = viewerAccent,
            modifier = Modifier.size(56.dp),
          )
          Text(
            text = stringResource(R.string.review_no_pages_title),
            style = MaterialTheme.typography.headlineSmall,
            color = Color(0xFF1E2023),
            textAlign = TextAlign.Center,
          )
          Text(
            text = stringResource(R.string.review_no_pages_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF5F6368),
            textAlign = TextAlign.Center,
          )
          Button(onClick = onAddPagesCameraClick, modifier = Modifier.height(AnsButtonHeight.primary)) {
            Icon(Icons.Outlined.DocumentScanner, contentDescription = null)
            Spacer(modifier = Modifier.width(AnsSpacing.xs))
            Text(stringResource(R.string.add_pages_camera))
          }
          FilledTonalButton(onClick = onImportImagesClick, modifier = Modifier.height(AnsButtonHeight.primary)) {
            Icon(Icons.Outlined.PhotoLibrary, contentDescription = null)
            Spacer(modifier = Modifier.width(AnsSpacing.xs))
            Text(stringResource(R.string.import_images))
          }
        }
      } else {
        Box(
          modifier =
            Modifier.fillMaxSize()
              .clipToBounds()
              .pointerInput(showEditPanel) {
                detectTapGestures {
                  if (showEditPanel) {
                    showEditPanel = false
                  }
                }
              }
              .pointerInput(currentPage.id, currentPage.rotationDegrees) {
                detectTransformGestures { _, pan, zoom, _ ->
                  val nextScale = (scale * zoom).coerceIn(1f, 4f)
                  scale = nextScale
                  offset =
                    if (nextScale > 1f) Offset(offset.x + pan.x, offset.y + pan.y) else Offset.Zero
                }
              },
          contentAlignment = Alignment.Center,
        ) {
          Surface(
            shape = RoundedCornerShape(AnsRadius.sm),
            color = PaperSurface,
            border = BorderStroke(1.dp, PaperBorder),
            shadowElevation = 2.dp,
            modifier =
              Modifier.fillMaxSize()
                .padding(horizontal = AnsSpacing.md, vertical = AnsSpacing.sm),
          ) {
            AsyncPageThumbnail(
              file = pageFileProvider(doc.id, currentPage.fileName),
              rotationDegrees = currentPage.rotationDegrees,
              filter = currentPage.effectiveFilter(doc.filter),
              contentDescription = stringResource(R.string.page_thumbnail_desc, safeIndex + 1),
              maxDimension = 1800,
              contentScale = ContentScale.Fit,
              backgroundColor = PaperSurface,
              showLoadingSpinner = true,
              noteAnnotation = currentPage.noteAnnotation,
              modifier =
                Modifier.fillMaxSize()
                  .padding(AnsSpacing.xs)
                  .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = offset.x
                    translationY = offset.y
                  },
            )
          }

          // Page counter pill + optional ID card badge
          Row(
            modifier = Modifier.align(Alignment.TopCenter).padding(top = AnsSpacing.md),
            horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Surface(
              shape = CircleShape,
              color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
              border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
            ) {
              Text(
                text = stringResource(R.string.page_viewer_title, safeIndex + 1, doc.pageCount),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
              )
            }
            if (!currentPage.label.isNullOrBlank()) {
              Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.92f),
              ) {
                Row(
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                  Icon(Icons.Outlined.Badge, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                  Text(
                    text = currentPage.label,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
              }
            }
          }
        }
      }
      }
    }
  }

  // Add pages picker sheet (camera scan, gallery import, or PDF pages)
  if (showAddSheet) {
    val addSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = { showAddSheet = false },
      sheetState = addSheetState,
      containerColor = MaterialTheme.colorScheme.surface,
      shape = RoundedCornerShape(topStart = AnsRadius.sheetTop, topEnd = AnsRadius.sheetTop),
      properties = ModalBottomSheetProperties(shouldDismissOnBackPress = true),
    ) {
      BackHandler(onBack = { showAddSheet = false })
      Column(
        modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(bottom = 18.dp),
      ) {
        Text(
          text = stringResource(R.string.add_pages_sheet_title),
          style = MaterialTheme.typography.titleLarge,
          modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.DocumentScanner,
          title = stringResource(R.string.add_pages_camera),
          tint = MaterialTheme.colorScheme.primary,
          onClick = {
            showAddSheet = false
            onAddPagesCameraClick()
          },
          tag = "viewer_add_sheet_camera",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.PhotoLibrary,
          title = stringResource(R.string.add_pages_gallery),
          tint = MaterialTheme.colorScheme.secondary,
          onClick = {
            showAddSheet = false
            onImportImagesClick()
          },
          tag = "viewer_add_sheet_gallery",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.UploadFile,
          title = stringResource(R.string.add_pages_pdf),
          tint = MaterialTheme.colorScheme.primary,
          onClick = {
            showAddSheet = false
            onImportPdfPagesClick()
          },
          tag = "viewer_add_sheet_pdf",
        )
      }
    }
  }

  // Point 7: «المزيد» scrollable dark sheet containing every remaining viewer action
  if (showMoreSheet) {
    val moreSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
      onDismissRequest = { showMoreSheet = false },
      sheetState = moreSheetState,
      containerColor = MaterialTheme.colorScheme.surface,
      shape = RoundedCornerShape(topStart = AnsRadius.sheetTop, topEnd = AnsRadius.sheetTop),
      properties = ModalBottomSheetProperties(shouldDismissOnBackPress = true),
    ) {
      BackHandler(onBack = { showMoreSheet = false })
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
            .padding(bottom = AnsSpacing.lg)
            .testTag("viewer_more_sheet"),
      ) {
        Text(
          text = stringResource(R.string.viewer_more_sheet_title),
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
          modifier = Modifier.padding(horizontal = AnsSpacing.lg, vertical = AnsSpacing.xs),
        )

        // Core quick actions moved here from old bottom bar & overflow
        ViewerSheetActionRow(
          icon = Icons.Outlined.Add,
          title = stringResource(R.string.viewer_action_add),
          enabled = canAddMore,
          onClick = {
            showMoreSheet = false
            showAddSheet = true
          },
          tag = "viewer_more_add_pages",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.PictureAsPdf,
          title = stringResource(R.string.viewer_action_save_pdf),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onSavePdfClick()
          },
          tag = "viewer_more_save_pdf",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.Save,
          title = stringResource(R.string.save_to_library),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onSaveLibraryClick()
          },
          tag = "viewer_more_save_library",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.History,
          title = stringResource(R.string.viewer_menu_recent_actions),
          badgeText = if (undoHistory.isNotEmpty()) undoHistory.size.toString() else null,
          onClick = {
            showMoreSheet = false
            showUndoHistoryDialog = true
          },
          tag = "viewer_menu_recent_actions",
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))

        ViewerSheetActionRow(
          icon = Icons.Outlined.PhotoLibrary,
          title = stringResource(R.string.import_images),
          enabled = canAddMore,
          onClick = {
            showMoreSheet = false
            onImportImagesClick()
          },
          tag = "viewer_menu_import_images",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.UploadFile,
          title = stringResource(R.string.add_pages_pdf),
          enabled = canAddMore,
          onClick = {
            showMoreSheet = false
            onImportPdfPagesClick()
          },
          tag = "viewer_menu_import_pdf",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.RateReview,
          title = stringResource(R.string.viewer_menu_review_text),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onReviewTextClick(safeIndex)
          },
          tag = "viewer_menu_review_text",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.Translate,
          title = stringResource(R.string.tool_translate),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onTranslateClick(safeIndex)
          },
          tag = "viewer_menu_translate",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.WbSunny,
          title = stringResource(R.string.flatten_action_menu),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onFlattenIlluminationClick(safeIndex)
          },
          tag = "viewer_menu_flatten",
        )
        if (currentPage != null && currentPage.isFlattened && currentPage.hasPreFlattenBackup) {
          ViewerSheetActionRow(
            icon = Icons.AutoMirrored.Outlined.Undo,
            title = stringResource(R.string.flatten_undo_action),
            onClick = {
              showMoreSheet = false
              onUndoFlattenClick(safeIndex)
            },
            tag = "viewer_menu_undo_flatten",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.ScreenRotation,
          title = stringResource(R.string.auto_rotate_action),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onAutoFixOrientationClick(safeIndex)
          },
          tag = "viewer_menu_auto_rotate",
        )
        if (currentPage != null && currentPage.hasAutoRotateUndo) {
          ViewerSheetActionRow(
            icon = Icons.AutoMirrored.Outlined.Undo,
            title = stringResource(R.string.auto_rotate_undo_action),
            onClick = {
              showMoreSheet = false
              onUndoAutoRotateClick(safeIndex)
            },
            tag = "viewer_menu_undo_auto_rotate",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.AutoFixHigh,
          title = stringResource(R.string.tool_restore_enhance),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onRestoreEnhanceClick(safeIndex)
          },
          tag = "viewer_menu_restore_enhance",
        )
        if (currentPage != null && currentPage.isRestored && currentPage.hasPreRestoreBackup) {
          ViewerSheetActionRow(
            icon = Icons.AutoMirrored.Outlined.Undo,
            title = stringResource(R.string.restore_undo_full_action),
            onClick = {
              showMoreSheet = false
              onUndoRestoreRequest(safeIndex)
            },
            tag = "viewer_menu_undo_restore",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.Straighten,
          title = stringResource(R.string.dewarp_menu_action),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onDewarpClick(safeIndex)
          },
          tag = "viewer_menu_dewarp",
        )
        if (currentPage != null && currentPage.isDewarped && currentPage.hasPreDewarpBackup) {
          ViewerSheetActionRow(
            icon = Icons.AutoMirrored.Outlined.Undo,
            title = stringResource(R.string.dewarp_undo_action),
            onClick = {
              showMoreSheet = false
              onUndoDewarpClick(safeIndex)
            },
            tag = "viewer_menu_undo_dewarp",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.TableChart,
          title = stringResource(R.string.table_detect_menu_action),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onTableDetectClick(safeIndex)
          },
          tag = "viewer_menu_table_detect",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.AutoFixOff,
          title = stringResource(R.string.tool_smart_erase),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onSmartEraseClick(safeIndex)
          },
          tag = "viewer_menu_smart_erase",
        )
        if (currentPage != null && currentPage.isSmartErased && currentPage.hasPreEraseBackup) {
          ViewerSheetActionRow(
            icon = Icons.AutoMirrored.Outlined.Undo,
            title = stringResource(R.string.erase_undo_action),
            onClick = {
              showMoreSheet = false
              onUndoEraseRequest(safeIndex)
            },
            tag = "viewer_menu_undo_erase",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.Draw,
          title = stringResource(R.string.tool_signature),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onSignatureClick(safeIndex)
          },
          tag = "viewer_menu_signature",
        )
        if (currentPage != null && currentPage.isSigned && currentPage.hasPreSignatureBackup) {
          ViewerSheetActionRow(
            icon = Icons.AutoMirrored.Outlined.Undo,
            title = stringResource(R.string.signature_undo_action),
            onClick = {
              showMoreSheet = false
              onUndoSignatureRequest(safeIndex)
            },
            tag = "viewer_menu_undo_signature",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.Schedule,
          title = stringResource(R.string.tool_date_stamp),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onDateStampClick(safeIndex)
          },
          tag = "viewer_menu_date_stamp",
        )
        if (currentPage != null && currentPage.isDateStamped && currentPage.hasPreStampBackup) {
          ViewerSheetActionRow(
            icon = Icons.AutoMirrored.Outlined.Undo,
            title = stringResource(R.string.stamp_undo_action),
            onClick = {
              showMoreSheet = false
              onUndoDateStampRequest(safeIndex)
            },
            tag = "viewer_menu_undo_date_stamp",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.VisibilityOff,
          title = stringResource(R.string.tool_redaction),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onRedactionClick(safeIndex)
          },
          tag = "viewer_menu_redaction",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.ReceiptLong,
          title = stringResource(R.string.tool_receipt),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onReceiptClick()
          },
          tag = "viewer_menu_receipt",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.Approval,
          title = stringResource(R.string.tool_stamp_library),
          enabled = currentPage != null,
          onClick = {
            showMoreSheet = false
            onStampLibraryClick(safeIndex)
          },
          tag = "viewer_menu_stamp_library",
        )
        if (currentPage != null && currentPage.isTextStamped && currentPage.hasPreTextStampBackup) {
          ViewerSheetActionRow(
            icon = Icons.AutoMirrored.Outlined.Undo,
            title = stringResource(R.string.stamp_lib_undo_action),
            onClick = {
              showMoreSheet = false
              onUndoTextStampClick(safeIndex)
            },
            tag = "viewer_menu_undo_text_stamp",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.Compress,
          title = stringResource(R.string.compress_size_action),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onCompressToSizeClick()
          },
          tag = "viewer_menu_compress_size",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.FormatListNumbered,
          title = stringResource(R.string.overlay_action_title),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onOverlaySheetClick()
          },
          tag = "viewer_menu_overlay",
        )
        if (doc.pages.any { it.hasExportOverlay && it.hasPreOverlayBackup }) {
          ViewerSheetActionRow(
            icon = Icons.AutoMirrored.Outlined.Undo,
            title = stringResource(R.string.overlay_undo_action),
            onClick = {
              showMoreSheet = false
              onUndoOverlaysRequest()
            },
            tag = "viewer_menu_undo_overlay",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.Print,
          title = stringResource(R.string.print_action),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onPrintClick()
          },
          tag = "viewer_menu_print",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.FolderOpen,
          title = stringResource(R.string.save_as_action),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onSaveAsClick()
          },
          tag = "viewer_menu_save_as",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.ViewAgenda,
          title = stringResource(R.string.long_image_action),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onExportLongImageClick()
          },
          tag = "viewer_menu_long_image",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.Description,
          title = stringResource(R.string.export_to_word),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onExportToWordClick()
          },
          tag = "viewer_menu_word_text",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.PermMedia,
          title = stringResource(R.string.export_to_word_images),
          subtitle = stringResource(R.string.viewer_menu_word_images_desc),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onExportToWordImagesClick()
          },
          tag = "viewer_menu_word_images",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.TableChart,
          title = stringResource(R.string.export_to_excel),
          enabled = doc.pages.isNotEmpty(),
          onClick = {
            showMoreSheet = false
            onExportToExcelClick()
          },
          tag = "viewer_menu_excel",
        )
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
        ViewerSheetActionRow(
          icon = Icons.Outlined.LocalOffer,
          title = stringResource(R.string.tags_action),
          onClick = {
            showMoreSheet = false
            onTagsClick()
          },
          tag = "viewer_menu_tags",
        )
        ViewerSheetActionRow(
          icon = Icons.Outlined.Archive,
          title = stringResource(R.string.archive_action),
          enabled = !draft.isNewDocument,
          onClick = {
            showMoreSheet = false
            onArchiveClick()
          },
          tag = "viewer_menu_archive",
        )
        ViewerSheetActionRow(
          icon = if (doc.isLocked) Icons.Outlined.LockOpen else Icons.Outlined.Lock,
          title =
            stringResource(
              if (doc.isLocked) R.string.remove_lock_action else R.string.lock_document_action
            ),
          onClick = {
            showMoreSheet = false
            onLockToggleClick()
          },
          tag = "viewer_menu_lock_toggle",
        )
        if (currentPage != null) {
          HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
          ViewerSheetActionRow(
            icon = Icons.Outlined.DeleteOutline,
            title = stringResource(R.string.delete_page),
            tint = MaterialTheme.colorScheme.error,
            titleColor = MaterialTheme.colorScheme.error,
            onClick = {
              showMoreSheet = false
              onDeletePageRequest(safeIndex)
            },
            tag = "viewer_menu_delete_page",
          )
        }
        ViewerSheetActionRow(
          icon = Icons.Outlined.DeleteOutline,
          title = stringResource(R.string.delete),
          tint = MaterialTheme.colorScheme.error,
          titleColor = MaterialTheme.colorScheme.error,
          onClick = {
            showMoreSheet = false
            onDeleteDocumentRequest()
          },
          tag = "viewer_menu_delete_doc",
        )
      }
    }
  }

  // «آخر العمليات» dialog showing up to 5 reversible actions
  if (showUndoHistoryDialog) {
    AlertDialog(
      onDismissRequest = { showUndoHistoryDialog = false },
      icon = {
        Icon(
          imageVector = Icons.Outlined.History,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
        )
      },
      title = {
        Text(
          text = stringResource(R.string.undo_history_dialog_title),
          style = MaterialTheme.typography.titleLarge,
        )
      },
      text = {
        Column(
          modifier = Modifier.fillMaxWidth().testTag("viewer_undo_history_dialog"),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Text(
            text = stringResource(R.string.undo_history_dialog_subtitle),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          if (undoHistory.isEmpty()) {
            Surface(
              shape = RoundedCornerShape(14.dp),
              color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
              modifier = Modifier.fillMaxWidth().testTag("viewer_undo_history_empty"),
            ) {
              Text(
                text = stringResource(R.string.undo_history_empty),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(16.dp),
              )
            }
          } else {
            undoHistory.forEachIndexed { idx, entry ->
              Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth().testTag("viewer_undo_row_$idx"),
              ) {
                Row(
                  modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                  ) {
                    Text(
                      text = entry.labelText,
                      style = MaterialTheme.typography.bodyMedium,
                      fontWeight = FontWeight.SemiBold,
                      color = MaterialTheme.colorScheme.onSurface,
                      maxLines = 2,
                      overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                      text = ArabicUtils.formatRelativeTime(entry.createdAtMs),
                      style = MaterialTheme.typography.labelSmall,
                      color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                  }
                  TextButton(
                    onClick = {
                      showUndoHistoryDialog = false
                      onUndoActionClick(entry.id)
                    },
                    modifier = Modifier.heightIn(min = 48.dp).testTag("viewer_undo_item_$idx"),
                  ) {
                    Icon(
                      imageVector = Icons.AutoMirrored.Outlined.Undo,
                      contentDescription = null,
                      modifier = Modifier.size(16.dp),
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                      text = stringResource(R.string.undo_action),
                      fontWeight = FontWeight.Bold,
                    )
                  }
                }
              }
            }
          }
        }
      },
      confirmButton = {
        TextButton(
          onClick = { showUndoHistoryDialog = false },
          modifier = Modifier.heightIn(min = 48.dp).testTag("viewer_undo_history_close_button"),
        ) {
          Text(stringResource(R.string.close))
        }
      },
    )
  }
}

@Composable
private fun ViewerSheetActionRow(
  icon: ImageVector,
  title: String,
  subtitle: String? = null,
  badgeText: String? = null,
  enabled: Boolean = true,
  tint: Color = MaterialTheme.colorScheme.primary,
  titleColor: Color = MaterialTheme.colorScheme.onSurface,
  onClick: () -> Unit,
  tag: String,
) {
  val alpha = if (enabled) 1f else 0.4f
  Row(
    modifier =
      Modifier.fillMaxWidth()
        .heightIn(min = AnsButtonHeight.primary)
        .clickable(enabled = enabled, onClick = onClick)
        .padding(horizontal = AnsSpacing.lg, vertical = AnsSpacing.xs)
        .testTag(tag),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(AnsSpacing.sm),
  ) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = tint.copy(alpha = alpha),
      modifier = Modifier.size(AnsIconSize.md),
    )
    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(1.dp)) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AnsSpacing.xs),
      ) {
        Text(
          text = title,
          style = MaterialTheme.typography.bodyLarge,
          color = titleColor.copy(alpha = alpha),
        )
        if (!badgeText.isNullOrBlank()) {
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer,
          ) {
            Text(
              text = badgeText,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.primary,
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            )
          }
        }
      }
      if (!subtitle.isNullOrBlank()) {
        Text(
          text = subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = alpha),
        )
      }
    }
  }
}

@Composable
private fun BottomToolbarItem(
  icon: @Composable () -> Unit,
  label: String,
  enabled: Boolean,
  active: Boolean,
  onClick: () -> Unit,
  tag: String,
  modifier: Modifier = Modifier,
) {
  val color =
    when {
      !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
      active -> MaterialTheme.colorScheme.primary
      else -> MaterialTheme.colorScheme.onSurface
    }
  Surface(
    onClick = onClick,
    enabled = enabled,
    color = if (active) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
    shape = RoundedCornerShape(12.dp),
    modifier = modifier.testTag(tag),
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 4.dp, vertical = 6.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
      CompositionLocalProvider(LocalContentColor provides color) {
        Box(modifier = Modifier.size(24.dp), contentAlignment = Alignment.Center) { icon() }
      }
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = color,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Center,
      )
    }
  }
}

@Composable
private fun SmallEditControl(
  icon: @Composable () -> Unit,
  label: String,
  enabled: Boolean,
  tint: Color = Color.White,
  onClick: () -> Unit,
  tag: String,
) {
  val color = if (enabled) tint else Color.White.copy(alpha = 0.3f)
  Surface(
    onClick = onClick,
    enabled = enabled,
    color = Color.Transparent,
    shape = RoundedCornerShape(10.dp),
    modifier = Modifier.testTag(tag),
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      CompositionLocalProvider(LocalContentColor provides color) {
        Box(modifier = Modifier.size(24.dp), contentAlignment = Alignment.Center) { icon() }
      }
      Text(
        text = label,
        style = MaterialTheme.typography.labelSmall,
        color = color,
        maxLines = 1,
      )
    }
  }
}

@Composable
private fun FilterPreviewThumbnail(
  file: File,
  rotationDegrees: Int,
  filter: ScanFilter,
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  tag: String,
) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(5.dp),
    modifier =
      Modifier.width(72.dp)
        .clip(RoundedCornerShape(12.dp))
        .clickable(onClick = onClick)
        .padding(vertical = 2.dp)
        .testTag(tag),
  ) {
    Surface(
      shape = RoundedCornerShape(12.dp),
      border =
        BorderStroke(
          width = if (selected) 2.5.dp else 1.dp,
          color = if (selected) MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.25f),
        ),
      color = Color.White,
      modifier = Modifier.width(64.dp).aspectRatio(0.75f),
    ) {
      Box(modifier = Modifier.fillMaxSize()) {
        AsyncPageThumbnail(
          file = file,
          rotationDegrees = rotationDegrees,
          filter = filter,
          contentDescription = label,
          maxDimension = 200,
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize(),
        )
        if (selected) {
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.TopEnd).padding(4.dp).size(18.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Outlined.Check,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(12.dp),
              )
            }
          }
        }
      }
    }
    Text(
      text = label,
      style = MaterialTheme.typography.labelSmall,
      fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
      color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      textAlign = TextAlign.Center,
    )
  }
}

