package com.example.ui.theme

import androidx.compose.ui.unit.dp

/**
 * Unified sizing, spacing, radius, and icon scale tokens shared across Ans Scan screens
 * so buttons, cards, sheets, and single-line icons feel like one cohesive app.
 */
object AnsSpacing {
  val xxs = 4.dp
  val xs = 8.dp
  val sm = 12.dp
  val md = 16.dp
  val lg = 20.dp
  val xl = 24.dp
  val screenHorizontal = 16.dp
  val sectionGap = 16.dp
  val cardPadding = 14.dp
}

object AnsButtonHeight {
  /** Standard interactive minimum (accessibility-safe 48dp). */
  val compact = 48.dp

  /** Primary CTA button height across screens and sheets. */
  val primary = 52.dp

  /** Larger one-handed inspection mode CTA height. */
  val inspection = 58.dp
}

object AnsIconSize {
  val sm = 18.dp
  val md = 22.dp
  val lg = 24.dp
  val tileBadge = 42.dp
}

object AnsRadius {
  val sm = 10.dp
  val md = 14.dp
  val lg = 18.dp
  val xl = 22.dp
  val sheetTop = 24.dp
}
