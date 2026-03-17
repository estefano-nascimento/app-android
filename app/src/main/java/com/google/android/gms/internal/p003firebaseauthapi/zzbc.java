package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbc {
    private final InputStream zza;

    public static zzbc zzc(byte[] bArr) {
        return new zzbc(new ByteArrayInputStream(bArr));
    }

    public final zzrj zza() throws IOException {
        try {
            return zzrj.zzc(this.zza, zzafx.zza());
        } finally {
            this.zza.close();
        }
    }

    public final zzta zzb() throws IOException {
        try {
            return zzta.zzf(this.zza, zzafx.zza());
        } finally {
            this.zza.close();
        }
    }

    private zzbc(InputStream inputStream) {
        this.zza = inputStream;
    }
}
