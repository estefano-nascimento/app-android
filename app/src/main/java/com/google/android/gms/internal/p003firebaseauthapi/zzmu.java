package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmu {

    @Nullable
    private zzng zza = null;

    @Nullable
    private zzvw zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzmu() {
    }

    public final zzmw zzd() throws GeneralSecurityException {
        zzvw zzvwVar;
        zzvv zzvvVarZzb;
        zzng zzngVar = this.zza;
        if (zzngVar == null || (zzvwVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzngVar.zza() != zzvwVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzngVar.zzd() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zzd() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzc() == zzne.zzd) {
            zzvvVarZzb = zzvv.zzb(new byte[0]);
        } else if (this.zza.zzc() == zzne.zzc || this.zza.zzc() == zzne.zzb) {
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
        } else {
            if (this.zza.zzc() != zzne.zza) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzc()))));
            }
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
        }
        return new zzmw(this.zza, this.zzb, zzvvVarZzb, this.zzc, null);
    }

    public final zzmu zzc(zzng zzngVar) {
        this.zza = zzngVar;
        return this;
    }

    public final zzmu zzb(zzvw zzvwVar) {
        this.zzb = zzvwVar;
        return this;
    }

    public final zzmu zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    /* synthetic */ zzmu(zzmt zzmtVar) {
    }
}
