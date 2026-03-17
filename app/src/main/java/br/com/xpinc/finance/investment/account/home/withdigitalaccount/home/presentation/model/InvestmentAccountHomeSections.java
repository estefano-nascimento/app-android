package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model;

import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeSections;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "TITLE", "SHORTCUT", "TRANSACTIONS", "BANK_CARD", "ASSISTANCE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeSections extends Enum<InvestmentAccountHomeSections> implements IHomeSections {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvestmentAccountHomeSections[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private static final Map<Integer, InvestmentAccountHomeSections> map;
    public static final InvestmentAccountHomeSections TITLE = new InvestmentAccountHomeSections("TITLE", 0);
    public static final InvestmentAccountHomeSections SHORTCUT = new InvestmentAccountHomeSections("SHORTCUT", 1);
    public static final InvestmentAccountHomeSections TRANSACTIONS = new InvestmentAccountHomeSections("TRANSACTIONS", 2);
    public static final InvestmentAccountHomeSections BANK_CARD = new InvestmentAccountHomeSections("BANK_CARD", 3);
    public static final InvestmentAccountHomeSections ASSISTANCE = new InvestmentAccountHomeSections("ASSISTANCE", 4);

    private InvestmentAccountHomeSections(String str, int i) {
        super(str, i);
    }

    static {
        int i = 0;
        InvestmentAccountHomeSections[] investmentAccountHomeSectionsArr$values = $values();
        $VALUES = investmentAccountHomeSectionsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(investmentAccountHomeSectionsArr$values);
        INSTANCE = new Companion(null);
        InvestmentAccountHomeSections[] investmentAccountHomeSectionsArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(investmentAccountHomeSectionsArrValues.length), 16));
        int length = investmentAccountHomeSectionsArrValues.length;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 % 2;
        }
        while (i < length) {
            InvestmentAccountHomeSections investmentAccountHomeSections = investmentAccountHomeSectionsArrValues[i];
            linkedHashMap.put(Integer.valueOf(investmentAccountHomeSections.ordinal()), investmentAccountHomeSections);
            i++;
            int i4 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 5;
            } else {
                int i6 = 2 % 2;
            }
        }
        map = linkedHashMap;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeSections$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeSections;", "IsEnabledMessageCompanion", "(I)Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeSections;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static InvestmentAccountHomeSections IsEnabledMessageCompanion(int p0) {
            int i = 2 % 2;
            InvestmentAccountHomeSections investmentAccountHomeSections = (InvestmentAccountHomeSections) InvestmentAccountHomeSections.access$getMap$cp().get(Integer.valueOf(p0));
            if (investmentAccountHomeSections == null) {
                StringBuilder sb = new StringBuilder("You shall not pass! Unknown ");
                sb.append(p0);
                throw new Exception(sb.toString());
            }
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 43;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 7;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return investmentAccountHomeSections;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static InvestmentAccountHomeSections valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (InvestmentAccountHomeSections) Enum.valueOf(InvestmentAccountHomeSections.class, str);
        }
        int i3 = 88 / 0;
        return (InvestmentAccountHomeSections) Enum.valueOf(InvestmentAccountHomeSections.class, str);
    }

    public static InvestmentAccountHomeSections[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (InvestmentAccountHomeSections[]) $VALUES.clone();
        }
        int i3 = 21 / 0;
        return (InvestmentAccountHomeSections[]) $VALUES.clone();
    }

    public static EnumEntries<InvestmentAccountHomeSections> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Map<Integer, InvestmentAccountHomeSections> map2 = map;
        int i4 = i2 + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return map2;
    }

    private static final /* synthetic */ InvestmentAccountHomeSections[] $values() {
        InvestmentAccountHomeSections[] investmentAccountHomeSectionsArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            investmentAccountHomeSectionsArr = new InvestmentAccountHomeSections[4];
            investmentAccountHomeSectionsArr[0] = TITLE;
            investmentAccountHomeSectionsArr[1] = SHORTCUT;
            investmentAccountHomeSectionsArr[4] = TRANSACTIONS;
            investmentAccountHomeSectionsArr[2] = BANK_CARD;
            investmentAccountHomeSectionsArr[2] = ASSISTANCE;
        } else {
            investmentAccountHomeSectionsArr = new InvestmentAccountHomeSections[]{TITLE, SHORTCUT, TRANSACTIONS, BANK_CARD, ASSISTANCE};
        }
        int i4 = i3 + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountHomeSectionsArr;
    }
}
