# Mausam Android app (built by GitHub Actions)

Trusted Web Activity wrapper for https://aviraj25-mausam.github.io/ plus a home-screen weather widget.

## Get the app
1. GitHub repo -> **Actions** tab -> **Build Android app** -> **Run workflow**.
2. When it turns green, open the run and download **mausam-android** (zip) at the bottom.
   - `app-debug.apk`  : install on your phone to test.
   - `app-release.aab`: upload to Play Store (only properly signed if you added the secrets below).

## Play Store signing (use your SAME key as before)
`.well-known/assetlinks.json` lists the fingerprint of your existing key, so the Play Store build
must be signed with that key. Add 4 repo secrets (Settings -> Secrets and variables -> Actions):
- KEYSTORE_BASE64 : your .keystore/.jks file converted with `base64 -w0 yourkey.keystore`
- KEYSTORE_PASSWORD, KEY_ALIAS, KEY_PASSWORD
Without them the release files are unsigned and the full-screen (no address bar) mode won't verify.
