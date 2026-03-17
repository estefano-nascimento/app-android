package br.com.xpinc.finance.navigations.model.schedules.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformationCTA;", "Landroid/os/Parcelable;", "", "text", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/schedules/model/ScheduleInformationCTA;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getText", "getPath"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ScheduleInformationCTA implements Parcelable {
    public static final Parcelable.Creator<ScheduleInformationCTA> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private final String path;
    private final String text;

    public ScheduleInformationCTA(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.text = str;
        this.path = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.text);
        dest.writeString(this.path);
        int i4 = ColorUtils + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.path;
        StringBuilder sb = new StringBuilder("ScheduleInformationCTA(text=");
        sb.append(str);
        sb.append(", path=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 38 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.text.hashCode();
        return i3 != 0 ? (iHashCode >>> 21) >> this.path.hashCode() : (iHashCode * 31) + this.path.hashCode();
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPath() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.path;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 23;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ScheduleInformationCTA)) {
            return false;
        }
        ScheduleInformationCTA scheduleInformationCTA = (ScheduleInformationCTA) other;
        if (!Intrinsics.areEqual(this.text, scheduleInformationCTA.text)) {
            return false;
        }
        if (Intrinsics.areEqual(this.path, scheduleInformationCTA.path)) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ScheduleInformationCTA> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ScheduleInformationCTA[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            ScheduleInformationCTA[] scheduleInformationCTAArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 != 0) {
                int i5 = 56 / 0;
            }
            int i6 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return scheduleInformationCTAArrIsEnabledMessage;
            }
            throw null;
        }

        private static ScheduleInformationCTA[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 11;
            IsEnabledMessage = i3 % 128;
            ScheduleInformationCTA[] scheduleInformationCTAArr = new ScheduleInformationCTA[i];
            if (i3 % 2 != 0) {
                return scheduleInformationCTAArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ScheduleInformationCTA createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ScheduleInformationCTA scheduleInformationCTAIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return scheduleInformationCTAIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static ScheduleInformationCTA IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ScheduleInformationCTA scheduleInformationCTA = new ScheduleInformationCTA(parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 16 / 0;
            }
            return scheduleInformationCTA;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ScheduleInformationCTA copy(String text, String path) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(path, "");
        ScheduleInformationCTA scheduleInformationCTA = new ScheduleInformationCTA(text, path);
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return scheduleInformationCTA;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.path;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ScheduleInformationCTA copy$default(ScheduleInformationCTA scheduleInformationCTA, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = scheduleInformationCTA.text;
            int i5 = i3 + 105;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 73;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str2 = scheduleInformationCTA.path;
            if (i8 == 0) {
                int i9 = 61 / 0;
            }
        }
        return scheduleInformationCTA.copy(str, str2);
    }

    static {
        int i = FlutterError + 21;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 45 / 0;
        }
    }
}
