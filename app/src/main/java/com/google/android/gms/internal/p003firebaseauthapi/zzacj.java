package com.google.android.gms.internal.p003firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class zzacj implements zzaau {
    private static final String zza = "com.google.android.gms.internal.firebase-auth-api.zzacj";
    private String zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaau
    public final /* synthetic */ zzaau zza(String str) throws zzyl {
        zzb(str);
        return this;
    }

    public final zzacj zzb(String str) throws zzyl {
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(str).getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR));
            jSONObject.getInt("code");
            this.zzb = jSONObject.getString("message");
            return this;
        } catch (NullPointerException | JSONException e) {
            Log.e(zza, "Failed to parse error for string [" + str + "] with exception: " + e.getMessage());
            throw new zzyl("Failed to parse error for string [" + str + "]", e);
        }
    }

    public final boolean zzd() {
        return !TextUtils.isEmpty(this.zzb);
    }

    public final String zzc() {
        return this.zzb;
    }
}
