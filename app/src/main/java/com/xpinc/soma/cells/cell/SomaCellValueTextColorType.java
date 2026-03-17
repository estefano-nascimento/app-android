package com.xpinc.soma.cells.cell;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellValueTextColorType;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellValueTextColorType {
    private static final /* synthetic */ SomaCellValueTextColorType[] ColorUtils;
    public static final SomaCellValueTextColorType ColorUtilsCompanion;
    public static final SomaCellValueTextColorType FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    public static final SomaCellValueTextColorType IsEnabledMessageCompanion;

    private SomaCellValueTextColorType(String str, int i) {
    }

    static {
        SomaCellValueTextColorType somaCellValueTextColorType = new SomaCellValueTextColorType("TEXTCOLOR_NORMAL", 0);
        FlutterError = somaCellValueTextColorType;
        SomaCellValueTextColorType somaCellValueTextColorType2 = new SomaCellValueTextColorType("TEXTCOLOR_HIGH", 1);
        ColorUtilsCompanion = somaCellValueTextColorType2;
        SomaCellValueTextColorType somaCellValueTextColorType3 = new SomaCellValueTextColorType("TEXTCOLOR_LOW", 2);
        IsEnabledMessageCompanion = somaCellValueTextColorType3;
        SomaCellValueTextColorType[] somaCellValueTextColorTypeArr = {somaCellValueTextColorType, somaCellValueTextColorType2, somaCellValueTextColorType3};
        ColorUtils = somaCellValueTextColorTypeArr;
        IsEnabledMessage = EnumEntriesKt.enumEntries(somaCellValueTextColorTypeArr);
    }

    public static SomaCellValueTextColorType valueOf(String str) {
        return (SomaCellValueTextColorType) Enum.valueOf(SomaCellValueTextColorType.class, str);
    }

    public static SomaCellValueTextColorType[] values() {
        return (SomaCellValueTextColorType[]) ColorUtils.clone();
    }
}
