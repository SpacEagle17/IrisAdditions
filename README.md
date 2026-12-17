# <img src="https://cdn.modrinth.com/data/cached_images/35ed978665cb0469e0aa20d0c6667011358ad205.png" alt="IrisAdditions_logo" width="60" height="auto" /> &nbsp; Iris & Oculus Additions

<center>
<div style="display: flex; justify-content: center; flex-wrap: wrap; gap: 8px; text-align: center;">
    <a href="https://www.euphoriapatches.com/discord/" target="_blank">
        <img alt="Discord" src="https://img.shields.io/badge/Discord-050d18?style=for-the-badge&logo=discord&logoColor=black&labelColor=f6f6b3">
    </a>
    <a href="https://github.com/SpacEagle17/IrisAdditions" target="_blank">
        <img alt="Source" src="https://img.shields.io/badge/Source-050d18?style=for-the-badge&logo=github&logoColor=black&labelColor=f6f6b3">
    </a>
        <img alt="Iris Additions" src="https://img.shields.io/badge/Iris%20%7C%20Oculus%20%7C%20and%20derivatives-050d18?style=for-the-badge&logoColor=black&label=WORKS%20ON%3A&labelColor=050d18&color=f6f6b3">
    <a href="https://www.euphoriapatches.com/support/" target="_blank">
        <img alt="Support" src="https://img.shields.io/badge/Spaceagle17-050d18?style=for-the-badge&logo=patreon&logoColor=black&label=Support&labelColor=f6f6b3">
    </a>
</div>
<br>
</center>

A quality-of-life mod that backports newer Iris shader features and bug fixes to older Iris and Oculus versions on older Minecraft releases, while adding brand-new improvements of its own.

## 🧩 Why use this mod?
Staying on an older Minecraft version usually means being stuck on an older **Iris** or **Oculus** release, missing out on newer shader features and critical bug fixes. **Iris & Oculus Additions** bridges that gap!

A major highlight is **Realtime Shader Settings**, allowing you to change shaderpack settings instantly on shaders supporting the feature:

![Realtime Settings!](https://cdn.modrinth.com/data/qsbL3JNI/images/a607c9db7fbeaa584b9c0333edb6a6b34cf39a05.gif)

Another big one is a built-in backup for your shader settings: every screenshot **invisibly stores your active shader pack's settings**, at practically no extra file size. Drop it onto the shader pack screen to restore them, or send it to a friend to share:

![Shader Settings in Screenshots!](https://cdn.modrinth.com/data/qsbL3JNI/images/488515c0d490537ad4139de65972fbad2d22e327.gif)

And the **Distant Horizons Textures and Custom Models** backport from newer Iris, letting shaders supporting the feature show block textures on far away Distant Horizons terrain:

![Distant Horizons Textures and Models!](https://cdn.modrinth.com/data/qsbL3JNI/images/da5723f8f281211140cb17b2dc97ebbff896cd01.webp)

## Features
- **Full Feature Breakdown:** View the complete list of additions in the [<ins>features list</ins>](https://github.com/SpacEagle17/IrisAdditions/blob/main/docs/FEATURES.md).
- **No Setup Needed:** Works completely out of the box with zero configuration required.
- **Loader Compatibility:** Supports **Iris** on Fabric, NeoForge, and Quilt, as well as **Oculus** on Forge.
- **Version Support:** Compatible from Minecraft **1.20.1+** up to the latest game version
- **Modular Config:** Every backported feature and bug fix can be toggled individually in `config/irisAdditions/settings.toml` (not sure why you would, but just in case!).

> **⚠️ NOTE:** This mod requires either **Iris** or **Oculus** to be installed as a hard dependency. It will not function without one of them present.


## Bug Fixes
All backported Iris and Oculus bug fixes can be found in the [<ins>bug fix list</ins>](https://github.com/SpacEagle17/IrisAdditions/blob/main/docs/FIXES.md).

## For Shader Devs
- **Shader Defines:** All added defines can be found in the [<ins>define list</ins>](https://github.com/SpacEagle17/IrisAdditions/blob/main/docs/DEFINES.md).
- **Backported Uniforms:** All backported shader uniforms can be found in the [<ins>uniform list</ins>](https://github.com/SpacEagle17/IrisAdditions/blob/main/docs/UNIFORMS.md).
- **Entity IDs:** All added hardcoded entity IDs, such as `minecraft:dragon_death_rays`, can be found in the [<ins>entity ID list</ins>](https://github.com/SpacEagle17/IrisAdditions/blob/main/docs/ENTITY_IDS.md).
- **Shader Programs:** All backported programs, such as `gbuffers_lightning`, can be found in the [<ins>program list</ins>](https://github.com/SpacEagle17/IrisAdditions/blob/main/docs/PROGRAMS.md).
- **Expanded Limits:** With **Iris & Oculus Additions** installed (`IS_IRIS_ADDITIONS`, see [<ins>defines</ins>](https://github.com/SpacEagle17/IrisAdditions/blob/main/docs/DEFINES.md)), older Iris and Oculus versions also support up to **32 colortex's** and **SSBOs up to 12**, matching modern Iris capabilities.

## Links
* **Support SpacEagle17 on [<ins>Patreon or Kofi</ins>](https://www.euphoriapatches.com/support/)**
* **Contact:** **https://euphoriapatches.com/contact**
* **Discord:** **https://www.euphoriapatches.com/discord**
* **Source code** of Iris & Oculus Additions on **[GitHub](https://github.com/SpacEagle17/IrisAdditions)**

## Sponsored by Ember Host
Looking for an affordable and reliable Minecraft server host? Ember Host offers incredible value and top-tier support!

Click the banner or use code **[EUPHORIA](https://www.euphoriapatches.com/ember-referral)** at checkout for **10%** off your first purchase. Plus, **70%** of your purchase supports Iris & Oculus Additions!

<a href="https://www.euphoriapatches.com/ember-referral"><img src="https://www.euphoriapatches.com/assets/img/other/ember_host_ep.png" alt="Ember Host Banner"></a>

## For Developers

One source folder builds every version and loader using [Stonecutter](https://stonecutter.kikugie.dev/).

<details>
<summary>Click to expand for more details</summary>

This is mostly so I can remember XD

### Building
```bash
./gradlew                              # builds and tests everything into build/libs/
./gradlew ":1.21.11-fabric:build"      # builds a single version
./gradlew ":1.21.11-fabric:runClient"  # starts the game with Iris
./gradlew checkIrisUpdates             # fails if there are newer Iris or Oculus dependencies
```

### Layout
- `core/` plain Java with most of the logic, no Minecraft, Iris or loader imports
- `mixin/` hooks into Iris
- `uniforms/` backported shader uniforms
- `entityids/` backported hardcoded entity IDs
- `programs/` backported shader programs
- `fixes/` fix stuff, yes obvious XD
- `loader/` Fabric, Forge and NeoForge code
- `versions/` dependencies of each build
- `docs/` lists of the features, fixes, defines, uniforms, entity IDs and programs

### Version specific code
Stonecutter switches code per version or loader with comments, so it can look weird:
```java
//? if >=1.21.9 {
newCall();
//?} else {
/*oldCall();
*///?}
```
`src/` is committed as `26.4.1-fabric`, so run `Reset active project` before committing. Or just install the IntelliJ Stonecutter plugin lol, makes it much simpler

### Adding a feature or fix
1. Declare it in `Features.java` or `Fixes.java`, the existing entries show the options
2. Put its mixins in `mixin/features/<id>/` or `mixin/fixes/<id>/` and list them in `iris_additions.mixins.json` (version specific ones in `VersionedMixins.java`)
3. Document it in `docs/FEATURES.md` or `docs/FIXES.md`, and shader defines in `docs/DEFINES.md`

### Adding a uniform
Add it to a class in `uniforms/`, register that in `ShaderUniforms.java` and document it in `docs/UNIFORMS.md`. The define comes by itself

### Adding an entity ID
Add it to `entityids/ShaderEntityIds.java` with the versions which need it, hook where it is drawn in `mixin/features/entityIdBackports/` and document it in `docs/ENTITY_IDS.md`

### Adding a Minecraft version
Add it to `settings.gradle.kts` and `stonecutter.properties.toml`, copy a close folder in `versions/`, then run `./gradlew buildAll` to see what breaks

</details>
