package br.com.xpinc.xp.local.auth.service;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\tJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/xp/local/auth/service/KeySecretManager;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "Landroid/security/keystore/KeyGenParameterSpec;", "Ljavax/crypto/SecretKey;", "FlutterError", "(Landroid/security/keystore/KeyGenParameterSpec;)Ljavax/crypto/SecretKey;", "Ljavax/crypto/Cipher;", "()Ljavax/crypto/Cipher;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "()Ljavax/crypto/SecretKey;", "", "ColorUtils", "(Landroid/security/keystore/KeyGenParameterSpec;)V", "Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KeySecretManager {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public KeySecretManager(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
    }

    public final SecretKey ColorUtilsCompanion(KeyGenParameterSpec p0) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SecretKey secretKeyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (secretKeyIsEnabledMessageCompanion != null) {
            return secretKeyIsEnabledMessageCompanion;
        }
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        SecretKey secretKeyFlutterError = FlutterError(p0);
        int i6 = ColorUtils + 113;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return secretKeyFlutterError;
    }

    public static void ColorUtils(KeyGenParameterSpec p0) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            FlutterError(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            FlutterError(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static SecretKey FlutterError(KeyGenParameterSpec p0) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(p0);
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "");
            return secretKeyGenerateKey;
        }
        KeyGenerator keyGenerator2 = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator2.init(p0);
        Intrinsics.checkNotNullExpressionValue(keyGenerator2.generateKey(), "");
        throw null;
    }

    private final SecretKey IsEnabledMessageCompanion() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        Object objM1872constructorimpl;
        SecretKey secretKey;
        int i = 2 % 2;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        Object obj = null;
        keyStore.load(null);
        try {
            Result.Companion companion = Result.INSTANCE;
            KeySecretManager keySecretManager = this;
            Key key = keyStore.getKey(this.IsEnabledMessageCompanion, null);
            if (key instanceof SecretKey) {
                int i2 = ColorUtils + 77;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                secretKey = (SecretKey) key;
            } else {
                secretKey = null;
            }
            objM1872constructorimpl = Result.m1872constructorimpl(secretKey);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            int i3 = ColorUtils + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            obj = objM1872constructorimpl;
        }
        return (SecretKey) obj;
    }

    public static Cipher FlutterError() throws NoSuchPaddingException, NoSuchAlgorithmException {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        Intrinsics.checkNotNullExpressionValue(cipher, "");
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return cipher;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/xp/local/auth/service/KeySecretManager$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 63;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
