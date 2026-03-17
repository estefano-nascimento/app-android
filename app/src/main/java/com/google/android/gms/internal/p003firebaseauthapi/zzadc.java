package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.common.util.Strings;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class zzadc implements zzaau {
    private static final String zza = "zzadc";
    private String zzb;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaau
    public final /* synthetic */ zzaau zza(String str) throws zzyl {
        try {
            this.zzb = Strings.emptyToNull(new JSONObject(str).optString("producerProjectNumber"));
            return this;
        } catch (NullPointerException | JSONException e) {
            throw zzaen.zza(e, zza, str);
        }
    }

    public final String zzb() {
        return this.zzb;
    }

    public zzadc(String str) {
        this.zzb = str;
    }

    public zzadc() {
    }
}
