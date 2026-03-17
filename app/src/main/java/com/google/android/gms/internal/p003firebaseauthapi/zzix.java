package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class zzix implements zzbh {
    private static final byte[] zza = new byte[0];
    private final zzja zzb;
    private final zziz zzc;
    private final zziv zzd;
    private final int zze;
    private final zziu zzf;

    static zzix zzb(zzsf zzsfVar) throws GeneralSecurityException {
        int i;
        zzja zzjaVarZzc;
        if (!zzsfVar.zzk()) {
            throw new IllegalArgumentException("HpkePrivateKey is missing public_key field.");
        }
        if (!zzsfVar.zze().zzl()) {
            throw new IllegalArgumentException("HpkePrivateKey.public_key is missing params field.");
        }
        if (zzsfVar.zzf().zzp()) {
            throw new IllegalArgumentException("HpkePrivateKey.private_key is empty.");
        }
        zzsc zzscVarZzb = zzsfVar.zze().zzb();
        zziz zzizVarZzb = zzjb.zzb(zzscVarZzb);
        zziu zziuVarZzc = zzjb.zzc(zzscVarZzb);
        zziv zzivVarZza = zzjb.zza(zzscVarZzb);
        int iZzf = zzscVarZzb.zzf();
        int i2 = iZzf - 2;
        if (i2 == 1) {
            i = 32;
        } else if (i2 == 2) {
            i = 65;
        } else if (i2 == 3) {
            i = 97;
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("Unable to determine KEM-encoding length for ".concat(zzrw.zza(iZzf)));
            }
            i = 133;
        }
        int iZzf2 = zzsfVar.zze().zzb().zzf() - 2;
        if (iZzf2 == 1) {
            zzjaVarZzc = zzjl.zzc(zzsfVar.zzf().zzq());
        } else {
            if (iZzf2 != 2 && iZzf2 != 3 && iZzf2 != 4) {
                throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
            }
            zzjaVarZzc = zzjj.zzc(zzsfVar.zzf().zzq(), zzsfVar.zze().zzg().zzq(), zzjh.zzg(zzsfVar.zze().zzb().zzf()));
        }
        return new zzix(zzjaVarZzc, zzizVarZzb, zziuVarZzc, zzivVarZza, i);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbh
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i = this.zze;
        if (length < i) {
            throw new GeneralSecurityException("Ciphertext is too short.");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, this.zze, length);
        zzja zzjaVar = this.zzb;
        zziz zzizVar = this.zzc;
        zziu zziuVar = this.zzf;
        zziv zzivVar = this.zzd;
        return zziw.zzb(bArrCopyOf, zzizVar.zza(bArrCopyOf, zzjaVar), zzizVar, zziuVar, zzivVar, new byte[0]).zza(bArrCopyOfRange, zza);
    }

    private zzix(zzja zzjaVar, zziz zzizVar, zziu zziuVar, zziv zzivVar, int i) {
        this.zzb = zzjaVar;
        this.zzc = zzizVar;
        this.zzf = zziuVar;
        this.zzd = zzivVar;
        this.zze = i;
    }
}
