package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhr {

    @Nullable
    private Integer zza;
    private zzhs zzb;

    private zzhr() {
        this.zza = null;
        throw null;
    }

    public final zzhr zza(int i) throws GeneralSecurityException {
        if (i != 32 && i != 48 && i != 64) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(i)));
        }
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzhu zzc() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (this.zzb != null) {
            return new zzhu(num.intValue(), this.zzb, null);
        }
        throw new GeneralSecurityException("Variant is not set");
    }

    public final zzhr zzb(zzhs zzhsVar) {
        this.zzb = zzhsVar;
        return this;
    }

    /* synthetic */ zzhr(zzhq zzhqVar) {
        this.zza = null;
        this.zzb = zzhs.zzc;
    }
}
