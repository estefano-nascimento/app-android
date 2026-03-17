package br.com.xpinc.stock.services.list.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ4\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;", "Landroid/os/Parcelable;", "", "Lbr/com/xpinc/stock/services/list/data/model/Item;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xpinc/stock/services/list/data/model/TagAnalyticsItem;", "tagAnalytics", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getItems", "getTagAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NewServicesTabAnalyticsItem implements Parcelable {
    public static final Parcelable.Creator<NewServicesTabAnalyticsItem> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<Item> items;
    private final List<TagAnalyticsItem> tagAnalytics;

    public NewServicesTabAnalyticsItem(List<Item> list, List<TagAnalyticsItem> list2) {
        this.items = list;
        this.tagAnalytics = list2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NewServicesTabAnalyticsItem(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 105;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 52 / 0;
            }
            int i4 = 2 % 2;
            list = null;
        }
        this(list, list2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        List<Item> list = this.items;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Item> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<TagAnalyticsItem> list2 = this.tagAnalytics;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<TagAnalyticsItem> it2 = list2.iterator();
        while (it2.hasNext()) {
            int i4 = FlutterError + 25;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                it2.next().writeToParcel(dest, flags);
                int i5 = 49 / 0;
            } else {
                it2.next().writeToParcel(dest, flags);
            }
        }
    }

    public final String toString() {
        int i = 2 % 2;
        List<Item> list = this.items;
        List<TagAnalyticsItem> list2 = this.tagAnalytics;
        StringBuilder sb = new StringBuilder("NewServicesTabAnalyticsItem(items=");
        sb.append(list);
        sb.append(", tagAnalytics=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<Item> list = this.items;
        int iHashCode2 = 0;
        if (list == null) {
            int i5 = i2 + 121;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = list.hashCode();
            int i7 = FlutterError + 97;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        List<TagAnalyticsItem> list2 = this.tagAnalytics;
        if (list2 != null) {
            int i9 = ColorUtilsCompanion + 7;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                int iHashCode3 = list2.hashCode();
                int i10 = 32 / 0;
                iHashCode2 = iHashCode3;
            } else {
                iHashCode2 = list2.hashCode();
            }
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final List<TagAnalyticsItem> getTagAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i4 = i3 + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<Item> getItems() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.items;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewServicesTabAnalyticsItem)) {
            int i5 = i3 + 81;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        NewServicesTabAnalyticsItem newServicesTabAnalyticsItem = (NewServicesTabAnalyticsItem) other;
        if (Intrinsics.areEqual(this.items, newServicesTabAnalyticsItem.items)) {
            return !(Intrinsics.areEqual(this.tagAnalytics, newServicesTabAnalyticsItem.tagAnalytics) ^ true);
        }
        int i6 = ColorUtilsCompanion + 17;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NewServicesTabAnalyticsItem> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ NewServicesTabAnalyticsItem[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 61;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return IsEnabledMessage(i);
            }
            IsEnabledMessage(i);
            throw null;
        }

        private static NewServicesTabAnalyticsItem[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 103;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            NewServicesTabAnalyticsItem[] newServicesTabAnalyticsItemArr = new NewServicesTabAnalyticsItem[i];
            int i6 = i4 + 45;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 18 / 0;
            }
            return newServicesTabAnalyticsItemArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ NewServicesTabAnalyticsItem createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            NewServicesTabAnalyticsItem newServicesTabAnalyticsItemIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = FlutterError + 53;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return newServicesTabAnalyticsItemIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static NewServicesTabAnalyticsItem IsEnabledMessageCompanion(Parcel parcel) {
            ArrayList arrayList;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 99;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            ArrayList arrayList2 = null;
            int i4 = 0;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i5 = parcel.readInt();
                arrayList = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    int i7 = FlutterError + 11;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    arrayList.add(Item.CREATOR.createFromParcel(parcel));
                }
            }
            ArrayList arrayList3 = arrayList;
            if (parcel.readInt() != 0) {
                int i9 = parcel.readInt();
                arrayList2 = new ArrayList(i9);
                int i10 = IsEnabledMessage + 125;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                while (i4 != i9) {
                    int i12 = IsEnabledMessage + 3;
                    FlutterError = i12 % 128;
                    if (i12 % 2 != 0) {
                        arrayList2.add(TagAnalyticsItem.CREATOR.createFromParcel(parcel));
                        i4 += 111;
                    } else {
                        arrayList2.add(TagAnalyticsItem.CREATOR.createFromParcel(parcel));
                        i4++;
                    }
                }
            }
            return new NewServicesTabAnalyticsItem(arrayList3, arrayList2);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final NewServicesTabAnalyticsItem copy(List<Item> items, List<TagAnalyticsItem> tagAnalytics) {
        int i = 2 % 2;
        NewServicesTabAnalyticsItem newServicesTabAnalyticsItem = new NewServicesTabAnalyticsItem(items, tagAnalytics);
        int i2 = FlutterError + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabAnalyticsItem;
    }

    public final List<TagAnalyticsItem> component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<TagAnalyticsItem> list = this.tagAnalytics;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final List<Item> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<Item> list = this.items;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NewServicesTabAnalyticsItem copy$default(NewServicesTabAnalyticsItem newServicesTabAnalyticsItem, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 119;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            list = newServicesTabAnalyticsItem.items;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            list2 = newServicesTabAnalyticsItem.tagAnalytics;
        }
        return newServicesTabAnalyticsItem.copy(list, list2);
    }

    static {
        int i = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
