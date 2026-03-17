package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbd implements zzby {
    private final OutputStream zza;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzby
    public final void zzc(zzta zztaVar) throws IOException {
        try {
            zztaVar.zzp(this.zza);
        } finally {
            this.zza.close();
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzby
    public final void zzb(zzrj zzrjVar) throws IOException {
        throw null;
    }

    public static zzby zza(OutputStream outputStream) {
        return new zzbd(outputStream);
    }

    private zzbd(OutputStream outputStream) {
        this.zza = outputStream;
    }
}
