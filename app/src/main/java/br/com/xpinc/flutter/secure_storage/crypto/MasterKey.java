package br.com.xpinc.flutter.secure_storage.crypto;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import com.google.android.gms.stats.CodePackage;
import com.samsung.android.sdk.samsungpay.v2.card.CardManager$$ExternalSyntheticLambda10;
import java.io.IOException;
import java.security.GeneralSecurityException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \u00102\u00020\u0001:\u0005\u0011\u0012\u0013\u0010\u0014B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\r\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey;", "", "", "p0", "Landroid/security/keystore/KeyGenParameterSpec;", "p1", "<init>", "(Ljava/lang/String;Landroid/security/keystore/KeyGenParameterSpec;)V", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroid/security/keystore/KeyGenParameterSpec;", "Companion", "Api23Impl", "Api28Impl", "Builder", "KeyScheme"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MasterKey {
    private static int ColorUtils = 1;
    private static final int ColorUtilsCompanion = 300;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final KeyGenParameterSpec IsEnabledMessage;

    public MasterKey(String str, KeyGenParameterSpec keyGenParameterSpec) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = keyGenParameterSpec;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$KeyScheme;", "", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class KeyScheme {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion = 0;
        private static int Messages_gKt = 1;
        public static final KeyScheme IsEnabledMessage = new KeyScheme("AES256_GCM");
        private static final /* synthetic */ KeyScheme[] FlutterError = ColorUtils();

        private KeyScheme(String str) {
        }

        static {
            int i = Messages_gKt + 65;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static KeyScheme[] values() {
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            KeyScheme[] keySchemeArr = (KeyScheme[]) FlutterError.clone();
            int i3 = ColorUtilsCompanion + 53;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return keySchemeArr;
        }

        public static KeyScheme valueOf(String str) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            KeyScheme keyScheme = (KeyScheme) Enum.valueOf(KeyScheme.class, str);
            int i4 = ColorUtils + 37;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 28 / 0;
            }
            return keyScheme;
        }

        private static final /* synthetic */ KeyScheme[] ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            KeyScheme[] keySchemeArr = {IsEnabledMessage};
            int i5 = i2 + 113;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return keySchemeArr;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("MasterKey{keyAlias=");
        sb.append(str);
        sb.append("}");
        String string = sb.toString();
        int i2 = Messages_gKt + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001'B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\n\u0010\rR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0010\u001a\u00020\u00138\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0012\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R$\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b\u000e\u0010\u001a\"\u0004\b\u000e\u0010\u001bR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u001c8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u00020\u00138\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u0015R\u001c\u0010#\u001a\u00020\"8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Builder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "p1", "(Landroid/content/Context;Ljava/lang/String;)V", "Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey;", "Landroid/security/keystore/KeyGenParameterSpec;", "(Landroid/security/keystore/KeyGenParameterSpec;)Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Builder;", "ColorUtilsCompanion", "Landroid/content/Context;", "IsEnabledMessage", "()Landroid/content/Context;", "FlutterError", "", "Z", "()Z", "ColorUtils", "Ljava/lang/String;", "()Ljava/lang/String;", "Landroid/security/keystore/KeyGenParameterSpec;", "()Landroid/security/keystore/KeyGenParameterSpec;", "(Landroid/security/keystore/KeyGenParameterSpec;)V", "Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$KeyScheme;", "Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$KeyScheme;", "ToggleMessageCompanion", "()Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$KeyScheme;", "WakelockPlusApiCompanion", "WakelockPlusApi", "", "ToggleMessage", "I", "Messages_gKt", "()I", "Api23Impl"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder {
        private static int Messages_gKt = 1;
        private static int ToggleMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Context FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private KeyGenParameterSpec ColorUtilsCompanion;
        private boolean IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private KeyScheme ColorUtils;
        private int ToggleMessage;
        private boolean WakelockPlusApiCompanion;

        public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
            int i7 = ~i3;
            int i8 = ~i2;
            int i9 = ~(i7 | i8);
            int i10 = ~i4;
            int i11 = i9 | (~(i8 | i10));
            int i12 = ~(i4 | i3 | i2);
            int i13 = i11 | i12;
            int i14 = i10 | i3;
            int i15 = i3 + i2 + i5 + (112060874 * i6) + ((-1891258303) * i);
            int i16 = i15 * i15;
            int i17 = (i3 * 1286644997) + 1783103488 + (1286644997 * i2) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i5) + ((-1427111936) * i6) + (1712848896 * i) + (159514624 * i16);
            int i18 = ((i3 * (-1669307009)) - 1771304782) + (i2 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i5 * (-1669306445)) + (i6 * (-1582645698)) + (i * (-198941581)) + (i16 * (-203030528));
            return i17 + ((i18 * i18) * (-2008154112)) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
        }

        private Builder(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = context;
            this.IsEnabledMessageCompanion = str;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Context context) {
            this(context, "_androidx_security_master_key_");
            Intrinsics.checkNotNullParameter(context, "");
        }

        public final Builder IsEnabledMessageCompanion(KeyGenParameterSpec p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (this.ColorUtils != null) {
                throw new IllegalArgumentException("KeyGenParamSpec set after setting a KeyScheme");
            }
            int i2 = Messages_gKt + 47;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.IsEnabledMessageCompanion;
            Api23Impl api23Impl = Api23Impl.INSTANCE;
            if (!(!Intrinsics.areEqual(str, Api23Impl.FlutterError(p0)))) {
                this.ColorUtilsCompanion = p0;
                int i4 = Messages_gKt + 81;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return this;
            }
            String str2 = this.IsEnabledMessageCompanion;
            Api23Impl api23Impl2 = Api23Impl.INSTANCE;
            String strFlutterError = Api23Impl.FlutterError(p0);
            StringBuilder sb = new StringBuilder("KeyGenParamSpec's key alias does not match provided alias (");
            sb.append(str2);
            sb.append(" vs ");
            sb.append(strFlutterError);
            throw new IllegalArgumentException(sb.toString());
        }

        public final MasterKey IsEnabledMessageCompanion() throws GeneralSecurityException, IOException {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 31;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Api23Impl api23Impl = Api23Impl.INSTANCE;
            MasterKey masterKeyIsEnabledMessageCompanion = Api23Impl.IsEnabledMessageCompanion(this);
            int i4 = Messages_gKt + 19;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return masterKeyIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\r\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Builder$Api23Impl;", "", "<init>", "()V", "Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Builder;", "p0", "Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Builder;)Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey;", "Landroid/security/keystore/KeyGenParameterSpec;", "", "FlutterError", "(Landroid/security/keystore/KeyGenParameterSpec;)Ljava/lang/String;", "Api28Impl", "Api30Impl"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Api23Impl {
            private static int ColorUtils = 0;
            private static int FlutterError = 1;
            public static final Api23Impl INSTANCE = new Api23Impl();
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            private Api23Impl() {
            }

            public static String FlutterError(KeyGenParameterSpec p0) {
                int i = 2 % 2;
                int i2 = ColorUtils + 71;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                String keystoreAlias = p0.getKeystoreAlias();
                Intrinsics.checkNotNullExpressionValue(keystoreAlias, "");
                int i4 = FlutterError + 87;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 40 / 0;
                }
                return keystoreAlias;
            }

            public static MasterKey IsEnabledMessageCompanion(Builder p0) throws GeneralSecurityException, IOException {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (p0.ToggleMessageCompanion() == null) {
                    if (((KeyGenParameterSpec) Builder.FlutterError(CardManager$$ExternalSyntheticLambda10.FlutterError(), 1311251672, -1311251672, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{p0}, CardManager$$ExternalSyntheticLambda10.FlutterError())) == null) {
                        throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
                    }
                }
                if (p0.ToggleMessageCompanion() == KeyScheme.IsEnabledMessage) {
                    KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(p0.ColorUtils(), 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setKeySize(256);
                    Intrinsics.checkNotNullExpressionValue(keySize, "");
                    if (p0.FlutterError()) {
                        keySize.setUserAuthenticationRequired(true);
                        if (Build.VERSION.SDK_INT >= 30) {
                            int i2 = FlutterError + 33;
                            ColorUtils = i2 % 128;
                            int i3 = i2 % 2;
                            Api30Impl api30Impl = Api30Impl.INSTANCE;
                            Api30Impl.FlutterError(keySize, p0.Messages_gKt());
                            int i4 = FlutterError + 27;
                            ColorUtils = i4 % 128;
                            int i5 = i4 % 2;
                        } else {
                            keySize.setUserAuthenticationParameters(p0.Messages_gKt(), 3);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 28 && p0.WakelockPlusApi()) {
                        if (((Context) Builder.FlutterError(CardManager$$ExternalSyntheticLambda10.FlutterError(), -78096293, 78096294, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{p0}, CardManager$$ExternalSyntheticLambda10.FlutterError())).getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore")) {
                            int i6 = ColorUtils + 107;
                            FlutterError = i6 % 128;
                            int i7 = i6 % 2;
                            Api28Impl api28Impl = Api28Impl.INSTANCE;
                            Api28Impl.IsEnabledMessage(keySize);
                        }
                    }
                    p0.ColorUtilsCompanion(keySize.build());
                }
                if (((KeyGenParameterSpec) Builder.FlutterError(CardManager$$ExternalSyntheticLambda10.FlutterError(), 1311251672, -1311251672, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{p0}, CardManager$$ExternalSyntheticLambda10.FlutterError())) == null) {
                    throw new NullPointerException("KeyGenParameterSpec was null after build() check");
                }
                MasterKeys masterKeys = MasterKeys.INSTANCE;
                KeyGenParameterSpec keyGenParameterSpec = (KeyGenParameterSpec) Builder.FlutterError(CardManager$$ExternalSyntheticLambda10.FlutterError(), 1311251672, -1311251672, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{p0}, CardManager$$ExternalSyntheticLambda10.FlutterError());
                Intrinsics.checkNotNull(keyGenParameterSpec);
                return new MasterKey(MasterKeys.ColorUtils(keyGenParameterSpec), (KeyGenParameterSpec) Builder.FlutterError(CardManager$$ExternalSyntheticLambda10.FlutterError(), 1311251672, -1311251672, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{p0}, CardManager$$ExternalSyntheticLambda10.FlutterError()));
            }

            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Builder$Api23Impl$Api28Impl;", "", "<init>", "()V", "Landroid/security/keystore/KeyGenParameterSpec$Builder;", "p0", "", "IsEnabledMessage", "(Landroid/security/keystore/KeyGenParameterSpec$Builder;)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Api28Impl {
                private static int ColorUtils = 1;
                private static int FlutterError = 0;
                public static final Api28Impl INSTANCE = new Api28Impl();
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                private Api28Impl() {
                }

                public static void IsEnabledMessage(KeyGenParameterSpec.Builder p0) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 55;
                    IsEnabledMessageCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        Intrinsics.checkNotNullParameter(p0, "");
                    } else {
                        Intrinsics.checkNotNullParameter(p0, "");
                    }
                    p0.setIsStrongBoxBacked(true);
                }

                static {
                    int i = ColorUtils + 83;
                    FlutterError = i % 128;
                    int i2 = i % 2;
                }
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Builder$Api23Impl$Api30Impl;", "", "<init>", "()V", "Landroid/security/keystore/KeyGenParameterSpec$Builder;", "p0", "", "p1", "p2", "", "FlutterError", "(Landroid/security/keystore/KeyGenParameterSpec$Builder;I)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
            public static final class Api30Impl {
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError = 0;
                public static final Api30Impl INSTANCE = new Api30Impl();
                private static int IsEnabledMessage = 1;

                private Api30Impl() {
                }

                public static void FlutterError(KeyGenParameterSpec.Builder builder, int i) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 47;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Intrinsics.checkNotNullParameter(builder, "");
                    builder.setUserAuthenticationParameters(i, 3);
                    int i5 = ColorUtilsCompanion + 119;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }

                static {
                    int i = IsEnabledMessage + 81;
                    ColorUtils = i % 128;
                    if (i % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            static {
                int i = IsEnabledMessage + 107;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
            }
        }

        private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
            Builder builder = (Builder) objArr[0];
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 87;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Context context = builder.FlutterError;
            if (i3 != 0) {
                return context;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static /* synthetic */ Object ColorUtils(Object[] objArr) {
            Builder builder = (Builder) objArr[0];
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 117;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            KeyGenParameterSpec keyGenParameterSpec = builder.ColorUtilsCompanion;
            int i5 = i2 + 107;
            Messages_gKt = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 39 / 0;
            }
            return keyGenParameterSpec;
        }

        public final void ColorUtilsCompanion(KeyGenParameterSpec keyGenParameterSpec) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 57;
            int i3 = i2 % 128;
            Messages_gKt = i3;
            int i4 = i2 % 2;
            this.ColorUtilsCompanion = keyGenParameterSpec;
            int i5 = i3 + 29;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int Messages_gKt() {
            int i;
            int i2 = 2 % 2;
            int i3 = ToggleMessageCompanion;
            int i4 = i3 + 117;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                i = this.ToggleMessage;
                int i5 = 80 / 0;
            } else {
                i = this.ToggleMessage;
            }
            int i6 = i3 + 51;
            Messages_gKt = i6 % 128;
            if (i6 % 2 != 0) {
                return i;
            }
            throw null;
        }

        public final boolean WakelockPlusApi() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 15;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            boolean z = this.WakelockPlusApiCompanion;
            int i4 = i3 + 99;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            obj.hashCode();
            throw null;
        }

        public final KeyScheme ToggleMessageCompanion() {
            int i = 2 % 2;
            int i2 = Messages_gKt;
            int i3 = i2 + 37;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            KeyScheme keyScheme = this.ColorUtils;
            int i5 = i2 + 87;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return keyScheme;
        }

        public final KeyGenParameterSpec ColorUtilsCompanion() {
            return (KeyGenParameterSpec) FlutterError(CardManager$$ExternalSyntheticLambda10.FlutterError(), 1311251672, -1311251672, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, CardManager$$ExternalSyntheticLambda10.FlutterError());
        }

        public final String ColorUtils() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 83;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            String str = this.IsEnabledMessageCompanion;
            int i5 = i2 + 117;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean FlutterError() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 81;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.IsEnabledMessage;
            int i5 = i2 + 103;
            Messages_gKt = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 29 / 0;
            }
            return z;
        }

        public final Context IsEnabledMessage() {
            return (Context) FlutterError(CardManager$$ExternalSyntheticLambda10.FlutterError(), -78096293, 78096294, CardManager$$ExternalSyntheticLambda10.FlutterError(), CardManager$$ExternalSyntheticLambda10.FlutterError(), new Object[]{this}, CardManager$$ExternalSyntheticLambda10.FlutterError());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Api23Impl;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Api23Impl {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final Api23Impl INSTANCE = new Api23Impl();

        private Api23Impl() {
        }

        static {
            int i = FlutterError + 97;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Api28Impl;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Api28Impl {
        private static int ColorUtilsCompanion = 1;
        public static final Api28Impl INSTANCE = new Api28Impl();
        private static int IsEnabledMessage;

        private Api28Impl() {
        }

        static {
            int i = IsEnabledMessage + 5;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 25 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048GX\u0086D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey$Companion;", "", "<init>", "()V", "", "ColorUtilsCompanion", "I", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String IsEnabledMessage() {
        String str;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 43;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.ColorUtilsCompanion;
            int i4 = 68 / 0;
        } else {
            str = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 43;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 119;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
