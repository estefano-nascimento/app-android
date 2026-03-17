package x;

import android.util.Base64;
import br.com.xpinc.xmd.common.crypto.model.CipherModel;
import br.com.xpinc.xmd.external.exception.Codes;
import br.com.xpinc.xmd.external.exception.XmdException;
import com.dynatrace.android.agent.AdkSettings;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements z4 {
    public final String FlutterError;
    public final String IsEnabledMessage;

    @Override // x.z4
    public final CipherModel FlutterError(String str, String str2, String str3, String str4) throws XmdException, BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException {
        String strColorUtils;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        if (str4 != null && (strColorUtils = j.ColorUtils(str4, str2)) != null) {
            str2 = strColorUtils;
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        Intrinsics.checkNotNullExpressionValue(cipher, "");
        byte[] bArrDecode = Base64.decode(str2, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDecode, 0, bArrDecode.length, "AES");
        byte[] bArrDecode2 = Base64.decode(str3, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode2, "");
        Cipher cipherFlutterError = FlutterError(cipher, 2, secretKeySpec, bArrDecode2);
        byte[] bArrDecode3 = Base64.decode(str, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode3, "");
        byte[] bArrDoFinal = cipherFlutterError.doFinal(bArrDecode3);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "");
        return new CipherModel(str3, new String(bArrDoFinal, Charsets.UTF_8), AdkSettings.PLATFORM_TYPE_MOBILE);
    }

    @Override // x.z4
    public final CipherModel IsEnabledMessageCompanion(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        byte[] seed = SecureRandom.getSeed(16);
        Intrinsics.checkNotNullExpressionValue(seed, "");
        return ColorUtilsCompanion(str, this.FlutterError, seed, this.IsEnabledMessage);
    }

    @Override // x.z4
    public final CipherModel ColorUtilsCompanion(String str, String str2, byte[] bArr, String str3) throws XmdException, NoSuchPaddingException, NoSuchAlgorithmException {
        String strColorUtils;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        if (str3 != null && (strColorUtils = j.ColorUtils(str3, str2)) != null) {
            str2 = strColorUtils;
        }
        if (bArr == null) {
            bArr = SecureRandom.getSeed(16);
            Intrinsics.checkNotNullExpressionValue(bArr, "");
        } else if (bArr.length != 16) {
            throw new XmdException(Codes.CODE_111, null, 2, null);
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        Intrinsics.checkNotNullExpressionValue(cipher, "");
        try {
            byte[] bArrDecode = Base64.decode(str2, 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
            Cipher cipherFlutterError = FlutterError(cipher, 1, new SecretKeySpec(bArrDecode, 0, bArrDecode.length, "AES"), bArr);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            try {
                byte[] bArrDoFinal = cipherFlutterError.doFinal(bytes);
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "");
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "");
                String strEncodeToString2 = Base64.encodeToString(bArrDoFinal, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "");
                return new CipherModel(strEncodeToString, strEncodeToString2, AdkSettings.PLATFORM_TYPE_MOBILE);
            } catch (IllegalStateException unused) {
                throw new XmdException(Codes.CODE_106, null, 2, null);
            } catch (BadPaddingException unused2) {
                throw new XmdException(Codes.CODE_108, null, 2, null);
            } catch (IllegalBlockSizeException unused3) {
                throw new XmdException(Codes.CODE_107, null, 2, null);
            }
        } catch (IllegalArgumentException unused4) {
            throw new XmdException(Codes.CODE_110, null, 2, null);
        }
    }

    private static Cipher FlutterError(Cipher cipher, int i, SecretKeySpec secretKeySpec, byte[] bArr) throws XmdException {
        try {
            cipher.init(i, secretKeySpec, new IvParameterSpec(bArr));
            return cipher;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new XmdException(Codes.CODE_105, null, 2, null);
        } catch (IllegalArgumentException unused2) {
            throw new XmdException(Codes.CODE_104, null, 2, null);
        } catch (UnsupportedOperationException unused3) {
            throw new XmdException(Codes.CODE_101, null, 2, null);
        } catch (InvalidAlgorithmParameterException unused4) {
            throw new XmdException(Codes.CODE_103, null, 2, null);
        } catch (InvalidKeyException unused5) {
            throw new XmdException(Codes.CODE_102, null, 2, null);
        } catch (Exception unused6) {
            throw new XmdException(Codes.CODE_100, null, 2, null);
        }
    }

    public a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.FlutterError = str;
        this.IsEnabledMessage = str2;
    }
}
