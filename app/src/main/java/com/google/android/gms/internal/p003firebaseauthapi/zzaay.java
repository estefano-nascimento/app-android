package com.google.android.gms.internal.p003firebaseauthapi;

import com.dynatrace.android.agent.Global;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public final class zzaay {
    public static String zza() {
        Locale locale = Locale.getDefault();
        StringBuilder sb = new StringBuilder();
        zzb(sb, locale);
        if (!locale.equals(Locale.US)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            zzb(sb, Locale.US);
        }
        return sb.toString();
    }

    private static void zzb(StringBuilder sb, Locale locale) {
        String language = locale.getLanguage();
        if (language != null) {
            sb.append(language);
            String country = locale.getCountry();
            if (country != null) {
                sb.append(Global.HYPHEN);
                sb.append(country);
            }
        }
    }
}
