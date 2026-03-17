package br.com.xpinc.commons.xpuzzle.components.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/Alignment;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "CENTER", "RIGHT", "JUSTIFIED"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Alignment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Alignment[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final Alignment LEFT = new Alignment("LEFT", 0);
    public static final Alignment CENTER = new Alignment("CENTER", 1);
    public static final Alignment RIGHT = new Alignment("RIGHT", 2);
    public static final Alignment JUSTIFIED = new Alignment("JUSTIFIED", 3);

    private Alignment(String str, int i) {
    }

    static {
        Alignment[] alignmentArr$values = $values();
        $VALUES = alignmentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(alignmentArr$values);
        int i = IsEnabledMessage + 7;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static Alignment valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Alignment alignment = (Alignment) Enum.valueOf(Alignment.class, str);
        int i3 = IsEnabledMessageCompanion + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return alignment;
    }

    public static Alignment[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Alignment[] alignmentArr = (Alignment[]) $VALUES.clone();
        int i4 = FlutterError + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return alignmentArr;
    }

    public static EnumEntries<Alignment> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<Alignment> enumEntries = $ENTRIES;
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ Alignment[] $values() {
        Alignment[] alignmentArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            alignmentArr = new Alignment[5];
            alignmentArr[1] = LEFT;
            alignmentArr[1] = CENTER;
            alignmentArr[2] = RIGHT;
            alignmentArr[3] = JUSTIFIED;
        } else {
            alignmentArr = new Alignment[]{LEFT, CENTER, RIGHT, JUSTIFIED};
        }
        int i4 = i2 + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return alignmentArr;
    }
}
