package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/EntryTypeResponse;", "", "<init>", "(Ljava/lang/String;I)V", "Sent", "Received", "SentDevolution", "ReceivedDevolution"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EntryTypeResponse {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EntryTypeResponse[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    public static final EntryTypeResponse Sent = new EntryTypeResponse("Sent", 0);
    public static final EntryTypeResponse Received = new EntryTypeResponse("Received", 1);
    public static final EntryTypeResponse SentDevolution = new EntryTypeResponse("SentDevolution", 2);
    public static final EntryTypeResponse ReceivedDevolution = new EntryTypeResponse("ReceivedDevolution", 3);

    private EntryTypeResponse(String str, int i) {
    }

    static {
        EntryTypeResponse[] entryTypeResponseArr$values = $values();
        $VALUES = entryTypeResponseArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(entryTypeResponseArr$values);
        int i = ColorUtilsCompanion + 119;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EntryTypeResponse valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return (EntryTypeResponse) Enum.valueOf(EntryTypeResponse.class, str);
        }
        int i3 = 86 / 0;
        return (EntryTypeResponse) Enum.valueOf(EntryTypeResponse.class, str);
    }

    public static EntryTypeResponse[] values() {
        EntryTypeResponse[] entryTypeResponseArr;
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            entryTypeResponseArr = (EntryTypeResponse[]) $VALUES.clone();
            int i3 = 44 / 0;
        } else {
            entryTypeResponseArr = (EntryTypeResponse[]) $VALUES.clone();
        }
        int i4 = ColorUtils + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return entryTypeResponseArr;
    }

    public static EnumEntries<EntryTypeResponse> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ EntryTypeResponse[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new EntryTypeResponse[]{Sent, Received, SentDevolution, ReceivedDevolution};
        }
        EntryTypeResponse[] entryTypeResponseArr = new EntryTypeResponse[5];
        entryTypeResponseArr[0] = Sent;
        entryTypeResponseArr[0] = Received;
        entryTypeResponseArr[5] = SentDevolution;
        entryTypeResponseArr[3] = ReceivedDevolution;
        return entryTypeResponseArr;
    }
}
