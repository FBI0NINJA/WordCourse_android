package com.mrteacher.wordcourse;

import android.content.Context;
import android.graphics.*;
import android.view.MotionEvent;
import android.view.View;

/** Custom-drawn  */
final class Views {
    private Views() { }

    static final class Banner extends View {
        final Course c; final Bitmap avatar, tile, laptop; Runnable onAvatar, onBell;
        Banner(Context x, Course c, Bitmap avatar, Bitmap tile, Bitmap laptop) { super(x); this.c = c; this.avatar = avatar; this.tile = tile; this.laptop = laptop; }
        @Override protected void onMeasure(int w, int h) { int ww = MeasureSpec.getSize(w); setMeasuredDimension(ww, (int) (ww * 0.70f)); }
        @Override protected void onDraw(Canvas cv) {
            float s = getWidth() / 728f;
            Paint p = Ui.fill(0xFF000000);
            p.setShader(new LinearGradient(0, 0, 0, 505 * s, 0xFF0A33B8, 0xFF1655E6, Shader.TileMode.CLAMP));
            Path bg = new Path(); bg.addRoundRect(new RectF(0, -60 * s, 728 * s, 505 * s), new float[]{0, 0, 0, 0, 52 * s, 52 * s, 52 * s, 52 * s}, Path.Direction.CW);
            cv.drawPath(bg, p);
            Ui.text(cv, c.owner, 364 * s, 96 * s, Ui.paint(0xFFFFFFFF, Ui.popSB, 33 * s), Paint.Align.CENTER);
            Ui.text(cv, c.sub, 364 * s, 128 * s, Ui.paint(0xFFB9CCFF, Ui.inter, 21 * s), Paint.Align.CENTER);
            Ui.icon(cv, "bell", 52 * s, 112 * s, 44 * s, 0xFFFFFFFF);
            cv.drawCircle(672 * s, 114 * s, 33 * s, Ui.fill(0xFFFFFFFF));
            if (avatar != null) cv.drawBitmap(avatar, null, new RectF(644 * s, 86 * s, 700 * s, 142 * s), Ui.fill(0xFFFFFFFF));
            // banner card
            RectF card = new RectF(20 * s, 165 * s, 708 * s, 492 * s);
            Paint cp = Ui.fill(0xFF000000);
            cp.setShader(new LinearGradient(card.left, card.top, card.right, card.bottom, 0xFF2D78FF, 0xFF0A3BD0, Shader.TileMode.CLAMP));
            cv.drawRoundRect(card, 44 * s, 44 * s, cp);
            Paint sw = Ui.fill(0x22FFFFFF); cv.save(); cv.clipPath(roundPath(card, 44 * s));
            cv.drawOval(new RectF(-120 * s, 380 * s, 560 * s, 640 * s), sw); cv.drawOval(new RectF(300 * s, 160 * s, 900 * s, 330 * s), Ui.fill(0x14FFFFFF)); cv.restore();
            cv.drawRoundRect(card, 44 * s, 44 * s, Ui.stroke(0x66FFFFFF, 3 * s));
            if (tile != null) cv.drawBitmap(tile, null, new RectF(50 * s, 208 * s, 230 * s, 208 * s + 180 * s * tile.getHeight() / tile.getWidth()), Ui.fill(0xFFFFFFFF));
            if (laptop != null) cv.drawBitmap(laptop, null, new RectF(424 * s, 240 * s, 726 * s, 240 * s + 302 * s * laptop.getHeight() / laptop.getWidth()), Ui.fill(0xFFFFFFFF));
            Ui.text(cv, c.line1, 255 * s, 252 * s, Ui.paint(0xFFFFFFFF, Ui.popSB, 38 * s), Paint.Align.LEFT);
            Ui.text(cv, c.line2, 252 * s, 326 * s, Ui.paint(0xFFFFFFFF, Ui.monXB, 92 * s), Paint.Align.LEFT);
            if (!c.pill.isEmpty()) {
                cv.drawRoundRect(new RectF(256 * s, 344 * s, 466 * s, 394 * s), 25 * s, 25 * s, Ui.stroke(0xFFFFFFFF, 2.6f * s));
                Ui.text(cv, c.pill, 361 * s, 381 * s, Ui.paint(0xFFFFFFFF, Ui.cairoB, 30 * s), Paint.Align.CENTER);
            }
            if (!c.tagline.isEmpty()) {
                Ui.text(cv, c.tagline, 265 * s, 446 * s, Ui.paint(0xFFFFFFFF, Ui.cairoB, 26 * s), Paint.Align.CENTER);
                Paint y = Ui.stroke(0xFFFFC21A, 4 * s); cv.drawLine(180 * s, 468 * s, 360 * s, 462 * s, y);
                cv.drawLine(220 * s, 478 * s, 340 * s, 474 * s, Ui.stroke(0xFFFFC21A, 2 * s));
            }
            Paint sp = Ui.stroke(0xFFFFC21A, 3 * s);
            cv.drawLine(684 * s, 208 * s, 694 * s, 196 * s, sp); cv.drawLine(694 * s, 214 * s, 706 * s, 206 * s, sp); cv.drawLine(46 * s, 372 * s, 62 * s, 380 * s, sp);
        }
        private Path roundPath(RectF r, float rad) { Path p = new Path(); p.addRoundRect(r, rad, rad, Path.Direction.CW); return p; }
        @Override public boolean onTouchEvent(MotionEvent e) {
            if (e.getAction() == MotionEvent.ACTION_UP) {
                float s = getWidth() / 728f; float x = e.getX() / s, y = e.getY() / s;
                if (y < 170) { if (x > 600 && onAvatar != null) onAvatar.run(); else if (x < 120 && onBell != null) onBell.run(); }
            }
            return true;
        }
    }

    static final class ProgressCard extends View {
        int done, total; final Paint ringTrack = Ui.stroke(0xFFDCE6FB, 1), ringFg = Ui.stroke(Ui.BLUE, 1);
        ProgressCard(Context x, int done, int total) { super(x); this.done = done; this.total = total; }
        @Override protected void onMeasure(int w, int h) { int ww = MeasureSpec.getSize(w); setMeasuredDimension(ww, (int) (ww * 146f / 684f)); }
        @Override protected void onDraw(Canvas cv) {
            float s = getWidth() / 684f, H = getHeight();
            RectF r = new RectF(0, 2 * s, getWidth(), H - 4 * s);
            cv.drawRoundRect(new RectF(r.left, r.top + 4 * s, r.right, r.bottom + 4 * s), 34 * s, 34 * s, Ui.fill(0x14102A6E));
            cv.drawRoundRect(r, 34 * s, 34 * s, Ui.fill(0xFFFFFFFF));
            float cx = 80 * s, cy = H / 2f - 1 * s, rad = 52 * s;
            ringTrack.setStrokeWidth(13 * s); ringFg.setStrokeWidth(13 * s); ringFg.setStrokeCap(Paint.Cap.ROUND);
            cv.drawCircle(cx, cy, rad, ringTrack);
            int pct = total == 0 ? 0 : Math.round(100f * done / total);
            if (pct > 0) cv.drawArc(new RectF(cx - rad, cy - rad, cx + rad, cy + rad), -90, 360f * pct / 100f, false, ringFg);
            Ui.text(cv, pct + "%", cx, cy + 12 * s, Ui.paint(Ui.INK, Ui.robB, 34 * s), Paint.Align.CENTER);
            cv.drawLine(175 * s, 28 * s, 175 * s, H - 28 * s, Ui.stroke(0xFFE1E8F5, 2 * s));
            Ui.text(cv, "تقدمك في الكورس", 415 * s, 62 * s, Ui.paint(Ui.INK, Ui.cairoB, 28 * s), Paint.Align.RIGHT);
            Ui.text(cv, done + " من " + total + " درس", 355 * s, 104 * s, Ui.paint(Ui.GRAY, Ui.tajR, 26 * s), Paint.Align.RIGHT);
            RectF b = new RectF(470 * s, 34 * s, 664 * s, 104 * s);
            cv.drawRoundRect(b, 35 * s, 35 * s, Ui.fill(Ui.BLUE));
            Ui.text(cv, "متابعة التعلم", 588 * s, 78 * s, Ui.paint(0xFFFFFFFF, Ui.cairoB, 25 * s), Paint.Align.CENTER);
            Ui.icon(cv, "play", 506 * s, 69 * s, 32 * s, 0xFFFFFFFF);
        }
    }

    static final class Tile extends View {
        final String type, label; final int color;
        Tile(Context x, String type, int color, String label) { super(x); this.type = type; this.color = color; this.label = label; }
        @Override protected void onMeasure(int w, int h) { int ww = MeasureSpec.getSize(w); setMeasuredDimension(ww, (int) (ww * 1.02f)); }
        @Override protected void onDraw(Canvas cv) {
            float w = getWidth(), s = w / 160f;
            cv.drawRoundRect(new RectF(0, 4 * s, w, getHeight() - 2 * s), 26 * s, 26 * s, Ui.fill(0xFFFFFFFF));
            cv.drawRoundRect(new RectF(w / 2 - 28 * s, 24 * s, w / 2 + 28 * s, 80 * s), 15 * s, 15 * s, Ui.fill(color));
            Ui.icon(cv, type, w / 2, 52 * s, 34 * s, 0xFFFFFFFF);
            Paint t = Ui.paint(Ui.INK, Ui.tajB, 21 * s);
            String[] parts = label.split("\n");
            for (int i = 0; i < parts.length; i++) Ui.text(cv, parts[i], w / 2, (112 + i * 26) * s, t, Paint.Align.CENTER);
        }
    }

    static final class SectionBar extends View {
        Runnable onAll;
        SectionBar(Context x) { super(x); }
        @Override protected void onMeasure(int w, int h) { int ww = MeasureSpec.getSize(w); setMeasuredDimension(ww, (int) (ww * 70f / 684f)); }
        @Override protected void onDraw(Canvas cv) {
            float s = getWidth() / 684f;
            cv.drawRoundRect(new RectF(0, 0, getWidth(), getHeight()), 24 * s, 24 * s, Ui.fill(Ui.DEEP));
            Ui.icon(cv, "book", 640 * s, 35 * s, 36 * s, 0xFFFFFFFF);
            Ui.text(cv, "دروس الكورس", 604 * s, 46 * s, Ui.paint(0xFFFFFFFF, Ui.cairoXB, 27 * s), Paint.Align.RIGHT);
            Ui.text(cv, "عرض الكل", 120 * s, 44 * s, Ui.paint(0xFFFFFFFF, Ui.tajR, 24 * s), Paint.Align.RIGHT);
            Ui.icon(cv, "arrow", 50 * s, 35 * s, 28 * s, 0xFFFFFFFF);
        }
    }

    static final class LessonRow extends View {
        final Course.Lesson l; boolean done, fav;
        LessonRow(Context x, Course.Lesson l, boolean done, boolean fav) { super(x); this.l = l; this.done = done; this.fav = fav; }
        @Override protected void onMeasure(int w, int h) { int ww = MeasureSpec.getSize(w); setMeasuredDimension(ww, (int) (ww * 104f / 684f)); }
        @Override protected void onDraw(Canvas cv) {
            float s = getWidth() / 684f, H = getHeight();
            RectF r = new RectF(0, 2 * s, getWidth(), H - 6 * s);
            cv.drawRoundRect(new RectF(r.left, r.top + 3 * s, r.right, r.bottom + 3 * s), 22 * s, 22 * s, Ui.fill(0x10102A6E));
            cv.drawRoundRect(r, 22 * s, 22 * s, Ui.fill(0xFFFFFFFF));
            // thumbnail on the right
            RectF th = new RectF(getWidth() - 160 * s, r.top + 3 * s, getWidth() - 3 * s, r.bottom - 3 * s);
            Paint tp = Ui.fill(0xFF000000); tp.setShader(new LinearGradient(th.left, th.top, th.right, th.bottom, 0xFF1F78FF, 0xFF0C3DC8, Shader.TileMode.CLAMP));
            cv.drawRoundRect(th, 18 * s, 18 * s, tp);
            Ui.icon(cv, l.icon, th.centerX(), th.centerY(), 62 * s, 0xFFFFFFFF);
            float tx = th.left - 18 * s;
            Ui.text(cv, l.title, tx, 42 * s, Ui.paint(Ui.INK, Ui.tajB, 23 * s), Paint.Align.RIGHT);
            Ui.icon(cv, "clock", tx - 12 * s, 72 * s, 24 * s, Ui.GRAY);
            Ui.text(cv, l.duration + " دقيقة", tx - 34 * s, 80 * s, Ui.paint(Ui.GRAY, Ui.tajR, 22 * s), Paint.Align.RIGHT);
            // status circle on the left
            float cx = 50 * s, cy = H / 2f - 2 * s;
            cv.drawCircle(cx, cy, 26 * s, Ui.fill(done ? 0xFF22A559 : Ui.BLUE));
            Ui.icon(cv, done ? "check" : "play", cx, cy, 30 * s, 0xFFFFFFFF);
            if (fav) Ui.icon(cv, "starfill", 108 * s, cy, 26 * s, 0xFFF5A623);
        }
    }

    static final class Nav extends View {
        interface OnTab { void tab(int i); }
        int sel = 0; OnTab cb;
        static final String[] IC = {"home", "bars", "star", "gear"}, LB = {"الرئيسية", "التقدم", "المفضلة", "الإعدادات"};
        Nav(Context x, OnTab cb) { super(x); this.cb = cb; }
        @Override protected void onMeasure(int w, int h) { int ww = MeasureSpec.getSize(w); setMeasuredDimension(ww, (int) (ww * 110f / 728f)); }
        @Override protected void onDraw(Canvas cv) {
            float W = getWidth(), s = W / 728f;
            cv.drawRect(0, 0, W, getHeight(), Ui.fill(0xFFFFFFFF)); cv.drawLine(0, 0, W, 0, Ui.stroke(0xFFE1E8F5, 2 * s));
            for (int i = 0; i < 4; i++) {
                float cx = W / 4f * (i + .5f); boolean on = i == sel; int col = on ? Ui.BLUE : 0xFF6B7A99;
                Ui.icon(cv, on && i == 2 ? "star" : IC[i], cx, 36 * s, 46 * s, col);
                Ui.text(cv, LB[i], cx, 86 * s, Ui.paint(col, Ui.tajB, 22 * s), Paint.Align.CENTER);
                if (on) cv.drawRoundRect(new RectF(cx - 52 * s, getHeight() - 6 * s, cx + 52 * s, getHeight() - 2 * s), 3 * s, 3 * s, Ui.fill(Ui.BLUE));
            }
        }
        @Override public boolean onTouchEvent(MotionEvent e) {
            if (e.getAction() == MotionEvent.ACTION_UP) { int i = (int) (e.getX() / (getWidth() / 4f)); if (i >= 0 && i < 4) { sel = i; invalidate(); cb.tab(i); } }
            return true;
        }
    }
}
