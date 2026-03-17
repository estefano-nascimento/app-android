package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzfc {

    @Nullable
    private zzfm zza = null;

    @Nullable
    private zzvw zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzfc() {
    }

    public final zzfe zzd() throws GeneralSecurityException {
        zzvw zzvwVar;
        zzvv zzvvVarZzb;
        zzfm zzfmVar = this.zza;
        if (zzfmVar == null || (zzvwVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzfmVar.zza() != zzvwVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzfmVar.zzc() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zzc() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzb() == zzfk.zzc) {
            zzvvVarZzb = zzvv.zzb(new byte[0]);
        } else if (this.zza.zzb() == zzfk.zzb) {
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
        } else {
            if (this.zza.zzb() != zzfk.zza) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzb()))));
            }
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
        }
        return new zzfe(this.zza, this.zzb, zzvvVarZzb, this.zzc, null);
    }

    public final zzfc zzc(zzfm zzfmVar) {
        this.zza = zzfmVar;
        return this;
    }

    public final zzfc zzb(zzvw zzvwVar) {
        this.zzb = zzvwVar;
        return this;
    }

    public final zzfc zza(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    /* synthetic */ zzfc(zzfb zzfbVar) {
    }
}
