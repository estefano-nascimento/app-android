package br.com.xpinc.acquisition.base.model.step;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015Jd\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b%\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/step/CheckoutStepDataResponse;", "", "", "label", "secondaryLabel", "description", "actionLabel", "previousStepStatus", "nextStepStatus", "Lbr/com/xpinc/acquisition/base/model/step/StepStatusResponse;", "stepStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/step/StepStatusResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Lbr/com/xpinc/acquisition/base/model/step/StepStatusResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/step/StepStatusResponse;)Lbr/com/xpinc/acquisition/base/model/step/CheckoutStepDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getSecondaryLabel", "getDescription", "getActionLabel", "getPreviousStepStatus", "getNextStepStatus", "Lbr/com/xpinc/acquisition/base/model/step/StepStatusResponse;", "getStepStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CheckoutStepDataResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String actionLabel;
    private final String description;
    private final String label;
    private final String nextStepStatus;
    private final String previousStepStatus;
    private final String secondaryLabel;
    private final StepStatusResponse stepStatus;

    public CheckoutStepDataResponse(String str, String str2, String str3, String str4, String str5, String str6, StepStatusResponse stepStatusResponse) {
        this.label = str;
        this.secondaryLabel = str2;
        this.description = str3;
        this.actionLabel = str4;
        this.previousStepStatus = str5;
        this.nextStepStatus = str6;
        this.stepStatus = stepStatusResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CheckoutStepDataResponse(String str, String str2, String str3, String str4, String str5, String str6, StepStatusResponse stepStatusResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        String str9;
        StepStatusResponse stepStatusResponse2 = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 87;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 111;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            str = null;
        }
        String str10 = (i & 2) != 0 ? null : str2;
        String str11 = (i & 4) != 0 ? null : str3;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessage + 45;
            int i8 = i7 % 128;
            ColorUtilsCompanion = i8;
            if (i7 % 2 != 0) {
                int i9 = 0 / 0;
            }
            int i10 = i8 + 59;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 5 % 5;
            } else {
                int i12 = 2 % 2;
            }
            str7 = null;
        } else {
            str7 = str4;
        }
        if ((i & 16) != 0) {
            int i13 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                int i14 = 12 / 0;
            }
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i & 32) != 0) {
            int i15 = 2 % 2;
            str9 = null;
        } else {
            str9 = str6;
        }
        if ((i & 64) != 0) {
            int i16 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i16 % 128;
            int i17 = i16 % 2;
            int i18 = 2 % 2;
        } else {
            stepStatusResponse2 = stepStatusResponse;
        }
        this(str, str10, str11, str7, str8, str9, stepStatusResponse2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.secondaryLabel;
        String str3 = this.description;
        String str4 = this.actionLabel;
        String str5 = this.previousStepStatus;
        String str6 = this.nextStepStatus;
        StepStatusResponse stepStatusResponse = this.stepStatus;
        StringBuilder sb = new StringBuilder("CheckoutStepDataResponse(label=");
        sb.append(str);
        sb.append(", secondaryLabel=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", actionLabel=");
        sb.append(str4);
        sb.append(", previousStepStatus=");
        sb.append(str5);
        sb.append(", nextStepStatus=");
        sb.append(str6);
        sb.append(", stepStatus=");
        sb.append(stepStatusResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.label;
        int iHashCode4 = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.secondaryLabel;
        if (str2 == null) {
            int i4 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i4 % 128;
            iHashCode2 = i4 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.description;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.actionLabel;
        if (str4 == null) {
            int i5 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str4.hashCode();
        }
        String str5 = this.previousStepStatus;
        int iHashCode6 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.nextStepStatus;
        int iHashCode7 = str6 == null ? 0 : str6.hashCode();
        StepStatusResponse stepStatusResponse = this.stepStatus;
        if (stepStatusResponse != null) {
            iHashCode4 = stepStatusResponse.hashCode();
            int i7 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode3) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode4;
    }

    public final StepStatusResponse getStepStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        StepStatusResponse stepStatusResponse = this.stepStatus;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return stepStatusResponse;
    }

    public final String getSecondaryLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.secondaryLabel;
        }
        throw null;
    }

    public final String getPreviousStepStatus() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.previousStepStatus;
            int i4 = 29 / 0;
        } else {
            str = this.previousStepStatus;
        }
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNextStepStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nextStepStatus;
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.label;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final String getActionLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.actionLabel;
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutStepDataResponse)) {
            return false;
        }
        CheckoutStepDataResponse checkoutStepDataResponse = (CheckoutStepDataResponse) other;
        if (!Intrinsics.areEqual(this.label, checkoutStepDataResponse.label)) {
            int i3 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.secondaryLabel, checkoutStepDataResponse.secondaryLabel)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, checkoutStepDataResponse.description)) {
            int i5 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.actionLabel, checkoutStepDataResponse.actionLabel)) {
            int i7 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i7 % 128;
            return i7 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.previousStepStatus, checkoutStepDataResponse.previousStepStatus)) {
            return false;
        }
        if (Intrinsics.areEqual(this.nextStepStatus, checkoutStepDataResponse.nextStepStatus)) {
            return Intrinsics.areEqual(this.stepStatus, checkoutStepDataResponse.stepStatus);
        }
        int i8 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final CheckoutStepDataResponse copy(String label, String secondaryLabel, String description, String actionLabel, String previousStepStatus, String nextStepStatus, StepStatusResponse stepStatus) {
        int i = 2 % 2;
        CheckoutStepDataResponse checkoutStepDataResponse = new CheckoutStepDataResponse(label, secondaryLabel, description, actionLabel, previousStepStatus, nextStepStatus, stepStatus);
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return checkoutStepDataResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StepStatusResponse component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StepStatusResponse stepStatusResponse = this.stepStatus;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return stepStatusResponse;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.nextStepStatus;
        int i4 = i2 + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.previousStepStatus;
            int i4 = 88 / 0;
        } else {
            str = this.previousStepStatus;
        }
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.actionLabel;
        int i5 = i2 + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.secondaryLabel;
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
        return str;
    }

    public static /* synthetic */ CheckoutStepDataResponse copy$default(CheckoutStepDataResponse checkoutStepDataResponse, String str, String str2, String str3, String str4, String str5, String str6, StepStatusResponse stepStatusResponse, int i, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 79;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) {
            str7 = str;
        } else {
            str7 = checkoutStepDataResponse.label;
            int i5 = i4 + 65;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 117;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str8 = checkoutStepDataResponse.secondaryLabel;
        } else {
            str8 = str2;
        }
        if ((i & 4) != 0) {
            int i9 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                String str11 = checkoutStepDataResponse.description;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str9 = checkoutStepDataResponse.description;
        } else {
            str9 = str3;
        }
        if ((i & 8) != 0) {
            int i10 = IsEnabledMessage + 23;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            str10 = checkoutStepDataResponse.actionLabel;
        } else {
            str10 = str4;
        }
        return checkoutStepDataResponse.copy(str7, str8, str9, str10, (i & 16) != 0 ? checkoutStepDataResponse.previousStepStatus : str5, (i & 32) != 0 ? checkoutStepDataResponse.nextStepStatus : str6, (i & 64) != 0 ? checkoutStepDataResponse.stepStatus : stepStatusResponse);
    }

    public CheckoutStepDataResponse() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
