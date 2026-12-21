# Use the original Windows GraalVM and MSVC setup

Powered by the technologies that drive Zayit — https://zayitapp.com/

## Actual failure and source

At ed63edd6267cdb997e4a65bc4c891775653af75b, original CI49370832622 compiled the application and passed JVM tests/coverage, Kotlin lint, website, the Linux build and the Windows ARM64 build. Windows x64 compiled the application and packaged the uber JAR, then nativeImageCompile failed before image initialization with InvalidPathException.

The pinned Nucleus setup action789704a9b63c5b2a0ff4d6e1cd85711ab2e4286b has a supported graalvm input. It defaults to false; the existing consumer did not pass it and instead ran setup-graalvm afterwards. The false branch runs Windows JBR setup, whose PATH line contains a literal byte0x08 before 'in'. It also skips the action's original MSVC setup. Both facts are visible in the full retained producer action and original Windows job log.

## Correction

In the existing CI and deployment build matrix, Windows rows using GraalVM now pass true to the same pinned action. This selects its original Liberica NIK25 and MSVC steps and skips JBR for those rows. The separate setup-graalvm step remains for Linux/macOS. This keeps their existing Xcode setup and preserves the Windows ARM64 JBR path.

Only those two consumer configurations change. Application code, dependencies, action pins, matrix rows, build/test tasks, artifact upload, release/publish triggers and permissions are unchanged. The deployment workflow has only been edited as source; it has not been dispatched and no release is performed.

## Verification

- Inverting the two substitutions per file restores both complete original workflow files byte-for-byte.
- Both workflow documents parsed with PyYAML6.0.1, retaining four CI rows and ten deployment rows. Windows x64 is GraalVM and Windows ARM64 is JBR.
- The preceding application/JVM pass applies to the identical application and dependency source. It does not qualify this new Windows process environment.
- The original CI on this candidate is the remaining execution gate. No Windows x64 packaging pass is claimed from YAML parsing.
- The previous macOS matrix job was cancelled. No macOS build acceptance is inferred.

## Preserved evidence

The original JVM and Windows logs are stored losslessly as gzip. The pinned producer action is also retained as gzip, with its exact source URI/blob/hash and original license. The raw local producer file remains retained in the owned source workspace. QUALIFICATION.json and WORKFLOW-VALIDATION.json record the exact lineage, changes and boundaries; WORKFLOW-DELTA.diff.gz contains the complete consumer change.
