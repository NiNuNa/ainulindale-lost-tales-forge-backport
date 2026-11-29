<div align="center">

<img src=".github/header.png" alt="Ainulindalë: Lost Tales">

# Ainulindalë: Lost Tales

<a href="https://discord.com/invite/usgvW2t6qY"><img src="https://img.shields.io/badge/Discord-join-5865F2?style=flat&logo=discord&logoColor=ffffff&labelColor=2d1e2f" alt="Discord"></a>
<a href="https://github.com/NiNuNa/ainulindale-lost-tales-forge-backport"><img src="https://img.shields.io/github/stars/NiNuNa/ainulindale-lost-tales-forge-backport?style=flat&labelColor=2d1e2f&color=8a6fa8" alt="Stars"></a>
<img src="https://img.shields.io/badge/Minecraft-1.7.10-6b8f3a?style=flat&labelColor=2d1e2f" alt="Minecraft 1.7.10">
<img src="https://img.shields.io/badge/Forge-10.13.4.1614-c86432?style=flat&labelColor=2d1e2f" alt="Forge 10.13.4.1614">
<img src="https://img.shields.io/badge/requires-LOTR%20Legacy%20v36.15-c8a04a?style=flat&labelColor=2d1e2f" alt="Requires LOTR Legacy v36.15">
<img src="https://img.shields.io/badge/version-0.1.3-8a6fa8?style=flat&labelColor=2d1e2f" alt="Version 0.1.3">

</div>

An add-on for **The Lord of the Rings Mod: Legacy** on Minecraft 1.7.10.

Lost Tales is built for roleplay servers. It adds characters you create and play as,
fellowships, quests, a chat system with channels, map and HUD tools, an accessory slot,
a third-person camera, and some Middle-earth content of its own.

Still in development. Features and behaviour can change between releases.

## Requirements

- Minecraft 1.7.10
- Forge 10.13.4.1614
- LOTR Mod: Legacy, Update v36.15 (the coremod is tied to this version)
- GeckoLib 3.0.40 or newer

Both LOTR and GeckoLib are hard dependencies. The game will not start without them.

## Building

- **Java 8.** Gradle 4.6 and ForgeGradle 1.2 do not run on a newer JDK, so point `JAVA_HOME`
  at a JDK 8 before calling the wrapper.
- **Two jars in `libs/`**, which the build reads from there:
  - `LOTRMod v36.15-deobf.jar`, a deobfuscated build of LOTR Legacy Update v36.15;
  - `geckolib-unofficial-1.7.10-1.0.4-deobf.jar`, a deobfuscated build of GeckoLib.

  They belong to their authors. `libs/` is ignored by git, and neither jar is ever committed
  or redistributed with this mod.
- **Gradle tasks**, through the wrapper (`gradlew` or `gradlew.bat`):
  - `setupDecompWorkspace` once, to prepare the Forge dev environment;
  - `build` for the mod's jar in `build/libs/`, `assemble` for the jar alone, `test` for the
    unit tests;
  - `runClient` and `runServer` to play from the sources, in `eclipse/` (the server needs its
    EULA accepted there). `-PrunArgs="--username <name>"` picks the account.
- **The coremod in a dev run.** A classes directory has no jar manifest, so the coremod loads
  only with `-Dfml.coreMods.load=com.ninuna.losttales.core.LostTalesCorePlugin`. The Gradle run
  tasks add it; a run configuration of your own needs it as a JVM argument.

## Continuous integration

`.github/workflows/build.yml` builds the mod on Java 8 and runs the unit tests on every push
to `main`, every pull request, and on demand from the Actions tab. It runs `setupDecompWorkspace`
(the decompiled workspace the dev setup uses, kept in the Actions cache) and then `build`, writes a
short test summary on the run's page, and keeps the test report (on failure) or the mod jar (on
success) for 14 days.

After the tests it starts the mod on a dedicated server and stops it again
(`.github/scripts/server-start-check.py`): ForgeGradle's `runServer` with LOTR and GeckoLib, a new
world and default configs, with `eula=true` written for it as a 1.7.10 server needs. The run fails
if the server crashes, does not finish loading within 15 minutes, does not stop and save the world
after `stop`, or logs a warning or an error from Lost Tales. The run's page lists the Lost Tales
patches that applied, and a failed start keeps the server logs for 14 days. A server start says
nothing about the client: screens, drawing and the client patches still need a game client.

The two jars in `libs/` come from a private repository, read with a deploy key, so they are
never committed here, cached, or uploaded. One-time setup:

1. Create a **private** repository, `NiNuNa/losttales-build-libs` by default (another name goes
   in a repository variable `LIBS_REPOSITORY`, as `owner/name`).
2. Put the two jars at its root and push them with git. GitHub's browser upload stops at 25 MB.
3. Make a key pair with `ssh-keygen -t ed25519 -C losttales-ci -f losttales-ci-key`, pressing
   Enter at both passphrase prompts (Actions cannot type a passphrase).
4. In the libraries repository, under **Settings → Deploy keys**, add `losttales-ci-key.pub`
   and leave write access off.
5. In this repository, under **Settings → Secrets and variables → Actions**, add a secret
   `LIBS_SSH_KEY` holding the whole of `losttales-ci-key`. Then delete both key files.

Pull requests from forks cannot read the secret, so their runs skip the build with a warning.

## Notes

The mod ships a coremod, so a few classes are patched at load time rather than through
Forge events. That ties it fairly closely to the LOTR version it was built against.

Current version: 0.1.3
