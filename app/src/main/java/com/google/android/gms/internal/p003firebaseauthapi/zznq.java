package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes9.dex */
final class zznq implements zzcb {
    private final zzcj zza;
    private final zzny zzb;
    private final zzny zzc;

    /* synthetic */ zznq(zzcj zzcjVar, zznp zznpVar) {
        zzny zznyVarZza;
        this.zza = zzcjVar;
        if (zzcjVar.zzf()) {
            zznz zznzVarZzb = zzkp.zza().zzb();
            zzoe zzoeVarZza = zzkm.zza(zzcjVar);
            this.zzb = zznzVarZzb.zza(zzoeVarZza, "mac", "compute");
            zznyVarZza = zznzVarZzb.zza(zzoeVarZza, "mac", "verify");
        } else {
            zznyVarZza = zzkm.zza;
            this.zzb = zznyVarZza;
        }
        this.zzc = zznyVarZza;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzcb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length <= 5) {
            throw new GeneralSecurityException("tag too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, length);
        for (zzcf zzcfVar : this.zza.zze(bArrCopyOf)) {
            try {
                ((zzcb) zzcfVar.zze()).zza(bArrCopyOfRange, zzcfVar.zzc().equals(zztt.LEGACY) ? zzuk.zzb(bArr2, zznr.zzb) : bArr2);
                zzcfVar.zza();
                return;
            } catch (GeneralSecurityException e) {
                zznr.zza.logp(Level.INFO, "com.google.crypto.tink.mac.MacWrapper$WrappedMac", "verifyMac", "tag prefix matches a key, but cannot verify: ".concat(e.toString()));
            }
        }
        for (zzcf zzcfVar2 : this.zza.zze(zzbf.zza)) {
            try {
                ((zzcb) zzcfVar2.zze()).zza(bArr, bArr2);
                zzcfVar2.zza();
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("invalid MAC");
    }
}
