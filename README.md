# GILLA Mod Menu Starter (Quest 3S)

This is a **standalone Android menu prototype**, not an injected GILLA mod.

## Build an APK with GitHub Actions
1. Create a GitHub repository and upload the contents of this folder.
2. Push the files to the `main` branch.
3. Open the repository's **Actions** tab.
4. Select **Build GILLA Menu APK** and run it, or wait for the push build.
5. Open the completed workflow run and download the `GILLA-Menu-debug-APK` artifact.
6. Extract the artifact; it contains `app-debug.apk`.
7. Install it on Quest 3S using Meta Quest Developer Hub or `adb install app-debug.apk`.

## Build locally
Open this folder in Android Studio with JDK 17, sync Gradle, then run:
`gradle assembleDebug`

Package: `com.wvrclient.gillamenu`

## Important limitations
- The current APK is a standalone fullscreen menu demo. It does not overlay or attach to GILLA.
- It does not modify, read, or control GILLA's process.
- A real in-game menu requires a documented GILLA mod/plugin API or an authorized developer build/source integration.
- The toggles currently change only local demo UI state.
