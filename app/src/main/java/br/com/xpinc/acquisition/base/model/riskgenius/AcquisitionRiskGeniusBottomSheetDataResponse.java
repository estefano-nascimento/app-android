package br.com.xpinc.acquisition.base.model.riskgenius;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010JB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\u0007\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusBottomSheetDataResponse;", "", "", "classOrAsset", "ticker", "termClass", "", "isScheduledOrder", "shouldAuthorize", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lbr/com/xpinc/acquisition/base/model/riskgenius/AcquisitionRiskGeniusBottomSheetDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getClassOrAsset", "getTicker", "getTermClass", "Z", "getShouldAuthorize"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRiskGeniusBottomSheetDataResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String classOrAsset;
    private final boolean isScheduledOrder;
    private final boolean shouldAuthorize;
    private final String termClass;
    private final String ticker;

    public AcquisitionRiskGeniusBottomSheetDataResponse(String str, String str2, String str3, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.classOrAsset = str;
        this.ticker = str2;
        this.termClass = str3;
        this.isScheduledOrder = z;
        this.shouldAuthorize = z2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.classOrAsset;
        String str2 = this.ticker;
        String str3 = this.termClass;
        boolean z = this.isScheduledOrder;
        boolean z2 = this.shouldAuthorize;
        StringBuilder sb = new StringBuilder("AcquisitionRiskGeniusBottomSheetDataResponse(classOrAsset=");
        sb.append(str);
        sb.append(", ticker=");
        sb.append(str2);
        sb.append(", termClass=");
        sb.append(str3);
        sb.append(", isScheduledOrder=");
        sb.append(z);
        sb.append(", shouldAuthorize=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isScheduledOrder() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isScheduledOrder;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 7 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.classOrAsset.hashCode() * 31) + this.ticker.hashCode()) * 31) + this.termClass.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isScheduledOrder)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.shouldAuthorize);
        int i4 = IsEnabledMessage + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return iHashCode;
    }

    public final String getTicker() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ticker;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 48 / 0;
        }
        return str;
    }

    public final String getTermClass() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.termClass;
        int i5 = i3 + 69;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getShouldAuthorize() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.shouldAuthorize;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getClassOrAsset() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.classOrAsset;
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionRiskGeniusBottomSheetDataResponse)) {
            int i2 = FlutterError + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse = (AcquisitionRiskGeniusBottomSheetDataResponse) other;
        if (!Intrinsics.areEqual(this.classOrAsset, acquisitionRiskGeniusBottomSheetDataResponse.classOrAsset)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ticker, acquisitionRiskGeniusBottomSheetDataResponse.ticker)) {
            int i4 = FlutterError + 77;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.termClass, acquisitionRiskGeniusBottomSheetDataResponse.termClass)) {
            int i6 = IsEnabledMessage + 7;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.isScheduledOrder != acquisitionRiskGeniusBottomSheetDataResponse.isScheduledOrder) {
            return false;
        }
        if (this.shouldAuthorize == acquisitionRiskGeniusBottomSheetDataResponse.shouldAuthorize) {
            return true;
        }
        int i8 = FlutterError + 5;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final AcquisitionRiskGeniusBottomSheetDataResponse copy(String classOrAsset, String ticker, String termClass, boolean isScheduledOrder, boolean shouldAuthorize) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(classOrAsset, "");
        Intrinsics.checkNotNullParameter(ticker, "");
        Intrinsics.checkNotNullParameter(termClass, "");
        AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse = new AcquisitionRiskGeniusBottomSheetDataResponse(classOrAsset, ticker, termClass, isScheduledOrder, shouldAuthorize);
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRiskGeniusBottomSheetDataResponse;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.shouldAuthorize;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isScheduledOrder;
        int i4 = i3 + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return z;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.termClass;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.ticker;
        int i4 = i2 + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.classOrAsset;
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionRiskGeniusBottomSheetDataResponse copy$default(AcquisitionRiskGeniusBottomSheetDataResponse acquisitionRiskGeniusBottomSheetDataResponse, String str, String str2, String str3, boolean z, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionRiskGeniusBottomSheetDataResponse.classOrAsset;
            int i3 = FlutterError + 115;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = acquisitionRiskGeniusBottomSheetDataResponse.ticker;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            int i5 = FlutterError + 63;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str6 = acquisitionRiskGeniusBottomSheetDataResponse.termClass;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = acquisitionRiskGeniusBottomSheetDataResponse.termClass;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            z = acquisitionRiskGeniusBottomSheetDataResponse.isScheduledOrder;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = acquisitionRiskGeniusBottomSheetDataResponse.shouldAuthorize;
        }
        return acquisitionRiskGeniusBottomSheetDataResponse.copy(str4, str5, str7, z3, z2);
    }
}
