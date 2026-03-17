package br.com.xpinc.finance.navigations.model.directdebit;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\bJ\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/DirectDebitSummaryNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "", "directDebitID", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/directdebit/DirectDebitSummaryNavigation;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDirectDebitID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DirectDebitSummaryNavigation implements NavDirection, Parcelable {
    public static final Parcelable.Creator<DirectDebitSummaryNavigation> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String directDebitID;

    public DirectDebitSummaryNavigation(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.directDebitID = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.directDebitID);
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.directDebitID;
        StringBuilder sb = new StringBuilder("DirectDebitSummaryNavigation(directDebitID=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.directDebitID.hashCode();
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getDirectDebitID() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.directDebitID;
        int i4 = i2 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DirectDebitSummaryNavigation> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitSummaryNavigation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 89;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            DirectDebitSummaryNavigation[] directDebitSummaryNavigationArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            if (i4 == 0) {
                int i5 = 58 / 0;
            }
            int i6 = ColorUtilsCompanion + 117;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 14 / 0;
            }
            return directDebitSummaryNavigationArrIsEnabledMessageCompanion;
        }

        private static DirectDebitSummaryNavigation[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 61;
            FlutterError = i3 % 128;
            DirectDebitSummaryNavigation[] directDebitSummaryNavigationArr = new DirectDebitSummaryNavigation[i];
            if (i3 % 2 != 0) {
                int i4 = 56 / 0;
            }
            return directDebitSummaryNavigationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitSummaryNavigation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            DirectDebitSummaryNavigation directDebitSummaryNavigationFlutterError = FlutterError(parcel);
            int i4 = FlutterError + 17;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return directDebitSummaryNavigationFlutterError;
        }

        private static DirectDebitSummaryNavigation FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            DirectDebitSummaryNavigation directDebitSummaryNavigation = new DirectDebitSummaryNavigation(parcel.readString());
            int i2 = FlutterError + 87;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return directDebitSummaryNavigation;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 109;
            IsEnabledMessageCompanion = i3 % 128;
            boolean z = i3 % 2 == 0;
            int i4 = i2 + 47;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return z;
            }
            throw null;
        }
        if (!(other instanceof DirectDebitSummaryNavigation)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.directDebitID, ((DirectDebitSummaryNavigation) other).directDebitID)) {
            int i5 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        int i6 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final DirectDebitSummaryNavigation copy(String directDebitID) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(directDebitID, "");
        DirectDebitSummaryNavigation directDebitSummaryNavigation = new DirectDebitSummaryNavigation(directDebitID);
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return directDebitSummaryNavigation;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.directDebitID;
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DirectDebitSummaryNavigation copy$default(DirectDebitSummaryNavigation directDebitSummaryNavigation, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
            str = directDebitSummaryNavigation.directDebitID;
            int i6 = i3 + 17;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return directDebitSummaryNavigation.copy(str);
    }

    static {
        int i = ColorUtils + 99;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
