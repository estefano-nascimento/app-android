package br.com.xpinc.finance.navigations.model.limits.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/model/LimitConsumed;", "Landroid/os/Parcelable;", "", "consumedValueFormatted", "", "progress", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lbr/com/xpinc/finance/navigations/model/limits/model/LimitConsumed;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getConsumedValueFormatted", "I", "getProgress"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LimitConsumed implements Parcelable {
    public static final Parcelable.Creator<LimitConsumed> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String consumedValueFormatted;
    private final int progress;

    public LimitConsumed(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.consumedValueFormatted = str;
        this.progress = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.consumedValueFormatted);
        dest.writeInt(this.progress);
        int i4 = ColorUtilsCompanion + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.consumedValueFormatted;
        int i2 = this.progress;
        StringBuilder sb = new StringBuilder("LimitConsumed(consumedValueFormatted=");
        sb.append(str);
        sb.append(", progress=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 67;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.consumedValueFormatted.hashCode() * 31) + this.progress;
        int i4 = ColorUtils + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final int getProgress() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.progress;
        int i6 = i2 + 61;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getConsumedValueFormatted() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.consumedValueFormatted;
        int i4 = i2 + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof LimitConsumed)) {
            return false;
        }
        LimitConsumed limitConsumed = (LimitConsumed) other;
        if (!Intrinsics.areEqual(this.consumedValueFormatted, limitConsumed.consumedValueFormatted)) {
            return false;
        }
        if (this.progress == limitConsumed.progress) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 65;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 57 / 0;
        }
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LimitConsumed> {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LimitConsumed[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 103;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            LimitConsumed[] limitConsumedArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return limitConsumedArrIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static LimitConsumed[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 27;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            LimitConsumed[] limitConsumedArr = new LimitConsumed[i];
            int i6 = i4 + 81;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return limitConsumedArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LimitConsumed createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            LimitConsumed limitConsumedFlutterError = FlutterError(parcel);
            int i4 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return limitConsumedFlutterError;
            }
            throw null;
        }

        private static LimitConsumed FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            LimitConsumed limitConsumed = new LimitConsumed(parcel.readString(), parcel.readInt());
            int i2 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return limitConsumed;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final LimitConsumed copy(String consumedValueFormatted, int progress) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(consumedValueFormatted, "");
        LimitConsumed limitConsumed = new LimitConsumed(consumedValueFormatted, progress);
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 85 / 0;
        }
        return limitConsumed;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.progress;
        int i6 = i2 + 49;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.consumedValueFormatted;
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ LimitConsumed copy$default(LimitConsumed limitConsumed, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 9;
        int i5 = i4 % 128;
        ColorUtils = i5;
        if (i4 % 2 != 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            int i6 = i5 + 61;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                String str2 = limitConsumed.consumedValueFormatted;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = limitConsumed.consumedValueFormatted;
        }
        if ((i2 & 2) != 0) {
            int i7 = i5 + 107;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = limitConsumed.progress;
        }
        return limitConsumed.copy(str, i);
    }

    static {
        int i = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
