package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzel {

    @Nullable
    private zzev zza = null;

    @Nullable
    private zzvw zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzel() {
    }

    public final zzen zzd() throws GeneralSecurityException {
        zzvw zzvwVar;
        zzvv zzvvVarZzb;
        zzev zzevVar = this.zza;
        if (zzevVar == null || (zzvwVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzevVar.zza() != zzvwVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzevVar.zzc() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zzc() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzb() == zzet.zzc) {
            zzvvVarZzb = zzvv.zzb(new byte[0]);
        } else if (this.zza.zzb() == zzet.zzb) {
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
        } else {
            if (this.zza.zzb() != zzet.zza) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzb()))));
            }
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
        }
        return new zzen(this.zza, this.zzb, zzvvVarZzb, this.zzc, null);
    }

    public final zzel zzc(zzev zzevVar) {
        this.zza = zzevVar;
        return this;
    }

    public final zzel zzb(zzvw zzvwVar) {
        this.zzb = zzvwVar;
        return this;
    }

    public final zzel zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    /* synthetic */ zzel(zzek zzekVar) {
    }
}
