package br.com.xp.push.summary.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000bR&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u000f"}, d2 = {"Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "Landroid/os/Parcelable;", "", "summaryTitle", "", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "Lbr/com/xp/push/summary/domain/model/EditPendingOrder;", "order", "<init>", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xp/push/summary/domain/model/EditPendingOrder;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lbr/com/xp/push/summary/domain/model/EditPendingOrder;", "copy", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xp/push/summary/domain/model/EditPendingOrder;)Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSummaryTitle", "Ljava/util/List;", "getAdditionalData", "Lbr/com/xp/push/summary/domain/model/EditPendingOrder;", "getOrder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PendingEditOrderItem implements Parcelable {
    public static final Parcelable.Creator<PendingEditOrderItem> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<List<String>> additionalData;
    private final EditPendingOrder order;
    private final String summaryTitle;

    /* JADX WARN: Multi-variable type inference failed */
    public PendingEditOrderItem(String str, List<? extends List<String>> list, EditPendingOrder editPendingOrder) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(editPendingOrder, "");
        this.summaryTitle = str;
        this.additionalData = list;
        this.order = editPendingOrder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.summaryTitle);
        List<List<String>> list = this.additionalData;
        dest.writeInt(list.size());
        Iterator<List<String>> it = list.iterator();
        while (it.hasNext()) {
            dest.writeStringList(it.next());
            int i4 = ColorUtils + 37;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        this.order.writeToParcel(dest, flags);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.summaryTitle;
        List<List<String>> list = this.additionalData;
        EditPendingOrder editPendingOrder = this.order;
        StringBuilder sb = new StringBuilder("PendingEditOrderItem(summaryTitle=");
        sb.append(str);
        sb.append(", additionalData=");
        sb.append(list);
        sb.append(", order=");
        sb.append(editPendingOrder);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.summaryTitle.hashCode();
        return i3 != 0 ? (((iHashCode / 83) >> this.additionalData.hashCode()) + 111) << this.order.hashCode() : (((iHashCode * 31) + this.additionalData.hashCode()) * 31) + this.order.hashCode();
    }

    public final String getSummaryTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.summaryTitle;
        int i4 = i3 + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return str;
    }

    public final EditPendingOrder getOrder() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        EditPendingOrder editPendingOrder = this.order;
        int i5 = i3 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return editPendingOrder;
    }

    public final List<List<String>> getAdditionalData() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<List<String>> list = this.additionalData;
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingEditOrderItem)) {
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        PendingEditOrderItem pendingEditOrderItem = (PendingEditOrderItem) other;
        if (!Intrinsics.areEqual(this.summaryTitle, pendingEditOrderItem.summaryTitle) || !Intrinsics.areEqual(this.additionalData, pendingEditOrderItem.additionalData)) {
            return false;
        }
        if (Intrinsics.areEqual(this.order, pendingEditOrderItem.order)) {
            return true;
        }
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PendingEditOrderItem> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingEditOrderItem[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 93;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            PendingEditOrderItem[] pendingEditOrderItemArrColorUtilsCompanion = ColorUtilsCompanion(i);
            if (i4 != 0) {
                int i5 = 34 / 0;
            }
            return pendingEditOrderItemArrColorUtilsCompanion;
        }

        private static PendingEditOrderItem[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            PendingEditOrderItem[] pendingEditOrderItemArr = new PendingEditOrderItem[i];
            int i6 = i3 + 33;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return pendingEditOrderItemArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingEditOrderItem createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            PendingEditOrderItem pendingEditOrderItemFlutterError = FlutterError(parcel);
            if (i3 == 0) {
                int i4 = 44 / 0;
            }
            int i5 = IsEnabledMessage + 113;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return pendingEditOrderItemFlutterError;
        }

        private static PendingEditOrderItem FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = FlutterError + 119;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 0;
            while (i5 != i2) {
                int i6 = FlutterError + 107;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    arrayList.add(parcel.createStringArrayList());
                    i5 += 15;
                } else {
                    arrayList.add(parcel.createStringArrayList());
                    i5++;
                }
            }
            return new PendingEditOrderItem(string, arrayList, EditPendingOrder.CREATOR.createFromParcel(parcel));
        }
    }

    public final PendingEditOrderItem copy(String summaryTitle, List<? extends List<String>> additionalData, EditPendingOrder order) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(summaryTitle, "");
        Intrinsics.checkNotNullParameter(additionalData, "");
        Intrinsics.checkNotNullParameter(order, "");
        PendingEditOrderItem pendingEditOrderItem = new PendingEditOrderItem(summaryTitle, additionalData, order);
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pendingEditOrderItem;
    }

    public final EditPendingOrder component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        EditPendingOrder editPendingOrder = this.order;
        int i4 = i3 + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return editPendingOrder;
        }
        throw null;
    }

    public final List<List<String>> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<List<String>> list = this.additionalData;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.summaryTitle;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingEditOrderItem copy$default(PendingEditOrderItem pendingEditOrderItem, String str, List list, EditPendingOrder editPendingOrder, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 113;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 15;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = pendingEditOrderItem.summaryTitle;
        }
        if ((i & 2) != 0) {
            list = pendingEditOrderItem.additionalData;
            int i8 = i4 + 9;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 4) != 0) {
            editPendingOrder = pendingEditOrderItem.order;
            int i10 = i4 + 95;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
        }
        return pendingEditOrderItem.copy(str, list, editPendingOrder);
    }

    static {
        int i = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
