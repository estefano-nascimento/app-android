package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzdu {

    @Nullable
    private zzee zza = null;

    @Nullable
    private zzvw zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzdu() {
    }

    public final zzdw zzd() throws GeneralSecurityException {
        zzvw zzvwVar;
        zzvv zzvvVarZzb;
        zzee zzeeVar = this.zza;
        if (zzeeVar == null || (zzvwVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzeeVar.zza() != zzvwVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzeeVar.zzc() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zzc() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzb() == zzec.zzc) {
            zzvvVarZzb = zzvv.zzb(new byte[0]);
        } else if (this.zza.zzb() == zzec.zzb) {
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
        } else {
            if (this.zza.zzb() != zzec.zza) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzb()))));
            }
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
        }
        return new zzdw(this.zza, this.zzb, zzvvVarZzb, this.zzc, null);
    }

    public final zzdu zzc(zzee zzeeVar) {
        this.zza = zzeeVar;
        return this;
    }

    public final zzdu zzb(zzvw zzvwVar) {
        this.zzb = zzvwVar;
        return this;
    }

    public final zzdu zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    /* synthetic */ zzdu(zzdt zzdtVar) {
    }
}
