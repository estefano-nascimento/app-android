package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "", "", "closestDate", "", "closestDateIsToday", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/finance/transference/service/model/DigitalAccountValidationDateResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getClosestDate", "Z", "getClosestDateIsToday"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountValidationDateResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String closestDate;
    private final boolean closestDateIsToday;

    public DigitalAccountValidationDateResponse(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.closestDate = str;
        this.closestDateIsToday = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.closestDate;
        boolean z = this.closestDateIsToday;
        StringBuilder sb = new StringBuilder("DigitalAccountValidationDateResponse(closestDate=");
        sb.append(str);
        sb.append(", closestDateIsToday=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.closestDate.hashCode() << 61) * UByte$$ExternalSyntheticBackport0.m(this.closestDateIsToday) : (this.closestDate.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.closestDateIsToday);
        int i3 = IsEnabledMessageCompanion + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean getClosestDateIsToday() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.closestDateIsToday;
        int i5 = i2 + 69;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getClosestDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.closestDate;
        int i4 = i2 + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalAccountValidationDateResponse)) {
            int i4 = i3 + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        DigitalAccountValidationDateResponse digitalAccountValidationDateResponse = (DigitalAccountValidationDateResponse) other;
        if (Intrinsics.areEqual(this.closestDate, digitalAccountValidationDateResponse.closestDate)) {
            if (this.closestDateIsToday != digitalAccountValidationDateResponse.closestDateIsToday) {
                return false;
            }
            int i6 = IsEnabledMessageCompanion + 109;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        int i7 = IsEnabledMessageCompanion;
        int i8 = i7 + 59;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        int i10 = i7 + 125;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final DigitalAccountValidationDateResponse copy(String closestDate, boolean closestDateIsToday) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(closestDate, "");
        DigitalAccountValidationDateResponse digitalAccountValidationDateResponse = new DigitalAccountValidationDateResponse(closestDate, closestDateIsToday);
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountValidationDateResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.closestDateIsToday;
        int i5 = i3 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.closestDate;
            int i4 = 44 / 0;
        } else {
            str = this.closestDate;
        }
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ DigitalAccountValidationDateResponse copy$default(DigitalAccountValidationDateResponse digitalAccountValidationDateResponse, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = digitalAccountValidationDateResponse.closestDate;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 89;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                boolean z2 = digitalAccountValidationDateResponse.closestDateIsToday;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z = digitalAccountValidationDateResponse.closestDateIsToday;
        }
        DigitalAccountValidationDateResponse digitalAccountValidationDateResponseCopy = digitalAccountValidationDateResponse.copy(str, z);
        int i4 = IsEnabledMessageCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountValidationDateResponseCopy;
    }
}
