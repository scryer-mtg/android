// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.conventionalCommits)
    alias(libs.plugins.spotless)
}

spotless {
    ratchetFrom("origin/main")

    format("misc") {
        target("*.md", ".gitignore")

        trimTrailingWhitespace()
        leadingTabsToSpaces()
        endWithNewline()
        encoding("utf-8")
    }

    kotlin {
        ktfmt("0.56").kotlinlangStyle().configure {
            target("**/*.kt")
            it.setRemoveUnusedImports(true)
            it.setManageTrailingCommas(true)
        }
    }
}

tasks.register("addGitHooks") {
    group = "verification"
    copy {
        from(".hooks/")
        into(".git/hooks/")
    }
}

tasks.getByPath(":app:preBuild").dependsOn(tasks.getByName("addGitHooks"))
