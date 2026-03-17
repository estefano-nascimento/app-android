package br.com.xpinc.mobile.commons.preference.crypto;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import br.com.xpinc.finance.transference.ted.R;
import java.io.IOException;
import java.security.GeneralSecurityException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u000f2\u00020\u0001:\u0005\u0010\u0011\u0012\u0013\u000fB\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\tR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey;", "", "", "p0", "Landroid/security/keystore/KeyGenParameterSpec;", "p1", "<init>", "(Ljava/lang/String;Landroid/security/keystore/KeyGenParameterSpec;)V", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "Landroid/security/keystore/KeyGenParameterSpec;", "IsEnabledMessage", "Companion", "KeyScheme", "Builder", "Api23Impl", "Api28Impl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MasterKey {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FlutterError = 300;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$KeyScheme;", "", "<init>", "(Ljava/lang/String;)V", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class KeyScheme {
        private static int ColorUtils = 1;
        public static final KeyScheme ColorUtilsCompanion = new KeyScheme("AES256_GCM");
        private static final /* synthetic */ EnumEntries FlutterError;
        private static int IsEnabledMessage = 0;
        private static final /* synthetic */ KeyScheme[] IsEnabledMessageCompanion;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApiCompanion = 1;

        private KeyScheme(String str) {
        }

        static {
            KeyScheme[] keySchemeArrColorUtils = ColorUtils();
            IsEnabledMessageCompanion = keySchemeArrColorUtils;
            FlutterError = EnumEntriesKt.enumEntries(keySchemeArrColorUtils);
            int i = WakelockPlusApiCompanion + 117;
            ToggleMessageCompanion = i % 128;
            int i2 = i % 2;
        }

        public static KeyScheme valueOf(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            KeyScheme keyScheme = (KeyScheme) Enum.valueOf(KeyScheme.class, str);
            int i4 = ColorUtils + 69;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return keyScheme;
            }
            throw null;
        }

        public static KeyScheme[] values() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 65;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            KeyScheme[] keySchemeArr = (KeyScheme[]) IsEnabledMessageCompanion.clone();
            int i3 = IsEnabledMessage + 65;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return keySchemeArr;
        }

        private static final /* synthetic */ KeyScheme[] ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0 ? new KeyScheme[]{ColorUtilsCompanion} : new KeyScheme[]{ColorUtilsCompanion};
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("MasterKey{keyAlias=");
        sb.append(str);
        sb.append("}");
        String string = sb.toString();
        int i2 = WakelockPlusApi + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0016\u0010\u0018R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00198\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0012\u001a\u00020\u001d8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\n\u0010\u001fR\u001c\u0010!\u001a\u00020 8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010#\u001a\u00020\u001d8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b%\u0010\u001f"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Builder;", "", "Landroid/content/Context;", "p0", "", "p1", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "(Landroid/content/Context;)V", "Landroid/security/keystore/KeyGenParameterSpec;", "ColorUtils", "(Landroid/security/keystore/KeyGenParameterSpec;)Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Builder;", "Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey;", "Landroid/content/Context;", "IsEnabledMessage", "()Landroid/content/Context;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "()Ljava/lang/String;", "Landroid/security/keystore/KeyGenParameterSpec;", "FlutterError", "()Landroid/security/keystore/KeyGenParameterSpec;", "(Landroid/security/keystore/KeyGenParameterSpec;)V", "Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$KeyScheme;", "Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$KeyScheme;", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$KeyScheme;", "", "Z", "()Z", "", "ToggleMessage", "I", "WakelockPlusApi", "()I", "ToggleMessageCompanion", "Api23Impl"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int Messages_gKt = 1;
        private static int WakelockPlusApiCompanion;
        private final Context ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private KeyGenParameterSpec FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private boolean IsEnabledMessageCompanion;
        private KeyScheme IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;
        private int ToggleMessage;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private boolean WakelockPlusApi;

        public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
            int i7 = (~((~i5) | i6)) | i3;
            int i8 = ~i3;
            int i9 = (~(i8 | i6)) | (~(i8 | i5)) | (~(i6 | i5));
            int i10 = (~(i5 | (~i6))) | i8;
            int i11 = i3 + i6 + i + ((-2137991558) * i4) + (111092868 * i2);
            int i12 = i11 * i11;
            int i13 = (((-431794203) * i3) - 566755328) + (427185167 * i6) + (i7 * 1717982222) + (1717982222 * i9) + ((-1717982222) * i10) + ((-1290797056) * i) + ((-1247805440) * i4) + ((-1807745024) * i2) + ((-591921152) * i12);
            int i14 = (i3 * (-1469267343)) + 1003592187 + (i6 * (-1469268429)) + (i7 * (-362)) + (i9 * (-362)) + (i10 * 362) + (i * (-1469268067)) + (i4 * 1951436498) + (i2 * (-746069772)) + (i12 * (-1529348096));
            return i13 + ((i14 * i14) * 1762131968) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
        }

        private Builder(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils = context;
            this.ColorUtilsCompanion = str;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(Context context) {
            this(context, "_androidx_security_master_key_");
            Intrinsics.checkNotNullParameter(context, "");
        }

        public final Builder ColorUtils(KeyGenParameterSpec p0) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 85;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (this.IsEnabledMessage != null) {
                throw new IllegalArgumentException("KeyGenParamSpec set after setting a KeyScheme");
            }
            int i4 = Messages_gKt + 25;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            String str = this.ColorUtilsCompanion;
            Api23Impl api23Impl = Api23Impl.INSTANCE;
            if (Intrinsics.areEqual(str, Api23Impl.ColorUtils(p0))) {
                this.FlutterError = p0;
                return this;
            }
            String str2 = this.ColorUtilsCompanion;
            Api23Impl api23Impl2 = Api23Impl.INSTANCE;
            String strColorUtils = Api23Impl.ColorUtils(p0);
            StringBuilder sb = new StringBuilder("KeyGenParamSpec's key alias does not match provided alias (");
            sb.append(str2);
            sb.append(" vs ");
            sb.append(strColorUtils);
            throw new IllegalArgumentException(sb.toString());
        }

        public final MasterKey ColorUtilsCompanion() throws GeneralSecurityException, IOException {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 119;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Api23Impl api23Impl = Api23Impl.INSTANCE;
            if (i3 != 0) {
                return Api23Impl.ColorUtilsCompanion(this);
            }
            Api23Impl.ColorUtilsCompanion(this);
            throw null;
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\r\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Builder$Api23Impl;", "", "<init>", "()V", "Landroid/security/keystore/KeyGenParameterSpec;", "p0", "", "ColorUtils", "(Landroid/security/keystore/KeyGenParameterSpec;)Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Builder;", "Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Builder;)Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey;", "Api28Impl", "Api30Impl"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Api23Impl {
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;
            public static final Api23Impl INSTANCE = new Api23Impl();
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private Api23Impl() {
            }

            public static String ColorUtils(KeyGenParameterSpec p0) {
                int i = 2 % 2;
                int i2 = FlutterError + 89;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                String keystoreAlias = p0.getKeystoreAlias();
                Intrinsics.checkNotNullExpressionValue(keystoreAlias, "");
                int i4 = IsEnabledMessageCompanion + 11;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return keystoreAlias;
                }
                throw null;
            }

            /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
            
                if (r14.FlutterError() != null) goto L14;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
            
                throw new java.lang.IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
             */
            /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
            
                if (r14.FlutterError() != null) goto L14;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static br.com.xpinc.mobile.commons.preference.crypto.MasterKey ColorUtilsCompanion(br.com.xpinc.mobile.commons.preference.crypto.MasterKey.Builder r14) throws java.security.GeneralSecurityException, java.io.IOException {
                /*
                    Method dump skipped, instruction units count: 346
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.preference.crypto.MasterKey.Builder.Api23Impl.ColorUtilsCompanion(br.com.xpinc.mobile.commons.preference.crypto.MasterKey$Builder):br.com.xpinc.mobile.commons.preference.crypto.MasterKey");
            }

            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Builder$Api23Impl$Api28Impl;", "", "<init>", "()V", "Landroid/security/keystore/KeyGenParameterSpec$Builder;", "p0", "", "IsEnabledMessageCompanion", "(Landroid/security/keystore/KeyGenParameterSpec$Builder;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Api28Impl {
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;
                public static final Api28Impl INSTANCE = new Api28Impl();
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                private Api28Impl() {
                }

                public static void IsEnabledMessageCompanion(KeyGenParameterSpec.Builder p0) {
                    int i = 2 % 2;
                    int i2 = FlutterError + 55;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    p0.setIsStrongBoxBacked(true);
                    int i4 = FlutterError + 79;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                }

                static {
                    int i = IsEnabledMessage + 11;
                    ColorUtilsCompanion = i % 128;
                    int i2 = i % 2;
                }
            }

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Builder$Api23Impl$Api30Impl;", "", "<init>", "()V", "Landroid/security/keystore/KeyGenParameterSpec$Builder;", "p0", "", "p1", "p2", "", "ColorUtils", "(Landroid/security/keystore/KeyGenParameterSpec$Builder;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class Api30Impl {
                private static int ColorUtils = 1;
                private static int FlutterError = 0;
                public static final Api30Impl INSTANCE = new Api30Impl();
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                private Api30Impl() {
                }

                public static void ColorUtils(KeyGenParameterSpec.Builder builder, int i) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 105;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    Intrinsics.checkNotNullParameter(builder, "");
                    builder.setUserAuthenticationParameters(i, 3);
                    int i5 = FlutterError + 33;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                }

                static {
                    int i = IsEnabledMessageCompanion + 15;
                    IsEnabledMessage = i % 128;
                    if (i % 2 == 0) {
                        int i2 = 14 / 0;
                    }
                }
            }

            static {
                int i = ColorUtilsCompanion + 111;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        private static /* synthetic */ Object ColorUtils(Object[] objArr) {
            Builder builder = (Builder) objArr[0];
            int i = 2 % 2;
            int i2 = Messages_gKt;
            int i3 = i2 + 23;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            Object obj = null;
            int i5 = builder.ToggleMessage;
            if (i4 != 0) {
                obj.hashCode();
                throw null;
            }
            int i6 = i2 + 123;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return Integer.valueOf(i5);
            }
            throw null;
        }

        private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
            Builder builder = (Builder) objArr[0];
            int i = 2 % 2;
            int i2 = Messages_gKt;
            int i3 = i2 + 69;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = builder.ColorUtilsCompanion;
            int i5 = i2 + 5;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final void FlutterError(KeyGenParameterSpec keyGenParameterSpec) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 73;
            int i3 = i2 % 128;
            WakelockPlusApiCompanion = i3;
            int i4 = i2 % 2;
            this.FlutterError = keyGenParameterSpec;
            if (i4 != 0) {
                int i5 = 35 / 0;
            }
            int i6 = i3 + 91;
            Messages_gKt = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
        }

        public final int WakelockPlusApi() {
            return ((Integer) IsEnabledMessageCompanion(new Object[]{this}, R.animator.FlutterError(), R.animator.FlutterError(), 474906920, R.animator.FlutterError(), R.animator.FlutterError(), -474906919)).intValue();
        }

        public final boolean ToggleMessageCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 7;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.WakelockPlusApi;
            int i5 = i2 + 69;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                return z;
            }
            throw null;
        }

        public final KeyScheme WakelockPlusApiCompanion() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 99;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.IsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final KeyGenParameterSpec FlutterError() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 35;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.FlutterError;
            }
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            return (String) IsEnabledMessageCompanion(new Object[]{this}, R.animator.FlutterError(), R.animator.FlutterError(), -1972999142, R.animator.FlutterError(), R.animator.FlutterError(), 1972999142);
        }

        public final boolean ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 3;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.IsEnabledMessageCompanion;
            int i5 = i2 + 71;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final Context IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 63;
            int i3 = i2 % 128;
            WakelockPlusApiCompanion = i3;
            int i4 = i2 % 2;
            Context context = this.ColorUtils;
            int i5 = i3 + 13;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            return context;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Api23Impl;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Api23Impl {
        private static int FlutterError = 0;
        public static final Api23Impl INSTANCE = new Api23Impl();
        private static int IsEnabledMessageCompanion = 1;

        private Api23Impl() {
        }

        static {
            int i = FlutterError + 55;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Api28Impl;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Api28Impl {
        private static int ColorUtilsCompanion = 0;
        public static final Api28Impl INSTANCE = new Api28Impl();
        private static int IsEnabledMessage = 1;

        private Api28Impl() {
        }

        static {
            int i = ColorUtilsCompanion + 15;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey$Companion;", "", "<init>", "()V", "", "FlutterError", "I", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 27;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i2 + 95;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    static {
        int i = ColorUtils + 79;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
