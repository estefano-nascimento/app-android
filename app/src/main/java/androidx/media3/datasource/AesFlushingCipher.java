package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
public final class AesFlushingCipher {
    private final int ColorUtils;
    private final Cipher ColorUtilsCompanion;
    private int FlutterError;
    private final byte[] IsEnabledMessage;
    private final byte[] IsEnabledMessageCompanion;

    public AesFlushingCipher(int i, byte[] bArr, String str, long j) {
        this(i, bArr, FlutterError(str), j);
    }

    private AesFlushingCipher(int i, byte[] bArr, long j, long j2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            this.ColorUtilsCompanion = cipher;
            int blockSize = cipher.getBlockSize();
            this.ColorUtils = blockSize;
            this.IsEnabledMessage = new byte[blockSize];
            this.IsEnabledMessageCompanion = new byte[blockSize];
            long j3 = blockSize;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            cipher.init(i, new SecretKeySpec(bArr, Util.ColorUtils(cipher.getAlgorithm(), "/")[0]), new IvParameterSpec(ByteBuffer.allocate(16).putLong(j).putLong(j4).array()));
            if (i2 != 0) {
                byte[] bArr2 = new byte[i2];
                ColorUtilsCompanion(bArr2, 0, i2, bArr2, 0);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    public final void ColorUtilsCompanion(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i;
        do {
            int i5 = this.FlutterError;
            if (i5 > 0) {
                bArr2[i3] = (byte) (bArr[i4] ^ this.IsEnabledMessageCompanion[this.ColorUtils - i5]);
                i3++;
                i4++;
                this.FlutterError = i5 - 1;
                i2--;
            } else {
                int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(bArr, i4, i2, bArr2, i3);
                if (i2 == iIsEnabledMessageCompanion) {
                    return;
                }
                int i6 = i2 - iIsEnabledMessageCompanion;
                int i7 = 0;
                Assertions.FlutterError(i6 < this.ColorUtils);
                int i8 = i3 + iIsEnabledMessageCompanion;
                int i9 = this.ColorUtils - i6;
                this.FlutterError = i9;
                Assertions.FlutterError(IsEnabledMessageCompanion(this.IsEnabledMessage, 0, i9, this.IsEnabledMessageCompanion, 0) == this.ColorUtils);
                while (i7 < i6) {
                    bArr2[i8] = this.IsEnabledMessageCompanion[i7];
                    i7++;
                    i8++;
                }
                return;
            }
        } while (i2 != 0);
    }

    private int IsEnabledMessageCompanion(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        try {
            return this.ColorUtilsCompanion.update(bArr, i, i2, bArr2, i3);
        } catch (ShortBufferException e) {
            throw new RuntimeException(e);
        }
    }

    private static long FlutterError(String str) {
        long j = 0;
        if (str == null) {
            return 0L;
        }
        for (int i = 0; i < str.length(); i++) {
            long jCharAt = j ^ ((long) str.charAt(i));
            j = jCharAt + (jCharAt << 1) + (jCharAt << 4) + (jCharAt << 5) + (jCharAt << 7) + (jCharAt << 8) + (jCharAt << 40);
        }
        return j;
    }
}
