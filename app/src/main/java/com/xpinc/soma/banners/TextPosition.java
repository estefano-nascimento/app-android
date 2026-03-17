package com.xpinc.soma.banners;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lcom/xpinc/soma/banners/TextPosition;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextPosition {
    public static final TextPosition ColorUtils;
    private static final /* synthetic */ TextPosition[] ColorUtilsCompanion;
    public static final TextPosition FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    public static final TextPosition IsEnabledMessageCompanion;

    private TextPosition(String str, int i) {
    }

    static {
        TextPosition textPosition = new TextPosition("CENTER", 0);
        IsEnabledMessageCompanion = textPosition;
        TextPosition textPosition2 = new TextPosition("START", 1);
        FlutterError = textPosition2;
        TextPosition textPosition3 = new TextPosition("END", 2);
        ColorUtils = textPosition3;
        TextPosition[] textPositionArr = {textPosition, textPosition2, textPosition3};
        ColorUtilsCompanion = textPositionArr;
        IsEnabledMessage = EnumEntriesKt.enumEntries(textPositionArr);
    }

    public static TextPosition valueOf(String str) {
        return (TextPosition) Enum.valueOf(TextPosition.class, str);
    }

    public static TextPosition[] values() {
        return (TextPosition[]) ColorUtilsCompanion.clone();
    }
}
