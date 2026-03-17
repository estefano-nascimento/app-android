package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzes {

    @Nullable
    private Integer zza;

    @Nullable
    private Integer zzb;

    @Nullable
    private Integer zzc;
    private zzet zzd;

    private zzes() {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        throw null;
    }

    public final zzes zza(int i) throws GeneralSecurityException {
        this.zzb = 12;
        return this;
    }

    public final zzes zzc(int i) throws GeneralSecurityException {
        this.zzc = 16;
        return this;
    }

    public final zzes zzb(int i) throws GeneralSecurityException {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.zza = Integer.valueOf(i);
        return this;
    }

    public final zzev zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (this.zzd == null) {
            throw new GeneralSecurityException("Variant is not set");
        }
        if (this.zzb == null) {
            throw new GeneralSecurityException("IV size is not set");
        }
        if (this.zzc == null) {
            throw new GeneralSecurityException("Tag size is not set");
        }
        int iIntValue = num.intValue();
        this.zzb.intValue();
        this.zzc.intValue();
        return new zzev(iIntValue, 12, 16, this.zzd, null);
    }

    public final zzes zzd(zzet zzetVar) {
        this.zzd = zzetVar;
        return this;
    }

    /* synthetic */ zzes(zzer zzerVar) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        this.zzd = zzet.zzc;
    }
}
