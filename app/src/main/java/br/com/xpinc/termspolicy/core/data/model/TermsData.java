package br.com.xpinc.termspolicy.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ \u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\n"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/model/TermsData;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsPolicyBaseData;", "Lbr/com/xpinc/termspolicy/core/data/model/Terms;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "data", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/termspolicy/core/data/model/TermsData;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermsData implements TermsPolicyBaseData<Terms>, Parcelable, Serializable {
    public static final Parcelable.Creator<TermsData> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<Terms> data;

    public TermsData(List<Terms> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.data = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        List<Terms> list = this.data;
        dest.writeInt(list.size());
        Iterator<Terms> it = list.iterator();
        while (!(!it.hasNext())) {
            int i4 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                it.next().writeToParcel(dest, flags);
                int i5 = 84 / 0;
            } else {
                it.next().writeToParcel(dest, flags);
            }
        }
    }

    public final String toString() {
        int i = 2 % 2;
        List<Terms> list = this.data;
        StringBuilder sb = new StringBuilder("TermsData(data=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.data.hashCode();
        int i4 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // br.com.xpinc.termspolicy.core.data.model.TermsPolicyBaseData
    public final List<Terms> getData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<Terms> list = this.data;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TermsData> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermsData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 23;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            TermsData[] termsDataArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = FlutterError + 123;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 72 / 0;
            }
            return termsDataArrIsEnabledMessage;
        }

        private static TermsData[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            TermsData[] termsDataArr = new TermsData[i];
            int i6 = i3 + 83;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 / 0;
            }
            return termsDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermsData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            TermsData termsDataColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 == 0) {
                int i4 = 40 / 0;
            }
            int i5 = IsEnabledMessage + 27;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return termsDataColorUtilsCompanion;
            }
            throw null;
        }

        private static TermsData ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = FlutterError + 49;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    arrayList.add(Terms.CREATOR.createFromParcel(parcel));
                    i3 += 90;
                } else {
                    arrayList.add(Terms.CREATOR.createFromParcel(parcel));
                    i3++;
                }
            }
            TermsData termsData = new TermsData(arrayList);
            int i5 = IsEnabledMessage + 59;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 59 / 0;
            }
            return termsData;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof TermsData)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.data, ((TermsData) other).data))) {
            return true;
        }
        int i3 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TermsData copy(List<Terms> data) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(data, "");
        TermsData termsData = new TermsData(data);
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return termsData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<Terms> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<Terms> list = this.data;
        int i4 = i2 + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TermsData copy$default(TermsData termsData, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 103;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i & 1;
        if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
            int i6 = i4 + 9;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            list = termsData.data;
            if (i7 == 0) {
                int i8 = 59 / 0;
            }
        }
        return termsData.copy(list);
    }

    static {
        int i = FlutterError + 115;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
