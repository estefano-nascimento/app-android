package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.mobile.soma.sheetaction.ActionCellView;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0010\u0010$\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b,\u0010-J\u009a\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\b\u0002\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00101\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b3\u0010)J\u0010\u00104\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b4\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00105\u001a\u0004\b6\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b7\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b8\u0010\u001bR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010\u001fR$\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b;\u0010\u001fR\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\b=\u0010\"R\u001a\u0010\r\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b\r\u0010\"R\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\b?\u0010%R\u001a\u0010\u0011\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010@\u001a\u0004\bA\u0010'R\u001a\u0010\u0013\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010B\u001a\u0004\bC\u0010)R\u001a\u0010\u0015\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010D\u001a\u0004\bE\u0010+R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010F\u001a\u0004\bG\u0010-"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "", "", "brand", "bankAccount", "bank", "", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "shortcutsList", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;", "helpOptionList", "", "showDigitalAccountOffer", "isEligibleForDebitCard", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "digitalAccountAdvertisementType", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "futureWithdrawalVO", "", "bankAccountMessageRes", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "banner", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "portfolio", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;ILbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()Z", "component7", "component8", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "component9", "()Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "component10", "()I", "component11", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "component12", "()Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;ILbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getBrand", "getBankAccount", "getBank", "Ljava/util/List;", "getShortcutsList", "getHelpOptionList", "Z", "getShowDigitalAccountOffer", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "getDigitalAccountAdvertisementType", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "getFutureWithdrawalVO", "I", "getBankAccountMessageRes", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/Banner;", "getBanner", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "getPortfolio"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentHomeVO {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String bank;
    private final String bankAccount;
    private final int bankAccountMessageRes;
    private final Banner banner;
    private final String brand;
    private final DigitalAccountAdvertisementType digitalAccountAdvertisementType;
    private final FutureWithdrawalVO futureWithdrawalVO;
    private final List<ActionCellView.ActionViewVO<?>> helpOptionList;
    private final boolean isEligibleForDebitCard;
    private final InvestmentAccountPortfolio portfolio;
    private final List<ShortcutItem> shortcutsList;
    private final boolean showDigitalAccountOffer;

    /* JADX WARN: Multi-variable type inference failed */
    public InvestmentHomeVO(String str, String str2, String str3, List<ShortcutItem> list, List<? extends ActionCellView.ActionViewVO<?>> list2, boolean z, boolean z2, DigitalAccountAdvertisementType digitalAccountAdvertisementType, FutureWithdrawalVO futureWithdrawalVO, int i, Banner banner, InvestmentAccountPortfolio investmentAccountPortfolio) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementType, "");
        Intrinsics.checkNotNullParameter(futureWithdrawalVO, "");
        Intrinsics.checkNotNullParameter(banner, "");
        this.brand = str;
        this.bankAccount = str2;
        this.bank = str3;
        this.shortcutsList = list;
        this.helpOptionList = list2;
        this.showDigitalAccountOffer = z;
        this.isEligibleForDebitCard = z2;
        this.digitalAccountAdvertisementType = digitalAccountAdvertisementType;
        this.futureWithdrawalVO = futureWithdrawalVO;
        this.bankAccountMessageRes = i;
        this.banner = banner;
        this.portfolio = investmentAccountPortfolio;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.brand;
        String str2 = this.bankAccount;
        String str3 = this.bank;
        List<ShortcutItem> list = this.shortcutsList;
        List<ActionCellView.ActionViewVO<?>> list2 = this.helpOptionList;
        boolean z = this.showDigitalAccountOffer;
        boolean z2 = this.isEligibleForDebitCard;
        DigitalAccountAdvertisementType digitalAccountAdvertisementType = this.digitalAccountAdvertisementType;
        FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
        int i2 = this.bankAccountMessageRes;
        Banner banner = this.banner;
        InvestmentAccountPortfolio investmentAccountPortfolio = this.portfolio;
        StringBuilder sb = new StringBuilder("InvestmentHomeVO(brand=");
        sb.append(str);
        sb.append(", bankAccount=");
        sb.append(str2);
        sb.append(", bank=");
        sb.append(str3);
        sb.append(", shortcutsList=");
        sb.append(list);
        sb.append(", helpOptionList=");
        sb.append(list2);
        sb.append(", showDigitalAccountOffer=");
        sb.append(z);
        sb.append(", isEligibleForDebitCard=");
        sb.append(z2);
        sb.append(", digitalAccountAdvertisementType=");
        sb.append(digitalAccountAdvertisementType);
        sb.append(", futureWithdrawalVO=");
        sb.append(futureWithdrawalVO);
        sb.append(", bankAccountMessageRes=");
        sb.append(i2);
        sb.append(", banner=");
        sb.append(banner);
        sb.append(", portfolio=");
        sb.append(investmentAccountPortfolio);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 121;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean isEligibleForDebitCard() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.isEligibleForDebitCard;
        int i4 = i3 + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.brand.hashCode();
        int iHashCode3 = this.bankAccount.hashCode();
        int iHashCode4 = this.bank.hashCode();
        int iHashCode5 = this.shortcutsList.hashCode();
        int iHashCode6 = this.helpOptionList.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.showDigitalAccountOffer);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.isEligibleForDebitCard);
        int iHashCode7 = this.digitalAccountAdvertisementType.hashCode();
        int iHashCode8 = this.futureWithdrawalVO.hashCode();
        int i4 = this.bankAccountMessageRes;
        int iHashCode9 = this.banner.hashCode();
        InvestmentAccountPortfolio investmentAccountPortfolio = this.portfolio;
        if (investmentAccountPortfolio == null) {
            int i5 = ColorUtilsCompanion + 5;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = investmentAccountPortfolio.hashCode();
        }
        return (((((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iM) * 31) + iM2) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + i4) * 31) + iHashCode9) * 31) + iHashCode;
    }

    public final boolean getShowDigitalAccountOffer() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showDigitalAccountOffer;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<ShortcutItem> getShortcutsList() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<ShortcutItem> list = this.shortcutsList;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return list;
    }

    public final InvestmentAccountPortfolio getPortfolio() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        InvestmentAccountPortfolio investmentAccountPortfolio = this.portfolio;
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountPortfolio;
    }

    public final List<ActionCellView.ActionViewVO<?>> getHelpOptionList() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<ActionCellView.ActionViewVO<?>> list = this.helpOptionList;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return list;
    }

    public final FutureWithdrawalVO getFutureWithdrawalVO() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
        int i4 = i2 + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return futureWithdrawalVO;
        }
        obj.hashCode();
        throw null;
    }

    public final DigitalAccountAdvertisementType getDigitalAccountAdvertisementType() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountAdvertisementType digitalAccountAdvertisementType = this.digitalAccountAdvertisementType;
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        return digitalAccountAdvertisementType;
    }

    public final String getBrand() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.brand;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Banner getBanner() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Banner banner = this.banner;
        int i5 = i3 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return banner;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBankAccountMessageRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankAccountMessageRes;
        }
        throw null;
    }

    public final String getBankAccount() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.bankAccount;
            int i4 = 90 / 0;
        } else {
            str = this.bankAccount;
        }
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBank() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.bank;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestmentHomeVO)) {
            return false;
        }
        InvestmentHomeVO investmentHomeVO = (InvestmentHomeVO) other;
        if (!Intrinsics.areEqual(this.brand, investmentHomeVO.brand) || !Intrinsics.areEqual(this.bankAccount, investmentHomeVO.bankAccount) || !Intrinsics.areEqual(this.bank, investmentHomeVO.bank)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.shortcutsList, investmentHomeVO.shortcutsList)) {
            int i2 = FlutterError;
            int i3 = i2 + 41;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 33;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.helpOptionList, investmentHomeVO.helpOptionList)) {
            return false;
        }
        if (this.showDigitalAccountOffer != investmentHomeVO.showDigitalAccountOffer) {
            int i7 = FlutterError + 109;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.isEligibleForDebitCard != investmentHomeVO.isEligibleForDebitCard) {
            int i9 = ColorUtilsCompanion + 49;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.digitalAccountAdvertisementType, investmentHomeVO.digitalAccountAdvertisementType)) {
            int i11 = ColorUtilsCompanion + 57;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.futureWithdrawalVO, investmentHomeVO.futureWithdrawalVO)) {
            return false;
        }
        if (this.bankAccountMessageRes != investmentHomeVO.bankAccountMessageRes) {
            int i13 = FlutterError + 39;
            ColorUtilsCompanion = i13 % 128;
            return i13 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.banner, investmentHomeVO.banner)) {
            return false;
        }
        if (Intrinsics.areEqual(this.portfolio, investmentHomeVO.portfolio)) {
            return true;
        }
        int i14 = FlutterError + 99;
        int i15 = i14 % 128;
        ColorUtilsCompanion = i15;
        int i16 = i14 % 2;
        int i17 = i15 + 87;
        FlutterError = i17 % 128;
        int i18 = i17 % 2;
        return false;
    }

    public final InvestmentHomeVO copy(String brand, String bankAccount, String bank, List<ShortcutItem> shortcutsList, List<? extends ActionCellView.ActionViewVO<?>> helpOptionList, boolean showDigitalAccountOffer, boolean isEligibleForDebitCard, DigitalAccountAdvertisementType digitalAccountAdvertisementType, FutureWithdrawalVO futureWithdrawalVO, int bankAccountMessageRes, Banner banner, InvestmentAccountPortfolio portfolio) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(brand, "");
        Intrinsics.checkNotNullParameter(bankAccount, "");
        Intrinsics.checkNotNullParameter(bank, "");
        Intrinsics.checkNotNullParameter(shortcutsList, "");
        Intrinsics.checkNotNullParameter(helpOptionList, "");
        Intrinsics.checkNotNullParameter(digitalAccountAdvertisementType, "");
        Intrinsics.checkNotNullParameter(futureWithdrawalVO, "");
        Intrinsics.checkNotNullParameter(banner, "");
        InvestmentHomeVO investmentHomeVO = new InvestmentHomeVO(brand, bankAccount, bank, shortcutsList, helpOptionList, showDigitalAccountOffer, isEligibleForDebitCard, digitalAccountAdvertisementType, futureWithdrawalVO, bankAccountMessageRes, banner, portfolio);
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentHomeVO;
        }
        throw null;
    }

    public final FutureWithdrawalVO component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        FutureWithdrawalVO futureWithdrawalVO = this.futureWithdrawalVO;
        int i5 = i3 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return futureWithdrawalVO;
        }
        throw null;
    }

    public final DigitalAccountAdvertisementType component8() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        DigitalAccountAdvertisementType digitalAccountAdvertisementType = this.digitalAccountAdvertisementType;
        int i5 = i2 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return digitalAccountAdvertisementType;
        }
        throw null;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isEligibleForDebitCard;
        int i5 = i3 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
        return z;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showDigitalAccountOffer;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final List<ActionCellView.ActionViewVO<?>> component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<ActionCellView.ActionViewVO<?>> list = this.helpOptionList;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final List<ShortcutItem> component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<ShortcutItem> list = this.shortcutsList;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bank;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.bankAccount;
            int i4 = 21 / 0;
        } else {
            str = this.bankAccount;
        }
        int i5 = i3 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final InvestmentAccountPortfolio component12() {
        InvestmentAccountPortfolio investmentAccountPortfolio;
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            investmentAccountPortfolio = this.portfolio;
            int i4 = 48 / 0;
        } else {
            investmentAccountPortfolio = this.portfolio;
        }
        int i5 = i3 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return investmentAccountPortfolio;
    }

    public final Banner component11() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Banner banner = this.banner;
        int i5 = i2 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return banner;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component10() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.bankAccountMessageRes;
            int i5 = 98 / 0;
        } else {
            i = this.bankAccountMessageRes;
        }
        int i6 = i3 + 49;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.brand;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvestmentHomeVO copy$default(InvestmentHomeVO investmentHomeVO, String str, String str2, String str3, List list, List list2, boolean z, boolean z2, DigitalAccountAdvertisementType digitalAccountAdvertisementType, FutureWithdrawalVO futureWithdrawalVO, int i, Banner banner, InvestmentAccountPortfolio investmentAccountPortfolio, int i2, Object obj) {
        String str4;
        boolean z3;
        int i3;
        Banner banner2;
        InvestmentAccountPortfolio investmentAccountPortfolio2;
        int i4 = 2 % 2;
        String str5 = (i2 & 1) != 0 ? investmentHomeVO.brand : str;
        String str6 = (i2 & 2) != 0 ? investmentHomeVO.bankAccount : str2;
        if ((i2 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                str4 = investmentHomeVO.bank;
                int i6 = 37 / 0;
            } else {
                str4 = investmentHomeVO.bank;
            }
        } else {
            str4 = str3;
        }
        List list3 = (i2 & 8) != 0 ? investmentHomeVO.shortcutsList : list;
        List list4 = (i2 & 16) != 0 ? investmentHomeVO.helpOptionList : list2;
        boolean z4 = (i2 & 32) != 0 ? investmentHomeVO.showDigitalAccountOffer : z;
        Object obj2 = null;
        if ((i2 & 64) != 0) {
            int i7 = ColorUtilsCompanion + 19;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                boolean z5 = investmentHomeVO.isEligibleForDebitCard;
                obj2.hashCode();
                throw null;
            }
            z3 = investmentHomeVO.isEligibleForDebitCard;
        } else {
            z3 = z2;
        }
        DigitalAccountAdvertisementType digitalAccountAdvertisementType2 = (i2 & 128) != 0 ? investmentHomeVO.digitalAccountAdvertisementType : digitalAccountAdvertisementType;
        FutureWithdrawalVO futureWithdrawalVO2 = (i2 & 256) != 0 ? investmentHomeVO.futureWithdrawalVO : futureWithdrawalVO;
        if ((i2 & 512) != 0) {
            int i8 = ColorUtilsCompanion + 51;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                i3 = investmentHomeVO.bankAccountMessageRes;
                int i9 = 10 / 0;
            } else {
                i3 = investmentHomeVO.bankAccountMessageRes;
            }
        } else {
            i3 = i;
        }
        if ((i2 & 1024) != 0) {
            int i10 = ColorUtilsCompanion + 97;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                Banner banner3 = investmentHomeVO.banner;
                throw null;
            }
            banner2 = investmentHomeVO.banner;
        } else {
            banner2 = banner;
        }
        if ((i2 & 2048) != 0) {
            int i11 = FlutterError + 1;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            investmentAccountPortfolio2 = investmentHomeVO.portfolio;
        } else {
            investmentAccountPortfolio2 = investmentAccountPortfolio;
        }
        return investmentHomeVO.copy(str5, str6, str4, list3, list4, z4, z3, digitalAccountAdvertisementType2, futureWithdrawalVO2, i3, banner2, investmentAccountPortfolio2);
    }
}
