package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzly {

    @Nullable
    private zzmj zza = null;

    @Nullable
    private zzvw zzb = null;

    @Nullable
    private Integer zzc = null;

    private zzly() {
    }

    public final zzma zzd() throws GeneralSecurityException {
        zzvw zzvwVar;
        zzvv zzvvVarZzb;
        zzmj zzmjVar = this.zza;
        if (zzmjVar == null || (zzvwVar = this.zzb) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzmjVar.zza() != zzvwVar.zza()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzmjVar.zzd() && this.zzc == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.zza.zzd() && this.zzc != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.zza.zzc() == zzmh.zzd) {
            zzvvVarZzb = zzvv.zzb(new byte[0]);
        } else if (this.zza.zzc() == zzmh.zzc || this.zza.zzc() == zzmh.zzb) {
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(this.zzc.intValue()).array());
        } else {
            if (this.zza.zzc() != zzmh.zza) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(String.valueOf(this.zza.zzc()))));
            }
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(this.zzc.intValue()).array());
        }
        return new zzma(this.zza, this.zzb, zzvvVarZzb, this.zzc, null);
    }

    public final zzly zzc(zzmj zzmjVar) {
        this.zza = zzmjVar;
        return this;
    }

    public final zzly zzb(@Nullable Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzly zza(zzvw zzvwVar) throws GeneralSecurityException {
        this.zzb = zzvwVar;
        return this;
    }

    /* synthetic */ zzly(zzlx zzlxVar) {
    }
}
