package com.tencent.could.huiyansdk.manager;

import android.content.Context;
import android.content.res.Configuration;
import com.tencent.could.huiyansdk.manager.e;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class c {

    public static final class a {
        public static final c a = new c();
    }

    public final Context a(Context context, Locale locale) {
        if (context == null) {
            e.a.a.a(2, "LanguageManager", "update locale, but context is null.");
            return null;
        }
        e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("country: ");
        sb.append(locale.getCountry());
        sb.append(" language: ");
        sb.append(locale.getLanguage());
        eVar.a(1, "LanguageManager", sb.toString());
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration);
    }
}
