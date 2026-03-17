package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class dl {
    private static HashMap<Integer, String> c;
    private static Resources d;

    dl() {
    }

    static void d(Activity activity) {
        if (d == null) {
            d = dp.a(activity.getApplicationContext());
        }
    }

    static String d(int i) {
        if (i == 0) {
            return "";
        }
        HashMap<Integer, String> map = c;
        String str = map != null ? map.get(Integer.valueOf(i)) : null;
        return str != null ? str : d.getString(i);
    }

    static void d(TextView textView, int i) {
        if (textView == null) {
            return;
        }
        textView.setText(d(i));
    }

    static void c(Map<Integer, String> map) {
        synchronized (dl.class) {
            c = new HashMap<>(map);
        }
    }

    private static String b(Activity activity, int i, String str) {
        Configuration configuration = new Configuration(dp.a((Context) activity).getConfiguration());
        configuration.setLocale(new Locale(str));
        return activity.createConfigurationContext(configuration).getResources().getString(i);
    }

    static boolean d(Activity activity, int i) {
        if (d.getConfiguration().locale != Locale.ENGLISH && !Locale.getDefault().getLanguage().equals("en")) {
            HashMap<Integer, String> map = c;
            String strB = null;
            if ((map != null ? map.get(Integer.valueOf(i)) : null) == null) {
                try {
                    if (!Objects.equals(b(activity, i, "en"), b(activity, i, Locale.getDefault().getLanguage()))) {
                        strB = b(activity, i, Locale.getDefault().getLanguage());
                    }
                } catch (Exception unused) {
                }
                return strB != null;
            }
        }
        return true;
    }
}
