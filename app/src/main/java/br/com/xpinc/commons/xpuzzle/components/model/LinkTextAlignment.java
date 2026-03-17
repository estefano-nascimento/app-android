package br.com.xpinc.commons.xpuzzle.components.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/LinkTextAlignment;", "", "<init>", "(Ljava/lang/String;I)V", "LEFT", "CENTER", "RIGHT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinkTextAlignment {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LinkTextAlignment[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public static final LinkTextAlignment LEFT = new LinkTextAlignment("LEFT", 0);
    public static final LinkTextAlignment CENTER = new LinkTextAlignment("CENTER", 1);
    public static final LinkTextAlignment RIGHT = new LinkTextAlignment("RIGHT", 2);

    private LinkTextAlignment(String str, int i) {
    }

    static {
        LinkTextAlignment[] linkTextAlignmentArr$values = $values();
        $VALUES = linkTextAlignmentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(linkTextAlignmentArr$values);
        int i = ColorUtils + 121;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static LinkTextAlignment valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (LinkTextAlignment) Enum.valueOf(LinkTextAlignment.class, str);
        }
        throw null;
    }

    public static LinkTextAlignment[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinkTextAlignment[] linkTextAlignmentArr = (LinkTextAlignment[]) $VALUES.clone();
        int i4 = FlutterError + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linkTextAlignmentArr;
    }

    public static EnumEntries<LinkTextAlignment> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<LinkTextAlignment> enumEntries = $ENTRIES;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 37 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ LinkTextAlignment[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new LinkTextAlignment[]{LEFT, CENTER, RIGHT};
        }
        LinkTextAlignment[] linkTextAlignmentArr = new LinkTextAlignment[4];
        linkTextAlignmentArr[1] = LEFT;
        linkTextAlignmentArr[0] = CENTER;
        linkTextAlignmentArr[4] = RIGHT;
        return linkTextAlignmentArr;
    }
}
