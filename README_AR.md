# Chess Coach — Stockfish Android prototype

This project runs the official Stockfish UCI engine locally on Android (ARM64 universal build).
The GitHub Actions workflow downloads the official Stockfish release binary and packages it into the APK.

## Build without a computer
1. Upload this project to a GitHub repository from your phone browser.
2. Open the repository's Actions tab.
3. Run **Build Chess Coach APK**.
4. Download the `ChessCoach-debug-apk` artifact and extract `app-debug.apk`.

## Current capabilities
- Actual Stockfish UCI engine process on Android.
- FEN position analysis with adjustable search depth.
- Best move / principal variation / evaluation lines printed as UCI output.

## Not implemented yet
- PGN import and per-move classification (Good, Excellent, Mistake, etc.).
- Automatic screenshot/board recognition.
- Overlay arrows.
- Live move suggestions during an active game. This app is intended for study and post-game analysis.

## Stockfish license
Stockfish is GPLv3. This project downloads the official Android binary at build time. When distributing a built APK, include the corresponding Stockfish source and GPLv3 license/attribution required by the license. Official source: https://github.com/official-stockfish/Stockfish
Official downloads: https://stockfishchess.org/download/
