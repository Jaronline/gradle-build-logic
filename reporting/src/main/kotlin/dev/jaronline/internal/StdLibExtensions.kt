package dev.jaronline.internal

import java.util.Locale.getDefault

internal fun String.capitalized(): String = replaceFirstChar { if (it.isLowerCase()) it.titlecase(getDefault()) else it.toString() }
