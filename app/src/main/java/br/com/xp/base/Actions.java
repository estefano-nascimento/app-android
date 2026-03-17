package br.com.xp.base;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xp/base/Actions;", "Landroid/os/Parcelable;", "", "title", "", "action", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lbr/com/xp/base/Actions;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "I", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Actions implements Parcelable {
    public static final Parcelable.Creator<Actions> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int action;
    private final String title;

    public Actions(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.action = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeInt(this.action);
        int i4 = ColorUtils + 113;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.action;
        StringBuilder sb = new StringBuilder("Actions(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 83;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.action;
        int i4 = ColorUtils + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final int getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 65;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof Actions) {
            Actions actions = (Actions) other;
            return !(Intrinsics.areEqual(this.title, actions.title) ^ true) && this.action == actions.action;
        }
        int i4 = ColorUtils + 61;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 27;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Actions> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Actions[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 97;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Actions[] actionsArrColorUtils = ColorUtils(i);
            int i5 = IsEnabledMessage + 115;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return actionsArrColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static Actions[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 41;
            IsEnabledMessage = i3 % 128;
            Actions[] actionsArr = new Actions[i];
            if (i3 % 2 != 0) {
                return actionsArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Actions createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static Actions IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            Actions actions = new Actions(parcel.readString(), parcel.readInt());
            int i2 = IsEnabledMessage + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return actions;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final Actions copy(String title, int action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Actions actions = new Actions(title, action);
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return actions;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public static /* synthetic */ Actions copy$default(Actions actions, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 47;
        int i5 = i4 % 128;
        ColorUtils = i5;
        if (i4 % 2 == 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            str = actions.title;
        }
        if ((i2 & 2) != 0) {
            i = actions.action;
            int i6 = i5 + 17;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return actions.copy(str, i);
    }

    static {
        int i = ColorUtilsCompanion + 89;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
