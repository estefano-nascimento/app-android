package com.google.android.gms.internal.p003firebaseauthapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjs implements zzby {
    private final SharedPreferences.Editor zza;
    private final String zzb;

    public zzjs(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.zzb = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.zza = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.zza = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzby
    public final void zzb(zzrj zzrjVar) throws IOException {
        if (!this.zza.putString(this.zzb, zzvj.zza(zzrjVar.zzq())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzby
    public final void zzc(zzta zztaVar) throws IOException {
        if (!this.zza.putString(this.zzb, zzvj.zza(zztaVar.zzq())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
