package com.google.android.gms.internal.p003firebaseauthapi;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class zzadj {
    private String zza;
    private String zzb;
    private String zzc;
    private Long zzd;
    private Long zze;

    public static zzadj zza(String str) throws UnsupportedEncodingException {
        try {
            zzadj zzadjVar = new zzadj();
            JSONObject jSONObject = new JSONObject(str);
            zzadjVar.zza = jSONObject.optString("iss");
            zzadjVar.zzb = jSONObject.optString("aud");
            zzadjVar.zzc = jSONObject.optString("sub");
            zzadjVar.zzd = Long.valueOf(jSONObject.optLong("iat"));
            zzadjVar.zze = Long.valueOf(jSONObject.optLong("exp"));
            jSONObject.optBoolean("is_anonymous");
            return zzadjVar;
        } catch (JSONException e) {
            if (Log.isLoggable("JwtToken", 3)) {
                Log.d("JwtToken", "Failed to read JwtToken from JSONObject. ".concat(e.toString()));
            }
            throw new UnsupportedEncodingException("Failed to read JwtToken from JSONObject. ".concat(e.toString()));
        }
    }

    public final Long zzc() {
        return this.zzd;
    }

    public final Long zzb() {
        return this.zze;
    }
}
