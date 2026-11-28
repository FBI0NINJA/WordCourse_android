package com.mrteacher.wordcourse;

import android.app.Activity;
import android.content.Intent;
import android.graphics.*;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

public class MainActivity extends Activity {
    Course course; Store store; LinearLayout page; FrameLayout root; Views.Nav nav; int tab = 0;
    Bitmap avatar, tile, laptop;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Ui.init(this); store = new Store(this);
        avatar = asset("profile.png"); tile = asset("word_tile.png"); laptop = asset("laptop.png");
        getWindow().setStatusBarColor(0xFF0A33B8);
        LinearLayout col = new LinearLayout(this); col.setOrientation(LinearLayout.VERTICAL); col.setBackgroundColor(Ui.BG);
        ScrollView sv = new ScrollView(this); sv.setFillViewport(true);
        page = new LinearLayout(this); page.setOrientation(LinearLayout.VERTICAL);
        sv.addView(page, new ViewGroup.LayoutParams(-1, -2));
        col.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1f));
        nav = new Views.Nav(this, i -> { tab = i; render(); });
        col.addView(nav, new LinearLayout.LayoutParams(-1, -2));
        setContentView(col);
    }
    @Override protected void onResume() { super.onResume(); course = Course.load(this); render(); }

    Bitmap asset(String n) { try { return BitmapFactory.decodeStream(getAssets().open(n)); } catch (Exception e) { return null; } }
    int dp(float v) { return (int) Ui.dp(this, v); }

    void render() {
        page.removeAllViews();
        if (tab == 0) home(); else if (tab == 1) progress(); else if (tab == 2) favorites(); else settings();
    }

    LinearLayout.LayoutParams pad(int top) { LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2); p.setMargins(dp(14), dp(top), dp(14), 0); return p; }

    void home() {
        Views.Banner bn = new Views.Banner(this, course, avatar, tile, laptop);
        bn.onAvatar = () -> { nav.sel = 3; tab = 3; nav.invalidate(); render(); };
        bn.onBell = () -> toast("لا توجد إشعارات");
        page.addView(bn, new LinearLayout.LayoutParams(-1, -2));
        Views.ProgressCard pc = new Views.ProgressCard(this, store.doneCount(course), course.lessons.size());
        pc.setOnClickListener(v -> continueLearning());
        LinearLayout.LayoutParams lp = pad(-26); page.addView(pc, lp);
        LinearLayout row = new LinearLayout(this); row.setWeightSum(4);
        String[] ty = {"play", "download", "clipboard", "question"}; int[] co = {0xFFE5484D, 0xFF22A559, 0xFFF08C00, 0xFF7A4DE8};
        String[] lb = {"المزيد من\nالكورسات", "تحميل\nالملاحظات", "الواجبات", "الأسئلة\nالشائعة"};
        String[] ln = {course.linkMore, course.linkNotes, course.linkAssign, course.linkFaq};
        for (int i = 0; i < 4; i++) {
            Views.Tile t = new Views.Tile(this, ty[i], co[i], lb[i]); final String link = ln[i];
            t.setOnClickListener(v -> openLink(link));
            LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0, -2, 1f); tp.setMargins(dp(4), 0, dp(4), 0); row.addView(t, tp);
        }
        row.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        page.addView(row, pad(14));
        Views.SectionBar sb = new Views.SectionBar(this); page.addView(sb, pad(14));
        for (Course.Lesson l : course.lessons) page.addView(lessonRow(l), pad(8));
        page.addView(new View(this), new LinearLayout.LayoutParams(-1, dp(14)));
    }

    View lessonRow(Course.Lesson l) {
        Views.LessonRow r = new Views.LessonRow(this, l, store.isDone(l.id), store.isFav(l.id));
        r.setOnClickListener(v -> open(l));
        r.setOnLongClickListener(v -> { boolean f = !store.isFav(l.id); store.setFav(l.id, f); toast(f ? "أضيف للمفضلة" : "أزيل من المفضلة"); render(); return true; });
        return r;
    }
    void open(Course.Lesson l) { Intent i = new Intent(this, PlayerActivity.class); i.putExtra("id", l.id); i.putExtra("title", l.title); i.putExtra("url", l.url); startActivity(i); }
    void continueLearning() {
        for (Course.Lesson l : course.lessons) if (!store.isDone(l.id)) { open(l); return; }
        toast("أنهيت كل الدروس");
    }
    void openLink(String u) {
        if (u == null || u.isEmpty()) { toast("الرابط غير مضبوط بعد في course.json"); return; }
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(u))); } catch (Exception e) { toast("تعذر فتح الرابط"); }
    }
    void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_SHORT).show(); }

    TextView text(String s, float sp, int color, android.graphics.Typeface tf) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(sp); t.setTextColor(color); t.setTypeface(tf);
        t.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); t.setTextDirection(View.TEXT_DIRECTION_RTL); t.setGravity(Gravity.START); return t;
    }
    void header(String s) {
        TextView t = text(s, 22, 0xFFFFFFFF, Ui.cairoXB); t.setBackgroundColor(0xFF0A33B8); t.setPadding(dp(20), dp(26), dp(20), dp(20));
        page.addView(t, new LinearLayout.LayoutParams(-1, -2));
    }

    void progress() {
        header("التقدم");
        int d = store.doneCount(course), n = course.lessons.size();
        page.addView(new Views.ProgressCard(this, d, n), pad(14));
        for (Course.Lesson l : course.lessons) page.addView(lessonRow(l), pad(8));
    }
    void favorites() {
        header("المفضلة");
        int c = 0;
        for (Course.Lesson l : course.lessons) if (store.isFav(l.id)) { page.addView(lessonRow(l), pad(8)); c++; }
        if (c == 0) { TextView t = text("لا توجد دروس مفضلة بعد. اضغط مطولا على أي درس لإضافته.", 16, Ui.GRAY, Ui.tajR); t.setPadding(dp(20), dp(24), dp(20), 0); page.addView(t); }
    }
    void settings() {
        header("الإعدادات");
        LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setPadding(dp(18), dp(16), dp(18), dp(16));
        box.addView(text("رابط ملف الدروس (اختياري)", 16, Ui.INK, Ui.tajB));
        box.addView(text("ضع هنا رابط ملف course.json المرفوع على استضافتك ليتحدث المحتوى بدون إعادة بناء التطبيق.", 13, Ui.GRAY, Ui.tajR));
        EditText et = new EditText(this); et.setText(store.remoteUrl()); et.setHint("https://example.com/course.json"); et.setInputType(InputType.TYPE_TEXT_VARIATION_URI); et.setSingleLine(true);
        et.setLayoutDirection(View.LAYOUT_DIRECTION_LTR); box.addView(et);
        Button save = new Button(this); save.setText("حفظ وتحديث"); save.setTypeface(Ui.tajB);
        save.setOnClickListener(v -> {
            final String u = et.getText().toString().trim(); store.setRemoteUrl(u);
            if (u.isEmpty()) { new java.io.File(getFilesDir(), "remote_course.json").delete(); course = Course.load(this); toast("استخدام الملف الداخلي"); render(); return; }
            toast("جار التحميل...");
            new Thread(() -> { final String err = Course.fetchRemote(this, u); runOnUiThread(() -> { if (err == null) { course = Course.load(this); toast("تم التحديث"); render(); } else toast("فشل: " + err); }); }).start();
        });
        box.addView(save);
        Button reset = new Button(this); reset.setText("إعادة ضبط التقدم"); reset.setTypeface(Ui.tajB);
        reset.setOnClickListener(v -> { store.resetProgress(); toast("تمت إعادة الضبط"); });
        box.addView(reset);
        TextView ab = text("عن التطبيق: " + course.owner + " / " + course.sub + "\nتصميم الشاشة مأخوذ من التصميم المرجعي. شعار وورد وصورة الحاسوب ملك لمايكروسوفت وللاستخدام الشخصي فقط.", 13, Ui.GRAY, Ui.tajR);
        ab.setPadding(0, dp(18), 0, 0); box.addView(ab);
        page.addView(box);
    }
}
