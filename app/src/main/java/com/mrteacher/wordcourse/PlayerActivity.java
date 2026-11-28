package com.mrteacher.wordcourse;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.webkit.*;
import android.widget.*;

public class PlayerActivity extends Activity {
    int id; String url; Store store; VideoView vv; Button done, fav;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Ui.init(this); store = new Store(this);
        id = getIntent().getIntExtra("id", 0); url = getIntent().getStringExtra("url"); if (url == null) url = "";
        LinearLayout col = new LinearLayout(this); col.setOrientation(LinearLayout.VERTICAL); col.setBackgroundColor(Ui.BG);
        TextView t = new TextView(this); t.setText(getIntent().getStringExtra("title")); t.setTextColor(Color.WHITE); t.setTextSize(18); t.setTypeface(Ui.cairoB);
        t.setBackgroundColor(0xFF0A33B8); t.setPadding(40, 40, 40, 30); t.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); col.addView(t, new LinearLayout.LayoutParams(-1, -2));
        FrameLayout stage = new FrameLayout(this); stage.setBackgroundColor(Color.BLACK);
        col.addView(stage, new LinearLayout.LayoutParams(-1, 0, 1f));
        if (url.isEmpty()) {
            TextView m = new TextView(this); m.setText("لم يُضف رابط الفيديو لهذا الدرس بعد.\nضعه في course.json داخل الحقل url."); m.setTextColor(Color.WHITE); m.setGravity(Gravity.CENTER); m.setTypeface(Ui.tajB);
            stage.addView(m, new FrameLayout.LayoutParams(-1, -1));
        } else if (url.matches("(?i).*\\.(mp4|webm|m3u8|3gp|mkv)(\\?.*)?$")) {
            vv = new VideoView(this); MediaController mc = new MediaController(this); mc.setAnchorView(vv); vv.setMediaController(mc); vv.setVideoURI(Uri.parse(url));
            vv.setOnPreparedListener(mp -> { long p = store.position(id); if (p > 0) vv.seekTo((int) p); vv.start(); });
            vv.setOnCompletionListener(mp -> { store.setDone(id, true); store.setPosition(id, 0); refresh(); });
            vv.setOnErrorListener((mp, w, e) -> { Toast.makeText(this, "تعذر تشغيل الفيديو، تحقق من الرابط", Toast.LENGTH_LONG).show(); return true; });
            stage.addView(vv, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
        } else {
            WebView wv = new WebView(this); WebSettings s = wv.getSettings(); s.setJavaScriptEnabled(true); s.setMediaPlaybackRequiresUserGesture(false); s.setDomStorageEnabled(true);
            wv.setWebChromeClient(new WebChromeClient()); wv.setWebViewClient(new WebViewClient());
            String yt = youtubeId(url);
            if (yt != null) {
                String html = "<html><body style='margin:0;background:#000'><iframe width='100%' height='100%' style='border:0;position:absolute;top:0;left:0' src='https://www.youtube.com/embed/" + yt + "?playsinline=1&rel=0' allow='autoplay; encrypted-media; fullscreen' allowfullscreen></iframe></body></html>";
                wv.loadDataWithBaseURL("https://www.youtube.com", html, "text/html", "utf-8", null);
            } else wv.loadUrl(url);
            stage.addView(wv, new FrameLayout.LayoutParams(-1, -1));
        }
        LinearLayout bar = new LinearLayout(this); bar.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); bar.setPadding(16, 16, 16, 16);
        done = new Button(this); done.setTypeface(Ui.tajB); done.setOnClickListener(v -> { store.setDone(id, !store.isDone(id)); refresh(); });
        fav = new Button(this); fav.setTypeface(Ui.tajB); fav.setOnClickListener(v -> { store.setFav(id, !store.isFav(id)); refresh(); });
        Button open = new Button(this); open.setText("فتح خارجيا"); open.setTypeface(Ui.tajB);
        open.setOnClickListener(v -> { if (!url.isEmpty()) try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); } catch (Exception ignored) { } });
        bar.addView(done, new LinearLayout.LayoutParams(0, -2, 1f)); bar.addView(fav, new LinearLayout.LayoutParams(0, -2, 1f)); bar.addView(open, new LinearLayout.LayoutParams(0, -2, 1f));
        col.addView(bar, new LinearLayout.LayoutParams(-1, -2));
        setContentView(col); refresh();
    }
    void refresh() { done.setText(store.isDone(id) ? "✓ مكتمل" : "تمّ الدرس"); fav.setText(store.isFav(id) ? "★ مفضلة" : "☆ مفضلة"); }
    static String youtubeId(String u) {
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("(?:youtu\\.be/|youtube\\.com/(?:watch\\?(?:.*&)?v=|embed/|shorts/))([A-Za-z0-9_-]{11})").matcher(u);
        return m.find() ? m.group(1) : null;
    }
    @Override protected void onPause() { super.onPause(); if (vv != null && vv.getCurrentPosition() > 0 && !store.isDone(id)) store.setPosition(id, vv.getCurrentPosition()); }
}
