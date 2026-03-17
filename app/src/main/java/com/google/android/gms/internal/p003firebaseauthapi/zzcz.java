package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcz {

    @Nullable
    private zzdk zza = null;

    @Nullable
    private zzvw zzb = null;

    @Nullable
    private zzvw zzc = null;

    @Nullable
    private Integer zzd = null;

    private zzcz() {
    }

    public final zzdb zze() throws GeneralSecurityException {
        zzvv zzvvVarZzb;
        zzdk zzdkVar = this.zza;
        if (zzdkVar == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        zzvw zzvwVar = this.zzb;
        if (zzvwVar == null || this.zzc == null) {
            throw new GeneralSecurityException("Cannot build without key material");
        }
        if (zzdkVar.zza() != zzvwVar.zza()) {
            throw new GeneralSecurityException("AES key size mismatch");
        }
        if (zzdkVar.zzc() != this.zzc.zza()) {
            throw new GeneralSecurityException("HMAC key size mismatch");
        }
        if (this.zza.zze() && this.zzd == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zze() && this.zzd != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzd() == zzdi.zzc) {
            zzvvVarZzb = zzvv.zzb(new byte[0]);
        } else if (this.zza.zzd() == zzdi.zzb) {
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzd.intValue()).array());
        } else {
            if (this.zza.zzd() != zzdi.zza) {
                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzd()))));
            }
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzd.intValue()).array());
        }
        return new zzdb(this.zza, this.zzb, this.zzc, zzvvVarZzb, this.zzd, null);
    }

    public final zzcz zzd(zzdk zzdkVar) {
        this.zza = zzdkVar;
        return this;
    }

    public final zzcz zzc(@Nullable Integer num) {
        this.zzd = num;
        return this;
    }

    public final zzcz zzb(zzvw zzvwVar) {
        this.zzc = zzvwVar;
        return this;
    }

    public final zzcz zza(zzvw zzvwVar) {
        this.zzb = zzvwVar;
        return this;
    }

    /* synthetic */ zzcz(zzcy zzcyVar) {
    }
}
