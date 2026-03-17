package br.com.xpinc.soma.assetcard.components.vo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/IconType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IconType {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static final /* synthetic */ IconType[] IsEnabledMessageCompanion;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public static final IconType ColorUtils = new IconType("STRING", 0);
    public static final IconType IsEnabledMessage = new IconType("RESOURCE", 1);

    private IconType(String str, int i) {
    }

    static {
        IconType[] iconTypeArrFlutterError = FlutterError();
        IsEnabledMessageCompanion = iconTypeArrFlutterError;
        FlutterError = EnumEntriesKt.enumEntries(iconTypeArrFlutterError);
        INSTANCE = new Companion(null);
        int i = ToggleMessageCompanion + 45;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/IconType$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static IconType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (IconType) Enum.valueOf(IconType.class, str);
        }
        throw null;
    }

    public static IconType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IconType[] iconTypeArr = (IconType[]) IsEnabledMessageCompanion.clone();
        int i4 = WakelockPlusApiCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iconTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ IconType[] FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        IconType[] iconTypeArr = {ColorUtils, IsEnabledMessage};
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return iconTypeArr;
        }
        throw null;
    }
}
