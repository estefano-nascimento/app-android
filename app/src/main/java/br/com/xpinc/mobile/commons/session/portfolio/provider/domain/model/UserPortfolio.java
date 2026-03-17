package br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJ\u0010\u0010#\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b#\u0010 J\u0010\u0010$\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0010\u0010%\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0010\u0010&\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001bJ\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001bJ\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001bJ\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001bJ\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001bJ\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001bJ\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001bJ\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001bJ\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001bJØ\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00107\u001a\u000206HÖ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b9\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010\u001b\"\u0004\b<\u0010=R\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010:\u001a\u0004\b>\u0010\u001b\"\u0004\b?\u0010=R\"\u0010\u0005\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010:\u001a\u0004\b@\u0010\u001b\"\u0004\bA\u0010=R\"\u0010\u0006\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010:\u001a\u0004\bB\u0010\u001b\"\u0004\bC\u0010=R\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010D\u001a\u0004\bE\u0010 \"\u0004\bF\u0010GR\"\u0010\t\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010:\u001a\u0004\bH\u0010\u001b\"\u0004\bI\u0010=R\"\u0010\n\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010:\u001a\u0004\bJ\u0010\u001b\"\u0004\bK\u0010=R\"\u0010\u000b\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010D\u001a\u0004\bL\u0010 \"\u0004\bM\u0010GR\"\u0010\f\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010D\u001a\u0004\bN\u0010 \"\u0004\bO\u0010GR\"\u0010\r\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010D\u001a\u0004\bP\u0010 \"\u0004\bQ\u0010GR\"\u0010\u000e\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010D\u001a\u0004\bR\u0010 \"\u0004\bS\u0010GR\"\u0010\u000f\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010:\u001a\u0004\bT\u0010\u001b\"\u0004\bU\u0010=R\"\u0010\u0010\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010:\u001a\u0004\bV\u0010\u001b\"\u0004\bW\u0010=R\"\u0010\u0011\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010:\u001a\u0004\bX\u0010\u001b\"\u0004\bY\u0010=R\"\u0010\u0012\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010:\u001a\u0004\bZ\u0010\u001b\"\u0004\b[\u0010=R\"\u0010\u0013\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010:\u001a\u0004\b\\\u0010\u001b\"\u0004\b]\u0010=R\"\u0010\u0014\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010:\u001a\u0004\b^\u0010\u001b\"\u0004\b_\u0010=R\"\u0010\u0015\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010:\u001a\u0004\b`\u0010\u001b\"\u0004\ba\u0010=R\"\u0010\u0016\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010:\u001a\u0004\bb\u0010\u001b\"\u0004\bc\u0010=R\"\u0010\u0017\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010:\u001a\u0004\bd\u0010\u001b\"\u0004\be\u0010="}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "", "", "patrimony", "balance", "projectedBalanceTotal", "futureStatementTotal", "", "lastUpdate", "totalInvested", "projectedBalanceD3", "projectedDateD0", "projectedDateD1", "projectedDateD2", "projectedDateD3", "pendingRedemptionAmount", "settlementTermValue", "warrantyValue", "projectedBalanceD1", "projectedBalanceD2", "dayTradeValue", "dayOptionValue", "otherPostings", "totalBankPostings", "<init>", "(DDDDLjava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDDDD)V", "component1", "()D", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(DDDDLjava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDDDDDDDD)Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getPatrimony", "setPatrimony", "(D)V", "getBalance", "setBalance", "getProjectedBalanceTotal", "setProjectedBalanceTotal", "getFutureStatementTotal", "setFutureStatementTotal", "Ljava/lang/String;", "getLastUpdate", "setLastUpdate", "(Ljava/lang/String;)V", "getTotalInvested", "setTotalInvested", "getProjectedBalanceD3", "setProjectedBalanceD3", "getProjectedDateD0", "setProjectedDateD0", "getProjectedDateD1", "setProjectedDateD1", "getProjectedDateD2", "setProjectedDateD2", "getProjectedDateD3", "setProjectedDateD3", "getPendingRedemptionAmount", "setPendingRedemptionAmount", "getSettlementTermValue", "setSettlementTermValue", "getWarrantyValue", "setWarrantyValue", "getProjectedBalanceD1", "setProjectedBalanceD1", "getProjectedBalanceD2", "setProjectedBalanceD2", "getDayTradeValue", "setDayTradeValue", "getDayOptionValue", "setDayOptionValue", "getOtherPostings", "setOtherPostings", "getTotalBankPostings", "setTotalBankPostings"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserPortfolio {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private double balance;
    private double dayOptionValue;
    private double dayTradeValue;
    private double futureStatementTotal;
    private String lastUpdate;
    private double otherPostings;
    private double patrimony;
    private double pendingRedemptionAmount;
    private double projectedBalanceD1;
    private double projectedBalanceD2;
    private double projectedBalanceD3;
    private double projectedBalanceTotal;
    private String projectedDateD0;
    private String projectedDateD1;
    private String projectedDateD2;
    private String projectedDateD3;
    private double settlementTermValue;
    private double totalBankPostings;
    private double totalInvested;
    private double warrantyValue;

    public UserPortfolio(double d, double d2, double d3, double d4, String str, double d5, double d6, String str2, String str3, String str4, String str5, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.patrimony = d;
        this.balance = d2;
        this.projectedBalanceTotal = d3;
        this.futureStatementTotal = d4;
        this.lastUpdate = str;
        this.totalInvested = d5;
        this.projectedBalanceD3 = d6;
        this.projectedDateD0 = str2;
        this.projectedDateD1 = str3;
        this.projectedDateD2 = str4;
        this.projectedDateD3 = str5;
        this.pendingRedemptionAmount = d7;
        this.settlementTermValue = d8;
        this.warrantyValue = d9;
        this.projectedBalanceD1 = d10;
        this.projectedBalanceD2 = d11;
        this.dayTradeValue = d12;
        this.dayOptionValue = d13;
        this.otherPostings = d14;
        this.totalBankPostings = d15;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserPortfolio(double d, double d2, double d3, double d4, String str, double d5, double d6, String str2, String str3, String str4, String str5, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, int i, DefaultConstructorMarker defaultConstructorMarker) {
        double d16;
        double d17;
        if ((i & 262144) != 0) {
            int i2 = IsEnabledMessage + 5;
            ColorUtils = i2 % 128;
            double d18 = i2 % 2 == 0 ? ((d10 * d11) % d12) / d13 : d10 + d11 + d12 + d13;
            int i3 = 2 % 2;
            d16 = d18;
        } else {
            d16 = d14;
        }
        if ((i & 524288) != 0) {
            int i4 = ColorUtils + 31;
            IsEnabledMessage = i4 % 128;
            int i5 = 2 % 2;
            d17 = i4 % 2 != 0 ? (d7 * d8) / d16 : d7 + d8 + d16;
        } else {
            d17 = d15;
        }
        this(d, d2, d3, d4, str, d5, d6, str2, str3, str4, str5, d7, d8, d9, d10, d11, d12, d13, d16, d17);
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.patrimony;
        double d2 = this.balance;
        double d3 = this.projectedBalanceTotal;
        double d4 = this.futureStatementTotal;
        String str = this.lastUpdate;
        double d5 = this.totalInvested;
        double d6 = this.projectedBalanceD3;
        String str2 = this.projectedDateD0;
        String str3 = this.projectedDateD1;
        String str4 = this.projectedDateD2;
        String str5 = this.projectedDateD3;
        double d7 = this.pendingRedemptionAmount;
        double d8 = this.settlementTermValue;
        double d9 = this.warrantyValue;
        double d10 = this.projectedBalanceD1;
        double d11 = this.projectedBalanceD2;
        double d12 = this.dayTradeValue;
        double d13 = this.dayOptionValue;
        double d14 = this.otherPostings;
        double d15 = this.totalBankPostings;
        StringBuilder sb = new StringBuilder("UserPortfolio(patrimony=");
        sb.append(d);
        sb.append(", balance=");
        sb.append(d2);
        sb.append(", projectedBalanceTotal=");
        sb.append(d3);
        sb.append(", futureStatementTotal=");
        sb.append(d4);
        sb.append(", lastUpdate=");
        sb.append(str);
        sb.append(", totalInvested=");
        sb.append(d5);
        sb.append(", projectedBalanceD3=");
        sb.append(d6);
        sb.append(", projectedDateD0=");
        sb.append(str2);
        sb.append(", projectedDateD1=");
        sb.append(str3);
        sb.append(", projectedDateD2=");
        sb.append(str4);
        sb.append(", projectedDateD3=");
        sb.append(str5);
        sb.append(", pendingRedemptionAmount=");
        sb.append(d7);
        sb.append(", settlementTermValue=");
        sb.append(d8);
        sb.append(", warrantyValue=");
        sb.append(d9);
        sb.append(", projectedBalanceD1=");
        sb.append(d10);
        sb.append(", projectedBalanceD2=");
        sb.append(d11);
        sb.append(", dayTradeValue=");
        sb.append(d12);
        sb.append(", dayOptionValue=");
        sb.append(d13);
        sb.append(", otherPostings=");
        sb.append(d14);
        sb.append(", totalBankPostings=");
        sb.append(d15);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setWarrantyValue(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.warrantyValue = d;
        if (i4 != 0) {
            int i5 = 45 / 0;
        }
        int i6 = i3 + 9;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 0 / 0;
        }
    }

    public final void setTotalInvested(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.totalInvested = d;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTotalBankPostings(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.totalBankPostings = d;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 84 / 0;
        }
    }

    public final void setSettlementTermValue(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.settlementTermValue = d;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setProjectedDateD3(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.projectedDateD3 = str;
        int i4 = ColorUtils + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setProjectedDateD2(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(str, "");
        this.projectedDateD2 = str;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setProjectedDateD1(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.projectedDateD1 = str;
        int i4 = IsEnabledMessage + 37;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setProjectedDateD0(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.projectedDateD0 = str;
        int i4 = IsEnabledMessage + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setProjectedBalanceTotal(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.projectedBalanceTotal = d;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setProjectedBalanceD3(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.projectedBalanceD3 = d;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
    }

    public final void setProjectedBalanceD2(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.projectedBalanceD2 = d;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setProjectedBalanceD1(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.projectedBalanceD1 = d;
        if (i4 == 0) {
            int i5 = 90 / 0;
        }
        int i6 = i2 + 95;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setPendingRedemptionAmount(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.pendingRedemptionAmount = d;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
    }

    public final void setPatrimony(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.patrimony = d;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setOtherPostings(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.otherPostings = d;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setLastUpdate(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.lastUpdate = str;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setFutureStatementTotal(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.futureStatementTotal = d;
        if (i4 != 0) {
            int i5 = 43 / 0;
        }
        int i6 = i2 + 121;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setDayTradeValue(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.dayTradeValue = d;
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDayOptionValue(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.dayOptionValue = d;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBalance(double d) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.balance = d;
        if (i4 != 0) {
            int i5 = 20 / 0;
        }
        int i6 = i2 + 63;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((((((((((((((((((((((((((((((UByte$$ExternalSyntheticBackport0.m(this.patrimony) * 31) + UByte$$ExternalSyntheticBackport0.m(this.balance)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.projectedBalanceTotal)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.futureStatementTotal)) * 31) + this.lastUpdate.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.totalInvested)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.projectedBalanceD3)) * 31) + this.projectedDateD0.hashCode()) * 31) + this.projectedDateD1.hashCode()) * 31) + this.projectedDateD2.hashCode()) * 31) + this.projectedDateD3.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.pendingRedemptionAmount)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.settlementTermValue)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.warrantyValue)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.projectedBalanceD1)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.projectedBalanceD2)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.dayTradeValue)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.dayOptionValue)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.otherPostings)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.totalBankPostings);
        int i4 = IsEnabledMessage + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getWarrantyValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.warrantyValue;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getTotalInvested() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        double d = this.totalInvested;
        int i4 = i2 + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getTotalBankPostings() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.totalBankPostings;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getSettlementTermValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.settlementTermValue;
        }
        throw null;
    }

    public final String getProjectedDateD3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.projectedDateD3;
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getProjectedDateD2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.projectedDateD2;
            int i4 = 68 / 0;
        } else {
            str = this.projectedDateD2;
        }
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getProjectedDateD1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.projectedDateD1;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return str;
    }

    public final String getProjectedDateD0() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.projectedDateD0;
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getProjectedBalanceTotal() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.projectedBalanceTotal;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double getProjectedBalanceD3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.projectedBalanceD3;
        int i4 = i3 + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getProjectedBalanceD2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.projectedBalanceD2;
        int i4 = i3 + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double getProjectedBalanceD1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.projectedBalanceD1;
        int i4 = i3 + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getPendingRedemptionAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.pendingRedemptionAmount;
        }
        int i3 = 34 / 0;
        return this.pendingRedemptionAmount;
    }

    public final double getPatrimony() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.patrimony;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double getOtherPostings() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.otherPostings;
        int i5 = i2 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String getLastUpdate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.lastUpdate;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final double getFutureStatementTotal() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.futureStatementTotal;
        int i5 = i3 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getDayTradeValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dayTradeValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getDayOptionValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.dayOptionValue;
        int i4 = i2 + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getBalance() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.balance;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserPortfolio)) {
            int i2 = IsEnabledMessage + 35;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        UserPortfolio userPortfolio = (UserPortfolio) other;
        if (Double.compare(this.patrimony, userPortfolio.patrimony) != 0) {
            return false;
        }
        if (Double.compare(this.balance, userPortfolio.balance) != 0) {
            int i4 = IsEnabledMessage + 1;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Double.compare(this.projectedBalanceTotal, userPortfolio.projectedBalanceTotal) != 0) {
            int i6 = ColorUtils + 41;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Double.compare(this.futureStatementTotal, userPortfolio.futureStatementTotal) != 0 || !Intrinsics.areEqual(this.lastUpdate, userPortfolio.lastUpdate) || Double.compare(this.totalInvested, userPortfolio.totalInvested) != 0 || Double.compare(this.projectedBalanceD3, userPortfolio.projectedBalanceD3) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual(this.projectedDateD0, userPortfolio.projectedDateD0)) {
            int i8 = IsEnabledMessage + 85;
            ColorUtils = i8 % 128;
            return i8 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.projectedDateD1, userPortfolio.projectedDateD1) || !Intrinsics.areEqual(this.projectedDateD2, userPortfolio.projectedDateD2) || !Intrinsics.areEqual(this.projectedDateD3, userPortfolio.projectedDateD3) || Double.compare(this.pendingRedemptionAmount, userPortfolio.pendingRedemptionAmount) != 0) {
            return false;
        }
        if (Double.compare(this.settlementTermValue, userPortfolio.settlementTermValue) != 0) {
            int i9 = ColorUtils + 11;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Double.compare(this.warrantyValue, userPortfolio.warrantyValue) != 0) {
            int i11 = ColorUtils + 27;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (Double.compare(this.projectedBalanceD1, userPortfolio.projectedBalanceD1) != 0 || Double.compare(this.projectedBalanceD2, userPortfolio.projectedBalanceD2) != 0) {
            return false;
        }
        if (Double.compare(this.dayTradeValue, userPortfolio.dayTradeValue) != 0) {
            int i13 = IsEnabledMessage;
            int i14 = i13 + 23;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            int i16 = i13 + 23;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            return false;
        }
        if (Double.compare(this.dayOptionValue, userPortfolio.dayOptionValue) != 0) {
            return false;
        }
        if (Double.compare(this.otherPostings, userPortfolio.otherPostings) != 0) {
            int i18 = IsEnabledMessage + 1;
            ColorUtils = i18 % 128;
            int i19 = i18 % 2;
            return false;
        }
        if (Double.compare(this.totalBankPostings, userPortfolio.totalBankPostings) == 0) {
            return true;
        }
        int i20 = ColorUtils + 73;
        IsEnabledMessage = i20 % 128;
        int i21 = i20 % 2;
        return false;
    }

    public final UserPortfolio copy(double patrimony, double balance, double projectedBalanceTotal, double futureStatementTotal, String lastUpdate, double totalInvested, double projectedBalanceD3, String projectedDateD0, String projectedDateD1, String projectedDateD2, String projectedDateD3, double pendingRedemptionAmount, double settlementTermValue, double warrantyValue, double projectedBalanceD1, double projectedBalanceD2, double dayTradeValue, double dayOptionValue, double otherPostings, double totalBankPostings) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lastUpdate, "");
        Intrinsics.checkNotNullParameter(projectedDateD0, "");
        Intrinsics.checkNotNullParameter(projectedDateD1, "");
        Intrinsics.checkNotNullParameter(projectedDateD2, "");
        Intrinsics.checkNotNullParameter(projectedDateD3, "");
        UserPortfolio userPortfolio = new UserPortfolio(patrimony, balance, projectedBalanceTotal, futureStatementTotal, lastUpdate, totalInvested, projectedBalanceD3, projectedDateD0, projectedDateD1, projectedDateD2, projectedDateD3, pendingRedemptionAmount, settlementTermValue, warrantyValue, projectedBalanceD1, projectedBalanceD2, dayTradeValue, dayOptionValue, otherPostings, totalBankPostings);
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return userPortfolio;
        }
        throw null;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.projectedDateD1;
        int i5 = i2 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.projectedDateD0;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.projectedBalanceD3;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.totalInvested;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return d;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.lastUpdate;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.futureStatementTotal;
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return d;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.projectedBalanceTotal;
        int i5 = i2 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component20() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.totalBankPostings;
        int i4 = i2 + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final double component2() {
        double d;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            d = this.balance;
            int i4 = 81 / 0;
        } else {
            d = this.balance;
        }
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component19() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.otherPostings;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component18() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.dayOptionValue;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return d;
    }

    public final double component17() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dayTradeValue;
        }
        throw null;
    }

    public final double component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.projectedBalanceD2;
        }
        int i3 = 53 / 0;
        return this.projectedBalanceD2;
    }

    public final double component15() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.projectedBalanceD1;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double component14() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.warrantyValue;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component13() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.settlementTermValue;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.pendingRedemptionAmount;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return d;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.projectedDateD3;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.projectedDateD2;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 1 / 0;
        }
        return str;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.patrimony;
        }
        int i3 = 62 / 0;
        return this.patrimony;
    }

    public static /* synthetic */ UserPortfolio copy$default(UserPortfolio userPortfolio, double d, double d2, double d3, double d4, String str, double d5, double d6, String str2, String str3, String str4, String str5, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, int i, Object obj) {
        double d16;
        double d17;
        String str6;
        String str7;
        String str8;
        double d18;
        double d19;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        double d20 = (i & 1) != 0 ? userPortfolio.patrimony : d;
        double d21 = (i & 2) != 0 ? userPortfolio.balance : d2;
        double d22 = (i & 4) != 0 ? userPortfolio.projectedBalanceTotal : d3;
        double d23 = (i & 8) != 0 ? userPortfolio.futureStatementTotal : d4;
        String str9 = (i & 16) != 0 ? userPortfolio.lastUpdate : str;
        double d24 = (i & 32) != 0 ? userPortfolio.totalInvested : d5;
        if ((i & 64) != 0) {
            int i6 = i3 + 105;
            d16 = d24;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            d17 = userPortfolio.projectedBalanceD3;
        } else {
            d16 = d24;
            d17 = d6;
        }
        if ((i & 128) != 0) {
            int i8 = i3 + 65;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str6 = userPortfolio.projectedDateD0;
        } else {
            str6 = str2;
        }
        String str10 = (i & 256) != 0 ? userPortfolio.projectedDateD1 : str3;
        String str11 = (i & 512) != 0 ? userPortfolio.projectedDateD2 : str4;
        if ((i & 1024) != 0) {
            String str12 = userPortfolio.projectedDateD3;
            int i10 = ColorUtils + 25;
            str7 = str10;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str8 = str12;
        } else {
            str7 = str10;
            str8 = str5;
        }
        String str13 = str8;
        String str14 = str6;
        double d25 = (i & 2048) != 0 ? userPortfolio.pendingRedemptionAmount : d7;
        if ((i & 4096) != 0) {
            int i12 = ColorUtils + 85;
            d18 = d25;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            d19 = userPortfolio.settlementTermValue;
        } else {
            d18 = d25;
            d19 = d8;
        }
        return userPortfolio.copy(d20, d21, d22, d23, str9, d16, d17, str14, str7, str11, str13, d18, d19, (i & 8192) != 0 ? userPortfolio.warrantyValue : d9, (i & 16384) != 0 ? userPortfolio.projectedBalanceD1 : d10, (32768 & i) != 0 ? userPortfolio.projectedBalanceD2 : d11, (65536 & i) != 0 ? userPortfolio.dayTradeValue : d12, (131072 & i) != 0 ? userPortfolio.dayOptionValue : d13, (262144 & i) != 0 ? userPortfolio.otherPostings : d14, (i & 524288) != 0 ? userPortfolio.totalBankPostings : d15);
    }
}
