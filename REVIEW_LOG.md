# Review log

## 1 · Technology in the spec
Generated: SPEC.md with a Tech section (Kotlin, Compose, min SDK) and
           `rememberSaveable` in the State section
Why wrong: a spec says what we build, not how; lecture 1, slide 35:
           "there is no technology in this spec at all"
Found by:  we asked for a check against the course rules before moving on,
           and the draft was compared with the lecture 1 example
Fix:       rewrote SPEC.md with numbered requirements, moved the technical
           decisions to CLAUDE.md
Rule:      CLAUDE.md, Never: technology in SPEC.md

## 2 · Hebrew text shown in English
Generated: Hebrew strings in `values-he`, and advice to ignore the lint
           warning that the folder should be called `values-iw`
Why wrong: the phone was set to Hebrew and the layout was mirrored, but the
           text stayed English. The Compose libraries ship their Hebrew as
           `iw`, and Android ignored our `he` strings
Found by:  running the app in Hebrew on the emulator (SPEC.md, point 8);
           the build and the unit tests had passed
Fix:       renamed the folder to `values-iw`; every text is now in Hebrew
Rule:      CLAUDE.md, UI rules: Hebrew in `values-iw`, not `values-he`;
           Done means: no lint warning is dismissed without testing it

## 3 · X and O too big for the cell
Generated: the marks in the `displayLarge` text style
Why wrong: at 200% font on a small screen in landscape, the marks touched
           the bottom edge of the cell; at normal size they looked fine
Found by:  screenshots at 200% font on a 320 dp wide screen, in both
           orientations
Fix:       changed the style to `displayMedium` and repeated the check
Rule:      CLAUDE.md, Done means: check UI changes at 200% font on a small
           screen, in portrait and landscape

## 4 · TalkBack reads 'unlabelled' for board cells
Generated: cell code didn't contain a content description
Why wrong: game is unplayable for people using screen readers
Found by:  turning on TalkBack on the emulator and tapped an empty cell
Fix:       add a contentDescription to each cell stating its row, column and contents
Rule:      CLAUDE.md, UI rules: Anything you can tap has text or a contentDescription, from a string resource.
