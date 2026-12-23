package org.fossify.commons.models

data class ExtraBlockedNumberSection(
    val id: String,
    val title: String,
    val description: String,
    val emptyText: String,
    val addLabel: String? = null,
    val entries: List<ExtraBlockedNumberEntry> = emptyList(),
)

data class ExtraBlockedNumberEntry(
    val id: Long,
    val title: String,
    val number: String,
    val supportingText: String,
)
