# Chronicles of the Forgotten Realms — Android project

Offline-first Android WebView RPG prototype. The playable engine is `app/src/main/assets/index.html`; the panorama is bundled locally. Android narration uses the device TextToSpeech engine through a small JavaScript bridge. Browser preview uses browser speech synthesis when available.

## Build
Open this folder in Android Studio (current stable, Android Gradle Plugin 8.7.3) and let it install the matching Gradle/SDK components. Build > Build Bundle(s) / APK(s) > Build APK(s). No network permission is declared; game content and saves are local.

## Current playable systems
- Character creation: ancestry, class, background, alignment, roleplay traits, 27-point buy, standard array and 4d6-drop-lowest rolling.
- Ability modifiers, HP, armor class, equipment, class feature display.
- Branching opening chapter, d20 ability checks, simple turn-based combat, journal, party roster and local save/load.
- Offline bundled illustration and device TTS narration.

## Next milestones
- Full class spell lists, spell slots, subclass progression and rules-complete combat.
- Skill proficiency selection, saving throws, race traits, equipment choices and appearance portraits.
- Companion AI, approval arcs, inventory/equipment UI, conditions, rests, death saves, encounter balancing and planar chapters.
- Export/import saves and recorded character voice packs.

Rules note: This is an original fan-made prototype using broad d20/5e-inspired mechanics. For a distributable rules implementation, use the SRD 5.1 under its Creative Commons Attribution 4.0 terms and include the required attribution; do not copy non-SRD setting text or proprietary characters.
