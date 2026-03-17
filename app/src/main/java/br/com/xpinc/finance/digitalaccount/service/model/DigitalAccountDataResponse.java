package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0019J\u0010\u0010)\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b+\u0010,J\u009a\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00106\u001a\u0004\b7\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00106\u001a\u0004\b8\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b9\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010:\u001a\u0004\b;\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010<\u001a\u0004\b=\u0010\u001fR\u001a\u0010\t\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b>\u0010\u001dR\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b?\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010@\u001a\u0004\bA\u0010#R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010B\u001a\u0004\bC\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010D\u001a\u0004\bE\u0010'R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00106\u001a\u0004\bF\u0010\u0019R\u001a\u0010\u0013\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010G\u001a\u0004\bH\u0010*R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010I\u001a\u0004\bJ\u0010,"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "", "", "branch", "bankAccount", "bank", "", "hasDigitalAccount", "needsDoActivation", "showDigitalAccountOffer", "balance", "Lbr/com/xpinc/finance/digitalaccount/service/model/FutureStatement;", "futureStatement", "Lbr/com/xpinc/finance/digitalaccount/service/model/FutureWithdrawal;", "futureWithdrawal", "Lbr/com/xpinc/finance/digitalaccount/service/model/DebitCardStatusResponse;", "debitStatus", "digitalAccountBalance", "", "availableOverdraft", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "portabilityInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;ZLjava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/FutureStatement;Lbr/com/xpinc/finance/digitalaccount/service/model/FutureWithdrawal;Lbr/com/xpinc/finance/digitalaccount/service/model/DebitCardStatusResponse;Ljava/lang/String;DLbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "component8", "()Lbr/com/xpinc/finance/digitalaccount/service/model/FutureStatement;", "component9", "()Lbr/com/xpinc/finance/digitalaccount/service/model/FutureWithdrawal;", "component10", "()Lbr/com/xpinc/finance/digitalaccount/service/model/DebitCardStatusResponse;", "component11", "component12", "()D", "component13", "()Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;ZLjava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/FutureStatement;Lbr/com/xpinc/finance/digitalaccount/service/model/FutureWithdrawal;Lbr/com/xpinc/finance/digitalaccount/service/model/DebitCardStatusResponse;Ljava/lang/String;DLbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;)Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBranch", "getBankAccount", "getBank", "Z", "getHasDigitalAccount", "Ljava/lang/Boolean;", "getNeedsDoActivation", "getShowDigitalAccountOffer", "getBalance", "Lbr/com/xpinc/finance/digitalaccount/service/model/FutureStatement;", "getFutureStatement", "Lbr/com/xpinc/finance/digitalaccount/service/model/FutureWithdrawal;", "getFutureWithdrawal", "Lbr/com/xpinc/finance/digitalaccount/service/model/DebitCardStatusResponse;", "getDebitStatus", "getDigitalAccountBalance", "D", "getAvailableOverdraft", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "getPortabilityInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountDataResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final double availableOverdraft;
    private final String balance;
    private final String bank;
    private final String bankAccount;
    private final String branch;
    private final DebitCardStatusResponse debitStatus;
    private final String digitalAccountBalance;
    private final FutureStatement futureStatement;
    private final FutureWithdrawal futureWithdrawal;
    private final boolean hasDigitalAccount;
    private final Boolean needsDoActivation;
    private final PortabilityWidgetDataResponse portabilityInfo;
    private final boolean showDigitalAccountOffer;

    public DigitalAccountDataResponse(String str, String str2, String str3, boolean z, Boolean bool, boolean z2, String str4, FutureStatement futureStatement, FutureWithdrawal futureWithdrawal, DebitCardStatusResponse debitCardStatusResponse, String str5, double d, PortabilityWidgetDataResponse portabilityWidgetDataResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(futureStatement, "");
        Intrinsics.checkNotNullParameter(futureWithdrawal, "");
        this.branch = str;
        this.bankAccount = str2;
        this.bank = str3;
        this.hasDigitalAccount = z;
        this.needsDoActivation = bool;
        this.showDigitalAccountOffer = z2;
        this.balance = str4;
        this.futureStatement = futureStatement;
        this.futureWithdrawal = futureWithdrawal;
        this.debitStatus = debitCardStatusResponse;
        this.digitalAccountBalance = str5;
        this.availableOverdraft = d;
        this.portabilityInfo = portabilityWidgetDataResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DigitalAccountDataResponse(String str, String str2, String str3, boolean z, Boolean bool, boolean z2, String str4, FutureStatement futureStatement, FutureWithdrawal futureWithdrawal, DebitCardStatusResponse debitCardStatusResponse, String str5, double d, PortabilityWidgetDataResponse portabilityWidgetDataResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool2;
        String str6;
        double d2;
        PortabilityWidgetDataResponse portabilityWidgetDataResponse2;
        if ((i & 16) != 0) {
            int i2 = IsEnabledMessageCompanion + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            bool2 = null;
        } else {
            bool2 = bool;
        }
        if ((i & 1024) != 0) {
            int i5 = 2 % 2;
            str6 = null;
        } else {
            str6 = str5;
        }
        if ((i & 2048) != 0) {
            int i6 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            d2 = 0.0d;
        } else {
            d2 = d;
        }
        if ((i & 4096) != 0) {
            int i9 = 2 % 2;
            portabilityWidgetDataResponse2 = null;
        } else {
            portabilityWidgetDataResponse2 = portabilityWidgetDataResponse;
        }
        this(str, str2, str3, z, bool2, z2, str4, futureStatement, futureWithdrawal, debitCardStatusResponse, str6, d2, portabilityWidgetDataResponse2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.branch;
        String str2 = this.bankAccount;
        String str3 = this.bank;
        boolean z = this.hasDigitalAccount;
        Boolean bool = this.needsDoActivation;
        boolean z2 = this.showDigitalAccountOffer;
        String str4 = this.balance;
        FutureStatement futureStatement = this.futureStatement;
        FutureWithdrawal futureWithdrawal = this.futureWithdrawal;
        DebitCardStatusResponse debitCardStatusResponse = this.debitStatus;
        String str5 = this.digitalAccountBalance;
        double d = this.availableOverdraft;
        PortabilityWidgetDataResponse portabilityWidgetDataResponse = this.portabilityInfo;
        StringBuilder sb = new StringBuilder("DigitalAccountDataResponse(branch=");
        sb.append(str);
        sb.append(", bankAccount=");
        sb.append(str2);
        sb.append(", bank=");
        sb.append(str3);
        sb.append(", hasDigitalAccount=");
        sb.append(z);
        sb.append(", needsDoActivation=");
        sb.append(bool);
        sb.append(", showDigitalAccountOffer=");
        sb.append(z2);
        sb.append(", balance=");
        sb.append(str4);
        sb.append(", futureStatement=");
        sb.append(futureStatement);
        sb.append(", futureWithdrawal=");
        sb.append(futureWithdrawal);
        sb.append(", debitStatus=");
        sb.append(debitCardStatusResponse);
        sb.append(", digitalAccountBalance=");
        sb.append(str5);
        sb.append(", availableOverdraft=");
        sb.append(d);
        sb.append(", portabilityInfo=");
        sb.append(portabilityWidgetDataResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.branch.hashCode();
        int iHashCode3 = this.bankAccount.hashCode();
        int iHashCode4 = this.bank.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasDigitalAccount);
        Boolean bool = this.needsDoActivation;
        int iHashCode5 = 0;
        int iHashCode6 = bool == null ? 0 : bool.hashCode();
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.showDigitalAccountOffer);
        int iHashCode7 = this.balance.hashCode();
        int iHashCode8 = this.futureStatement.hashCode();
        int iHashCode9 = this.futureWithdrawal.hashCode();
        DebitCardStatusResponse debitCardStatusResponse = this.debitStatus;
        if (debitCardStatusResponse == null) {
            int i2 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = debitCardStatusResponse.hashCode();
        }
        String str = this.digitalAccountBalance;
        int iHashCode10 = str == null ? 0 : str.hashCode();
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.availableOverdraft);
        PortabilityWidgetDataResponse portabilityWidgetDataResponse = this.portabilityInfo;
        if (portabilityWidgetDataResponse != null) {
            iHashCode5 = portabilityWidgetDataResponse.hashCode();
            int i3 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = (((((((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iM) * 31) + iHashCode6) * 31) + iM2) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode) * 31) + iHashCode10) * 31) + iM3) * 31) + iHashCode5;
        int i6 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean getShowDigitalAccountOffer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showDigitalAccountOffer;
        int i5 = i2 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final PortabilityWidgetDataResponse getPortabilityInfo() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        PortabilityWidgetDataResponse portabilityWidgetDataResponse = this.portabilityInfo;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return portabilityWidgetDataResponse;
        }
        throw null;
    }

    public final Boolean getNeedsDoActivation() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.needsDoActivation;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final boolean getHasDigitalAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.hasDigitalAccount;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
        return z;
    }

    public final FutureWithdrawal getFutureWithdrawal() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FutureWithdrawal futureWithdrawal = this.futureWithdrawal;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return futureWithdrawal;
    }

    public final FutureStatement getFutureStatement() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FutureStatement futureStatement = this.futureStatement;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 85 / 0;
        }
        return futureStatement;
    }

    public final String getDigitalAccountBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.digitalAccountBalance;
        int i4 = i3 + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final DebitCardStatusResponse getDebitStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        DebitCardStatusResponse debitCardStatusResponse = this.debitStatus;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return debitCardStatusResponse;
        }
        throw null;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.branch;
        int i4 = i2 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getBankAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bankAccount;
        }
        throw null;
    }

    public final String getBank() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bank;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.balance;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getAvailableOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.availableOverdraft;
        int i5 = i2 + 93;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof DigitalAccountDataResponse)) {
            return false;
        }
        DigitalAccountDataResponse digitalAccountDataResponse = (DigitalAccountDataResponse) other;
        if (!Intrinsics.areEqual(this.branch, digitalAccountDataResponse.branch)) {
            int i3 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.bankAccount, digitalAccountDataResponse.bankAccount)) {
            int i5 = ColorUtilsCompanion + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.bank, digitalAccountDataResponse.bank)) {
            int i7 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.hasDigitalAccount != digitalAccountDataResponse.hasDigitalAccount) {
            return false;
        }
        if (!Intrinsics.areEqual(this.needsDoActivation, digitalAccountDataResponse.needsDoActivation)) {
            int i9 = ColorUtilsCompanion + 85;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.showDigitalAccountOffer != digitalAccountDataResponse.showDigitalAccountOffer) {
            int i11 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.balance, digitalAccountDataResponse.balance) || !Intrinsics.areEqual(this.futureStatement, digitalAccountDataResponse.futureStatement)) {
            return false;
        }
        Object obj = null;
        if (!Intrinsics.areEqual(this.futureWithdrawal, digitalAccountDataResponse.futureWithdrawal)) {
            int i13 = IsEnabledMessageCompanion + 75;
            int i14 = i13 % 128;
            ColorUtilsCompanion = i14;
            boolean z = i13 % 2 == 0;
            int i15 = i14 + 115;
            IsEnabledMessageCompanion = i15 % 128;
            if (i15 % 2 == 0) {
                return z;
            }
            obj.hashCode();
            throw null;
        }
        if (this.debitStatus != digitalAccountDataResponse.debitStatus) {
            int i16 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.digitalAccountBalance, digitalAccountDataResponse.digitalAccountBalance)) {
            return Double.compare(this.availableOverdraft, digitalAccountDataResponse.availableOverdraft) == 0 && Intrinsics.areEqual(this.portabilityInfo, digitalAccountDataResponse.portabilityInfo);
        }
        int i18 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i18 % 128;
        if (i18 % 2 == 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final DigitalAccountDataResponse copy(String branch, String bankAccount, String bank, boolean hasDigitalAccount, Boolean needsDoActivation, boolean showDigitalAccountOffer, String balance, FutureStatement futureStatement, FutureWithdrawal futureWithdrawal, DebitCardStatusResponse debitStatus, String digitalAccountBalance, double availableOverdraft, PortabilityWidgetDataResponse portabilityInfo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(bankAccount, "");
        Intrinsics.checkNotNullParameter(bank, "");
        Intrinsics.checkNotNullParameter(balance, "");
        Intrinsics.checkNotNullParameter(futureStatement, "");
        Intrinsics.checkNotNullParameter(futureWithdrawal, "");
        DigitalAccountDataResponse digitalAccountDataResponse = new DigitalAccountDataResponse(branch, bankAccount, bank, hasDigitalAccount, needsDoActivation, showDigitalAccountOffer, balance, futureStatement, futureWithdrawal, debitStatus, digitalAccountBalance, availableOverdraft, portabilityInfo);
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountDataResponse;
    }

    public final FutureWithdrawal component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        FutureWithdrawal futureWithdrawal = this.futureWithdrawal;
        int i4 = i2 + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
        return futureWithdrawal;
    }

    public final FutureStatement component8() {
        FutureStatement futureStatement;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            futureStatement = this.futureStatement;
            int i4 = 22 / 0;
        } else {
            futureStatement = this.futureStatement;
        }
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return futureStatement;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.balance;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.showDigitalAccountOffer;
        int i4 = i3 + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final Boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.needsDoActivation;
        }
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.hasDigitalAccount;
        int i4 = i3 + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.bank;
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankAccount;
        int i5 = i2 + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final PortabilityWidgetDataResponse component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.portabilityInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component12() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.availableOverdraft;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.digitalAccountBalance;
        int i4 = i2 + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final DebitCardStatusResponse component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.debitStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.branch;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ DigitalAccountDataResponse copy$default(DigitalAccountDataResponse digitalAccountDataResponse, String str, String str2, String str3, boolean z, Boolean bool, boolean z2, String str4, FutureStatement futureStatement, FutureWithdrawal futureWithdrawal, DebitCardStatusResponse debitCardStatusResponse, String str5, double d, PortabilityWidgetDataResponse portabilityWidgetDataResponse, int i, Object obj) {
        String str6;
        boolean z3;
        Boolean bool2;
        boolean z4;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 11;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        String str7 = (i3 % 2 == 0 && (i & 1) != 0) ? digitalAccountDataResponse.branch : str;
        String str8 = (i & 2) != 0 ? digitalAccountDataResponse.bankAccount : str2;
        if ((i & 4) != 0) {
            int i5 = i4 + 109;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str6 = digitalAccountDataResponse.bank;
        } else {
            str6 = str3;
        }
        if ((i & 8) != 0) {
            z3 = digitalAccountDataResponse.hasDigitalAccount;
            int i7 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            z3 = z;
        }
        if ((i & 16) != 0) {
            int i9 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                Boolean bool3 = digitalAccountDataResponse.needsDoActivation;
                throw null;
            }
            bool2 = digitalAccountDataResponse.needsDoActivation;
        } else {
            bool2 = bool;
        }
        if ((i & 32) != 0) {
            int i10 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            z4 = digitalAccountDataResponse.showDigitalAccountOffer;
        } else {
            z4 = z2;
        }
        return digitalAccountDataResponse.copy(str7, str8, str6, z3, bool2, z4, (i & 64) != 0 ? digitalAccountDataResponse.balance : str4, (i & 128) != 0 ? digitalAccountDataResponse.futureStatement : futureStatement, (i & 256) != 0 ? digitalAccountDataResponse.futureWithdrawal : futureWithdrawal, (i & 512) != 0 ? digitalAccountDataResponse.debitStatus : debitCardStatusResponse, (i & 1024) != 0 ? digitalAccountDataResponse.digitalAccountBalance : str5, (i & 2048) != 0 ? digitalAccountDataResponse.availableOverdraft : d, (i & 4096) != 0 ? digitalAccountDataResponse.portabilityInfo : portabilityWidgetDataResponse);
    }
}
