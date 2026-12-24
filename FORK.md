# BitChord-Android fork notes

Fork of [kushagrasinghx/BitChord](https://github.com/kushagrasinghx/BitChord)
(official Kotlin Android BitChord), kept as a small patch stack:

- **ListenBrainz client label** (Settings → Account & scrobbling): configurable,
  default `BitChord`, presets `BitChord` / `BitChord Fork` / `BitChord Karaoke`
  plus custom text. Sent as both `media_player` and `submission_client` for
  playing-now, finished listens and retry-queue submissions.
- **No presence ping**: Android does not install the open-app presence counter.
- **No upstream updater**: update polling is disabled so official builds are
  never offered over this fork. Updates come from this repo's CI artifacts.
- Karaoke stays beta-gated and session-only (battery); no persistent sing mode
  or transpose in this fork yet.
- CI builds the **dev flavour** (`com.dev.bitchord`, "BitChord Dev") debug APK
  with no upstream secrets, so it installs beside official BitChord. Debug
  signing means a later CI build may need an uninstall first if the CI debug
  key changes.
- `.github/workflows/fork-sync.yml` merges upstream weekly (enable scheduled
  workflows in the Actions tab — forks have them off by default), builds only
  when upstream actually moved, and fails without touching `main` on conflict.
