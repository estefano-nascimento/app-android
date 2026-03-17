package br.com.xpinc.finance.activation.termsandcondition.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW_TERM", "REOPEN_LAST_SHOWN_TERM"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TermAction[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public static final TermAction SHOW_TERM = new TermAction("SHOW_TERM", 0);
    public static final TermAction REOPEN_LAST_SHOWN_TERM = new TermAction("REOPEN_LAST_SHOWN_TERM", 1);

    private TermAction(String str, int i) {
    }

    static {
        TermAction[] termActionArr$values = $values();
        $VALUES = termActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(termActionArr$values);
        int i = ColorUtils + 99;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static TermAction valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        TermAction termAction = (TermAction) Enum.valueOf(TermAction.class, str);
        int i3 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return termAction;
        }
        throw null;
    }

    public static TermAction[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermAction[] termActionArr = (TermAction[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 40 / 0;
        }
        return termActionArr;
    }

    public static EnumEntries<TermAction> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        EnumEntries<TermAction> enumEntries = $ENTRIES;
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return enumEntries;
    }

    private static final /* synthetic */ TermAction[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        TermAction[] termActionArr = {SHOW_TERM, REOPEN_LAST_SHOWN_TERM};
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return termActionArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
