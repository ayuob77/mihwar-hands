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
