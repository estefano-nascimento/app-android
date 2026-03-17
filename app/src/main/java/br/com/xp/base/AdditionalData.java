package br.com.xp.base;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\b"}, d2 = {"Lbr/com/xp/base/AdditionalData;", "Landroid/os/Parcelable;", "", "", "item", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xp/base/AdditionalData;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getItem"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdditionalData implements Parcelable {
    public static final Parcelable.Creator<AdditionalData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<String> item;

    public AdditionalData(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.item = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeStringList(this.item);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.item;
        StringBuilder sb = new StringBuilder("AdditionalData(item=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.item.hashCode();
        int i4 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<String> getItem() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<String> list = this.item;
        int i4 = i3 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AdditionalData> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AdditionalData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 25;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            AdditionalData[] additionalDataArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = ColorUtils + 47;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return additionalDataArrIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static AdditionalData[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 13;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            AdditionalData[] additionalDataArr = new AdditionalData[i];
            int i6 = i3 + 45;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return additionalDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AdditionalData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ColorUtilsCompanion(parcel);
                throw null;
            }
            AdditionalData additionalDataColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i3 = ColorUtils + 81;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return additionalDataColorUtilsCompanion;
        }

        private static AdditionalData ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            AdditionalData additionalData = new AdditionalData(parcel.createStringArrayList());
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return additionalData;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof AdditionalData)) {
            return false;
        }
        if (Intrinsics.areEqual(this.item, ((AdditionalData) other).item)) {
            return true;
        }
        int i3 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AdditionalData copy(List<String> item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        AdditionalData additionalData = new AdditionalData(item);
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return additionalData;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.item;
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdditionalData copy$default(AdditionalData additionalData, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                list = additionalData.item;
                int i4 = 87 / 0;
            } else {
                list = additionalData.item;
            }
        }
        AdditionalData additionalDataCopy = additionalData.copy(list);
        int i5 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return additionalDataCopy;
    }

    static {
        int i = FlutterError + 65;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
