package com.mlaffairs.skeleton.plugin

import kotlin.test.Test
import kotlin.test.assertTrue

class SkeletonArtifactGuideTest {
    @Test
    fun explainsHowEachSkeletonArtifactCanBeUsed() {
        val guide = SkeletonArtifactGuide.items.associateBy { it.label }

        assertTrue(guide.getValue("report.html").purpose.contains("Interactive replay"))
        assertTrue(guide.getValue("workflow.md").purpose.contains("LLMs"))
        assertTrue(guide.getValue("snapshot.json").purpose.contains("architecture views"))
        assertTrue(guide.getValue("trace.jsonl").purpose.contains("Raw ordered call and return evidence"))
        assertTrue(guide.getValue("quality.json").purpose.contains("Machine-readable"))
        assertTrue(guide.getValue("architecture_quality.md").purpose.contains("Human-readable"))
        assertTrue(guide.getValue("session.json").purpose.contains("Stable manifest"))
    }
}
