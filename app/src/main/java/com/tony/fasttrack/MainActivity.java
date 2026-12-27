package com.tony.fasttrack;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;

import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;

import java.util.Collections;

/**
 * Opens the Fast-Track tracker on claude.ai in a Chrome Custom Tab.
 * The tab shares Chrome's sign-in, so the tracker stays synced with Claude,
 * and every new version of the tracker shows up the next time the app opens.
 */
public class MainActivity extends Activity {

    private static final Uri TRACKER = Uri.parse("https://claude.ai/artifact/FnBzmrvTRbQnYypt7xH4V3");
    private static final int DARK = 0xFF121719;

    private boolean launched;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (state != null) launched = state.getBoolean("launched");
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (launched) {
            // Back from the tracker: close the app instead of showing a blank screen.
            finish();
            return;
        }
        launched = true;

        CustomTabColorSchemeParams colors = new CustomTabColorSchemeParams.Builder()
                .setToolbarColor(DARK)
                .setNavigationBarColor(DARK)
                .build();
        CustomTabsIntent tab = new CustomTabsIntent.Builder()
                .setDefaultColorSchemeParams(colors)
                .setShowTitle(true)
                .setUrlBarHidingEnabled(true)
                .setShareState(CustomTabsIntent.SHARE_STATE_OFF)
                .build();

        // Prefer Chrome, where you're signed in to Claude; fall back to the default browser.
        String pkg = CustomTabsClient.getPackageName(this, Collections.singletonList("com.android.chrome"), true);
        if (pkg == null) pkg = CustomTabsClient.getPackageName(this, null);
        if (pkg != null) tab.intent.setPackage(pkg);

        tab.launchUrl(this, TRACKER);
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        out.putBoolean("launched", launched);
    }
}
