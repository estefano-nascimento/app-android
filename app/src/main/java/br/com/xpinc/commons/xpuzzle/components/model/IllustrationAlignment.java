package br.com.xpinc.commons.xpuzzle.components.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/IllustrationAlignment;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "CENTER", "RIGHT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IllustrationAlignment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IllustrationAlignment[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public static final IllustrationAlignment LEFT = new IllustrationAlignment("LEFT", 0);
    public static final IllustrationAlignment CENTER = new IllustrationAlignment("CENTER", 1);
    public static final IllustrationAlignment RIGHT = new IllustrationAlignment("RIGHT", 2);

    private IllustrationAlignment(String str, int i) {
    }

    static {
        IllustrationAlignment[] illustrationAlignmentArr$values = $values();
        $VALUES = illustrationAlignmentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(illustrationAlignmentArr$values);
        int i = ColorUtils + 37;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static IllustrationAlignment valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IllustrationAlignment illustrationAlignment = (IllustrationAlignment) Enum.valueOf(IllustrationAlignment.class, str);
        int i4 = FlutterError + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return illustrationAlignment;
    }

    public static IllustrationAlignment[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IllustrationAlignment[] illustrationAlignmentArr = (IllustrationAlignment[]) $VALUES.clone();
        int i4 = FlutterError + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return illustrationAlignmentArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<IllustrationAlignment> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<IllustrationAlignment> enumEntries = $ENTRIES;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ IllustrationAlignment[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return new IllustrationAlignment[]{LEFT, CENTER, RIGHT};
        }
        IllustrationAlignment[] illustrationAlignmentArr = new IllustrationAlignment[4];
        illustrationAlignmentArr[1] = LEFT;
        illustrationAlignmentArr[0] = CENTER;
        illustrationAlignmentArr[5] = RIGHT;
        return illustrationAlignmentArr;
    }
}
