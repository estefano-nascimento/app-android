package br.com.xpinc.mobile.commons.keystore.di;

import dagger.Module;
import dagger.Provides;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/keystore/di/KeystoreModule;", "", "<init>", "()V", "Ljavax/crypto/KeyGenerator;", "IsEnabledMessageCompanion", "()Ljavax/crypto/KeyGenerator;", "Ljava/security/KeyPairGenerator;", "IsEnabledMessage", "()Ljava/security/KeyPairGenerator;", "Ljavax/crypto/Cipher;", "ColorUtils", "()Ljavax/crypto/Cipher;", "Ljava/security/KeyStore;", "ColorUtilsCompanion", "()Ljava/security/KeyStore;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class KeystoreModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    @Singleton
    public final KeyGenerator IsEnabledMessageCompanion() throws NoSuchAlgorithmException, NoSuchProviderException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return KeyGenerator.getInstance("AES", "AndroidKeyStore");
        }
        KeyGenerator.getInstance("AES", "AndroidKeyStore");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @Singleton
    public final KeyPairGenerator IsEnabledMessage() throws NoSuchAlgorithmException, NoSuchProviderException {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(KeyPairGenerator.getInstance("RSA", "AndroidKeyStore"), "");
            throw null;
        }
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        Intrinsics.checkNotNullExpressionValue(keyPairGenerator, "");
        int i3 = ColorUtils + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return keyPairGenerator;
    }

    @Provides
    @Singleton
    public final Cipher ColorUtils() throws NoSuchPaddingException, NoSuchAlgorithmException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            Intrinsics.checkNotNullExpressionValue(cipher, "");
            return cipher;
        }
        Intrinsics.checkNotNullExpressionValue(Cipher.getInstance("AES/GCM/NoPadding"), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @Singleton
    public final KeyStore ColorUtilsCompanion() throws KeyStoreException {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(KeyStore.getInstance("AndroidKeyStore"), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        Intrinsics.checkNotNullExpressionValue(keyStore, "");
        int i3 = ColorUtils + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return keyStore;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/keystore/di/KeystoreModule$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 78 / 0;
        }
    }
}
