package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzfj {

    @Nullable
    private Integer zza;
    private zzfk zzb;

    private zzfj() {
        this.zza = null;
        throw null;
    }

    public final zzfj zza(int i) throws GeneralSecurityException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzfm zzc() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (this.zzb != null) {
            return new zzfm(num.intValue(), this.zzb, null);
        }
        throw new GeneralSecurityException("Variant is not set");
    }

    public final zzfj zzb(zzfk zzfkVar) {
        this.zzb = zzfkVar;
        return this;
    }

    /* synthetic */ zzfj(zzfi zzfiVar) {
        this.zza = null;
        this.zzb = zzfk.zzc;
    }
}
