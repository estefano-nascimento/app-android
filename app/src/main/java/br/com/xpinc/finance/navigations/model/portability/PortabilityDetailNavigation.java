package br.com.xpinc.finance.navigations.model.portability;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\bJ\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/portability/PortabilityDetailNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "", "identification", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/portability/PortabilityDetailNavigation;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getIdentification"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PortabilityDetailNavigation implements NavDirection, Parcelable {
    public static final Parcelable.Creator<PortabilityDetailNavigation> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String identification;

    public PortabilityDetailNavigation(String str) {
        this.identification = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.identification);
        int i4 = FlutterError + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.identification;
        StringBuilder sb = new StringBuilder("PortabilityDetailNavigation(identification=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            str = this.identification;
            int i3 = 78 / 0;
            if (str == null) {
                return 0;
            }
        } else {
            str = this.identification;
            if (str == null) {
                return 0;
            }
        }
        int iHashCode = str.hashCode();
        int i4 = FlutterError + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getIdentification() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.identification;
        int i4 = i2 + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PortabilityDetailNavigation> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PortabilityDetailNavigation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 23;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                ColorUtilsCompanion(i);
                throw null;
            }
            PortabilityDetailNavigation[] portabilityDetailNavigationArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i4 = FlutterError + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return portabilityDetailNavigationArrColorUtilsCompanion;
        }

        private static PortabilityDetailNavigation[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 113;
            FlutterError = i3 % 128;
            PortabilityDetailNavigation[] portabilityDetailNavigationArr = new PortabilityDetailNavigation[i];
            if (i3 % 2 != 0) {
                int i4 = 77 / 0;
            }
            return portabilityDetailNavigationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PortabilityDetailNavigation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            PortabilityDetailNavigation portabilityDetailNavigationColorUtils = ColorUtils(parcel);
            int i4 = IsEnabledMessage + 9;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return portabilityDetailNavigationColorUtils;
            }
            throw null;
        }

        private static PortabilityDetailNavigation ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PortabilityDetailNavigation portabilityDetailNavigation = new PortabilityDetailNavigation(parcel.readString());
            int i2 = IsEnabledMessage + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return portabilityDetailNavigation;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 29;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PortabilityDetailNavigation)) {
            int i4 = FlutterError + 97;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.identification, ((PortabilityDetailNavigation) other).identification)) {
            return true;
        }
        int i5 = FlutterError + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final PortabilityDetailNavigation copy(String identification) {
        int i = 2 % 2;
        PortabilityDetailNavigation portabilityDetailNavigation = new PortabilityDetailNavigation(identification);
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return portabilityDetailNavigation;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.identification;
        int i4 = i2 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ PortabilityDetailNavigation copy$default(PortabilityDetailNavigation portabilityDetailNavigation, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 21;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            str = portabilityDetailNavigation.identification;
            int i6 = i4 + 49;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        PortabilityDetailNavigation portabilityDetailNavigationCopy = portabilityDetailNavigation.copy(str);
        int i8 = FlutterError + 53;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return portabilityDetailNavigationCopy;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 73;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
