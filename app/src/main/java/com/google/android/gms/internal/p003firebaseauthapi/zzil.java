package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes9.dex */
final class zzil implements zzbh {
    private final zzcj zza;
    private final zzny zzb;

    public zzil(zzcj zzcjVar) {
        this.zza = zzcjVar;
        this.zzb = zzcjVar.zzf() ? zzkp.zza().zzb().zza(zzkm.zza(zzcjVar), "hybrid_decrypt", "decrypt") : zzkm.zza;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbh
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length > 5) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, length);
            for (zzcf zzcfVar : this.zza.zze(bArrCopyOfRange)) {
                try {
                    byte[] bArrZza = ((zzbh) zzcfVar.zze()).zza(bArrCopyOfRange2, null);
                    zzcfVar.zza();
                    int length2 = bArrCopyOfRange2.length;
                    return bArrZza;
                } catch (GeneralSecurityException e) {
                    zzim.zza.logp(Level.INFO, "com.google.crypto.tink.hybrid.HybridDecryptWrapper$WrappedHybridDecrypt", "decrypt", "ciphertext prefix matches a key, but cannot decrypt: ".concat(String.valueOf(e.toString())));
                }
            }
        }
        for (zzcf zzcfVar2 : this.zza.zze(zzbf.zza)) {
            try {
                byte[] bArrZza2 = ((zzbh) zzcfVar2.zze()).zza(bArr, null);
                zzcfVar2.zza();
                int length3 = bArr.length;
                return bArrZza2;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
