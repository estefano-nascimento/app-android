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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000b"}, d2 = {"Lbr/com/xp/push/summary/domain/model/OperationRolloutItem;", "Landroid/os/Parcelable;", "", "summaryTitle", "", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/push/summary/domain/model/OperationRolloutItem;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSummaryTitle", "Ljava/util/List;", "getAdditionalData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OperationRolloutItem implements Parcelable {
    public static final Parcelable.Creator<OperationRolloutItem> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<List<String>> additionalData;
    private final String summaryTitle;

    /* JADX WARN: Multi-variable type inference failed */
    public OperationRolloutItem(String str, List<? extends List<String>> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.summaryTitle = str;
        this.additionalData = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.summaryTitle);
        List<List<String>> list = this.additionalData;
        dest.writeInt(list.size());
        Iterator<List<String>> it = list.iterator();
        int i2 = IsEnabledMessage + 5;
        while (true) {
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!it.hasNext()) {
                return;
            }
            dest.writeStringList(it.next());
            i2 = IsEnabledMessage + 29;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.summaryTitle;
        List<List<String>> list = this.additionalData;
        StringBuilder sb = new StringBuilder("OperationRolloutItem(summaryTitle=");
        sb.append(str);
        sb.append(", additionalData=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.summaryTitle.hashCode() * 31) + this.additionalData.hashCode();
        int i4 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getSummaryTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.summaryTitle;
        int i4 = i3 + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<List<String>> getAdditionalData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<List<String>> list = this.additionalData;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof OperationRolloutItem)) {
            return false;
        }
        OperationRolloutItem operationRolloutItem = (OperationRolloutItem) other;
        if (!Intrinsics.areEqual(this.summaryTitle, operationRolloutItem.summaryTitle)) {
            int i3 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.additionalData, operationRolloutItem.additionalData)) {
            return true;
        }
        int i5 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OperationRolloutItem> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OperationRolloutItem[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 77;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            OperationRolloutItem[] operationRolloutItemArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = FlutterError + 89;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return operationRolloutItemArrColorUtilsCompanion;
        }

        private static OperationRolloutItem[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 81;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            OperationRolloutItem[] operationRolloutItemArr = new OperationRolloutItem[i];
            int i6 = i3 + 41;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return operationRolloutItemArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OperationRolloutItem createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            OperationRolloutItem operationRolloutItemFlutterError = FlutterError(parcel);
            int i4 = IsEnabledMessageCompanion + 81;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return operationRolloutItemFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static OperationRolloutItem FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                int i4 = IsEnabledMessageCompanion + 11;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                arrayList.add(parcel.createStringArrayList());
            }
            OperationRolloutItem operationRolloutItem = new OperationRolloutItem(string, arrayList);
            int i6 = IsEnabledMessageCompanion + 11;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 46 / 0;
            }
            return operationRolloutItem;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public final OperationRolloutItem copy(String summaryTitle, List<? extends List<String>> additionalData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(summaryTitle, "");
        Intrinsics.checkNotNullParameter(additionalData, "");
        OperationRolloutItem operationRolloutItem = new OperationRolloutItem(summaryTitle, additionalData);
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 49 / 0;
        }
        return operationRolloutItem;
    }

    public final List<List<String>> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.additionalData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.summaryTitle;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OperationRolloutItem copy$default(OperationRolloutItem operationRolloutItem, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 43;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = operationRolloutItem.summaryTitle;
            int i5 = i4 + 33;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            list = operationRolloutItem.additionalData;
        }
        return operationRolloutItem.copy(str, list);
    }

    static {
        int i = FlutterError + 31;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
