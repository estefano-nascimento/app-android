package br.com.xpinc.mobile.commons.network.crypto;

import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/crypto/XPCipherImpl;", "Lbr/com/xpinc/mobile/commons/network/crypto/XPCipher;", "<init>", "()V", "", "p0", "p1", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/security/Key;", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/security/Key;", "", "Ljavax/crypto/Cipher;", "IsEnabledMessageCompanion", "(Ljava/security/Key;)Ljavax/crypto/Cipher;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPCipherImpl implements XPCipher {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/crypto/XPCipherImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Inject
    public XPCipherImpl() {
    }

    @Override // br.com.xpinc.mobile.commons.network.crypto.XPCipher
    public final String FlutterError(String p0, String p1) throws BadPaddingException, IllegalBlockSizeException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        byte[] bArrDoFinal = IsEnabledMessageCompanion(IsEnabledMessage(p0)).doFinal(Base64.decode(p1, 0));
        Intrinsics.checkNotNull(bArrDoFinal);
        String str = new String(bArrDoFinal, Charsets.UTF_8);
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return str;
    }

    private static Key IsEnabledMessage(String p0) {
        int i = 2 % 2;
        SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decode(p0, 0), "AES");
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return secretKeySpec;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Cipher IsEnabledMessageCompanion(Key key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(2, key);
        Intrinsics.checkNotNull(cipher);
        int i4 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return cipher;
    }

    static {
        int i = FlutterError + 29;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
