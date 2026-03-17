package com.google.android.gms.internal.p003firebaseauthapi;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class zzaej implements zzaat {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private boolean zzf;

    public static zzaej zzb(String str, String str2, boolean z) {
        zzaej zzaejVar = new zzaej();
        zzaejVar.zzb = Preconditions.checkNotEmpty(str);
        zzaejVar.zzc = Preconditions.checkNotEmpty(str2);
        zzaejVar.zzf = z;
        return zzaejVar;
    }

    public static zzaej zzc(String str, String str2, boolean z) {
        zzaej zzaejVar = new zzaej();
        zzaejVar.zza = Preconditions.checkNotEmpty(str);
        zzaejVar.zzd = Preconditions.checkNotEmpty(str2);
        zzaejVar.zzf = z;
        return zzaejVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaat
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(this.zzd)) {
            jSONObject.put("sessionInfo", this.zzb);
            jSONObject.put("code", this.zzc);
        } else {
            jSONObject.put("phoneNumber", this.zza);
            jSONObject.put("temporaryProof", this.zzd);
        }
        String str = this.zze;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        if (!this.zzf) {
            jSONObject.put("operation", 2);
        }
        return jSONObject.toString();
    }

    public final void zzd(String str) {
        this.zze = str;
    }

    private zzaej() {
    }
}
