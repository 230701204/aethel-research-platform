package com.example.ilmi.data

import com.google.firebase.firestore.PropertyName

data class ResearchPaper(
    val id: String = "",
    val title: String = "",
    val subtitle: String = "",
    val author: String = "",
    val authorRole: String = "",
    val themeColor: String = "#C5A059",
    val heroMedia: HeroMedia = HeroMedia(),
    val blocks: List<ResearchBlock> = emptyList(),
    val createdAt: Long = 0,
    val updatedAt: Long = 0,
    val ownerId: String? = null,
    val themeConfig: ThemeConfig? = null
)

data class HeroMedia(
    val type: String = "none", // "image" | "lottie" | "none"
    val url: String? = null
)

data class ResearchBlock(
    val id: String = "",
    val type: String = "", // "text" | "diagram" | "simulation" | "predictor" | "search-researcher" | "timestamp" | "file-embed"
    val content: String = "",
    val metadata: Map<String, Any>? = null
)

data class ThemeConfig(
    val primary: String = "#1C1917",
    val secondary: String = "#D4AF37",
    val accent: String = "#D4AF37",
    val background: String = "#F9F8F4",
    val text: String = "#1C1917"
)
