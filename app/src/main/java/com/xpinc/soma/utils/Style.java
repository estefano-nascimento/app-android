package com.xpinc.soma.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\nj\u0002\b\u000ej\u0002\b\u000bj\u0002\b\u0010j\u0002\b\u0011"}, d2 = {"Lcom/xpinc/soma/utils/Style;", "", "", "p0", "", "p1", "p2", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "WakelockPlusApiCompanion", "Ljava/lang/String;", "ColorUtils", "Messages_gKt", "I", "FlutterError", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Style {
    public static final Style ColorUtils;
    public static final Style ColorUtilsCompanion;
    public static final Style FlutterError;
    public static final Style IsEnabledMessage;
    private static final /* synthetic */ EnumEntries ToggleMessage;
    private static final /* synthetic */ Style[] WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final String IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final String ColorUtils;

    private Style(String str, int i, String str2, int i2, String str3) {
        this.ColorUtils = str2;
        this.FlutterError = i2;
        this.IsEnabledMessage = str3;
    }

    static {
        Style style = new Style("BOLD", 0, "\\*{2}(.*?)\\*{2}", 1, "**");
        FlutterError = style;
        Style style2 = new Style("ITALIC", 1, "\\*{1}(.*?)\\*{1}", 2, "*");
        ColorUtils = style2;
        Style style3 = new Style("BOLD_ITALIC", 2, "\\*{3}(.*?)\\*{3}", 3, "***");
        IsEnabledMessage = style3;
        Style style4 = new Style("COLOR", 3, "\\{#\\w{6}\\}(.*?)\\{#\\w{6}\\}", 0, "[%s]");
        ColorUtilsCompanion = style4;
        Style[] styleArr = {style, style2, style3, style4};
        WakelockPlusApi = styleArr;
        ToggleMessage = EnumEntriesKt.enumEntries(styleArr);
    }

    public static Style valueOf(String str) {
        return (Style) Enum.valueOf(Style.class, str);
    }

    public static Style[] values() {
        return (Style[]) WakelockPlusApi.clone();
    }
}
