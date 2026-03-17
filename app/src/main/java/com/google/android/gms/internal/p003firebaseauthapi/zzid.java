package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes9.dex */
final class zzid implements zzbg {
    private final zzcj zza;
    private final zzny zzb;
    private final zzny zzc;

    public zzid(zzcj zzcjVar) {
        zzny zznyVarZza;
        this.zza = zzcjVar;
        if (zzcjVar.zzf()) {
            zznz zznzVarZzb = zzkp.zza().zzb();
            zzoe zzoeVarZza = zzkm.zza(zzcjVar);
            this.zzb = zznzVarZzb.zza(zzoeVarZza, "daead", "encrypt");
            zznyVarZza = zznzVarZzb.zza(zzoeVarZza, "daead", "decrypt");
        } else {
            zznyVarZza = zzkm.zza;
            this.zzb = zznyVarZza;
        }
        this.zzc = zznyVarZza;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbg
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length > 5) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, length);
            for (zzcf zzcfVar : this.zza.zze(bArrCopyOf)) {
                try {
                    byte[] bArrZza = ((zzbg) zzcfVar.zze()).zza(bArrCopyOfRange, bArr2);
                    zzcfVar.zza();
                    int length2 = bArrCopyOfRange.length;
                    return bArrZza;
                } catch (GeneralSecurityException e) {
                    zzie.zza.logp(Level.INFO, "com.google.crypto.tink.daead.DeterministicAeadWrapper$WrappedDeterministicAead", "decryptDeterministically", "ciphertext prefix matches a key, but cannot decrypt: ".concat(e.toString()));
                }
            }
        }
        for (zzcf zzcfVar2 : this.zza.zze(zzbf.zza)) {
            try {
                byte[] bArrZza2 = ((zzbg) zzcfVar2.zze()).zza(bArr, bArr2);
                zzcfVar2.zza();
                int length3 = bArr.length;
                return bArrZza2;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
