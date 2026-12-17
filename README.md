# Mihwar Hands — يد مِحور

![logo](assets/logo.svg)

**Talk in Arabic or English. It clicks — on Windows and Android.**


Open-source voice + screen agent for **Windows and Android**: talk or type, it sees the screen and clicks/types for you — safely.

Forked from [Freefall](https://github.com/walidboulanouar/freefall) under the MIT License, with license and attribution preserved (see `LICENSE` and `NOTICE`). Mihwar Hands is an independent Mihwar Labs project, not affiliated with or named Freefall. Arabic docs: [README.ar.md](README.ar.md). Upstream docs kept in `docs/UPSTREAM-README.md`.

## Safety first
- **Dry-run by default** — shows where it would click, executes nothing.
- Explicit confirmation before send / delete / pay / password actions.
- Password fields are never read. Instant stop. Local audit log.
- No internet exposure: loopback or private network with token only.

## Models & MCP
OpenAI, Anthropic, Gemini, OpenRouter, DeepSeek, or local Ollama/LM Studio — with your own key.
MCP server (`freefall mcp` engine) lets Claude Code, Codex, Cursor and other MCP clients drive it through the same safety gate.

## Status
- Windows: Rust preview client in `clients/windows` (screen capture, UI Automation, click/type, double-Esc stop).
- Android: new client in `android/` (AccessibilityService + floating stop button), in development.
- iOS: controlling other apps is not possible; not promised.

## Install (step by step)

> Honest status: Windows is a source preview, Android is in development. No ready installer yet; real-device testing is not complete. Arabic guide: [README.ar.md](README.ar.md).

### Windows
1. Install Python 3.11+, Rust (rustup.rs), and Git.
2. Clone to a short path: `git clone https://github.com/ayuob77/mihwar-hands C:\mh` then `cd C:\mh`
3. Brain: `pip install -e .` then `freefall serve`
4. Client: `cd clients && cargo build -p freefall-windows --release`
5. Safe first run (dry-run, clicks nothing): `freefall-windows --text "open notepad"`
6. Stop instantly: press Esc twice. Your model key stays on your machine.

### Android
1. Install Android Studio, open `android/`.
2. Build APK (Build > Build APK(s)), install on your phone (Android 8+).
3. Enable Accessibility: Settings > Accessibility > Mihwar Hands.
4. Approve screen capture per session only; floating stop stays visible.
5. Always start in dry-run; confirm send/delete/pay only after reading the prompt.
