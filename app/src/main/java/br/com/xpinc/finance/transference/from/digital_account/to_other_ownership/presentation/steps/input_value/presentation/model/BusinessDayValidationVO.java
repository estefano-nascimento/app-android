package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "", "", "date", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDate", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BusinessDayValidationVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String date;
    private final String message;

    public BusinessDayValidationVO(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.date = str;
        this.message = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BusinessDayValidationVO(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 105;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 41;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.date;
        String str2 = this.message;
        StringBuilder sb = new StringBuilder("BusinessDayValidationVO(date=");
        sb.append(str);
        sb.append(", message=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.date.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode2 = this.date.hashCode();
        String str = this.message;
        if (str == null) {
            int i3 = ColorUtils + 85;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 17 / 0;
        }
        return str;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.date;
        int i4 = i3 + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 51;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof BusinessDayValidationVO)) {
            return false;
        }
        BusinessDayValidationVO businessDayValidationVO = (BusinessDayValidationVO) other;
        if (Intrinsics.areEqual(this.date, businessDayValidationVO.date)) {
            if (Intrinsics.areEqual(this.message, businessDayValidationVO.message)) {
                return true;
            }
            int i3 = ColorUtils + 21;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 == 0;
        }
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final BusinessDayValidationVO copy(String date, String message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        BusinessDayValidationVO businessDayValidationVO = new BusinessDayValidationVO(date, message);
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return businessDayValidationVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.date;
        int i4 = i2 + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ BusinessDayValidationVO copy$default(BusinessDayValidationVO businessDayValidationVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            int i5 = i3 + 51;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            String str3 = businessDayValidationVO.date;
            int i8 = i6 + 71;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str = str3;
        }
        if ((i & 2) != 0) {
            str2 = businessDayValidationVO.message;
        }
        BusinessDayValidationVO businessDayValidationVOCopy = businessDayValidationVO.copy(str, str2);
        int i10 = IsEnabledMessageCompanion + 35;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return businessDayValidationVOCopy;
    }
}
