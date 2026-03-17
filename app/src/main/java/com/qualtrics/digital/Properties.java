package com.qualtrics.digital;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.dynatrace.android.agent.Global;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class Properties {
    public static final String APP_REVIEWS_COUNT = "Qualtrics_NUM_APP_REVIEWS_REQUESTED";
    public static final String LAST_DISPLAY_TIME = "lastDisplayTime";
    public static final String SHOW_NATIVE_APP_REVIEWS = "show_native_app_reviews";
    private static Properties b;
    private Context a;

    Properties(Context context) {
        a(context);
    }

    private void a(Context context) {
        if (context == null) {
            return;
        }
        if (context instanceof Application) {
            this.a = context;
        } else {
            this.a = context.getApplicationContext();
        }
    }

    void c() {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null) {
            sharedPreferencesB.edit().putLong(LAST_DISPLAY_TIME, System.currentTimeMillis()).apply();
        }
    }

    public Map<String, ?> getAllQProperties() {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            return null;
        }
        return sharedPreferencesB.getAll();
    }

    public Long getDateTime(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null && sharedPreferencesB.contains(str)) {
            return Long.valueOf(sharedPreferencesB.getLong(str, 0L));
        }
        return null;
    }

    public int getNativeAppReviewCount() {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null) {
            return sharedPreferencesB.getInt(APP_REVIEWS_COUNT, 0);
        }
        return 0;
    }

    public int getNotificationIconAsset() {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            return 0;
        }
        return sharedPreferencesB.getInt("notificationIcon", 0);
    }

    public Double getNumber(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null && sharedPreferencesB.contains(str)) {
            return Double.valueOf(Double.parseDouble(sharedPreferencesB.getString(str, null)));
        }
        return null;
    }

    public String getString(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            return null;
        }
        return sharedPreferencesB.getString(str, null);
    }

    public long getSurveyHasBeenTaken(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            throw new NullPointerException("Null reference to SharedPreferences");
        }
        StringBuilder sb = new StringBuilder("QST_");
        sb.append(str);
        return sharedPreferencesB.getLong(sb.toString(), 0L);
    }

    public void removeNotificationIconAsset() {
        b("notificationIcon");
    }

    public void removeSurveyHasBeenTaken(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
            StringBuilder sb = new StringBuilder("QST_");
            sb.append(str);
            editorEdit.remove(sb.toString()).apply();
        }
    }

    public void setContext(Context context) {
        a(context);
    }

    public void setDateTime(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        editorEdit.putLong(str, System.currentTimeMillis());
        editorEdit.apply();
    }

    public void setDisplayNativeAppReviews(boolean z) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null) {
            sharedPreferencesB.edit().putBoolean(SHOW_NATIVE_APP_REVIEWS, z).apply();
        }
    }

    public void setLastDisplayTimeForIntercept(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null) {
            StringBuilder sb = new StringBuilder("lastDisplayTime_");
            sb.append(str);
            sharedPreferencesB.edit().putLong(sb.toString(), System.currentTimeMillis()).apply();
        }
    }

    public void setNativeAppReviewCount(int i) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null) {
            sharedPreferencesB.edit().putInt(APP_REVIEWS_COUNT, i).apply();
        }
    }

    public void setNotificationIconAsset(int i) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        editorEdit.putInt("notificationIcon", i);
        editorEdit.apply();
    }

    public void setNumber(String str, double d) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        editorEdit.putString(str, Double.toString(d));
        editorEdit.apply();
    }

    public void setString(String str, String str2) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public boolean shouldDisplayNativeAppReviews() {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null) {
            return sharedPreferencesB.getBoolean(SHOW_NATIVE_APP_REVIEWS, true);
        }
        return true;
    }

    public static Properties instance(Context context) {
        if (b == null) {
            b = new Properties(context);
        }
        return b;
    }

    void c(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
            StringBuilder sb = new StringBuilder("QST_");
            sb.append(str);
            editorEdit.putLong(sb.toString(), System.currentTimeMillis()).apply();
        }
    }

    long a() {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB != null) {
            return sharedPreferencesB.getLong(LAST_DISPLAY_TIME, 0L);
        }
        return Long.MAX_VALUE;
    }

    private SharedPreferences b() {
        Context context = this.a;
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences("com.qualtrics.qualtrics.QUALTRICS", 0);
    }

    void b(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    long a(String str) {
        SharedPreferences sharedPreferencesB = b();
        if (sharedPreferencesB == null) {
            return Long.MAX_VALUE;
        }
        StringBuilder sb = new StringBuilder("lastDisplayTime_");
        sb.append(str);
        return sharedPreferencesB.getLong(sb.toString(), 0L);
    }

    void a(String str, String str2, String str3) {
        SharedPreferences sharedPreferencesB = b();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(Global.UNDERSCORE);
        sb.append(str2);
        sb.append(Global.UNDERSCORE);
        sb.append(str3);
        String string = sb.toString();
        if (sharedPreferencesB != null) {
            sharedPreferencesB.edit().putLong(string, System.currentTimeMillis()).apply();
        }
    }
}
