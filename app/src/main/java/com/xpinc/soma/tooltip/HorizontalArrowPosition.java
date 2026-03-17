package com.xpinc.soma.tooltip;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lcom/xpinc/soma/tooltip/HorizontalArrowPosition;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HorizontalArrowPosition {
    public static final HorizontalArrowPosition ColorUtils;
    public static final HorizontalArrowPosition ColorUtilsCompanion;
    private static final /* synthetic */ EnumEntries FlutterError;
    private static final /* synthetic */ HorizontalArrowPosition[] IsEnabledMessage;
    public static final HorizontalArrowPosition IsEnabledMessageCompanion;

    private HorizontalArrowPosition(String str, int i) {
    }

    static {
        HorizontalArrowPosition horizontalArrowPosition = new HorizontalArrowPosition("CENTER", 0);
        ColorUtils = horizontalArrowPosition;
        HorizontalArrowPosition horizontalArrowPosition2 = new HorizontalArrowPosition("LEFT", 1);
        ColorUtilsCompanion = horizontalArrowPosition2;
        HorizontalArrowPosition horizontalArrowPosition3 = new HorizontalArrowPosition("RIGHT", 2);
        IsEnabledMessageCompanion = horizontalArrowPosition3;
        HorizontalArrowPosition[] horizontalArrowPositionArr = {horizontalArrowPosition, horizontalArrowPosition2, horizontalArrowPosition3};
        IsEnabledMessage = horizontalArrowPositionArr;
        FlutterError = EnumEntriesKt.enumEntries(horizontalArrowPositionArr);
    }

    public static HorizontalArrowPosition valueOf(String str) {
        return (HorizontalArrowPosition) Enum.valueOf(HorizontalArrowPosition.class, str);
    }

    public static HorizontalArrowPosition[] values() {
        return (HorizontalArrowPosition[]) IsEnabledMessage.clone();
    }
}
