package br.com.xpinc.financeui.bankcontacts.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0007J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/model/PixContactData;", "Lbr/com/xpinc/financeui/bankcontacts/model/IContactTransferenceData;", "", Constants.KEY, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/model/PixContactData;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixContactData implements IContactTransferenceData {
    public static final Parcelable.Creator<PixContactData> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private final String key;

    public PixContactData(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.key);
            obj.hashCode();
            throw null;
        }
        dest.writeString(this.key);
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        StringBuilder sb = new StringBuilder("PixContactData(key=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.key;
        if (i3 == 0) {
            return str.hashCode();
        }
        str.hashCode();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.key;
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PixContactData> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixContactData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            PixContactData[] pixContactDataArrFlutterError = FlutterError(i);
            if (i4 != 0) {
                int i5 = 15 / 0;
            }
            int i6 = ColorUtils + 99;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return pixContactDataArrFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static PixContactData[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 25;
            ColorUtils = i4 % 128;
            PixContactData[] pixContactDataArr = new PixContactData[i];
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = i3 + 63;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return pixContactDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixContactData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 41;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PixContactData pixContactDataIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtils + 89;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return pixContactDataIsEnabledMessage;
        }

        private static PixContactData IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PixContactData pixContactData = new PixContactData(parcel.readString());
            int i2 = ColorUtils + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return pixContactData;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 19;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof PixContactData)) {
            int i6 = i2 + 15;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.key, ((PixContactData) other).key)) {
            return true;
        }
        int i8 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final PixContactData copy(String key) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        PixContactData pixContactData = new PixContactData(key);
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixContactData;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixContactData copy$default(PixContactData pixContactData, String str, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 7;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str2 = pixContactData.key;
                obj2.hashCode();
                throw null;
            }
            str = pixContactData.key;
        }
        PixContactData pixContactDataCopy = pixContactData.copy(str);
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return pixContactDataCopy;
        }
        throw null;
    }

    static {
        int i = FlutterError + 65;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
