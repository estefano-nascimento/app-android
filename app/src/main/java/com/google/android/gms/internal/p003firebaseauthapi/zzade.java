package com.google.android.gms.internal.p003firebaseauthapi;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class zzade implements zzaat {
    private final String zza;
    private final String zzb = "CLIENT_TYPE_ANDROID";
    private final String zzc = "RECAPTCHA_ENTERPRISE";

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaat
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.zza)) {
            jSONObject.put("tenantId", this.zza);
        }
        if (!TextUtils.isEmpty(this.zzb)) {
            jSONObject.put("clientType", this.zzb);
        }
        if (!TextUtils.isEmpty(this.zzc)) {
            jSONObject.put("recaptchaVersion", this.zzc);
        }
        return jSONObject.toString();
    }

    public final String zzd() {
        return this.zzc;
    }

    public final String zzc() {
        return this.zzb;
    }

    public static zzade zzb(String str, String str2) {
        return new zzade(str, "RECAPTCHA_ENTERPRISE");
    }

    private zzade(String str, String str2) {
        this.zza = str;
    }
}
