package br.com.xp.push.shoppingCart.data.model;

import br.com.xp.push.summary.domain.model.PendingItemContent;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xp/push/shoppingCart/data/model/PushDocumentType;", "", "<init>", "(Ljava/lang/String;I)V", PendingItemContent.TYPE_HTML, PendingItemContent.TYPE_PDF}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushDocumentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PushDocumentType[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public static final PushDocumentType html = new PushDocumentType(PendingItemContent.TYPE_HTML, 0);
    public static final PushDocumentType pdf = new PushDocumentType(PendingItemContent.TYPE_PDF, 1);

    private PushDocumentType(String str, int i) {
    }

    static {
        PushDocumentType[] pushDocumentTypeArr$values = $values();
        $VALUES = pushDocumentTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pushDocumentTypeArr$values);
        int i = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    public static PushDocumentType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PushDocumentType pushDocumentType = (PushDocumentType) Enum.valueOf(PushDocumentType.class, str);
        int i4 = ColorUtilsCompanion + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pushDocumentType;
    }

    public static PushDocumentType[] values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        PushDocumentType[] pushDocumentTypeArr = (PushDocumentType[]) $VALUES.clone();
        int i3 = ColorUtilsCompanion + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return pushDocumentTypeArr;
    }

    public static EnumEntries<PushDocumentType> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        EnumEntries<PushDocumentType> enumEntries = $ENTRIES;
        int i4 = i2 + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ PushDocumentType[] $values() {
        PushDocumentType[] pushDocumentTypeArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            pushDocumentTypeArr = new PushDocumentType[4];
            pushDocumentTypeArr[0] = html;
            pushDocumentTypeArr[1] = pdf;
        } else {
            pushDocumentTypeArr = new PushDocumentType[]{html, pdf};
        }
        int i4 = i2 + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pushDocumentTypeArr;
        }
        throw null;
    }
}
