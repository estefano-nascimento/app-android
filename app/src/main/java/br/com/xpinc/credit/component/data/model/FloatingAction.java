package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\nJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/FloatingAction;", "Landroid/os/Parcelable;", "", "title", "action", "tag", "info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/component/data/model/FloatingAction;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getAction", "getTag", "getInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FloatingAction implements Parcelable {
    public static final Parcelable.Creator<FloatingAction> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final String info;
    private final String tag;
    private final String title;

    public FloatingAction(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.action = str2;
        this.tag = str3;
        this.info = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.action);
        dest.writeString(this.tag);
        dest.writeString(this.info);
        int i4 = ColorUtils + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        String str3 = this.tag;
        String str4 = this.info;
        StringBuilder sb = new StringBuilder("FloatingAction(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", tag=");
        sb.append(str3);
        sb.append(", info=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 == 0 ? (((((iHashCode / 107) + this.action.hashCode()) % 12) >> this.tag.hashCode()) / 91) >>> this.info.hashCode() : (((((iHashCode * 31) + this.action.hashCode()) * 31) + this.tag.hashCode()) * 31) + this.info.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 35 / 0;
        }
        return str;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tag;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInfo() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.info;
        int i4 = i2 + 125;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloatingAction)) {
            int i2 = ColorUtilsCompanion + 61;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        FloatingAction floatingAction = (FloatingAction) other;
        if (!Intrinsics.areEqual(this.title, floatingAction.title)) {
            int i4 = ColorUtilsCompanion + 121;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.action, floatingAction.action)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tag, floatingAction.tag)) {
            int i5 = ColorUtils + 37;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.info, floatingAction.info)) {
            int i7 = ColorUtils + 123;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = ColorUtilsCompanion + 1;
        ColorUtils = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 51 / 0;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final FloatingAction copy(String title, String action, String tag, String info) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(tag, "");
        Intrinsics.checkNotNullParameter(info, "");
        FloatingAction floatingAction = new FloatingAction(title, action, tag, info);
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return floatingAction;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FloatingAction> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FloatingAction[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 121;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return IsEnabledMessage(i);
            }
            IsEnabledMessage(i);
            throw null;
        }

        private static FloatingAction[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 53;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            FloatingAction[] floatingActionArr = new FloatingAction[i];
            int i6 = i3 + 63;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return floatingActionArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FloatingAction createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            FloatingAction floatingActionIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = FlutterError + 91;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return floatingActionIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static FloatingAction IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            FloatingAction floatingAction = new FloatingAction(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return floatingAction;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.info;
        int i4 = i3 + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tag;
        int i5 = i2 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.action;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return str;
    }

    public static /* synthetic */ FloatingAction copy$default(FloatingAction floatingAction, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 101;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            if (i3 % 2 == 0) {
                String str5 = floatingAction.title;
                obj2.hashCode();
                throw null;
            }
            str = floatingAction.title;
            int i5 = i4 + 29;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 / 4;
            }
        }
        if ((i & 2) != 0) {
            int i7 = ColorUtilsCompanion + 3;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str2 = floatingAction.action;
        }
        if ((i & 4) != 0) {
            str3 = floatingAction.tag;
            int i9 = ColorUtils + 43;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        if ((i & 8) != 0) {
            int i11 = ColorUtilsCompanion + 7;
            ColorUtils = i11 % 128;
            if (i11 % 2 != 0) {
                String str6 = floatingAction.info;
                throw null;
            }
            str4 = floatingAction.info;
        }
        return floatingAction.copy(str, str2, str3, str4);
    }

    static {
        int i = IsEnabledMessageCompanion + 5;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
