package com.xpinc.soma.cells.cell;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellSkeletonType;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "FlutterError", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellSkeletonType {
    public static final SomaCellSkeletonType ColorUtils;
    public static final SomaCellSkeletonType ColorUtilsCompanion;
    public static final SomaCellSkeletonType FlutterError;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    public static final SomaCellSkeletonType IsEnabledMessageCompanion;
    private static final /* synthetic */ SomaCellSkeletonType[] Messages_gKt;

    private SomaCellSkeletonType(String str, int i) {
    }

    static {
        SomaCellSkeletonType somaCellSkeletonType = new SomaCellSkeletonType("TEXT_ONLY", 0);
        IsEnabledMessageCompanion = somaCellSkeletonType;
        SomaCellSkeletonType somaCellSkeletonType2 = new SomaCellSkeletonType("ICON", 1);
        FlutterError = somaCellSkeletonType2;
        SomaCellSkeletonType somaCellSkeletonType3 = new SomaCellSkeletonType("AVATAR", 2);
        ColorUtilsCompanion = somaCellSkeletonType3;
        SomaCellSkeletonType somaCellSkeletonType4 = new SomaCellSkeletonType("PICTURE", 3);
        ColorUtils = somaCellSkeletonType4;
        SomaCellSkeletonType[] somaCellSkeletonTypeArr = {somaCellSkeletonType, somaCellSkeletonType2, somaCellSkeletonType3, somaCellSkeletonType4};
        Messages_gKt = somaCellSkeletonTypeArr;
        IsEnabledMessage = EnumEntriesKt.enumEntries(somaCellSkeletonTypeArr);
    }

    public static SomaCellSkeletonType valueOf(String str) {
        return (SomaCellSkeletonType) Enum.valueOf(SomaCellSkeletonType.class, str);
    }

    public static SomaCellSkeletonType[] values() {
        return (SomaCellSkeletonType[]) Messages_gKt.clone();
    }
}
