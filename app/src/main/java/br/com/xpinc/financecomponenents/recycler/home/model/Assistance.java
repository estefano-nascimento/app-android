package br.com.xpinc.financecomponenents.recycler.home.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/Assistance;", "", "<init>", "(Ljava/lang/String;I)V", "NEED_HELP", "FEEDBACK"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Assistance {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Assistance[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final Assistance NEED_HELP = new Assistance("NEED_HELP", 0);
    public static final Assistance FEEDBACK = new Assistance("FEEDBACK", 1);

    private Assistance(String str, int i) {
    }

    static {
        Assistance[] assistanceArr$values = $values();
        $VALUES = assistanceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(assistanceArr$values);
        int i = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static Assistance valueOf(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Assistance assistance = (Assistance) Enum.valueOf(Assistance.class, str);
        int i4 = FlutterError + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return assistance;
    }

    public static Assistance[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Assistance[] assistanceArr = (Assistance[]) $VALUES.clone();
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return assistanceArr;
        }
        throw null;
    }

    public static EnumEntries<Assistance> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        EnumEntries<Assistance> enumEntries = $ENTRIES;
        int i4 = i2 + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ Assistance[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        Assistance[] assistanceArr = new Assistance[2];
        if (i2 % 2 == 0) {
            assistanceArr[0] = NEED_HELP;
            assistanceArr[1] = FEEDBACK;
        } else {
            assistanceArr[0] = NEED_HELP;
            assistanceArr[1] = FEEDBACK;
        }
        return assistanceArr;
    }
}
