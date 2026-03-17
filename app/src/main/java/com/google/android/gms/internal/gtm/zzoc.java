package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzoc extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        byte[] bArrZzb;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0);
        if (zzqwVarArr[0] == zzra.zze) {
            return zzra.zze;
        }
        String strZzd = zzju.zzd(zzqwVarArr[0]);
        String strZzd2 = (length <= 1 || zzqwVarArr[1] == zzra.zze) ? "MD5" : zzju.zzd(zzqwVarArr[1]);
        String strZzd3 = (length <= 2 || zzqwVarArr[2] == zzra.zze) ? "text" : zzju.zzd(zzqwVarArr[2]);
        if ("text".equals(strZzd3)) {
            bArrZzb = strZzd.getBytes();
        } else {
            if (!"base16".equals(strZzd3)) {
                String strValueOf = String.valueOf(strZzd3);
                throw new RuntimeException(strValueOf.length() != 0 ? "Hash: Unknown input format: ".concat(strValueOf) : new String("Hash: Unknown input format: "));
            }
            bArrZzb = zzgf.zzb(strZzd);
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(strZzd2);
            messageDigest.update(bArrZzb);
            return new zzrh(zzgf.zza(messageDigest.digest()));
        } catch (NoSuchAlgorithmException e) {
            String strValueOf2 = String.valueOf(strZzd2);
            throw new RuntimeException(strValueOf2.length() != 0 ? "Hash: Unknown algorithm: ".concat(strValueOf2) : new String("Hash: Unknown algorithm: "), e);
        }
    }
}
