package com.google.android.gms.internal.gtm;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpy {
    private final String zza = "https://www.google-analytics.com";

    private static final String zzb(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
        } catch (UnsupportedEncodingException unused) {
            String strValueOf = String.valueOf(str);
            zzhl.zza(strValueOf.length() != 0 ? "Cannot encode the string: ".concat(strValueOf) : new String("Cannot encode the string: "));
            return "";
        }
    }

    public final String zza(zzpe zzpeVar) {
        String string;
        String str = this.zza;
        if (zzpeVar.zzg()) {
            string = zzpeVar.zza();
        } else if (zzpeVar == null) {
            string = "";
        } else {
            String strTrim = !zzpeVar.zze().trim().equals("") ? zzpeVar.zze().trim() : "-1";
            StringBuilder sb = new StringBuilder();
            if (zzpeVar.zzf() != null) {
                sb.append(zzpeVar.zzf());
            } else {
                sb.append("id");
            }
            sb.append("=");
            sb.append(zzb(zzpeVar.zzb()));
            sb.append("&pv=");
            sb.append(zzb(strTrim));
            sb.append("&rv=5.0");
            if (zzpeVar.zzg()) {
                sb.append("&gtm_debug=x");
            }
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 13 + String.valueOf(string).length());
        sb2.append(str);
        sb2.append("/gtm/android?");
        sb2.append(string);
        return sb2.toString();
    }
}
