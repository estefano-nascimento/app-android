package br.com.xpinc.stock.services.list.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/LinkType;", "", "<init>", "(Ljava/lang/String;I)V", "LINK", "ACCEPTANCE", "CANCEL", "FORM"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinkType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LinkType[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final LinkType LINK = new LinkType("LINK", 0);
    public static final LinkType ACCEPTANCE = new LinkType("ACCEPTANCE", 1);
    public static final LinkType CANCEL = new LinkType("CANCEL", 2);
    public static final LinkType FORM = new LinkType("FORM", 3);

    private LinkType(String str, int i) {
    }

    static {
        LinkType[] linkTypeArr$values = $values();
        $VALUES = linkTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(linkTypeArr$values);
        int i = IsEnabledMessage + 97;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static LinkType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinkType linkType = (LinkType) Enum.valueOf(LinkType.class, str);
        int i3 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return linkType;
    }

    public static LinkType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinkType[] linkTypeArr = (LinkType[]) $VALUES.clone();
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return linkTypeArr;
    }

    public static EnumEntries<LinkType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ LinkType[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinkType[] linkTypeArr = {LINK, ACCEPTANCE, CANCEL, FORM};
        int i5 = i2 + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linkTypeArr;
    }
}
