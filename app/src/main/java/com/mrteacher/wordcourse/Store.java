package com.mrteacher.wordcourse;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;

/** Local progress */
final class Store {
    private final SharedPreferences sp;
    Store(Context c) { sp = c.getSharedPreferences("course", Context.MODE_PRIVATE); }

    boolean isDone(int id) { return set("done").contains(String.valueOf(id)); }
    void setDone(int id, boolean v) { toggle("done", id, v); }
    boolean isFav(int id) { return set("fav").contains(String.valueOf(id)); }
    void setFav(int id, boolean v) { toggle("fav", id, v); }
    int doneCount(Course c) { int n = 0; for (Course.Lesson l : c.lessons) if (isDone(l.id)) n++; return n; }
    long position(int id) { return sp.getLong("pos" + id, 0); }
    void setPosition(int id, long ms) { sp.edit().putLong("pos" + id, ms).apply(); }
    String remoteUrl() { return sp.getString("remote", ""); }
    void setRemoteUrl(String u) { sp.edit().putString("remote", u).apply(); }
    void resetProgress() { sp.edit().remove("done").apply(); }

    private Set<String> set(String k) { return new HashSet<>(sp.getStringSet(k, new HashSet<String>())); }
    private void toggle(String k, int id, boolean v) {
        Set<String> s = set(k); if (v) s.add(String.valueOf(id)); else s.remove(String.valueOf(id));
        sp.edit().putStringSet(k, s).apply();
    }
}
