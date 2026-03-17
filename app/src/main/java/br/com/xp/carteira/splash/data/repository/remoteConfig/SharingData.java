package br.com.xp.carteira.splash.data.repository.remoteConfig;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\b"}, d2 = {"Lbr/com/xp/carteira/splash/data/repository/remoteConfig/SharingData;", "Landroid/os/Parcelable;", "", "enabled", "fixedIncomeEnabled", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/Boolean;", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lbr/com/xp/carteira/splash/data/repository/remoteConfig/SharingData;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Boolean;", "getEnabled", "getFixedIncomeEnabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SharingData implements Parcelable {
    public static final Parcelable.Creator<SharingData> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Boolean enabled;
    private final Boolean fixedIncomeEnabled;

    public SharingData(Boolean bool, Boolean bool2) {
        this.enabled = bool;
        this.fixedIncomeEnabled = bool2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SharingData(Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool3 = Boolean.FALSE;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 / 3;
            } else {
                int i4 = 2 % 2;
            }
            bool = bool3;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 47;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            bool2 = bool3;
        }
        this(bool, bool2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.enabled;
        if (bool == null) {
            int i4 = FlutterError + 91;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.fixedIncomeEnabled;
        if (bool2 != null) {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        } else {
            int i6 = ColorUtilsCompanion + 33;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            dest.writeInt(0);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        Boolean bool = this.enabled;
        Boolean bool2 = this.fixedIncomeEnabled;
        StringBuilder sb = new StringBuilder("SharingData(enabled=");
        sb.append(bool);
        sb.append(", fixedIncomeEnabled=");
        sb.append(bool2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        Boolean bool = this.enabled;
        if (bool == null) {
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 23;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 61;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
        }
        Boolean bool2 = this.fixedIncomeEnabled;
        return (iHashCode * 31) + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean getFixedIncomeEnabled() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.fixedIncomeEnabled;
        int i5 = i2 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
        return bool;
    }

    public final Boolean getEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.enabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SharingData)) {
            int i4 = FlutterError + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        SharingData sharingData = (SharingData) other;
        if (!Intrinsics.areEqual(this.enabled, sharingData.enabled)) {
            return false;
        }
        if (Intrinsics.areEqual(this.fixedIncomeEnabled, sharingData.fixedIncomeEnabled)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 11;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SharingData> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SharingData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 119;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            SharingData[] sharingDataArrNewArray = newArray(i);
            if (i4 != 0) {
                int i5 = 67 / 0;
            }
            return sharingDataArrNewArray;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SharingData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 33;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            SharingData[] sharingDataArr = new SharingData[i];
            if (i3 % 2 == 0) {
                throw null;
            }
            int i5 = i4 + 27;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return sharingDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharingData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            SharingData sharingDataCreateFromParcel = createFromParcel(parcel);
            if (i3 != 0) {
                int i4 = 34 / 0;
            }
            int i5 = ColorUtils + 55;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return sharingDataCreateFromParcel;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SharingData createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Boolean boolValueOf2 = null;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 != 0) {
                parcel.readInt();
                boolValueOf2.hashCode();
                throw null;
            }
            if (parcel.readInt() == 0) {
                int i4 = ColorUtils + 81;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                int i6 = IsEnabledMessage + 71;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 55 / 0;
                }
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new SharingData(boolValueOf, boolValueOf2);
        }
    }

    public final SharingData copy(Boolean enabled, Boolean fixedIncomeEnabled) {
        int i = 2 % 2;
        SharingData sharingData = new SharingData(enabled, fixedIncomeEnabled);
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return sharingData;
    }

    public final Boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.fixedIncomeEnabled;
        int i5 = i2 + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
        return bool;
    }

    public final Boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.enabled;
        }
        throw null;
    }

    public static /* synthetic */ SharingData copy$default(SharingData sharingData, Boolean bool, Boolean bool2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 105;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            bool = sharingData.enabled;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 97;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            bool2 = sharingData.fixedIncomeEnabled;
        }
        SharingData sharingDataCopy = sharingData.copy(bool, bool2);
        int i8 = FlutterError + 25;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return sharingDataCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public SharingData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    static {
        int i = ColorUtils + 29;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
