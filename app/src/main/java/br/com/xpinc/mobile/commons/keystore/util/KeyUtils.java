package br.com.xpinc.mobile.commons.keystore.util;

import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\nj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/keystore/util/KeyUtils;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ToggleMessage", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "FlutterError", "Companion", "ToggleMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class KeyUtils {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 0;
    private static final /* synthetic */ KeyUtils[] WakelockPlusApi;
    private static final /* synthetic */ EnumEntries WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String FlutterError;
    public static final KeyUtils ToggleMessageCompanion = new KeyUtils("PROD_PUBLIC_KEY", 0, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA23tps2CiK4CMLYkdle8GBs5qoGvZEB+dKCxWVBdgK6j3fM5xs+nM5ummwVrqiUtOyRgBITJxN/zGOInAaSbI3uku1z6VgZCWGm+Zi0RAug6Y4908qlnUxalIfgDRPBZd9tG+Oz7NemidzJFd4VkSD4Ufa/ZtkvNUvTYwJMz+hHK4OyBUaroSgee+aVhjJIQH1O29eWpHI3jFOGx2UtuELi43O/eooIsv2TEC440dPmFf45RStqYoAK7c+UCHEaKpmmwK//kCYkRoswjx+Y6V6x0Ud6y8GcJXW1aG6+cznahNQtelMXcVkI7Nh6wSmVj+/5fSCftTNZhQfT910NCxFQIDAQAB");
    public static final KeyUtils ColorUtilsCompanion = new KeyUtils("HML_PUBLIC_KEY", 1, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEArmaAVCDUHtD1eR1zw8Rp+bgVZlCFiIO+WcpKwwhM/T2EAVrDsbxGMxwO4K7wzONEv2xgSFfnEtdzc/rJy1poagt3xPEmOqULPSzA+yeaxT+FT4CQ5ll8DwiGu6Uz17lk/DRsz4yhV494ip5Xg0fymK9uC6tJHJf5RRv1Ga+giS4Ka3R6tv43LsADY0eyyU/OxoYO175DrgTo4cBNrVvifXUl+aHPrtyyDGaEoRMjIdZ/kTWkqFOahitYM3lRr54FBQftXv9CSQ1A3QL7VGQaPzWXgZ02WsgMPQmltDUAL4vBdhyoirF8VLq4XVcNXGbq736V4Zl60634ygcenc3i5QIDAQAB");
    public static final KeyUtils IsEnabledMessage = new KeyUtils("PROD_FACTOR", 2, "6a14a13d-4261-4dfd-aa0c-f307f1771d1a");
    public static final KeyUtils IsEnabledMessageCompanion = new KeyUtils("HML_FACTOR", 3, "6a14a13d-4261-4dfd-aa0c-f307f1771d1a");
    public static final KeyUtils FlutterError = new KeyUtils("DEFAULT_PUBLIC_KEY", 4, "");
    public static final KeyUtils ColorUtils = new KeyUtils("DEFAULT_FACTOR", 5, "");

    private KeyUtils(String str, int i, String str2) {
        this.FlutterError = str2;
    }

    static {
        KeyUtils[] keyUtilsArrColorUtilsCompanion = ColorUtilsCompanion();
        WakelockPlusApi = keyUtilsArrColorUtilsCompanion;
        WakelockPlusApiCompanion = EnumEntriesKt.enumEntries(keyUtilsArrColorUtilsCompanion);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            int i2 = 47 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/keystore/util/KeyUtils$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p0", "Lkotlin/Pair;", "", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/environment/Environments;)Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static Pair<String, String> IsEnabledMessage(Environments p0) {
            Pair<String, String> pair;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i2 = WhenMappings.$EnumSwitchMapping$0[p0.ToggleMessage().ordinal()];
            if (i2 != 1) {
                int i3 = ColorUtils + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                pair = i2 != 2 ? new Pair<>(KeyUtils.FlutterError.ColorUtils(), KeyUtils.ColorUtils.ColorUtils()) : new Pair<>(KeyUtils.ColorUtilsCompanion.ColorUtils(), KeyUtils.IsEnabledMessageCompanion.ColorUtils());
            } else {
                pair = new Pair<>(KeyUtils.ToggleMessageCompanion.ColorUtils(), KeyUtils.IsEnabledMessage.ColorUtils());
            }
            int i5 = ColorUtils + 25;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return pair;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            static {
                int[] iArr = new int[EnvironmentType.values().length];
                try {
                    iArr[EnvironmentType.ColorUtils.ordinal()] = 1;
                    int i = ColorUtils + 51;
                    IsEnabledMessageCompanion = i % 128;
                    int i2 = i % 2;
                    int i3 = 2 % 2;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnvironmentType.ColorUtilsCompanion.ordinal()] = 2;
                    int i4 = ColorUtils + 119;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    int i6 = 2 % 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static KeyUtils valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        KeyUtils keyUtils = (KeyUtils) Enum.valueOf(KeyUtils.class, str);
        int i3 = ArtificialStackFrames + 45;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return keyUtils;
    }

    public static KeyUtils[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        KeyUtils[] keyUtilsArr = (KeyUtils[]) WakelockPlusApi.clone();
        int i3 = ArtificialStackFrames + 53;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return keyUtilsArr;
        }
        throw null;
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        String str = this.FlutterError;
        int i5 = i3 + 35;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static final /* synthetic */ KeyUtils[] ColorUtilsCompanion() {
        KeyUtils[] keyUtilsArr;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 41;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            keyUtilsArr = new KeyUtils[2];
            keyUtilsArr[0] = ColorUtilsCompanion;
            keyUtilsArr[1] = ToggleMessageCompanion;
            keyUtilsArr[5] = IsEnabledMessage;
            keyUtilsArr[4] = IsEnabledMessageCompanion;
            keyUtilsArr[2] = FlutterError;
            keyUtilsArr[5] = ColorUtils;
        } else {
            keyUtilsArr = new KeyUtils[]{ToggleMessageCompanion, ColorUtilsCompanion, IsEnabledMessage, IsEnabledMessageCompanion, FlutterError, ColorUtils};
        }
        int i4 = i2 + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return keyUtilsArr;
    }
}
