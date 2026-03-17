package br.com.xp.push.summary.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u0014\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR&\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00040\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000b"}, d2 = {"Lbr/com/xp/push/summary/domain/model/PendingOrderItem;", "Landroid/os/Parcelable;", "", "summaryTitle", "", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/push/summary/domain/model/PendingOrderItem;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSummaryTitle", "Ljava/util/List;", "getAdditionalData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PendingOrderItem implements Parcelable {
    public static final Parcelable.Creator<PendingOrderItem> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private final List<List<String>> additionalData;
    private final String summaryTitle;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public PendingOrderItem(@JsonProperty("summaryTitle") String str, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> list) {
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
        while (it.hasNext()) {
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            dest.writeStringList(it.next());
            int i4 = FlutterError + 17;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.summaryTitle;
        List<List<String>> list = this.additionalData;
        StringBuilder sb = new StringBuilder("PendingOrderItem(summaryTitle=");
        sb.append(str);
        sb.append(", additionalData=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i;
        List<List<String>> list;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.summaryTitle.hashCode();
        if (i4 == 0) {
            i = iHashCode + 12;
            list = this.additionalData;
        } else {
            i = iHashCode * 31;
            list = this.additionalData;
        }
        return i + list.hashCode();
    }

    public final String getSummaryTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.summaryTitle;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<List<String>> getAdditionalData() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.additionalData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 103;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof PendingOrderItem)) {
            int i3 = FlutterError + 123;
            IsEnabledMessageCompanion = i3 % 128;
            return i3 % 2 != 0;
        }
        PendingOrderItem pendingOrderItem = (PendingOrderItem) other;
        if (!Intrinsics.areEqual(this.summaryTitle, pendingOrderItem.summaryTitle)) {
            return false;
        }
        if (Intrinsics.areEqual(this.additionalData, pendingOrderItem.additionalData)) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion;
        int i5 = i4 + 37;
        FlutterError = i5 % 128;
        boolean z = i5 % 2 == 0;
        int i6 = i4 + 23;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PendingOrderItem> {
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingOrderItem[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 87;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                FlutterError(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PendingOrderItem[] pendingOrderItemArrFlutterError = FlutterError(i);
            int i4 = FlutterError + 5;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 86 / 0;
            }
            return pendingOrderItemArrFlutterError;
        }

        private static PendingOrderItem[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 95;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            PendingOrderItem[] pendingOrderItemArr = new PendingOrderItem[i];
            int i6 = i3 + 121;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return pendingOrderItemArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingOrderItem createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PendingOrderItem pendingOrderItemColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = FlutterError + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return pendingOrderItemColorUtilsCompanion;
        }

        private static PendingOrderItem ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = FlutterError + 75;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    arrayList.add(parcel.createStringArrayList());
                    i3 += 72;
                } else {
                    arrayList.add(parcel.createStringArrayList());
                    i3++;
                }
            }
            return new PendingOrderItem(string, arrayList);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
        return 0;
    }

    public final PendingOrderItem copy(@JsonProperty("summaryTitle") String summaryTitle, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> additionalData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(summaryTitle, "");
        Intrinsics.checkNotNullParameter(additionalData, "");
        PendingOrderItem pendingOrderItem = new PendingOrderItem(summaryTitle, additionalData);
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pendingOrderItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<List<String>> component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<List<String>> list = this.additionalData;
        int i4 = i2 + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.summaryTitle;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingOrderItem copy$default(PendingOrderItem pendingOrderItem, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 61;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = pendingOrderItem.summaryTitle;
        }
        if ((i & 2) != 0) {
            list = pendingOrderItem.additionalData;
            int i5 = i4 + 119;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return pendingOrderItem.copy(str, list);
    }

    static {
        int i = ColorUtilsCompanion + 69;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
