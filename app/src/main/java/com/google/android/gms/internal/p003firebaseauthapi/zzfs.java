package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzfs extends zzcs {
    private final zzfx zza;
    private final zzvw zzb;
    private final zzvv zzc;

    @Nullable
    private final Integer zzd;

    public static zzfs zza(zzfw zzfwVar, zzvw zzvwVar, @Nullable Integer num) throws GeneralSecurityException {
        zzvv zzvvVarZzb;
        zzfw zzfwVar2 = zzfw.zzc;
        if (zzfwVar != zzfwVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + zzfwVar.toString() + " the value of idRequirement must be non-null");
        }
        if (zzfwVar == zzfwVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzvwVar.zza() != 32) {
            throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + zzvwVar.zza());
        }
        zzfx zzfxVarZzb = zzfx.zzb(zzfwVar);
        if (zzfxVarZzb.zza() == zzfwVar2) {
            zzvvVarZzb = zzvv.zzb(new byte[0]);
        } else if (zzfxVarZzb.zza() == zzfw.zzb) {
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(num.intValue()).array());
        } else {
            if (zzfxVarZzb.zza() != zzfw.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzfxVarZzb.zza().toString()));
            }
            zzvvVarZzb = zzvv.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        }
        return new zzfs(zzfxVarZzb, zzvwVar, zzvvVarZzb, num);
    }

    private zzfs(zzfx zzfxVar, zzvw zzvwVar, zzvv zzvvVar, @Nullable Integer num) {
        this.zza = zzfxVar;
        this.zzb = zzvwVar;
        this.zzc = zzvvVar;
        this.zzd = num;
    }
}
