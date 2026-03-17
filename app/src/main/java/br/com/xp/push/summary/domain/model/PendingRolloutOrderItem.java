package br.com.xp.push.summary.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ4\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000bR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b%\u0010\u000b"}, d2 = {"Lbr/com/xp/push/summary/domain/model/PendingRolloutOrderItem;", "Landroid/os/Parcelable;", "", "description", "", "Lbr/com/xp/push/summary/domain/model/OperationRolloutItem;", "operations", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lbr/com/xp/push/summary/domain/model/PendingRolloutOrderItem;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getDescription", "Ljava/util/List;", "getOperations", "getDisclaimer"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PendingRolloutOrderItem implements Parcelable {
    public static final Parcelable.Creator<PendingRolloutOrderItem> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final String disclaimer;
    private final List<OperationRolloutItem> operations;

    public PendingRolloutOrderItem(String str, List<OperationRolloutItem> list, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.description = str;
        this.operations = list;
        this.disclaimer = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.description);
        List<OperationRolloutItem> list = this.operations;
        dest.writeInt(list.size());
        Iterator<OperationRolloutItem> it = list.iterator();
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 3;
        }
        while (!(!it.hasNext())) {
            int i4 = ColorUtils + 109;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                it.next().writeToParcel(dest, flags);
                int i5 = 40 / 0;
            } else {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.disclaimer);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        List<OperationRolloutItem> list = this.operations;
        String str2 = this.disclaimer;
        StringBuilder sb = new StringBuilder("PendingRolloutOrderItem(description=");
        sb.append(str);
        sb.append(", operations=");
        sb.append(list);
        sb.append(", disclaimer=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.description.hashCode() << 123) / this.operations.hashCode()) + 84) << this.disclaimer.hashCode() : (((this.description.hashCode() * 31) + this.operations.hashCode()) * 31) + this.disclaimer.hashCode();
        int i3 = ColorUtils + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final List<OperationRolloutItem> getOperations() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<OperationRolloutItem> list = this.operations;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String getDisclaimer() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.disclaimer;
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingRolloutOrderItem)) {
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        PendingRolloutOrderItem pendingRolloutOrderItem = (PendingRolloutOrderItem) other;
        if (!Intrinsics.areEqual(this.description, pendingRolloutOrderItem.description)) {
            int i4 = ColorUtils + 73;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.operations, pendingRolloutOrderItem.operations))) {
            return Intrinsics.areEqual(this.disclaimer, pendingRolloutOrderItem.disclaimer);
        }
        int i6 = FlutterError + 23;
        ColorUtils = i6 % 128;
        return i6 % 2 == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PendingRolloutOrderItem> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingRolloutOrderItem[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 47;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                IsEnabledMessage(i);
                throw null;
            }
            PendingRolloutOrderItem[] pendingRolloutOrderItemArrIsEnabledMessage = IsEnabledMessage(i);
            int i4 = ColorUtils + 29;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return pendingRolloutOrderItemArrIsEnabledMessage;
            }
            obj.hashCode();
            throw null;
        }

        private static PendingRolloutOrderItem[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 93;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            PendingRolloutOrderItem[] pendingRolloutOrderItemArr = new PendingRolloutOrderItem[i];
            if (i3 % 2 != 0) {
                int i5 = 67 / 0;
            }
            int i6 = i4 + 45;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return pendingRolloutOrderItemArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PendingRolloutOrderItem createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 83;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PendingRolloutOrderItem pendingRolloutOrderItemColorUtils = ColorUtils(parcel);
            int i4 = ColorUtils + 91;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 60 / 0;
            }
            return pendingRolloutOrderItemColorUtils;
        }

        private static PendingRolloutOrderItem ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = ColorUtils + 1;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    arrayList.add(OperationRolloutItem.CREATOR.createFromParcel(parcel));
                    i3 += 102;
                } else {
                    arrayList.add(OperationRolloutItem.CREATOR.createFromParcel(parcel));
                    i3++;
                }
            }
            PendingRolloutOrderItem pendingRolloutOrderItem = new PendingRolloutOrderItem(string, arrayList, parcel.readString());
            int i5 = ColorUtils + 61;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return pendingRolloutOrderItem;
        }
    }

    public final PendingRolloutOrderItem copy(String description, List<OperationRolloutItem> operations, String disclaimer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(operations, "");
        Intrinsics.checkNotNullParameter(disclaimer, "");
        PendingRolloutOrderItem pendingRolloutOrderItem = new PendingRolloutOrderItem(description, operations, disclaimer);
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return pendingRolloutOrderItem;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.disclaimer;
        int i4 = i3 + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<OperationRolloutItem> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<OperationRolloutItem> list = this.operations;
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingRolloutOrderItem copy$default(PendingRolloutOrderItem pendingRolloutOrderItem, String str, List list, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = pendingRolloutOrderItem.description;
        }
        if ((i & 2) != 0) {
            list = pendingRolloutOrderItem.operations;
            int i3 = ColorUtils + 27;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 4) != 0) {
            str2 = pendingRolloutOrderItem.disclaimer;
            int i5 = FlutterError + 103;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return pendingRolloutOrderItem.copy(str, list, str2);
    }

    static {
        int i = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 37 / 0;
        }
    }
}
