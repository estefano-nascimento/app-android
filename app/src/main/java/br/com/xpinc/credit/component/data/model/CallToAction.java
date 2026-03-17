package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tJ\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\u0005\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/CallToAction;", "Landroid/os/Parcelable;", "", "title", "", "isEnabled", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/credit/component/data/model/CallToAction;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CallToAction implements Parcelable {
    public static final Parcelable.Creator<CallToAction> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean isEnabled;
    private final String title;

    public CallToAction(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.isEnabled = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.title);
            dest.writeInt(this.isEnabled ? 1 : 0);
            int i4 = 92 / 0;
        } else {
            dest.writeString(this.title);
            dest.writeInt(this.isEnabled ? 1 : 0);
        }
        int i5 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        boolean z = this.isEnabled;
        StringBuilder sb = new StringBuilder("CallToAction(title=");
        sb.append(str);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isEnabled;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 == 0 ? (iHashCode << 105) / UByte$$ExternalSyntheticBackport0.m(this.isEnabled) : (iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallToAction)) {
            return false;
        }
        CallToAction callToAction = (CallToAction) other;
        if (!Intrinsics.areEqual(this.title, callToAction.title)) {
            return false;
        }
        if (this.isEnabled != callToAction.isEnabled) {
            int i3 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
        return true;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CallToAction> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CallToAction[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            CallToAction[] callToActionArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 1 / 0;
            }
            return callToActionArrIsEnabledMessage;
        }

        private static CallToAction[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i3 % 128;
            CallToAction[] callToActionArr = new CallToAction[i];
            if (i3 % 2 == 0) {
                int i4 = 22 / 0;
            }
            return callToActionArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CallToAction createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                IsEnabledMessageCompanion(parcel);
                throw null;
            }
            CallToAction callToActionIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i3 = IsEnabledMessageCompanion + 115;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return callToActionIsEnabledMessageCompanion;
            }
            obj.hashCode();
            throw null;
        }

        private static CallToAction IsEnabledMessageCompanion(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                int i2 = IsEnabledMessage + 75;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                z = true;
            } else {
                z = false;
            }
            CallToAction callToAction = new CallToAction(string, z);
            int i4 = IsEnabledMessageCompanion + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return callToAction;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final CallToAction copy(String title, boolean isEnabled) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        CallToAction callToAction = new CallToAction(title, isEnabled);
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return callToAction;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isEnabled;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CallToAction copy$default(CallToAction callToAction, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 21;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 45;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = callToAction.title;
            if (i6 == 0) {
                int i7 = 21 / 0;
            }
        }
        if ((i & 2) != 0) {
            z = callToAction.isEnabled;
        }
        return callToAction.copy(str, z);
    }

    static {
        int i = ColorUtilsCompanion + 49;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
