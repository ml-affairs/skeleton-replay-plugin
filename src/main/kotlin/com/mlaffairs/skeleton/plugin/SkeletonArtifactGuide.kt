package com.mlaffairs.skeleton.plugin

data class SkeletonArtifactGuideItem(
    val label: String,
    val purpose: String,
)

object SkeletonArtifactGuide {
    val items: List<SkeletonArtifactGuideItem> = listOf(
        SkeletonArtifactGuideItem(
            "report.html",
            "Interactive replay for humans. Use this first when you want to inspect the run visually.",
        ),
        SkeletonArtifactGuideItem(
            "workflow.md",
            "Compact run narrative for humans and LLMs. Useful when asking an assistant to reason about the scenario.",
        ),
        SkeletonArtifactGuideItem(
            "snapshot.json",
            "Derived graph data, architecture views, role hints, quality inputs, and report summaries.",
        ),
        SkeletonArtifactGuideItem(
            "trace.jsonl",
            "Raw ordered call and return evidence. Use it when you need audit-level detail or to rebuild projections.",
        ),
        SkeletonArtifactGuideItem(
            "quality.json",
            "Machine-readable architecture quality signals for tooling and automation.",
        ),
        SkeletonArtifactGuideItem(
            "architecture_quality.md",
            "Human-readable quality notes summarizing risks, boundaries, and coupling signals.",
        ),
        SkeletonArtifactGuideItem(
            "session.json",
            "Stable manifest that lets IDEs and automation find the generated files and target metadata.",
        ),
    )
}
