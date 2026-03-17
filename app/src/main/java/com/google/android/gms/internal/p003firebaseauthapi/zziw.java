package com.google.android.gms.internal.p003firebaseauthapi;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class zziw {
    private static final byte[] zza = new byte[0];
    private final zziv zzb;
    private final BigInteger zzc;
    private final byte[] zzd;
    private final byte[] zze;
    private final byte[] zzf;
    private BigInteger zzg = BigInteger.ZERO;

    static zziw zzb(byte[] bArr, byte[] bArr2, zziz zzizVar, zziu zziuVar, zziv zzivVar, byte[] bArr3) throws GeneralSecurityException {
        byte[] bArrZzb = zzjh.zzb(zzizVar.zzb(), zziuVar.zzc(), zzivVar.zzb());
        byte[] bArr4 = zzjh.zzl;
        byte[] bArr5 = zza;
        byte[] bArrZzb2 = zzuk.zzb(zzjh.zza, zziuVar.zze(bArr4, bArr5, "psk_id_hash", bArrZzb), zziuVar.zze(zzjh.zzl, bArr3, "info_hash", bArrZzb));
        byte[] bArrZze = zziuVar.zze(bArr2, bArr5, "secret", bArrZzb);
        return new zziw(bArr, zziuVar.zzd(bArrZze, bArrZzb2, Constants.KEY, bArrZzb, zzivVar.zza()), zziuVar.zzd(bArrZze, bArrZzb2, "base_nonce", bArrZzb, 12), BigInteger.ONE.shiftLeft(96).subtract(BigInteger.ONE), zzivVar);
    }

    private final byte[] zzc() throws GeneralSecurityException {
        byte[] bArrZzc;
        synchronized (this) {
            byte[] bArr = this.zze;
            BigInteger bigInteger = this.zzg;
            if (bigInteger.signum() == -1) {
                throw new IllegalArgumentException("integer must be nonnegative");
            }
            byte[] byteArray = bigInteger.toByteArray();
            int length = byteArray.length;
            if (length != 12) {
                if (length > 13) {
                    throw new GeneralSecurityException("integer too large");
                }
                if (length != 13) {
                    byte[] bArr2 = new byte[12];
                    System.arraycopy(byteArray, 0, bArr2, 12 - length, length);
                    byteArray = bArr2;
                } else {
                    if (byteArray[0] != 0) {
                        throw new GeneralSecurityException("integer too large");
                    }
                    byteArray = Arrays.copyOfRange(byteArray, 1, 13);
                }
            }
            bArrZzc = zzuk.zzc(bArr, byteArray);
            if (this.zzg.compareTo(this.zzc) >= 0) {
                throw new GeneralSecurityException("message limit reached");
            }
            this.zzg = this.zzg.add(BigInteger.ONE);
        }
        return bArrZzc;
    }

    final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return this.zzb.zzc(this.zzd, zzc(), bArr, bArr2);
    }

    private zziw(byte[] bArr, byte[] bArr2, byte[] bArr3, BigInteger bigInteger, zziv zzivVar) {
        this.zzf = bArr;
        this.zzd = bArr2;
        this.zze = bArr3;
        this.zzc = bigInteger;
        this.zzb = zzivVar;
    }
}
