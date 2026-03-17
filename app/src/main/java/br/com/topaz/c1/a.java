package br.com.topaz.c1;

import android.util.Base64;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import com.dynatrace.android.agent.AdkSettings;
import com.google.common.base.Ascii;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    private static final int[] a = {1, 10, 100, 1000, 10000, AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND, 1000000, 10000000, 100000000};

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected byte[] a(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.c1.a.a(java.lang.String):byte[]");
    }

    public String a(String str, long j, int i, int i2, boolean z) throws NoSuchAlgorithmException, InvalidKeyException {
        if (i2 == 0 || i == 0 || str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }
        String hexString = Long.toHexString(j / ((long) i2));
        byte[] bArrA = z ? a(str) : b(str);
        while (hexString.length() < 16) {
            StringBuilder sb = new StringBuilder(AdkSettings.PLATFORM_TYPE_MOBILE);
            sb.append(hexString);
            hexString = sb.toString();
        }
        byte[] bArrA2 = a("HmacSHA1", bArrA, c(hexString));
        int i3 = bArrA2[bArrA2.length - 1] & Ascii.SI;
        String string = Integer.toString(((bArrA2[i3 + 3] & 255) | ((((bArrA2[i3] & 127) << 24) | ((bArrA2[i3 + 1] & 255) << 16)) | ((bArrA2[i3 + 2] & 255) << 8))) % a[i]);
        while (string.length() < i) {
            StringBuilder sb2 = new StringBuilder(AdkSettings.PLATFORM_TYPE_MOBILE);
            sb2.append(string);
            string = sb2.toString();
        }
        return string;
    }

    protected static byte[] c(String str) {
        StringBuilder sb = new StringBuilder("10");
        sb.append(str);
        byte[] byteArray = new BigInteger(sb.toString(), 16).toByteArray();
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            bArr[i] = byteArray[i2];
            i = i2;
        }
        return bArr;
    }

    private byte[] b(String str) {
        return Base64.decode(str, 0);
    }

    protected static byte[] a(String str, byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance(str);
        mac.init(new SecretKeySpec(bArr, "RAW"));
        return mac.doFinal(bArr2);
    }
}
