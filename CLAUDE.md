# Tic Tac Toe

Android app for two players on one phone. The spec is SPEC.md.
Read it before you write code. Build only what it describes.

## Stack
- Kotlin, Jetpack Compose, Material 3. One module: app. Min SDK 33.
- Versions only in `gradle/libs.versions.toml`.

## Commands
- Build: `./gradlew assembleDebug`
- Unit tests: `./gradlew testDebugUnitTest`
- If Java isn't found: `export JAVA_HOME=~/android-studio/jbr`

## Logic and state rules
- Game logic: pure functions, no Android or Compose imports, with unit tests.
- Models are data classes or enums; closed sets of states are sealed types.
- Store only the board, an immutable list of 9 cells, in `rememberSaveable`.
  Calculate the turn and the result from it. Replace the list, don't mutate it.
- State is owned by the lowest common parent. Other composables are stateless:
  values in, lambdas out.
- No side effects in a composable body.

## UI rules
- Colours, type and shapes from `MaterialTheme` only. No dynamic colour.
- Every string in `strings.xml`, with Hebrew in `values-he`.
- No fixed height on text. Touch targets at least 48 dp.
- Size, `clickable`, then padding.
- Previews: light, dark, Hebrew, 200% font, small phone, tablet.

## Never
- XML layouts, Fragments, AppCompat, Material 2
- `!!`
- hard-coded versions, strings or colours
- anything not in SPEC.md: features, libraries, permissions
- technology in SPEC.md; it belongs in this file
- secrets or `local.properties` in git
- commit or push without being asked
- invented `REVIEW_LOG.md` entries

## Done means
- it builds, the unit tests pass, and you ran it
- you listed every file you changed and explained the code

## When unsure
Ask. Do not guess.
