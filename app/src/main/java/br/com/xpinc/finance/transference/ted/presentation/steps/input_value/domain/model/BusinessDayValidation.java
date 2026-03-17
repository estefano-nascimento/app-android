package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;", "", "", "date", "", "hasDateBeenChanged", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDate", "Z", "getHasDateBeenChanged"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BusinessDayValidation {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String date;
    private final boolean hasDateBeenChanged;

    public BusinessDayValidation(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.date = str;
        this.hasDateBeenChanged = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.date;
        boolean z = this.hasDateBeenChanged;
        StringBuilder sb = new StringBuilder("BusinessDayValidation(date=");
        sb.append(str);
        sb.append(", hasDateBeenChanged=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.date.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.hasDateBeenChanged);
        int i4 = ColorUtilsCompanion + 71;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return iHashCode;
    }

    public final boolean getHasDateBeenChanged() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasDateBeenChanged;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 54 / 0;
        }
        return z;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 119;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 107;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof BusinessDayValidation)) {
            int i6 = FlutterError + 5;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        BusinessDayValidation businessDayValidation = (BusinessDayValidation) other;
        if (!Intrinsics.areEqual(this.date, businessDayValidation.date)) {
            int i8 = FlutterError + 77;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.hasDateBeenChanged == businessDayValidation.hasDateBeenChanged) {
            return true;
        }
        int i10 = ColorUtilsCompanion + 69;
        FlutterError = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 36 / 0;
        }
        return false;
    }

    public final BusinessDayValidation copy(String date, boolean hasDateBeenChanged) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        BusinessDayValidation businessDayValidation = new BusinessDayValidation(date, hasDateBeenChanged);
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return businessDayValidation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasDateBeenChanged;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.date;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public static /* synthetic */ BusinessDayValidation copy$default(BusinessDayValidation businessDayValidation, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 75;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = businessDayValidation.date;
                int i4 = 32 / 0;
            } else {
                str = businessDayValidation.date;
            }
        }
        if ((i & 2) != 0) {
            z = businessDayValidation.hasDateBeenChanged;
        }
        BusinessDayValidation businessDayValidationCopy = businessDayValidation.copy(str, z);
        int i5 = FlutterError + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return businessDayValidationCopy;
    }
}
