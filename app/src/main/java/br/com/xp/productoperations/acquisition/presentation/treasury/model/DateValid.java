package br.com.xp.productoperations.acquisition.presentation.treasury.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\n"}, d2 = {"Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "", "", "calendarDate", "<init>", "(Ljava/lang/String;)V", "", "isValidDate", "()Z", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xp/productoperations/acquisition/presentation/treasury/model/DateValid;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCalendarDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DateValid {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String calendarDate;

    public DateValid(String str) {
        this.calendarDate = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.calendarDate;
        StringBuilder sb = new StringBuilder("DateValid(calendarDate=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isValidDate() {
        boolean z;
        int i = 2 % 2;
        if (this.calendarDate == null) {
            int i2 = FlutterError + 97;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.calendarDate;
        if (str == null) {
            return 0;
        }
        int iHashCode = str.hashCode();
        int i3 = FlutterError + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getCalendarDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.calendarDate;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 59;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 87;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return true;
            }
            throw null;
        }
        if (other instanceof DateValid) {
            if (!(!Intrinsics.areEqual(this.calendarDate, ((DateValid) other).calendarDate))) {
                return true;
            }
            int i6 = IsEnabledMessage + 43;
            FlutterError = i6 % 128;
            return i6 % 2 != 0;
        }
        int i7 = IsEnabledMessage + 55;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final DateValid copy(String calendarDate) {
        int i = 2 % 2;
        DateValid dateValid = new DateValid(calendarDate);
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 40 / 0;
        }
        return dateValid;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.calendarDate;
        int i4 = i2 + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ DateValid copy$default(DateValid dateValid, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 1;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 47;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                String str2 = dateValid.calendarDate;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = dateValid.calendarDate;
        }
        return dateValid.copy(str);
    }
}
