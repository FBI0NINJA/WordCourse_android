package com.mrteacher.wordcourse;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/** Course data. */
final class Course {
    static final class Lesson { int id; String title = "", duration = "", icon = "word", url = ""; }
    String owner = "Ahmed Sayed", sub = "Math & Office Courses", line1 = "Microsoft", line2 = "Word", pill = "", tagline = "";
    String linkMore = "", linkNotes = "", linkAssign = "", linkFaq = "";
    final List<Lesson> lessons = new ArrayList<>();

    static Course load(Context c) {
        String cached = readFile(new File(c.getFilesDir(), "remote_course.json"));
        Store st = new Store(c);
        if (cached != null && !st.remoteUrl().isEmpty()) { Course x = parse(cached); if (x != null && !x.lessons.isEmpty()) return x; }
        try { Course x = parse(readStream(c.getAssets().open("course.json"))); if (x != null) return x; } catch (Exception ignored) { }
        return new Course();
    }

    /** Downloads the remote */
    static String fetchRemote(Context c, String url) {
        try {
            HttpURLConnection h = (HttpURLConnection) new URL(url).openConnection();
            h.setConnectTimeout(10000); h.setReadTimeout(15000);
            if (h.getResponseCode() != 200) return "HTTP " + h.getResponseCode();
            String body = readStream(h.getInputStream());
            Course x = parse(body);
            if (x == null || x.lessons.isEmpty()) return "الملف لا يحتوي دروس صالحة";
            FileOutputStream o = new FileOutputStream(new File(c.getFilesDir(), "remote_course.json"));
            o.write(body.getBytes("UTF-8")); o.close();
            return null;
        } catch (Exception e) { return String.valueOf(e.getMessage()); }
    }

    static Course parse(String json) {
        try {
            JSONObject o = new JSONObject(json); Course c = new Course();
            c.owner = o.optString("ownerName", c.owner); c.sub = o.optString("ownerSubtitle", c.sub);
            c.line1 = o.optString("bannerLine1", c.line1); c.line2 = o.optString("bannerLine2", c.line2);
            c.pill = o.optString("bannerPill", ""); c.tagline = o.optString("bannerTagline", "");
            JSONObject l = o.optJSONObject("links");
            if (l != null) { c.linkMore = l.optString("moreCourses", ""); c.linkNotes = l.optString("notes", ""); c.linkAssign = l.optString("assignments", ""); c.linkFaq = l.optString("faq", ""); }
            JSONArray a = o.optJSONArray("lessons");
            if (a != null) for (int i = 0; i < a.length(); i++) {
                JSONObject j = a.getJSONObject(i); Lesson ls = new Lesson();
                ls.id = j.optInt("id", i + 1); ls.title = j.optString("title", ""); ls.duration = j.optString("duration", "");
                ls.icon = j.optString("icon", "word"); ls.url = j.optString("url", "").trim(); c.lessons.add(ls);
            }
            return c;
        } catch (Exception e) { return null; }
    }
    private static String readFile(File f) { try { return f.exists() ? readStream(new FileInputStream(f)) : null; } catch (Exception e) { return null; } }
    private static String readStream(InputStream in) throws IOException {
        ByteArrayOutputStream b = new ByteArrayOutputStream(); byte[] buf = new byte[4096]; int n;
        while ((n = in.read(buf)) > 0) b.write(buf, 0, n); in.close(); return b.toString("UTF-8");
    }
    Lesson byId(int id) { for (Lesson l : lessons) if (l.id == id) return l; return null; }
}
