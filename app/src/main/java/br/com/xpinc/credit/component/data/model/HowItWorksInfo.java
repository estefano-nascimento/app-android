package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/HowItWorksInfo;", "Landroid/os/Parcelable;", "", "title", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/component/data/model/HowItWorksInfo;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HowItWorksInfo implements Parcelable {
    public static final Parcelable.Creator<HowItWorksInfo> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String icon;
    private final String title;

    public HowItWorksInfo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.icon = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.title;
        if (i3 == 0) {
            dest.writeString(str);
            dest.writeString(this.icon);
        } else {
            dest.writeString(str);
            dest.writeString(this.icon);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.icon;
        StringBuilder sb = new StringBuilder("HowItWorksInfo(title=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 51 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int iHashCode = (i2 % 2 != 0 ? this.title.hashCode() * 107 : this.title.hashCode() * 31) + this.icon.hashCode();
        int i3 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 13;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof HowItWorksInfo)) {
            return false;
        }
        HowItWorksInfo howItWorksInfo = (HowItWorksInfo) other;
        if (!Intrinsics.areEqual(this.title, howItWorksInfo.title)) {
            int i3 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.icon, howItWorksInfo.icon)) {
            return true;
        }
        int i5 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<HowItWorksInfo> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ HowItWorksInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 53;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                IsEnabledMessage(i);
                throw null;
            }
            HowItWorksInfo[] howItWorksInfoArrIsEnabledMessage = IsEnabledMessage(i);
            int i4 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return howItWorksInfoArrIsEnabledMessage;
        }

        private static HowItWorksInfo[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 125;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            HowItWorksInfo[] howItWorksInfoArr = new HowItWorksInfo[i];
            int i6 = i4 + 1;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return howItWorksInfoArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ HowItWorksInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            HowItWorksInfo howItWorksInfoIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = IsEnabledMessage + 99;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 92 / 0;
            }
            return howItWorksInfoIsEnabledMessageCompanion;
        }

        private static HowItWorksInfo IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            HowItWorksInfo howItWorksInfo = new HowItWorksInfo(parcel.readString(), parcel.readString());
            int i2 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return howItWorksInfo;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    public final HowItWorksInfo copy(String title, String icon) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(icon, "");
        HowItWorksInfo howItWorksInfo = new HowItWorksInfo(title, icon);
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return howItWorksInfo;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.icon;
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ HowItWorksInfo copy$default(HowItWorksInfo howItWorksInfo, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 115;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = howItWorksInfo.title;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 29;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = howItWorksInfo.icon;
                throw null;
            }
            str2 = howItWorksInfo.icon;
        }
        HowItWorksInfo howItWorksInfoCopy = howItWorksInfo.copy(str, str2);
        int i6 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return howItWorksInfoCopy;
    }

    static {
        int i = ColorUtils + 53;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 23 / 0;
        }
    }
}
