package br.com.xpinc.riskgenius.simulate.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016JV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b\n\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010\u0016"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "", "", "ticker", "termClass", "classOrAsset", "suitabilityTypeDescription", "", "investedAmount", "", "isScheduledOrder", "shouldAuthorize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()D", "component6", "()Z", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZZ)Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTicker", "getTermClass", "getClassOrAsset", "getSuitabilityTypeDescription", "D", "getInvestedAmount", "Z", "getShouldAuthorize"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RequestSimulate {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String classOrAsset;
    private final double investedAmount;
    private final boolean isScheduledOrder;
    private final boolean shouldAuthorize;
    private final String suitabilityTypeDescription;
    private final String termClass;
    private final String ticker;

    public RequestSimulate(String str, String str2, String str3, String str4, double d, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.ticker = str;
        this.termClass = str2;
        this.classOrAsset = str3;
        this.suitabilityTypeDescription = str4;
        this.investedAmount = d;
        this.isScheduledOrder = z;
        this.shouldAuthorize = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ticker;
        String str2 = this.termClass;
        String str3 = this.classOrAsset;
        String str4 = this.suitabilityTypeDescription;
        double d = this.investedAmount;
        boolean z = this.isScheduledOrder;
        boolean z2 = this.shouldAuthorize;
        StringBuilder sb = new StringBuilder("RequestSimulate(ticker=");
        sb.append(str);
        sb.append(", termClass=");
        sb.append(str2);
        sb.append(", classOrAsset=");
        sb.append(str3);
        sb.append(", suitabilityTypeDescription=");
        sb.append(str4);
        sb.append(", investedAmount=");
        sb.append(d);
        sb.append(", isScheduledOrder=");
        sb.append(z);
        sb.append(", shouldAuthorize=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isScheduledOrder() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isScheduledOrder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.ticker.hashCode() * 31) + this.termClass.hashCode()) * 31) + this.classOrAsset.hashCode()) * 31) + this.suitabilityTypeDescription.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.investedAmount)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isScheduledOrder)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.shouldAuthorize);
        int i4 = ColorUtils + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTicker() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ticker;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getTermClass() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.termClass;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSuitabilityTypeDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.suitabilityTypeDescription;
        int i4 = i2 + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean getShouldAuthorize() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.shouldAuthorize;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getInvestedAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.investedAmount;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getClassOrAsset() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.classOrAsset;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestSimulate)) {
            int i4 = i2 + 111;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 55;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        RequestSimulate requestSimulate = (RequestSimulate) other;
        if (!Intrinsics.areEqual(this.ticker, requestSimulate.ticker) || !Intrinsics.areEqual(this.termClass, requestSimulate.termClass) || !Intrinsics.areEqual(this.classOrAsset, requestSimulate.classOrAsset) || !Intrinsics.areEqual(this.suitabilityTypeDescription, requestSimulate.suitabilityTypeDescription) || Double.compare(this.investedAmount, requestSimulate.investedAmount) != 0 || this.isScheduledOrder != requestSimulate.isScheduledOrder) {
            return false;
        }
        if (this.shouldAuthorize == requestSimulate.shouldAuthorize) {
            return true;
        }
        int i8 = IsEnabledMessageCompanion + 99;
        ColorUtils = i8 % 128;
        return i8 % 2 == 0;
    }

    public final RequestSimulate copy(String ticker, String termClass, String classOrAsset, String suitabilityTypeDescription, double investedAmount, boolean isScheduledOrder, boolean shouldAuthorize) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(ticker, "");
        Intrinsics.checkNotNullParameter(termClass, "");
        Intrinsics.checkNotNullParameter(classOrAsset, "");
        Intrinsics.checkNotNullParameter(suitabilityTypeDescription, "");
        RequestSimulate requestSimulate = new RequestSimulate(ticker, termClass, classOrAsset, suitabilityTypeDescription, investedAmount, isScheduledOrder, shouldAuthorize);
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return requestSimulate;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.shouldAuthorize;
        }
        throw null;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isScheduledOrder;
        }
        throw null;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.investedAmount;
        if (i4 != 0) {
            int i5 = 99 / 0;
        }
        int i6 = i3 + 87;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.suitabilityTypeDescription;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.classOrAsset;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.termClass;
        int i4 = i3 + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ticker;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ RequestSimulate copy$default(RequestSimulate requestSimulate, String str, String str2, String str3, String str4, double d, boolean z, boolean z2, int i, Object obj) {
        String str5;
        String str6;
        boolean z3;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 97;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                str5 = requestSimulate.ticker;
                int i4 = 24 / 0;
            } else {
                str5 = requestSimulate.ticker;
            }
        } else {
            str5 = str;
        }
        String str7 = (i & 2) != 0 ? requestSimulate.termClass : str2;
        String str8 = (i & 4) != 0 ? requestSimulate.classOrAsset : str3;
        Object obj2 = null;
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 17;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str9 = requestSimulate.suitabilityTypeDescription;
                throw null;
            }
            str6 = requestSimulate.suitabilityTypeDescription;
        } else {
            str6 = str4;
        }
        double d2 = (i & 16) != 0 ? requestSimulate.investedAmount : d;
        boolean z4 = (i & 32) != 0 ? requestSimulate.isScheduledOrder : z;
        if ((i & 64) != 0) {
            int i6 = IsEnabledMessageCompanion + 5;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                boolean z5 = requestSimulate.shouldAuthorize;
                obj2.hashCode();
                throw null;
            }
            z3 = requestSimulate.shouldAuthorize;
        } else {
            z3 = z2;
        }
        return requestSimulate.copy(str5, str7, str8, str6, d2, z4, z3);
    }
}
