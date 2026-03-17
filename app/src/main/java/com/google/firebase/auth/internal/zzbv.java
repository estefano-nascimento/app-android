package com.google.firebase.auth.internal;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class zzbv {
    private boolean zza;
    private String zzb;

    public static zzbv zza(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map mapZzb = zzbd.zzb(str);
        try {
            zzbv zzbvVar = new zzbv();
            Object obj = mapZzb.get("basicIntegrity");
            boolean z = false;
            if (obj != null && ((Boolean) obj).booleanValue()) {
                z = true;
            }
            zzbvVar.zza = z;
            String str2 = (String) mapZzb.get("advice");
            if (str2 == null) {
                str2 = "";
            }
            zzbvVar.zzb = str2;
            return zzbvVar;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final boolean zzc() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    private zzbv() {
    }
}
