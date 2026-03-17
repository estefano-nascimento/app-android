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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ \u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\n"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/model/TermsDetailData;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsPolicyBaseData;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "", "data", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/termspolicy/core/data/model/TermsDetailData;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermsDetailData implements TermsPolicyBaseData<TermsDetail>, Parcelable, Serializable {
    public static final Parcelable.Creator<TermsDetailData> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<TermsDetail> data;

    public TermsDetailData(List<TermsDetail> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.data = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            List<TermsDetail> list = this.data;
            dest.writeInt(list.size());
            list.iterator();
            throw null;
        }
        List<TermsDetail> list2 = this.data;
        dest.writeInt(list2.size());
        Iterator<TermsDetail> it = list2.iterator();
        while (it.hasNext()) {
            int i4 = ColorUtilsCompanion + 103;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            it.next().writeToParcel(dest, flags);
            int i6 = ColorUtilsCompanion + 119;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        List<TermsDetail> list = this.data;
        StringBuilder sb = new StringBuilder("TermsDetailData(data=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.data.hashCode();
            throw null;
        }
        int iHashCode = this.data.hashCode();
        int i3 = ColorUtils + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 90 / 0;
        }
        return iHashCode;
    }

    @Override // br.com.xpinc.termspolicy.core.data.model.TermsPolicyBaseData
    public final List<TermsDetail> getData() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<TermsDetail> list = this.data;
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return list;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TermsDetailData> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermsDetailData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 79;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            TermsDetailData[] termsDetailDataArrFlutterError = FlutterError(i);
            if (i4 == 0) {
                int i5 = 93 / 0;
            }
            int i6 = FlutterError + 103;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return termsDetailDataArrFlutterError;
        }

        private static TermsDetailData[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 39;
            int i4 = i3 % 128;
            FlutterError = i4;
            Object obj = null;
            TermsDetailData[] termsDetailDataArr = new TermsDetailData[i];
            if (i3 % 2 == 0) {
                throw null;
            }
            int i5 = i4 + 119;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return termsDetailDataArr;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermsDetailData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 41;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                ColorUtilsCompanion(parcel);
                throw null;
            }
            TermsDetailData termsDetailDataColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i3 = FlutterError + 123;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return termsDetailDataColorUtilsCompanion;
            }
            throw null;
        }

        private static TermsDetailData ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = FlutterError + 115;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    arrayList.add(TermsDetail.CREATOR.createFromParcel(parcel));
                    i3 += 106;
                } else {
                    arrayList.add(TermsDetail.CREATOR.createFromParcel(parcel));
                    i3++;
                }
                int i5 = ColorUtils + 105;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
            return new TermsDetailData(arrayList);
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermsDetailData)) {
            int i4 = i2 + 109;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.data, ((TermsDetailData) other).data))) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 109;
        int i7 = i6 % 128;
        ColorUtils = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 117;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TermsDetailData copy(List<TermsDetail> data) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(data, "");
        TermsDetailData termsDetailData = new TermsDetailData(data);
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return termsDetailData;
    }

    public final List<TermsDetail> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<TermsDetail> list = this.data;
        int i4 = i2 + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TermsDetailData copy$default(TermsDetailData termsDetailData, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 41;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            list = termsDetailData.data;
            int i6 = i4 + 83;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return termsDetailData.copy(list);
    }

    static {
        int i = FlutterError + 39;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 71 / 0;
        }
    }
}
