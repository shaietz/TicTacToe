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
