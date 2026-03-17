package br.com.oiti.certiface.data.util;

import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.util.encoders.Base64;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012"}, d2 = {"Lbr/com/oiti/certiface/data/util/CryptoData;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "Ljavax/crypto/Cipher;", "FlutterError", "Ljavax/crypto/Cipher;", "IsEnabledMessage", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "Ljavax/crypto/spec/IvParameterSpec;", "Ljavax/crypto/spec/IvParameterSpec;", "Ljavax/crypto/spec/SecretKeySpec;", "Ljavax/crypto/spec/SecretKeySpec;", "Companion"}, k = 1, mv = {1, 4, 2})
public final class CryptoData {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final SecretKeySpec IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Cipher IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final IvParameterSpec ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    public CryptoData(String str) throws NoSuchPaddingException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(str, "");
        Security.addProvider(new BouncyCastleProvider());
        String strSubstring = str.substring(0, 16);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        this.FlutterError = strSubstring;
        String string = StringsKt.reversed((CharSequence) str).toString();
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring2 = string.substring(0, 16);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
        this.ColorUtils = strSubstring2;
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        Intrinsics.checkNotNullExpressionValue(cipher, "");
        this.IsEnabledMessage = cipher;
        Charset charset = Charsets.UTF_8;
        if (strSubstring == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        this.IsEnabledMessageCompanion = new SecretKeySpec(bytes, "AES");
        Charset charset2 = Charsets.UTF_8;
        if (strSubstring2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes2 = strSubstring2.getBytes(charset2);
        Intrinsics.checkNotNullExpressionValue(bytes2, "");
        this.ColorUtilsCompanion = new IvParameterSpec(bytes2);
    }

    public final String IsEnabledMessageCompanion(String p0) throws InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.init(1, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        String strPadEnd$default = StringsKt.padEnd$default(p0, p0.length() + (16 - (p0.length() % 16)), (char) 0, 2, (Object) null);
        Cipher cipher = this.IsEnabledMessage;
        Charset charset = Charsets.UTF_8;
        if (strPadEnd$default == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strPadEnd$default.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrEncode = Base64.encode(cipher.doFinal(bytes));
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "");
        return new String(bArrEncode, Charsets.UTF_8);
    }
}
