# GhostCore

Lightweight SMP utility plugin for Paper 1.21+ with built-in VitePress documentation and GitHub Actions automation.

## Features
- Built for Paper 1.21+ using modern Adventure text components
- Configurable join greeting and command responses via `config.yml`
- Automated `.jar` releases via GitHub Actions on version tags (`v*`)
- Ready-to-deploy VitePress documentation site in `/docs`

## Quick Start
1. Run `npm install` and `npm run docs:dev` to preview the documentation site locally.
2. Run `gradle build` (or `./gradlew build`) to compile the plugin JAR into `build/libs/`.
3. Drop the compiled JAR into your Paper `plugins/` folder.
