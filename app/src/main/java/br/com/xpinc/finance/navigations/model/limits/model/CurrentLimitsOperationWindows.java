package br.com.xpinc.finance.navigations.model.limits.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/model/CurrentLimitsOperationWindows;", "Landroid/os/Parcelable;", "", "dayTime", "night", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/limits/model/CurrentLimitsOperationWindows;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDayTime", "getNight", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CurrentLimitsOperationWindows implements Parcelable {
    public static final Parcelable.Creator<CurrentLimitsOperationWindows> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String dayTime;
    private final String id;
    private final String night;

    public CurrentLimitsOperationWindows(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.dayTime = str;
        this.night = str2;
        this.id = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.dayTime);
        dest.writeString(this.night);
        dest.writeString(this.id);
        int i4 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.dayTime;
        String str2 = this.night;
        String str3 = this.id;
        StringBuilder sb = new StringBuilder("CurrentLimitsOperationWindows(dayTime=");
        sb.append(str);
        sb.append(", night=");
        sb.append(str2);
        sb.append(", id=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.dayTime.hashCode() >> 6) % this.night.hashCode()) / 71) * this.id.hashCode() : (((this.dayTime.hashCode() * 31) + this.night.hashCode()) * 31) + this.id.hashCode();
        int i3 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getNight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.night;
        int i5 = i3 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDayTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dayTime;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CurrentLimitsOperationWindows)) {
            return false;
        }
        CurrentLimitsOperationWindows currentLimitsOperationWindows = (CurrentLimitsOperationWindows) other;
        if (!Intrinsics.areEqual(this.dayTime, currentLimitsOperationWindows.dayTime)) {
            int i4 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.night, currentLimitsOperationWindows.night)) {
            return false;
        }
        if (Intrinsics.areEqual(this.id, currentLimitsOperationWindows.id)) {
            return true;
        }
        int i6 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 28 / 0;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = (i3 % 2 == 0 ? 0 : 1) ^ 1;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CurrentLimitsOperationWindows> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CurrentLimitsOperationWindows[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 69;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            CurrentLimitsOperationWindows[] currentLimitsOperationWindowsArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = ColorUtilsCompanion + 71;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 50 / 0;
            }
            return currentLimitsOperationWindowsArrIsEnabledMessage;
        }

        private static CurrentLimitsOperationWindows[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 117;
            FlutterError = i3 % 128;
            CurrentLimitsOperationWindows[] currentLimitsOperationWindowsArr = new CurrentLimitsOperationWindows[i];
            if (i3 % 2 == 0) {
                return currentLimitsOperationWindowsArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CurrentLimitsOperationWindows createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            CurrentLimitsOperationWindows currentLimitsOperationWindowsColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = FlutterError + 87;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return currentLimitsOperationWindowsColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static CurrentLimitsOperationWindows ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            CurrentLimitsOperationWindows currentLimitsOperationWindows = new CurrentLimitsOperationWindows(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = FlutterError + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return currentLimitsOperationWindows;
        }
    }

    public final CurrentLimitsOperationWindows copy(String dayTime, String night, String id) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dayTime, "");
        Intrinsics.checkNotNullParameter(night, "");
        Intrinsics.checkNotNullParameter(id, "");
        CurrentLimitsOperationWindows currentLimitsOperationWindows = new CurrentLimitsOperationWindows(dayTime, night, id);
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return currentLimitsOperationWindows;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.night;
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.dayTime;
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ CurrentLimitsOperationWindows copy$default(CurrentLimitsOperationWindows currentLimitsOperationWindows, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 123;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i4 + 45;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str4 = currentLimitsOperationWindows.dayTime;
                obj2.hashCode();
                throw null;
            }
            str = currentLimitsOperationWindows.dayTime;
        }
        if ((i & 2) != 0) {
            str2 = currentLimitsOperationWindows.night;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            str3 = currentLimitsOperationWindows.id;
        }
        CurrentLimitsOperationWindows currentLimitsOperationWindowsCopy = currentLimitsOperationWindows.copy(str, str2, str3);
        int i9 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i9 % 128;
        if (i9 % 2 == 0) {
            return currentLimitsOperationWindowsCopy;
        }
        obj2.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 121;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
