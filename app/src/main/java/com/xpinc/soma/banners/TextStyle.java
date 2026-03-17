package com.xpinc.soma.banners;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lcom/xpinc/soma/banners/TextStyle;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "IsEnabledMessage", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextStyle {
    public static final TextStyle ColorUtils;
    private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
    public static final TextStyle FlutterError;
    public static final TextStyle IsEnabledMessage;
    public static final TextStyle IsEnabledMessageCompanion;
    private static final /* synthetic */ TextStyle[] ToggleMessageCompanion;

    private TextStyle(String str, int i) {
    }

    static {
        TextStyle textStyle = new TextStyle("NORMAL", 0);
        FlutterError = textStyle;
        TextStyle textStyle2 = new TextStyle("BOLD", 1);
        IsEnabledMessage = textStyle2;
        TextStyle textStyle3 = new TextStyle("ITALIC", 2);
        ColorUtils = textStyle3;
        TextStyle textStyle4 = new TextStyle("BOLD_ITALIC", 3);
        IsEnabledMessageCompanion = textStyle4;
        TextStyle[] textStyleArr = {textStyle, textStyle2, textStyle3, textStyle4};
        ToggleMessageCompanion = textStyleArr;
        ColorUtilsCompanion = EnumEntriesKt.enumEntries(textStyleArr);
    }

    public static TextStyle valueOf(String str) {
        return (TextStyle) Enum.valueOf(TextStyle.class, str);
    }

    public static TextStyle[] values() {
        return (TextStyle[]) ToggleMessageCompanion.clone();
    }
}
