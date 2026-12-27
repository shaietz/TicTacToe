# Tic Tac Toe

Android app for two players on one phone. The spec is SPEC.md.
Read it before you write code. Build only what it describes.

## Stack
- Kotlin, Jetpack Compose, Material 3. One module: app. One Activity. Min SDK 33.
- Versions only in `gradle/libs.versions.toml`.

## Commands
- Build: `./gradlew assembleDebug`
- Unit tests: `./gradlew testDebugUnitTest`
- If Java isn't found: `export JAVA_HOME=~/android-studio/jbr`

## Layout (under `com.tictactoe`)
- `game/`: the logic and the game screen. `ui/theme/`: colours, type, shapes, spacing.
- `ui/preview/ThemePreviews.kt`: one annotation for light, dark, Hebrew, 200% font, 320 dp phone, tablet.

## Kotlin rules
- No `!!` or `lateinit`. Handle the null or change the type.
- Models are data classes or enums. Closed sets of states are sealed; `when` covers every case, no `else`.
- `val` and `List`, never a mutable list in state and never a global `var`. Replace a value, don't mutate it.
- Game logic is pure functions with no Android or Compose imports.
- Plain code over clever code: no chains of `let`/`run`/`also`. Names say what a thing is.
- A short KDoc on each public function or type: what it does, and why if that isn't obvious.

## State rules
- Store only the board, a list of 9 cells, in `rememberSaveable`. Calculate the turn and the result from it.
- One owner per state: the lowest common parent. Other composables take values in and lambdas out.
- No `mutableStateOf` without `remember`. No side effects in a composable body.

## UI rules
- Colours, type and shapes from `MaterialTheme`, gaps from `MaterialTheme.spacing`. No dynamic colour.
- Every string in `values/strings.xml`, with Hebrew in `values-iw/strings.xml`. Not `values-he`: Android shows English.
- Small components, each with `modifier: Modifier = Modifier` and a private `@ThemePreviews` preview.
- Modifier order: size, `clickable`, then inner padding. Touch targets at least 48 dp.
- No fixed height or width on text. `start`/`end`, never `left`/`right`.
- Anything you can tap has text or a `contentDescription`, from a string resource.

## Test rules
- JUnit 4, in `app/src/test/`. Test names say the behaviour: `takenCellIgnoresTheMove`.
- Write the tests first; we read every assert before the logic is written. Never weaken a test to make it pass.

## Never
- XML layouts, Fragments, AppCompat, Material 2
- hard-coded versions, strings or colours
- anything not in SPEC.md: features, libraries, permissions
- technology in SPEC.md; it belongs in this file
- secrets or `local.properties` in git; commits or pushes nobody asked for
- invented `REVIEW_LOG.md` entries

## Done means
- it builds, the unit tests pass, and you ran it
- no lint warning (`./gradlew lintDebug`) is dismissed without testing it
- UI changes were checked at 200% font on a small screen, in portrait and landscape
- you listed every file you changed and explained the code

## When unsure
Ask. Do not guess.
