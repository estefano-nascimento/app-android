package br.com.xpinc.plugin.xpcipher.algorithms;

import android.util.Base64;
import br.com.xpinc.plugin.xpcipher.XPCipher;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u000f"}, d2 = {"Lbr/com/xpinc/plugin/xpcipher/algorithms/XPCipherAES;", "Lbr/com/xpinc/plugin/xpcipher/XPCipher;", "<init>", "()V", "", "p0", "p1", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ColorUtils", "Ljava/security/Key;", "", "Ljavax/crypto/Cipher;", "ColorUtilsCompanion", "(Ljava/security/Key;I)Ljavax/crypto/Cipher;", "(Ljava/lang/String;)Ljava/security/Key;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XPCipherAES implements XPCipher {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // br.com.xpinc.plugin.xpcipher.XPCipher
    public final String ColorUtils(String p0, String p1) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Cipher cipherColorUtilsCompanion = ColorUtilsCompanion(IsEnabledMessage(p0), 1);
        byte[] bytes = p1.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrEncode = Base64.encode(cipherColorUtilsCompanion.doFinal(bytes), 0);
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "");
        String str = new String(bArrEncode, Charsets.UTF_8);
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 0 / 0;
        }
        return str;
    }

    @Override // br.com.xpinc.plugin.xpcipher.XPCipher
    public final String IsEnabledMessage(String p0, String p1) throws BadPaddingException, IllegalBlockSizeException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        byte[] bArrDoFinal = ColorUtilsCompanion(IsEnabledMessage(p0), 2).doFinal(Base64.decode(p1, 0));
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "");
        String str = new String(bArrDoFinal, Charsets.UTF_8);
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return str;
    }

    private static Key IsEnabledMessage(String p0) {
        int i = 2 % 2;
        SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decode(p0, 0), "AES");
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return secretKeySpec;
    }

    private static Cipher ColorUtilsCompanion(Key p0, int p1) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher;
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(p1, p0);
            Intrinsics.checkNotNullExpressionValue(cipher, "");
            int i3 = 18 / 0;
        } else {
            cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(p1, p0);
            Intrinsics.checkNotNullExpressionValue(cipher, "");
        }
        int i4 = ColorUtilsCompanion + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return cipher;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/plugin/xpcipher/algorithms/XPCipherAES$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
