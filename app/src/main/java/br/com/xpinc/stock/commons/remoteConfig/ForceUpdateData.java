package br.com.xpinc.stock.commons.remoteConfig;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/ForceUpdateData;", "Landroid/os/Parcelable;", "", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ForceUpdateData implements Parcelable {
    public static final Parcelable.Creator<ForceUpdateData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String description;
    private final String title;

    public ForceUpdateData(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.description = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeString(this.title);
        p0.writeString(this.description);
        int i4 = ColorUtils + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("ForceUpdateData(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return string;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ForceUpdateData> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ForceUpdateData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            ForceUpdateData[] forceUpdateDataArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 != 0) {
                int i5 = 32 / 0;
            }
            return forceUpdateDataArrIsEnabledMessage;
        }

        private static ForceUpdateData[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 51;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            ForceUpdateData[] forceUpdateDataArr = new ForceUpdateData[i];
            int i6 = i3 + 61;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 30 / 0;
            }
            return forceUpdateDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ForceUpdateData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ForceUpdateData forceUpdateDataIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return forceUpdateDataIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ForceUpdateData IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ForceUpdateData forceUpdateData = new ForceUpdateData(parcel.readString(), parcel.readString());
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return forceUpdateData;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int iHashCode = (i2 % 2 == 0 ? this.title.hashCode() + 110 : this.title.hashCode() * 31) + this.description.hashCode();
        int i3 = ColorUtils + 77;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ForceUpdateData)) {
            int i2 = ColorUtils + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ForceUpdateData forceUpdateData = (ForceUpdateData) p0;
        if (Intrinsics.areEqual(this.title, forceUpdateData.title)) {
            return Intrinsics.areEqual(this.description, forceUpdateData.description);
        }
        int i4 = ColorUtilsCompanion + 15;
        ColorUtils = i4 % 128;
        return !(i4 % 2 != 0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 109;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
