package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;", "", "<init>", "(Ljava/lang/String;I)V", "Gone", "OfferAwaitingList", "AlreadyInAwaitingList", "Activation", "AlreadyActive", AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeBanner {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvestmentAccountHomeBanner[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final InvestmentAccountHomeBanner Gone = new InvestmentAccountHomeBanner("Gone", 0);
    public static final InvestmentAccountHomeBanner OfferAwaitingList = new InvestmentAccountHomeBanner("OfferAwaitingList", 1);
    public static final InvestmentAccountHomeBanner AlreadyInAwaitingList = new InvestmentAccountHomeBanner("AlreadyInAwaitingList", 2);
    public static final InvestmentAccountHomeBanner Activation = new InvestmentAccountHomeBanner("Activation", 3);
    public static final InvestmentAccountHomeBanner AlreadyActive = new InvestmentAccountHomeBanner("AlreadyActive", 4);
    public static final InvestmentAccountHomeBanner Pending = new InvestmentAccountHomeBanner(AmountConstants.FORMAT_TOTAL_PENDING_TEXT_ONLY, 5);

    private InvestmentAccountHomeBanner(String str, int i) {
    }

    static {
        InvestmentAccountHomeBanner[] investmentAccountHomeBannerArr$values = $values();
        $VALUES = investmentAccountHomeBannerArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(investmentAccountHomeBannerArr$values);
        int i = ColorUtils + 83;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static InvestmentAccountHomeBanner valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeBanner investmentAccountHomeBanner = (InvestmentAccountHomeBanner) Enum.valueOf(InvestmentAccountHomeBanner.class, str);
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeBanner;
    }

    public static InvestmentAccountHomeBanner[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountHomeBanner[] investmentAccountHomeBannerArr = (InvestmentAccountHomeBanner[]) $VALUES.clone();
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeBannerArr;
    }

    public static EnumEntries<InvestmentAccountHomeBanner> getEntries() {
        EnumEntries<InvestmentAccountHomeBanner> enumEntries;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            enumEntries = $ENTRIES;
            int i4 = 5 / 0;
        } else {
            enumEntries = $ENTRIES;
        }
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ InvestmentAccountHomeBanner[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        InvestmentAccountHomeBanner[] investmentAccountHomeBannerArr = {Gone, OfferAwaitingList, AlreadyInAwaitingList, Activation, AlreadyActive, Pending};
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return investmentAccountHomeBannerArr;
        }
        throw null;
    }
}
