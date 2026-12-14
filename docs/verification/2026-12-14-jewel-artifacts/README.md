# Restore published Jewel coordinates for the existing desktop build

Powered by the technologies that drive Zayit — https://zayitapp.com/

## Problem and source change

The unchanged master catalog c3bcbc521bfdafce36a5dd8bda51e876d5e7ba76 asks for Jewel 0.37.0-262.4852.74 and IntelliJ platform icons 262.4852.74. Four original CI jobs at website-only head398c8445 failed during dependency resolution before application compilation or JVM test execution. Their complete logs are preserved as lossless gzip files; BASELINE-CI.json records raw lengths and SHA-256 values. The website job and Kotlin lint passed.

This candidate changes exactly two version values to the officially published Jewel0.37.0-261.26222.65/icons261.26222.65 pair. Kotlin2.3.21, Compose Multiplatform1.10.3, the Gradle wrapper, JDK25 selection, Nucleus, repositories, source files and original workflows are unchanged. No repository bypass, dependency substitution, plugin approval or test weakening is added.

The official Jewel0.37 release notes identify this version and Compose1.10.0. A newer Jewel line would cross the Compose1.10 binary-compatibility boundary; this correction stays within the existing Jewel0.37 line. A different published Jewel262.4852.51 candidate had no matching icons POM in the original official repositories, so it is not used.

## Actual verification

ARTIFACT-VALIDATION.json records seven successful POM GETs and seven successful artifact JAR HEADs, including resolved URL, exact group/artifact/version identity, dependency metadata, hashes and sizes. The full seven POMs are retained. The Jewel POMs refer consistently to the same Jewel version; the platform icons match its IntelliJ build.

The entire prior catalog is recovered byte-for-byte by inverting the two value substitutions. Noam independently reviewed the original catalog, the inverse comparison and all seven stored POM hashes and dependency identities.

This verifies published coordinates and artifact availability. It does not establish Gradle graph resolution, Nucleus/Jewel API compatibility, JVM tests, desktop packaging or UI acceptance. Those remain the original CI gates for this candidate. The GCP work host has no Java on PATH and its measured available memory is below the combined original4GiB Gradle plus4GiB Kotlin JVM maxima, so no misleading reduced-scope Gradle pass is reported.

## Preserved setup attempt

The first preparation attempt stopped before product edits because the new no-checkout worktree had an empty index. The retry first verified its exact owned branch/base, an empty tracked index, and only its .git pointer and .storage-pin; git read-tree -m -u HEAD then materialized the original tree. Product edits and artifact checks completed in job_6ad40ae23eb8 at2026-12-14T19:11:24–19:11:26UTC. The earlier failure is setup evidence, not a product-test failure.

## Primary source

https://github.com/JetBrains/intellij-community/blob/master/platform/jewel/RELEASE%20NOTES.md

Candidate remains on a separate development branch and PR targeting master. The website dependency PR and this desktop catalog correction have independent review and validation histories.
