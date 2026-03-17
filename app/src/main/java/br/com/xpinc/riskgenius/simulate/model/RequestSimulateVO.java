package br.com.xpinc.riskgenius.simulate.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JL\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0013R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b\n\u0010\u0015"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/model/RequestSimulateVO;", "", "", "ticker", "termClass", "classOrAsset", "suitabilityTypeDescription", "", "investedAmount", "", "isScheduledOrder", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()D", "component6", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZ)Lbr/com/xpinc/riskgenius/simulate/model/RequestSimulateVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTicker", "getTermClass", "getClassOrAsset", "getSuitabilityTypeDescription", "D", "getInvestedAmount", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RequestSimulateVO {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String classOrAsset;
    private final double investedAmount;
    private final boolean isScheduledOrder;
    private final String suitabilityTypeDescription;
    private final String termClass;
    private final String ticker;

    public RequestSimulateVO(String str, String str2, String str3, String str4, double d, boolean z) {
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
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ticker;
        String str2 = this.termClass;
        String str3 = this.classOrAsset;
        String str4 = this.suitabilityTypeDescription;
        double d = this.investedAmount;
        boolean z = this.isScheduledOrder;
        StringBuilder sb = new StringBuilder("RequestSimulateVO(ticker=");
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
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isScheduledOrder() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isScheduledOrder;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.ticker.hashCode() * 31) + this.termClass.hashCode()) * 31) + this.classOrAsset.hashCode()) * 31) + this.suitabilityTypeDescription.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.investedAmount)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isScheduledOrder);
        int i4 = ColorUtilsCompanion + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTicker() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.ticker;
            int i4 = 57 / 0;
        } else {
            str = this.ticker;
        }
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTermClass() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.termClass;
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 39 / 0;
        }
        return str;
    }

    public final String getSuitabilityTypeDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.suitabilityTypeDescription;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public final double getInvestedAmount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.investedAmount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getClassOrAsset() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.classOrAsset;
        int i4 = i3 + 3;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestSimulateVO)) {
            int i4 = i3 + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        RequestSimulateVO requestSimulateVO = (RequestSimulateVO) other;
        if (!Intrinsics.areEqual(this.ticker, requestSimulateVO.ticker)) {
            int i6 = FlutterError + 89;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.termClass, requestSimulateVO.termClass)) {
            int i8 = ColorUtilsCompanion + 97;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.classOrAsset, requestSimulateVO.classOrAsset)) {
            int i10 = FlutterError + 73;
            ColorUtilsCompanion = i10 % 128;
            return i10 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.suitabilityTypeDescription, requestSimulateVO.suitabilityTypeDescription)) {
            return false;
        }
        if (Double.compare(this.investedAmount, requestSimulateVO.investedAmount) != 0) {
            int i11 = FlutterError + 3;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (this.isScheduledOrder != requestSimulateVO.isScheduledOrder) {
            int i13 = ColorUtilsCompanion + 63;
            FlutterError = i13 % 128;
            return i13 % 2 == 0;
        }
        int i14 = ColorUtilsCompanion + 59;
        FlutterError = i14 % 128;
        if (i14 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final RequestSimulateVO copy(String ticker, String termClass, String classOrAsset, String suitabilityTypeDescription, double investedAmount, boolean isScheduledOrder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(ticker, "");
        Intrinsics.checkNotNullParameter(termClass, "");
        Intrinsics.checkNotNullParameter(classOrAsset, "");
        Intrinsics.checkNotNullParameter(suitabilityTypeDescription, "");
        RequestSimulateVO requestSimulateVO = new RequestSimulateVO(ticker, termClass, classOrAsset, suitabilityTypeDescription, investedAmount, isScheduledOrder);
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return requestSimulateVO;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isScheduledOrder;
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.investedAmount;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.suitabilityTypeDescription;
        int i4 = i2 + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.classOrAsset;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.termClass;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ticker;
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ RequestSimulateVO copy$default(RequestSimulateVO requestSimulateVO, String str, String str2, String str3, String str4, double d, boolean z, int i, Object obj) {
        String str5;
        String str6;
        double d2;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 65;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str5 = requestSimulateVO.ticker;
            int i6 = i4 + 125;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str5 = str;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtilsCompanion + 103;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str6 = requestSimulateVO.termClass;
        } else {
            str6 = str2;
        }
        String str7 = (i & 4) != 0 ? requestSimulateVO.classOrAsset : str3;
        String str8 = (i & 8) != 0 ? requestSimulateVO.suitabilityTypeDescription : str4;
        if ((i & 16) != 0) {
            d2 = requestSimulateVO.investedAmount;
            int i10 = ColorUtilsCompanion + 17;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
        } else {
            d2 = d;
        }
        return requestSimulateVO.copy(str5, str6, str7, str8, d2, (i & 32) != 0 ? requestSimulateVO.isScheduledOrder : z);
    }
}
