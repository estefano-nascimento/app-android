package com.xpinc.soma.tooltip;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lcom/xpinc/soma/tooltip/VerticalPosition;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VerticalPosition {
    public static final VerticalPosition ColorUtils;
    private static final /* synthetic */ VerticalPosition[] ColorUtilsCompanion;
    private static final /* synthetic */ EnumEntries FlutterError;
    public static final VerticalPosition IsEnabledMessage;

    private VerticalPosition(String str, int i) {
    }

    static {
        VerticalPosition verticalPosition = new VerticalPosition("UPPER", 0);
        ColorUtils = verticalPosition;
        VerticalPosition verticalPosition2 = new VerticalPosition("LOWER", 1);
        IsEnabledMessage = verticalPosition2;
        VerticalPosition[] verticalPositionArr = {verticalPosition, verticalPosition2};
        ColorUtilsCompanion = verticalPositionArr;
        FlutterError = EnumEntriesKt.enumEntries(verticalPositionArr);
    }

    public static VerticalPosition valueOf(String str) {
        return (VerticalPosition) Enum.valueOf(VerticalPosition.class, str);
    }

    public static VerticalPosition[] values() {
        return (VerticalPosition[]) ColorUtilsCompanion.clone();
    }
}
