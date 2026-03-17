package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/modules/PixBiometricModule;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixBiometricModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/modules/PixBiometricModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "p1", "Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(SelectedEnvironment p0) {
            String str;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i2 = WhenMappings.$EnumSwitchMapping$0[p0.IsEnabledMessageCompanion().ToggleMessage().ordinal()];
            if (i2 != 1) {
                int i3 = ColorUtils + 19;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                if (i3 % 2 != 0 ? i2 == 2 : i2 == 5) {
                    str = "1ad2f165e5cb73802b8eec6b57f723b7932e3202b01f02d3c5cd16dda2cdf1e3";
                } else if (i2 != 3) {
                    int i5 = i4 + 101;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    if (i2 != 4) {
                        int i7 = i4 + 15;
                        ColorUtils = i7 % 128;
                        int i8 = i7 % 2;
                        str = "Mock";
                    } else {
                        str = "6688cc2b4c6933a60a648ee312ec2d5450f477aa14c43ea9231de0a556d10357";
                    }
                } else {
                    str = "464c938814fe024f68cae35507b12dce32a1e64f8754afaf2a738c67e55b2807";
                }
            } else {
                str = "Mock";
            }
            int i9 = ColorUtils + 5;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 51 / 0;
            }
            return str;
        }

        @Provides
        @JvmStatic
        public final FacialBiometricConfig IsEnabledMessage(String p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            FacialBiometricConfig facialBiometricConfig = new FacialBiometricConfig(p0, p1);
            int i2 = IsEnabledMessageCompanion + 93;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return facialBiometricConfig;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            static {
                int[] iArr = new int[EnvironmentType.values().length];
                try {
                    iArr[EnvironmentType.FlutterError.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnvironmentType.IsEnabledMessage.ordinal()] = 2;
                    int i = IsEnabledMessage + 23;
                    ColorUtilsCompanion = i % 128;
                    int i2 = i % 2;
                    int i3 = 2 % 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnvironmentType.ColorUtilsCompanion.ordinal()] = 3;
                    int i4 = 2 % 2;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnvironmentType.ColorUtils.ordinal()] = 4;
                    int i5 = ColorUtilsCompanion + 55;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    int i7 = 2 % 2;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @Provides
        @JvmStatic
        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 103;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 49;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return "pix-3";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessageCompanion(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(selectedEnvironment);
        int i4 = ColorUtils + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    public static final FacialBiometricConfig IsEnabledMessage(String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfigIsEnabledMessage = INSTANCE.IsEnabledMessage(str, str2);
        int i4 = IsEnabledMessage + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricConfigIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    public static final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = INSTANCE.FlutterError();
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 59;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 82 / 0;
        }
    }
}
