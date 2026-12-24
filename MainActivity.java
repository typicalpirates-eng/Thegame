package com.chronicles.forgottenrealms;

import android.app.Activity;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebSettings;
import java.util.Locale;

public class MainActivity extends Activity {
    private WebView web; private TextToSpeech tts;
    @Override public void onCreate(Bundle state) { super.onCreate(state);
        tts = new TextToSpeech(this, status -> { if (status == TextToSpeech.SUCCESS) tts.setLanguage(Locale.getDefault()); });
        web = new WebView(this); WebSettings s = web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true); s.setAllowContentAccess(false); s.setDatabaseEnabled(true);
        web.setWebChromeClient(new WebChromeClient()); web.addJavascriptInterface(new VoiceBridge(), "AndroidVoice"); setContentView(web); web.loadUrl("file:///android_asset/index.html");
    }
    private class VoiceBridge { @JavascriptInterface public void speak(String text) { runOnUiThread(() -> { if (tts != null) { tts.stop(); tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "chronicles-narration"); } }); } @JavascriptInterface public void stop() { runOnUiThread(() -> { if (tts != null) tts.stop(); }); } }
    @Override public void onBackPressed() { if (web != null && web.canGoBack()) web.goBack(); else super.onBackPressed(); }
    @Override protected void onDestroy() { if (tts != null) { tts.stop(); tts.shutdown(); } if (web != null) web.destroy(); super.onDestroy(); }
}
