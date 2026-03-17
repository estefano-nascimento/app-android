package br.com.xpinc.finance.navigations.model.pix.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitConsumed;", "Landroid/os/Parcelable;", "", "consumedValueFormatted", "", "progress", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitConsumed;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getConsumedValueFormatted", "I", "getProgress"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitConsumed implements Parcelable {
    public static final Parcelable.Creator<PixLimitConsumed> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String consumedValueFormatted;
    private final int progress;

    public PixLimitConsumed(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.consumedValueFormatted = str;
        this.progress = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.consumedValueFormatted);
        dest.writeInt(this.progress);
        if (i3 == 0) {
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
        StringBuilder sb = new StringBuilder("PixLimitConsumed(consumedValueFormatted=");
        sb.append(str);
        sb.append(", progress=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 43;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.consumedValueFormatted.hashCode() << 24) * this.progress : (this.consumedValueFormatted.hashCode() * 31) + this.progress;
        int i3 = IsEnabledMessageCompanion + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final int getProgress() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.progress;
            int i5 = 47 / 0;
        } else {
            i = this.progress;
        }
        int i6 = i3 + 55;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        throw null;
    }

    public final String getConsumedValueFormatted() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.consumedValueFormatted;
        int i5 = i3 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixLimitConsumed)) {
            return false;
        }
        PixLimitConsumed pixLimitConsumed = (PixLimitConsumed) other;
        if (!Intrinsics.areEqual(this.consumedValueFormatted, pixLimitConsumed.consumedValueFormatted) || this.progress != pixLimitConsumed.progress) {
            return false;
        }
        int i4 = ColorUtils + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PixLimitConsumed> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixLimitConsumed[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 123;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            PixLimitConsumed[] pixLimitConsumedArrColorUtils = ColorUtils(i);
            if (i4 != 0) {
                int i5 = 97 / 0;
            }
            return pixLimitConsumedArrColorUtils;
        }

        private static PixLimitConsumed[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 17;
            IsEnabledMessage = i3 % 128;
            PixLimitConsumed[] pixLimitConsumedArr = new PixLimitConsumed[i];
            if (i3 % 2 == 0) {
                return pixLimitConsumedArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixLimitConsumed createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 75;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtils(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PixLimitConsumed pixLimitConsumedColorUtils = ColorUtils(parcel);
            int i3 = IsEnabledMessage + 15;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 45 / 0;
            }
            return pixLimitConsumedColorUtils;
        }

        private static PixLimitConsumed ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PixLimitConsumed pixLimitConsumed = new PixLimitConsumed(parcel.readString(), parcel.readInt());
            int i2 = FlutterError + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return pixLimitConsumed;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitConsumed copy(String consumedValueFormatted, int progress) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(consumedValueFormatted, "");
        PixLimitConsumed pixLimitConsumed = new PixLimitConsumed(consumedValueFormatted, progress);
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
        return pixLimitConsumed;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.progress;
        if (i3 != 0) {
            int i5 = 21 / 0;
        }
        return i4;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.consumedValueFormatted;
            int i4 = 53 / 0;
        } else {
            str = this.consumedValueFormatted;
        }
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ PixLimitConsumed copy$default(PixLimitConsumed pixLimitConsumed, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        Object obj2 = null;
        if ((i2 & 1) != 0) {
            int i4 = ColorUtils + 19;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                String str2 = pixLimitConsumed.consumedValueFormatted;
                obj2.hashCode();
                throw null;
            }
            str = pixLimitConsumed.consumedValueFormatted;
        }
        if ((i2 & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 63;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = pixLimitConsumed.progress;
        }
        PixLimitConsumed pixLimitConsumedCopy = pixLimitConsumed.copy(str, i);
        int i7 = IsEnabledMessageCompanion + 21;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return pixLimitConsumedCopy;
        }
        obj2.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 45;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 45 / 0;
        }
    }
}
