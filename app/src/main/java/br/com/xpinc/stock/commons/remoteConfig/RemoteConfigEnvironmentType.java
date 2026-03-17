package br.com.xpinc.stock.commons.remoteConfig;

import br.com.xpinc.stock.commons.p000enum.PlatformBrand;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigEnvironmentType;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfigEnvironmentType extends Enum<RemoteConfigEnvironmentType> {
    private static final /* synthetic */ EnumEntries ColorUtils;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final RemoteConfigEnvironmentType FlutterError = new RemoteConfigEnvironmentType("WebSocket", "socket");
    private static final /* synthetic */ RemoteConfigEnvironmentType[] IsEnabledMessageCompanion;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    private RemoteConfigEnvironmentType(String str, String str2) {
        super(str, 0);
        this.ColorUtils = str2;
    }

    static {
        RemoteConfigEnvironmentType[] remoteConfigEnvironmentTypeArrColorUtilsCompanion = ColorUtilsCompanion();
        IsEnabledMessageCompanion = remoteConfigEnvironmentTypeArrColorUtilsCompanion;
        ColorUtils = EnumEntriesKt.enumEntries(remoteConfigEnvironmentTypeArrColorUtilsCompanion);
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 97;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigEnvironmentType$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commons/enum/PlatformBrand;", "p0", "", "FlutterError", "(Lbr/com/xpinc/stock/commons/enum/PlatformBrand;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static String FlutterError(PlatformBrand p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i4 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
            if (i4 == 1) {
                return "wss://hub-rico-ws.xpi.com.br";
            }
            int i5 = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0 ? i4 != 2 : i4 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return "wss://hub-mobile-ws.xpi.com.br";
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtils = 1;
            private static int FlutterError;

            static {
                int[] iArr = new int[PlatformBrand.values().length];
                try {
                    iArr[PlatformBrand.FlutterError.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlatformBrand.IsEnabledMessageCompanion.ordinal()] = 2;
                    int i = FlutterError + 25;
                    ColorUtils = i % 128;
                    if (i % 2 != 0) {
                        int i2 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int i3 = FlutterError + 55;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static RemoteConfigEnvironmentType valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (RemoteConfigEnvironmentType) Enum.valueOf(RemoteConfigEnvironmentType.class, str);
        }
        int i3 = 99 / 0;
        return (RemoteConfigEnvironmentType) Enum.valueOf(RemoteConfigEnvironmentType.class, str);
    }

    public static RemoteConfigEnvironmentType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfigEnvironmentType[] remoteConfigEnvironmentTypeArr = (RemoteConfigEnvironmentType[]) IsEnabledMessageCompanion.clone();
        int i4 = ColorUtilsCompanion + 91;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return remoteConfigEnvironmentTypeArr;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ RemoteConfigEnvironmentType[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        RemoteConfigEnvironmentType[] remoteConfigEnvironmentTypeArr = {FlutterError};
        int i5 = i3 + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return remoteConfigEnvironmentTypeArr;
        }
        throw null;
    }
}
