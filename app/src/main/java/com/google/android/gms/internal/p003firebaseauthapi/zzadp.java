package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class zzadp implements zzaat {
    private final String zza;
    private final long zzb;
    private final boolean zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private final boolean zzi;
    private zzaci zzj;

    public zzadp(String str, long j, boolean z, String str2, String str3, String str4, String str5, String str6, boolean z2) {
        this.zza = Preconditions.checkNotEmpty(str);
        this.zzb = j;
        this.zzc = z;
        this.zzd = str2;
        this.zze = str3;
        this.zzf = str4;
        this.zzg = str5;
        this.zzh = str6;
        this.zzi = z2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaat
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phoneNumber", this.zza);
        String str = this.zze;
        if (str != null) {
            jSONObject.put("tenantId", str);
        }
        String str2 = this.zzf;
        if (str2 != null) {
            jSONObject.put("recaptchaToken", str2);
        }
        zzaci zzaciVar = this.zzj;
        if (zzaciVar != null) {
            jSONObject.put("autoRetrievalInfo", zzaciVar.zza());
        }
        String str3 = this.zzg;
        if (str3 != null) {
            jSONObject.put("safetyNetToken", str3);
        }
        String str4 = this.zzh;
        if (str4 != null) {
            jSONObject.put("playIntegrityToken", str4);
        }
        return jSONObject.toString();
    }

    public final boolean zzg() {
        return this.zzi;
    }

    public final boolean zzf() {
        return this.zzc;
    }

    public final void zze(zzaci zzaciVar) {
        this.zzj = zzaciVar;
    }

    public final String zzd() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzd;
    }

    public final long zzb() {
        return this.zzb;
    }
}
