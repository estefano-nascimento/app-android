package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzgk extends zzcs {
    private final zzgp zza;
    private final zzvw zzb;
    private final zzvv zzc;

    @Nullable
    private final Integer zzd;

    public static zzgk zza(zzgo zzgoVar, zzvw zzvwVar, @Nullable Integer num) throws GeneralSecurityException {
        zzvv zzvvVarZzb;
        zzgo zzgoVar2 = zzgo.zzc;
        if (zzgoVar != zzgoVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + zzgoVar.toString() + " the value of idRequirement must be non-null");
        }
        if (zzgoVar == zzgoVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzvwVar.zza() != 32) {
            throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + zzvwVar.zza());
        }
        zzgp zzgpVarZzb = zzgp.zzb(zzgoVar);
        if (zzgpVarZzb.zza() == zzgoVar2) {
            zzvvVarZzb = zzvv.zzb(new byte[0]);
        } else if (zzgpVarZzb.zza() == zzgo.zzb) {
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        } else {
            if (zzgpVarZzb.zza() != zzgo.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzgpVarZzb.zza().toString()));
            }
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        return new zzgk(zzgpVarZzb, zzvwVar, zzvvVarZzb, num);
    }

    private zzgk(zzgp zzgpVar, zzvw zzvwVar, zzvv zzvvVar, @Nullable Integer num) {
        this.zza = zzgpVar;
        this.zzb = zzvwVar;
        this.zzc = zzvvVar;
        this.zzd = num;
    }
}
