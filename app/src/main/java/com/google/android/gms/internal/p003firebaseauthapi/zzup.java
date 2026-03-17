package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes9.dex */
public final class zzup {
    private final ECPrivateKey zza;

    public final byte[] zza(byte[] bArr, String str, byte[] bArr2, byte[] bArr3, int i, int i2) throws GeneralSecurityException {
        byte[] bArrZzf = zzur.zzf(this.zza, zzur.zzh(this.zza.getParams(), i2, bArr));
        int i3 = 1;
        byte[] bArrZzb = zzuk.zzb(bArr, bArrZzf);
        Mac mac = (Mac) zzva.zzb.zza(str);
        if (i > mac.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        if (bArr2 == null || bArr2.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr2, str));
        }
        byte[] bArrDoFinal = mac.doFinal(bArrZzb);
        byte[] bArr4 = new byte[i];
        mac.init(new SecretKeySpec(bArrDoFinal, str));
        byte[] bArrDoFinal2 = new byte[0];
        int i4 = 0;
        while (true) {
            mac.update(bArrDoFinal2);
            mac.update((byte[]) null);
            mac.update((byte) i3);
            bArrDoFinal2 = mac.doFinal();
            int length = bArrDoFinal2.length;
            int i5 = i4 + length;
            if (i5 >= i) {
                System.arraycopy(bArrDoFinal2, 0, bArr4, i4, i - i4);
                return bArr4;
            }
            System.arraycopy(bArrDoFinal2, 0, bArr4, i4, length);
            i3++;
            i4 = i5;
        }
    }

    public zzup(ECPrivateKey eCPrivateKey) {
        this.zza = eCPrivateKey;
    }
}
