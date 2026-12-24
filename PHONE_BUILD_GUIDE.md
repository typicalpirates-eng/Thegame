# Build the APK using only an Android phone

This project includes a GitHub Actions workflow that compiles the APK on GitHub's cloud runners. You do not need Android Studio or a computer.

1. In Chrome on your phone, open https://github.com and sign in or create a free account.
2. Create a new repository. Give it a name such as `chronicles-rpg`. For the simplest setup, choose **Public** (GitHub Actions minutes are available for public repositories). Do not add a README, license, or .gitignore because this project already has files.
3. Open the new repository, choose **Add file → Upload files**.
4. Extract this ZIP on your phone first, using Files by Google or another archive app. Open the extracted `chronicles_rpg` folder and upload its contents, including the hidden `.github` folder. If your file picker hides dot-folders, enable “show hidden files”. The `.github/workflows/build-apk.yml` file is essential.
5. Commit the uploaded files to the `main` branch.
6. In the repository, open **Actions**. Select **Build Chronicles Android APK**. If prompted, enable workflows. If it has not started automatically, choose **Run workflow**.
7. Wait for the workflow to finish with a green check mark. Open the completed run and find **Artifacts** at the bottom. Download `Chronicles-debug-APK`.
8. Extract the downloaded artifact ZIP. It contains `app-debug.apk`. Tap it to install. Android may ask you to allow Chrome or your file manager to install unknown apps; only enable this for the app you used to download the APK, then install.

If the build fails, open the failed workflow run and copy the first red error section. Do not share passwords, tokens, or signing keys.

The debug APK is suitable for personal testing. It is not a Play Store release-signed APK.
