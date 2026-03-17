package br.com.xpinc.plugin.xpcipher.algorithms;

import android.util.Base64;
import br.com.xpinc.plugin.xpcipher.XPCipher;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0006*\u00020\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011"}, d2 = {"Lbr/com/xpinc/plugin/xpcipher/algorithms/XPCipherRSA;", "Lbr/com/xpinc/plugin/xpcipher/XPCipher;", "<init>", "()V", "", "p0", "p1", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ColorUtils", "Ljava/security/PrivateKey;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/security/PrivateKey;", "Ljava/security/PublicKey;", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/security/PublicKey;", "Ljavax/crypto/Cipher;", "Ljavax/crypto/Cipher;", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XPCipherRSA implements XPCipher {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Cipher FlutterError = Cipher.getInstance("RSA/ECB/OAEPWithSHA-512AndMGF1Padding");

    @Override // br.com.xpinc.plugin.xpcipher.XPCipher
    public final String ColorUtils(String p0, String p1) throws InvalidKeySpecException, InvalidKeyException {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError.init(1, ColorUtilsCompanion(p0));
        Cipher cipher = this.FlutterError;
        byte[] bytes = p1.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "");
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return strEncodeToString;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.plugin.xpcipher.XPCipher
    public final String IsEnabledMessage(String p0, String p1) throws BadPaddingException, InvalidKeySpecException, IllegalBlockSizeException, InvalidKeyException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError.init(2, IsEnabledMessageCompanion(p0));
        byte[] bArrDoFinal = this.FlutterError.doFinal(Base64.decode(p1, 0));
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "");
        String str = new String(bArrDoFinal, Charsets.UTF_8);
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PublicKey ColorUtilsCompanion(String p0) throws InvalidKeySpecException {
        int i = 2 % 2;
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(p0, 0)));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "");
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return publicKeyGeneratePublic;
    }

    private static PrivateKey IsEnabledMessageCompanion(String p0) throws InvalidKeySpecException {
        int i = 2 % 2;
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(p0, 0)));
        Intrinsics.checkNotNullExpressionValue(privateKeyGeneratePrivate, "");
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return privateKeyGeneratePrivate;
    }
}
