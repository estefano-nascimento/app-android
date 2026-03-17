package br.com.xpinc.widgets.shared.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Lbr/com/xpinc/widgets/shared/util/WidgetViewStateMapper;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "IsEnabledMessage", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WidgetViewStateMapper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static final /* synthetic */ WidgetViewStateMapper[] Messages_gKt;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;
    public static final WidgetViewStateMapper IsEnabledMessage = new WidgetViewStateMapper("LOADING") { // from class: br.com.xpinc.widgets.shared.util.WidgetViewStateMapper.LOADING
        {
            int i = 0;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }
    };
    public static final WidgetViewStateMapper ColorUtilsCompanion = new WidgetViewStateMapper("SUCCESS") { // from class: br.com.xpinc.widgets.shared.util.WidgetViewStateMapper.SUCCESS
        {
            int i = 1;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }
    };
    public static final WidgetViewStateMapper ColorUtils = new WidgetViewStateMapper("ERROR") { // from class: br.com.xpinc.widgets.shared.util.WidgetViewStateMapper.ERROR
        {
            int i = 2;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }
    };
    public static final WidgetViewStateMapper IsEnabledMessageCompanion = new WidgetViewStateMapper("EMPTY") { // from class: br.com.xpinc.widgets.shared.util.WidgetViewStateMapper.EMPTY
        {
            int i = 3;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }
    };

    private WidgetViewStateMapper(String str, int i) {
    }

    static {
        WidgetViewStateMapper[] widgetViewStateMapperArrColorUtilsCompanion = ColorUtilsCompanion();
        Messages_gKt = widgetViewStateMapperArrColorUtilsCompanion;
        FlutterError = EnumEntriesKt.enumEntries(widgetViewStateMapperArrColorUtilsCompanion);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 53;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/widgets/shared/util/WidgetViewStateMapper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static WidgetViewStateMapper valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WidgetViewStateMapper widgetViewStateMapper = (WidgetViewStateMapper) Enum.valueOf(WidgetViewStateMapper.class, str);
        int i4 = ToggleMessage + 23;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return widgetViewStateMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static WidgetViewStateMapper[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WidgetViewStateMapper[] widgetViewStateMapperArr = (WidgetViewStateMapper[]) Messages_gKt.clone();
        int i4 = WakelockPlusApi + 63;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return widgetViewStateMapperArr;
    }

    public /* synthetic */ WidgetViewStateMapper(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i);
    }

    private static final /* synthetic */ WidgetViewStateMapper[] ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 35;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        WidgetViewStateMapper[] widgetViewStateMapperArr = {IsEnabledMessage, ColorUtilsCompanion, ColorUtils, IsEnabledMessageCompanion};
        int i5 = i2 + 87;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 12 / 0;
        }
        return widgetViewStateMapperArr;
    }
}
