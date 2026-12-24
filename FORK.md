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
- CI builds **one arm64-v8a APK**: the dev flavour's `benchmark` build type
  (release R8/resource shrinking, debug-signed, package
  `com.dev.bitchord.benchmark`, "BitChord Dev"), artifact
  `bitchord-android-fork-arm64-benchmark`, with no upstream secrets. It
  installs beside official BitChord. (The earlier dev-debug artifact bundled
  all four ABI splits of an unshrunk debug build and weighed 363 MB; the
  single shrunk arm64 APK is official-release-sized. Karaoke/Automix ONNX
  models are not packaged; the app downloads them on first use.) Debug
  signing means a later CI build may need an uninstall first if the CI debug
  key changes.
- `.github/workflows/fork-sync.yml` merges upstream weekly (enable scheduled
  workflows in the Actions tab — forks have them off by default), builds only
  when upstream actually moved, and fails without touching `main` on conflict.
