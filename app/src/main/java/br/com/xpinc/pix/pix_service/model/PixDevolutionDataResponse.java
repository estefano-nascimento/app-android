package br.com.xpinc.pix.pix_service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJb\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0018R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b3\u0010\u001e"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixDevolutionDataResponse;", "", "", "parentCorrelationId", "correlationId", "", "maxAmount", "Lbr/com/xpinc/pix/pix_service/model/OriginalTransactionResponse;", "originalTransaction", "", "Lbr/com/xpinc/pix/pix_service/model/DevolutionReasonResponse;", "reasons", "", "antiFraudProductId", "", "useAntiFraudSDK", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLbr/com/xpinc/pix/pix_service/model/OriginalTransactionResponse;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()D", "component4", "()Lbr/com/xpinc/pix/pix_service/model/OriginalTransactionResponse;", "component5", "()Ljava/util/List;", "component6", "()Ljava/lang/Integer;", "component7", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;DLbr/com/xpinc/pix/pix_service/model/OriginalTransactionResponse;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;)Lbr/com/xpinc/pix/pix_service/model/PixDevolutionDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getParentCorrelationId", "getCorrelationId", "D", "getMaxAmount", "Lbr/com/xpinc/pix/pix_service/model/OriginalTransactionResponse;", "getOriginalTransaction", "Ljava/util/List;", "getReasons", "Ljava/lang/Integer;", "getAntiFraudProductId", "Ljava/lang/Boolean;", "getUseAntiFraudSDK"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixDevolutionDataResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Integer antiFraudProductId;
    private final String correlationId;
    private final double maxAmount;
    private final OriginalTransactionResponse originalTransaction;
    private final String parentCorrelationId;
    private final List<DevolutionReasonResponse> reasons;
    private final Boolean useAntiFraudSDK;

    public PixDevolutionDataResponse(String str, String str2, double d, OriginalTransactionResponse originalTransactionResponse, List<DevolutionReasonResponse> list, Integer num, Boolean bool) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(originalTransactionResponse, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.parentCorrelationId = str;
        this.correlationId = str2;
        this.maxAmount = d;
        this.originalTransaction = originalTransactionResponse;
        this.reasons = list;
        this.antiFraudProductId = num;
        this.useAntiFraudSDK = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixDevolutionDataResponse(String str, String str2, double d, OriginalTransactionResponse originalTransactionResponse, List list, Integer num, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        Boolean bool2;
        String str3 = (i & 1) != 0 ? null : str;
        if ((i & 32) != 0) {
            int i2 = ColorUtilsCompanion + 29;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i & 64) != 0) {
            int i5 = ColorUtilsCompanion + 7;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            bool2 = null;
        } else {
            bool2 = bool;
        }
        this(str3, str2, d, originalTransactionResponse, list, num2, bool2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.parentCorrelationId;
        String str2 = this.correlationId;
        double d = this.maxAmount;
        OriginalTransactionResponse originalTransactionResponse = this.originalTransaction;
        List<DevolutionReasonResponse> list = this.reasons;
        Integer num = this.antiFraudProductId;
        Boolean bool = this.useAntiFraudSDK;
        StringBuilder sb = new StringBuilder("PixDevolutionDataResponse(parentCorrelationId=");
        sb.append(str);
        sb.append(", correlationId=");
        sb.append(str2);
        sb.append(", maxAmount=");
        sb.append(d);
        sb.append(", originalTransaction=");
        sb.append(originalTransactionResponse);
        sb.append(", reasons=");
        sb.append(list);
        sb.append(", antiFraudProductId=");
        sb.append(num);
        sb.append(", useAntiFraudSDK=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.parentCorrelationId;
        int iHashCode3 = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode4 = this.correlationId.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.maxAmount);
        int iHashCode5 = this.originalTransaction.hashCode();
        int iHashCode6 = this.reasons.hashCode();
        Integer num = this.antiFraudProductId;
        if (num == null) {
            int i3 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 5;
            }
            iHashCode2 = 0;
        } else {
            iHashCode2 = num.hashCode();
        }
        Boolean bool = this.useAntiFraudSDK;
        if (bool != null) {
            int i5 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = bool.hashCode();
        }
        return (((((((((((iHashCode * 31) + iHashCode4) * 31) + iM) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final Boolean getUseAntiFraudSDK() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Boolean bool = this.useAntiFraudSDK;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final List<DevolutionReasonResponse> getReasons() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<DevolutionReasonResponse> list = this.reasons;
        int i5 = i2 + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final String getParentCorrelationId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.parentCorrelationId;
        int i4 = i3 + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final OriginalTransactionResponse getOriginalTransaction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        OriginalTransactionResponse originalTransactionResponse = this.originalTransaction;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return originalTransactionResponse;
    }

    public final double getMaxAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.maxAmount;
        int i5 = i3 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getAntiFraudProductId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.antiFraudProductId;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixDevolutionDataResponse)) {
            return false;
        }
        PixDevolutionDataResponse pixDevolutionDataResponse = (PixDevolutionDataResponse) other;
        if (!Intrinsics.areEqual(this.parentCorrelationId, pixDevolutionDataResponse.parentCorrelationId)) {
            int i2 = IsEnabledMessage + 73;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.correlationId, pixDevolutionDataResponse.correlationId)) {
            int i4 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Double.compare(this.maxAmount, pixDevolutionDataResponse.maxAmount) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual(this.originalTransaction, pixDevolutionDataResponse.originalTransaction)) {
            int i6 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if ((!Intrinsics.areEqual(this.reasons, pixDevolutionDataResponse.reasons)) || !Intrinsics.areEqual(this.antiFraudProductId, pixDevolutionDataResponse.antiFraudProductId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.useAntiFraudSDK, pixDevolutionDataResponse.useAntiFraudSDK)) {
            int i7 = ColorUtilsCompanion;
            int i8 = i7 + 123;
            IsEnabledMessage = i8 % 128;
            z = i8 % 2 == 0;
            int i9 = i7 + 113;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        return z;
    }

    public final PixDevolutionDataResponse copy(String parentCorrelationId, String correlationId, double maxAmount, OriginalTransactionResponse originalTransaction, List<DevolutionReasonResponse> reasons, Integer antiFraudProductId, Boolean useAntiFraudSDK) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(originalTransaction, "");
        Intrinsics.checkNotNullParameter(reasons, "");
        PixDevolutionDataResponse pixDevolutionDataResponse = new PixDevolutionDataResponse(parentCorrelationId, correlationId, maxAmount, originalTransaction, reasons, antiFraudProductId, useAntiFraudSDK);
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixDevolutionDataResponse;
        }
        throw null;
    }

    public final Boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.useAntiFraudSDK;
        int i5 = i3 + 19;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Integer component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.antiFraudProductId;
        int i5 = i2 + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
        return num;
    }

    public final List<DevolutionReasonResponse> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<DevolutionReasonResponse> list = this.reasons;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return list;
    }

    public final OriginalTransactionResponse component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OriginalTransactionResponse originalTransactionResponse = this.originalTransaction;
        int i4 = i2 + 19;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
        return originalTransactionResponse;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.maxAmount;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.correlationId;
            int i4 = 48 / 0;
        } else {
            str = this.correlationId;
        }
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.parentCorrelationId;
        int i4 = i2 + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixDevolutionDataResponse copy$default(PixDevolutionDataResponse pixDevolutionDataResponse, String str, String str2, double d, OriginalTransactionResponse originalTransactionResponse, List list, Integer num, Boolean bool, int i, Object obj) {
        String str3;
        List list2;
        Integer num2;
        Boolean bool2;
        int i2 = 2 % 2;
        String str4 = (i & 1) != 0 ? pixDevolutionDataResponse.parentCorrelationId : str;
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str3 = pixDevolutionDataResponse.correlationId;
        } else {
            str3 = str2;
        }
        double d2 = (i & 4) != 0 ? pixDevolutionDataResponse.maxAmount : d;
        OriginalTransactionResponse originalTransactionResponse2 = (i & 8) != 0 ? pixDevolutionDataResponse.originalTransaction : originalTransactionResponse;
        if ((i & 16) != 0) {
            list2 = pixDevolutionDataResponse.reasons;
            int i5 = ColorUtilsCompanion + 7;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            list2 = list;
        }
        if ((i & 32) != 0) {
            int i7 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            num2 = pixDevolutionDataResponse.antiFraudProductId;
        } else {
            num2 = num;
        }
        if ((i & 64) != 0) {
            int i9 = ColorUtilsCompanion + 17;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                Boolean bool3 = pixDevolutionDataResponse.useAntiFraudSDK;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            bool2 = pixDevolutionDataResponse.useAntiFraudSDK;
        } else {
            bool2 = bool;
        }
        return pixDevolutionDataResponse.copy(str4, str3, d2, originalTransactionResponse2, list2, num2, bool2);
    }
}
