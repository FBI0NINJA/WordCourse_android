package com.mrteacher.wordcourse;

import android.content.Context;
import android.graphics.*;
import android.util.DisplayMetrics;

/** Fonts, colours */
final class Ui {
    static final int BLUE = 0xFF1A5BE0, DEEP = 0xFF0B3BA8, INK = 0xFF0B1B4B, GRAY = 0xFF6B7A99, BG = 0xFFF2F6FF;
    static Typeface cairoXB, cairoB, tajB, tajR, monXB, popSB, inter, robB;

    static void init(Context c) {
        if (cairoXB != null) return;
        cairoXB = f(c, "MRT-Cairo-ExtraBold"); cairoB = f(c, "MRT-Cairo-Bold");
        tajB = f(c, "MRT-Tajawal-Bold"); tajR = f(c, "MRT-Tajawal-Regular");
        monXB = f(c, "MRT-Montserrat-ExtraBold"); popSB = f(c, "MRT-Poppins-SemiBold");
        inter = f(c, "MRT-Inter-Regular"); robB = f(c, "MRT-Roboto-Bold");
    }
    private static Typeface f(Context c, String n) {
        try { return Typeface.createFromAsset(c.getAssets(), "fonts/" + n + ".ttf"); } catch (Exception e) { return Typeface.DEFAULT_BOLD; }
    }
    static float dp(Context c, float v) { DisplayMetrics m = c.getResources().getDisplayMetrics(); return v * m.density; }

    static Paint paint(int color, Typeface tf, float size) {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);
        p.setColor(color); if (tf != null) p.setTypeface(tf); p.setTextSize(size); return p;
    }
    static Paint fill(int color) { Paint p = new Paint(Paint.ANTI_ALIAS_FLAG); p.setColor(color); return p; }
    static Paint stroke(int color, float w) {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG); p.setColor(color); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(w);
        p.setStrokeCap(Paint.Cap.ROUND); p.setStrokeJoin(Paint.Join.ROUND); return p;
    }
    static void text(Canvas c, String s, float x, float y, Paint p, Paint.Align a) { p.setTextAlign(a); c.drawText(s, x, y, p); }

    /** Draws icon */
    static void icon(Canvas c, String type, float cx, float cy, float s, int color) {
        float w = Math.max(2f, s * 0.09f);
        Paint st = stroke(color, w), fl = fill(color);
        switch (type) {
            case "play": {
                Path p = new Path(); p.moveTo(cx - .22f * s, cy - .32f * s); p.lineTo(cx - .22f * s, cy + .32f * s); p.lineTo(cx + .36f * s, cy); p.close();
                c.drawPath(p, fl); break; }
            case "check": {
                Paint k = stroke(color, s * .14f); Path p = new Path();
                p.moveTo(cx - .3f * s, cy + .02f * s); p.lineTo(cx - .08f * s, cy + .24f * s); p.lineTo(cx + .32f * s, cy - .22f * s); c.drawPath(p, k); break; }
            case "bell": {
                Path p = new Path(); float r = .27f * s;
                p.moveTo(cx - r, cy + .18f * s); p.lineTo(cx - r, cy - .02f * s);
                p.arcTo(new RectF(cx - r, cy - .42f * s, cx + r, cy + .12f * s), 180, 180);
                p.lineTo(cx + r, cy + .18f * s); p.lineTo(cx + r + .08f * s, cy + .26f * s); p.lineTo(cx - r - .08f * s, cy + .26f * s); p.close();
                c.drawPath(p, st); c.drawArc(new RectF(cx - .1f * s, cy + .22f * s, cx + .1f * s, cy + .42f * s), 0, 180, false, st);
                c.drawLine(cx, cy - .46f * s, cx, cy - .4f * s, st); break; }
            case "home": {
                Path p = new Path(); p.moveTo(cx, cy - .42f * s); p.lineTo(cx + .46f * s, cy - .02f * s); p.lineTo(cx + .34f * s, cy - .02f * s);
                p.lineTo(cx + .34f * s, cy + .4f * s); p.lineTo(cx + .1f * s, cy + .4f * s); p.lineTo(cx + .1f * s, cy + .1f * s);
                p.lineTo(cx - .1f * s, cy + .1f * s); p.lineTo(cx - .1f * s, cy + .4f * s); p.lineTo(cx - .34f * s, cy + .4f * s);
                p.lineTo(cx - .34f * s, cy - .02f * s); p.lineTo(cx - .46f * s, cy - .02f * s); p.close();
                c.drawPath(p, fl); break; }
            case "bars": {
                float bw = .2f * s;
                c.drawRoundRect(new RectF(cx - .42f * s, cy + .02f * s, cx - .42f * s + bw, cy + .4f * s), 4, 4, fl);
                c.drawRoundRect(new RectF(cx - .1f * s, cy - .2f * s, cx - .1f * s + bw, cy + .4f * s), 4, 4, fl);
                c.drawRoundRect(new RectF(cx + .22f * s, cy - .42f * s, cx + .22f * s + bw, cy + .4f * s), 4, 4, fl); break; }
            case "star": {
                Path p = new Path(); float R = .46f * s, r = .2f * s;
                for (int i = 0; i < 10; i++) { double a = -Math.PI / 2 + i * Math.PI / 5; float rr = i % 2 == 0 ? R : r;
                    float x = cx + (float) Math.cos(a) * rr, y = cy + .03f * s + (float) Math.sin(a) * rr; if (i == 0) p.moveTo(x, y); else p.lineTo(x, y); }
                p.close(); c.drawPath(p, st); break; }
            case "starfill": {
                Path p = new Path(); float R = .46f * s, r = .2f * s;
                for (int i = 0; i < 10; i++) { double a = -Math.PI / 2 + i * Math.PI / 5; float rr = i % 2 == 0 ? R : r;
                    float x = cx + (float) Math.cos(a) * rr, y = cy + .03f * s + (float) Math.sin(a) * rr; if (i == 0) p.moveTo(x, y); else p.lineTo(x, y); }
                p.close(); c.drawPath(p, fl); break; }
            case "gear": {
                c.drawCircle(cx, cy, .27f * s, st); c.drawCircle(cx, cy, .1f * s, st);
                for (int i = 0; i < 8; i++) { double a = i * Math.PI / 4;
                    c.drawLine(cx + (float) Math.cos(a) * .3f * s, cy + (float) Math.sin(a) * .3f * s, cx + (float) Math.cos(a) * .44f * s, cy + (float) Math.sin(a) * .44f * s, stroke(color, w * 1.8f)); }
                break; }
            case "book": {
                Path l = new Path(); l.moveTo(cx - .04f * s, cy - .3f * s); l.lineTo(cx - .44f * s, cy - .22f * s); l.lineTo(cx - .44f * s, cy + .3f * s); l.lineTo(cx - .04f * s, cy + .38f * s); l.close();
                Path r = new Path(); r.moveTo(cx + .04f * s, cy - .3f * s); r.lineTo(cx + .44f * s, cy - .22f * s); r.lineTo(cx + .44f * s, cy + .3f * s); r.lineTo(cx + .04f * s, cy + .38f * s); r.close();
                c.drawPath(l, fl); c.drawPath(r, fl); break; }
            case "clock": {
                c.drawCircle(cx, cy, .4f * s, st); c.drawLine(cx, cy, cx, cy - .24f * s, st); c.drawLine(cx, cy, cx + .18f * s, cy + .08f * s, st); break; }
            case "download": {
                c.drawLine(cx, cy - .36f * s, cx, cy + .14f * s, stroke(color, s * .12f));
                Path p = new Path(); p.moveTo(cx - .24f * s, cy - .1f * s); p.lineTo(cx, cy + .16f * s); p.lineTo(cx + .24f * s, cy - .1f * s);
                c.drawPath(p, stroke(color, s * .12f)); c.drawLine(cx - .3f * s, cy + .36f * s, cx + .3f * s, cy + .36f * s, stroke(color, s * .12f)); break; }
            case "clipboard": {
                c.drawRoundRect(new RectF(cx - .3f * s, cy - .34f * s, cx + .3f * s, cy + .42f * s), s * .08f, s * .08f, stroke(color, s * .08f));
                c.drawRoundRect(new RectF(cx - .14f * s, cy - .44f * s, cx + .14f * s, cy - .26f * s), s * .05f, s * .05f, fl);
                Path p = new Path(); p.moveTo(cx - .15f * s, cy + .06f * s); p.lineTo(cx - .03f * s, cy + .18f * s); p.lineTo(cx + .17f * s, cy - .06f * s);
                c.drawPath(p, stroke(color, s * .08f)); break; }
            case "question": {
                Paint t = paint(color, popSB, s * 1.0f); t.setTextAlign(Paint.Align.CENTER); c.drawText("?", cx, cy + .34f * s, t); break; }
            case "arrow": {
                c.drawLine(cx + .4f * s, cy, cx - .4f * s, cy, st); Path p = new Path(); p.moveTo(cx - .16f * s, cy - .2f * s); p.lineTo(cx - .4f * s, cy); p.lineTo(cx - .16f * s, cy + .2f * s); c.drawPath(p, st); break; }
            case "word": {
                RectF d = new RectF(cx - .3f * s, cy - .38f * s, cx + .42f * s, cy + .38f * s); c.drawRoundRect(d, s * .06f, s * .06f, fill(0xFFE8F0FF));
                for (int i = 0; i < 4; i++) c.drawRect(cx + .1f * s, cy - .24f * s + i * .15f * s, cx + .34f * s, cy - .2f * s + i * .15f * s, fill(0xFF2F6FE4));
                c.drawRoundRect(new RectF(cx - .46f * s, cy - .26f * s, cx + .08f * s, cy + .26f * s), s * .05f, s * .05f, fill(0xFF1A4FCB));
                Paint t = paint(0xFFFFFFFF, popSB, s * .36f); t.setTextAlign(Paint.Align.CENTER); c.drawText("W", cx - .19f * s, cy + .12f * s, t); break; }
            case "aa": {
                Paint t = paint(0xFFFFFFFF, popSB, s * .62f); t.setTextAlign(Paint.Align.CENTER); c.drawText("Aa", cx, cy + .14f * s, t);
                c.drawRoundRect(new RectF(cx - .42f * s, cy + .26f * s, cx + .42f * s, cy + .31f * s), 3, 3, fill(0xFFFFFFFF));
                c.drawRoundRect(new RectF(cx - .42f * s, cy + .38f * s, cx + .1f * s, cy + .43f * s), 3, 3, fill(0xFFB9D2FF)); break; }
            case "table": {
                RectF r = new RectF(cx - .44f * s, cy - .3f * s, cx + .44f * s, cy + .3f * s); c.drawRoundRect(r, s * .04f, s * .04f, fill(0xFFDCEBFF));
                Paint g = stroke(0xFF4F8CF0, Math.max(2f, s * .05f));
                c.drawLine(r.left, cy - .1f * s, r.right, cy - .1f * s, g); c.drawLine(r.left, cy + .1f * s, r.right, cy + .1f * s, g);
                c.drawLine(cx - .15f * s, r.top, cx - .15f * s, r.bottom, g); c.drawLine(cx + .15f * s, r.top, cx + .15f * s, r.bottom, g); break; }
            case "image": {
                RectF r = new RectF(cx - .44f * s, cy - .32f * s, cx + .44f * s, cy + .32f * s); c.drawRoundRect(r, s * .06f, s * .06f, fill(0xFFFFFFFF));
                c.drawCircle(cx + .2f * s, cy - .1f * s, .07f * s, fill(0xFF1A8CFF));
                Path p = new Path(); p.moveTo(r.left + .04f * s, r.bottom - .04f * s); p.lineTo(cx - .12f * s, cy - .02f * s); p.lineTo(cx + .02f * s, cy + .14f * s);
                p.lineTo(cx + .14f * s, cy + .04f * s); p.lineTo(r.right - .04f * s, r.bottom - .04f * s); p.close(); c.drawPath(p, fill(0xFF1A8CFF)); break; }
            default: {
                Path p = new Path(); p.moveTo(cx - .2f * s, cy - .3f * s); p.lineTo(cx - .2f * s, cy + .3f * s); p.lineTo(cx + .34f * s, cy); p.close(); c.drawPath(p, fl); }
        }
    }
}
