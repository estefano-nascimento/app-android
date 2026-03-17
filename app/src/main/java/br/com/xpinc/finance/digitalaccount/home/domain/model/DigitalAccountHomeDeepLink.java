package br.com.xpinc.finance.digitalaccount.home.domain.model;

import br.com.xpinc.financecomponenents.patterns.HomeDeeplink;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountHomeDeepLink;", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "", "<init>", "(Ljava/lang/String;I)V", "INVESTMENT_ACCOUNT_DEEP_LINK", "NEED_HELP", "STATEMENTS", "SCHEDULINGS", "RECEIPTS", "ACTIVATE_DEBIT_CARD", "INSURANCE_ACCOUNT_CARD"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeDeepLink implements HomeDeeplink {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DigitalAccountHomeDeepLink[] $VALUES;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public static final DigitalAccountHomeDeepLink INVESTMENT_ACCOUNT_DEEP_LINK = new DigitalAccountHomeDeepLink("INVESTMENT_ACCOUNT_DEEP_LINK", 0);
    public static final DigitalAccountHomeDeepLink NEED_HELP = new DigitalAccountHomeDeepLink("NEED_HELP", 1);
    public static final DigitalAccountHomeDeepLink STATEMENTS = new DigitalAccountHomeDeepLink("STATEMENTS", 2);
    public static final DigitalAccountHomeDeepLink SCHEDULINGS = new DigitalAccountHomeDeepLink("SCHEDULINGS", 3);
    public static final DigitalAccountHomeDeepLink RECEIPTS = new DigitalAccountHomeDeepLink("RECEIPTS", 4);
    public static final DigitalAccountHomeDeepLink ACTIVATE_DEBIT_CARD = new DigitalAccountHomeDeepLink("ACTIVATE_DEBIT_CARD", 5);
    public static final DigitalAccountHomeDeepLink INSURANCE_ACCOUNT_CARD = new DigitalAccountHomeDeepLink("INSURANCE_ACCOUNT_CARD", 6);

    private DigitalAccountHomeDeepLink(String str, int i) {
    }

    static {
        DigitalAccountHomeDeepLink[] digitalAccountHomeDeepLinkArr$values = $values();
        $VALUES = digitalAccountHomeDeepLinkArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(digitalAccountHomeDeepLinkArr$values);
        int i = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static DigitalAccountHomeDeepLink valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeDeepLink digitalAccountHomeDeepLink = (DigitalAccountHomeDeepLink) Enum.valueOf(DigitalAccountHomeDeepLink.class, str);
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return digitalAccountHomeDeepLink;
        }
        throw null;
    }

    public static DigitalAccountHomeDeepLink[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (DigitalAccountHomeDeepLink[]) $VALUES.clone();
        }
        int i3 = 56 / 0;
        return (DigitalAccountHomeDeepLink[]) $VALUES.clone();
    }

    public static EnumEntries<DigitalAccountHomeDeepLink> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        EnumEntries<DigitalAccountHomeDeepLink> enumEntries = $ENTRIES;
        int i4 = i2 + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ DigitalAccountHomeDeepLink[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        DigitalAccountHomeDeepLink[] digitalAccountHomeDeepLinkArr = {INVESTMENT_ACCOUNT_DEEP_LINK, NEED_HELP, STATEMENTS, SCHEDULINGS, RECEIPTS, ACTIVATE_DEBIT_CARD, INSURANCE_ACCOUNT_CARD};
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return digitalAccountHomeDeepLinkArr;
    }
}
