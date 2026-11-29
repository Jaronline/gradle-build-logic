package dev.jaronline.internal

import java.util.Locale.getDefault

internal fun String.capitalized(): String = replaceFirstChar { if (it.isLowerCase()) it.titlecase(getDefault()) else it.toString() }

internal fun Array<out String>.joinToString(
	separator: String,
	lastSeparator: String,
	prefix: String,
): String =
	if (size > 1) {
		dropLast(1).joinToString(separator, prefix = prefix) + lastSeparator + last()
	} else {
		singleOrNull()?.let { "$prefix$it" } ?: ""
	}
