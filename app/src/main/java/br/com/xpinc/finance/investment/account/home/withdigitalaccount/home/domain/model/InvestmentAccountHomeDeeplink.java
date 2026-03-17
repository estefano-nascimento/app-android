package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model;

import br.com.xpinc.financecomponenents.patterns.HomeDeeplink;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountHomeDeeplink;", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "", "<init>", "(Ljava/lang/String;I)V", "SHORTCUT", "DIGITAL_ACCOUNT_BALANCE_WIDGET", "SCHEDULINGS", "RECEIPTS", "NEED_HELP"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeDeeplink implements HomeDeeplink {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvestmentAccountHomeDeeplink[] $VALUES;
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final InvestmentAccountHomeDeeplink SHORTCUT = new InvestmentAccountHomeDeeplink("SHORTCUT", 0);
    public static final InvestmentAccountHomeDeeplink DIGITAL_ACCOUNT_BALANCE_WIDGET = new InvestmentAccountHomeDeeplink("DIGITAL_ACCOUNT_BALANCE_WIDGET", 1);
    public static final InvestmentAccountHomeDeeplink SCHEDULINGS = new InvestmentAccountHomeDeeplink("SCHEDULINGS", 2);
    public static final InvestmentAccountHomeDeeplink RECEIPTS = new InvestmentAccountHomeDeeplink("RECEIPTS", 3);
    public static final InvestmentAccountHomeDeeplink NEED_HELP = new InvestmentAccountHomeDeeplink("NEED_HELP", 4);

    private InvestmentAccountHomeDeeplink(String str, int i) {
    }

    static {
        InvestmentAccountHomeDeeplink[] investmentAccountHomeDeeplinkArr$values = $values();
        $VALUES = investmentAccountHomeDeeplinkArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(investmentAccountHomeDeeplinkArr$values);
        int i = IsEnabledMessageCompanion + 115;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static InvestmentAccountHomeDeeplink valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeDeeplink investmentAccountHomeDeeplink = (InvestmentAccountHomeDeeplink) Enum.valueOf(InvestmentAccountHomeDeeplink.class, str);
        int i4 = ColorUtils + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return investmentAccountHomeDeeplink;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static InvestmentAccountHomeDeeplink[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeDeeplink[] investmentAccountHomeDeeplinkArr = (InvestmentAccountHomeDeeplink[]) $VALUES.clone();
        int i4 = ColorUtils + 29;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeDeeplinkArr;
    }

    public static EnumEntries<InvestmentAccountHomeDeeplink> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        EnumEntries<InvestmentAccountHomeDeeplink> enumEntries = $ENTRIES;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final /* synthetic */ InvestmentAccountHomeDeeplink[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        InvestmentAccountHomeDeeplink[] investmentAccountHomeDeeplinkArr = {SHORTCUT, DIGITAL_ACCOUNT_BALANCE_WIDGET, SCHEDULINGS, RECEIPTS, NEED_HELP};
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return investmentAccountHomeDeeplinkArr;
        }
        throw null;
    }
}
