package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0011\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;", "Landroid/os/Parcelable;", "", "", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/util/List;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xp/productoperations/acquisition/domain/model/FooterInfo;", "describeContents", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FooterInfo implements Parcelable {
    public static final Parcelable.Creator<FooterInfo> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<List<String>> items;

    /* JADX WARN: Multi-variable type inference failed */
    public FooterInfo(List<? extends List<String>> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (!(other instanceof FooterInfo)) {
            return super.equals(other);
        }
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return Intrinsics.areEqual(this.items, ((FooterInfo) other).items);
        }
        Intrinsics.areEqual(this.items, ((FooterInfo) other).items);
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.items.hashCode();
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Iterator<List<String>> it;
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            List<List<String>> list = this.items;
            dest.writeInt(list.size());
            it = list.iterator();
            int i4 = 4 / 0;
        } else {
            List<List<String>> list2 = this.items;
            dest.writeInt(list2.size());
            it = list2.iterator();
        }
        while (it.hasNext()) {
            dest.writeStringList(it.next());
        }
        int i5 = FlutterError + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<List<String>> list = this.items;
        StringBuilder sb = new StringBuilder("FooterInfo(items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FooterInfo> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FooterInfo[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            FooterInfo[] footerInfoArrColorUtils = ColorUtils(i);
            int i5 = FlutterError + 109;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return footerInfoArrColorUtils;
        }

        private static FooterInfo[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 105;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            FooterInfo[] footerInfoArr = new FooterInfo[i];
            int i6 = i4 + 33;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return footerInfoArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FooterInfo createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 73;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                IsEnabledMessage(parcel);
                throw null;
            }
            FooterInfo footerInfoIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = FlutterError + 1;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return footerInfoIsEnabledMessage;
            }
            throw null;
        }

        private static FooterInfo IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = ColorUtils + 95;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 0;
            while (i5 != i2) {
                int i6 = FlutterError + 63;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    arrayList.add(parcel.createStringArrayList());
                    i5 += 51;
                } else {
                    arrayList.add(parcel.createStringArrayList());
                    i5++;
                }
            }
            return new FooterInfo(arrayList);
        }
    }

    public final List<List<String>> getItems() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<List<String>> list = this.items;
        int i4 = i2 + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final FooterInfo copy(List<? extends List<String>> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        FooterInfo footerInfo = new FooterInfo(items);
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return footerInfo;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<List<String>> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<List<String>> list = this.items;
        int i4 = i3 + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FooterInfo copy$default(FooterInfo footerInfo, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 73;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            list = footerInfo.items;
        }
        FooterInfo footerInfoCopy = footerInfo.copy(list);
        int i5 = ColorUtils + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return footerInfoCopy;
    }

    static {
        int i = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
