package org.telegram.messenger;

import android.content.Context;
import android.content.SharedPreferences;

public class GhostConfig {
    private static final SharedPreferences prefs =
            ApplicationLoader.applicationContext.getSharedPreferences("ghost_config", Context.MODE_PRIVATE);

    public static boolean ghostMode = prefs.getBoolean("ghostMode", false);
    public static boolean noRead    = prefs.getBoolean("noRead", true);
    public static boolean noTyping  = prefs.getBoolean("noTyping", true);
    public static boolean noOnline  = prefs.getBoolean("noOnline", true);
    public static boolean noStories = prefs.getBoolean("noStories", true);

    public static void set(String key, boolean value) {
        prefs.edit().putBoolean(key, value).apply();
        switch (key) {
            case "ghostMode": ghostMode = value; break;
            case "noRead":    noRead = value; break;
            case "noTyping":  noTyping = value; break;
            case "noOnline":  noOnline = value; break;
            case "noStories": noStories = value; break;
        }
    }

    public static boolean readBlocked()    { return ghostMode && noRead; }
    public static boolean typingBlocked()  { return ghostMode && noTyping; }
    public static boolean onlineBlocked()  { return ghostMode && noOnline; }
    public static boolean storiesBlocked() { return ghostMode && noStories; }
}
