package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbe extends com.google.android.gms.analytics.zzj<zzbe> {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private boolean zze;
    private boolean zzf;

    public final String toString() {
        HashMap map = new HashMap();
        map.put("hitType", this.zza);
        map.put("clientId", this.zzb);
        map.put(Constants.USER_ID, this.zzc);
        map.put("androidAdId", this.zzd);
        map.put("AdTargetingEnabled", Boolean.valueOf(this.zze));
        map.put("sessionControl", null);
        map.put("nonInteraction", Boolean.valueOf(this.zzf));
        map.put("sampleRate", Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        return zza(map);
    }

    @Override // com.google.android.gms.analytics.zzj
    public final /* synthetic */ void zzc(com.google.android.gms.analytics.zzj zzjVar) {
        zzbe zzbeVar = (zzbe) zzjVar;
        if (!TextUtils.isEmpty(this.zza)) {
            zzbeVar.zza = this.zza;
        }
        if (!TextUtils.isEmpty(this.zzb)) {
            zzbeVar.zzb = this.zzb;
        }
        if (!TextUtils.isEmpty(this.zzc)) {
            zzbeVar.zzc = this.zzc;
        }
        if (!TextUtils.isEmpty(this.zzd)) {
            zzbeVar.zzd = this.zzd;
        }
        if (this.zze) {
            zzbeVar.zze = true;
        }
        TextUtils.isEmpty(null);
        if (this.zzf) {
            zzbeVar.zzf = true;
        }
    }

    public final boolean zzo() {
        return this.zzf;
    }

    public final boolean zzn() {
        return this.zze;
    }

    public final void zzm(String str) {
        this.zzc = str;
    }

    public final void zzl(boolean z) {
        this.zzf = true;
    }

    public final void zzk(String str) {
        this.zza = "data";
    }

    public final void zzj(String str) {
        this.zzb = str;
    }

    public final void zzi(String str) {
        this.zzd = str;
    }

    public final void zzh(boolean z) {
        this.zze = z;
    }

    public final String zzg() {
        return this.zzc;
    }

    public final String zzf() {
        return this.zza;
    }

    public final String zze() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzd;
    }
}
