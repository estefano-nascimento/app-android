package br.com.xp.shared.repositories.remoteConfig;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u001c"}, d2 = {"Lbr/com/xp/shared/repositories/remoteConfig/SharingData;", "Landroid/os/Parcelable;", "enabled", "", "fixedIncomeEnabled", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFixedIncomeEnabled", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lbr/com/xp/shared/repositories/remoteConfig/SharingData;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shared_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SharingData implements Parcelable {
    public static final Parcelable.Creator<SharingData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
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
            int i2 = ColorUtilsCompanion + 121;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            bool = bool3;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 39;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 4 % 5;
            } else {
                int i5 = 2 % 2;
            }
            bool2 = bool3;
        }
        this(bool, bool2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        Boolean bool = this.enabled;
        if (bool == null) {
            int i2 = ColorUtilsCompanion + 7;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                dest.writeInt(1);
            } else {
                dest.writeInt(0);
            }
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.fixedIncomeEnabled;
        if (bool2 != null) {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        } else {
            int i3 = ColorUtilsCompanion + 9;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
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
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.enabled;
        int iHashCode2 = 0;
        if (bool == null) {
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
            int i4 = FlutterError + 15;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Boolean bool2 = this.fixedIncomeEnabled;
        if (bool2 != null) {
            int i6 = FlutterError + 107;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 38 / 0;
                iHashCode2 = bool2.hashCode();
            } else {
                iHashCode2 = bool2.hashCode();
            }
        }
        int i8 = (iHashCode * 31) + iHashCode2;
        int i9 = ColorUtilsCompanion + 25;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return i8;
    }

    public final Boolean getFixedIncomeEnabled() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fixedIncomeEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean getEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.enabled;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SharingData> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharingData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 43;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return IsEnabledMessageCompanion(i);
            }
            IsEnabledMessageCompanion(i);
            throw null;
        }

        private static SharingData[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 3;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            SharingData[] sharingDataArr = new SharingData[i];
            if (i3 % 2 == 0) {
                throw null;
            }
            int i5 = i4 + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return sharingDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharingData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SharingData sharingDataIsEnabledMessage = IsEnabledMessage(parcel);
            if (i3 != 0) {
                int i4 = 25 / 0;
            }
            return sharingDataIsEnabledMessage;
        }

        private static SharingData IsEnabledMessage(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Boolean boolValueOf2 = null;
            if (parcel.readInt() == 0) {
                int i2 = FlutterError + 27;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    int i3 = IsEnabledMessageCompanion + 63;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                int i5 = FlutterError + 95;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new SharingData(boolValueOf, boolValueOf2);
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 91;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SharingData)) {
            return false;
        }
        SharingData sharingData = (SharingData) other;
        if (!Intrinsics.areEqual(this.enabled, sharingData.enabled) || !Intrinsics.areEqual(this.fixedIncomeEnabled, sharingData.fixedIncomeEnabled)) {
            return false;
        }
        int i7 = FlutterError + 37;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SharingData FlutterError(Boolean bool, Boolean bool2) {
        int i = 2 % 2;
        SharingData sharingData = new SharingData(bool, bool2);
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sharingData;
    }

    public static /* synthetic */ SharingData copy$default(SharingData sharingData, Boolean bool, Boolean bool2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 39;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Boolean bool3 = sharingData.enabled;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            bool = sharingData.enabled;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            bool2 = sharingData.fixedIncomeEnabled;
        }
        return FlutterError(bool, bool2);
    }

    public SharingData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    static {
        int i = ColorUtils + 11;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
