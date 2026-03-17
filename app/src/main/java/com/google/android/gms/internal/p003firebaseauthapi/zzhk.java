package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhk {

    @Nullable
    private zzhu zza = null;

    @Nullable
    private zzvw zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzhk() {
    }

    public final zzhm zzd() throws GeneralSecurityException {
        zzvw zzvwVar;
        zzvv zzvvVarZzb;
        zzhu zzhuVar = this.zza;
        if (zzhuVar == null || (zzvwVar = this.zzb) == null) {
            throw new IllegalArgumentException("Cannot build without parameters and/or key material");
        }
        if (zzhuVar.zza() != zzvwVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhuVar.zzc() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zzc() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzb() == zzhs.zzc) {
            zzvvVarZzb = zzvv.zzb(new byte[0]);
        } else if (this.zza.zzb() == zzhs.zzb) {
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
        } else {
            if (this.zza.zzb() != zzhs.zza) {
                throw new IllegalStateException("Unknown AesSivParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzb()))));
            }
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
        }
        return new zzhm(this.zza, this.zzb, zzvvVarZzb, this.zzc, null);
    }

    public final zzhk zzc(zzhu zzhuVar) {
        this.zza = zzhuVar;
        return this;
    }

    public final zzhk zzb(zzvw zzvwVar) {
        this.zzb = zzvwVar;
        return this;
    }

    public final zzhk zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    /* synthetic */ zzhk(zzhj zzhjVar) {
    }
}
