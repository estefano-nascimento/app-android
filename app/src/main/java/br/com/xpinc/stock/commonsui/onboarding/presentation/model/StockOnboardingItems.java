package br.com.xpinc.stock.commonsui.onboarding.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "Landroid/os/Parcelable;", "", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingUIModel;", "onboardingItems", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getOnboardingItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockOnboardingItems implements Parcelable {
    public static final Parcelable.Creator<StockOnboardingItems> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<StockOnboardingUIModel> onboardingItems;

    public StockOnboardingItems(List<StockOnboardingUIModel> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.onboardingItems = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        List<StockOnboardingUIModel> list = this.onboardingItems;
        dest.writeInt(list.size());
        Iterator<StockOnboardingUIModel> it = list.iterator();
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ColorUtilsCompanion + 35;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            it.next().writeToParcel(dest, flags);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        List<StockOnboardingUIModel> list = this.onboardingItems;
        StringBuilder sb = new StringBuilder("StockOnboardingItems(onboardingItems=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.onboardingItems.hashCode();
        int i4 = ColorUtilsCompanion + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return iHashCode;
    }

    public final List<StockOnboardingUIModel> getOnboardingItems() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<StockOnboardingUIModel> list = this.onboardingItems;
        int i4 = i2 + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockOnboardingItems> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockOnboardingItems[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 95;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            StockOnboardingItems[] stockOnboardingItemsArrFlutterError = FlutterError(i);
            int i5 = ColorUtilsCompanion + 59;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return stockOnboardingItemsArrFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static StockOnboardingItems[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            StockOnboardingItems[] stockOnboardingItemsArr = new StockOnboardingItems[i];
            int i6 = i3 + 85;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return stockOnboardingItemsArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockOnboardingItems createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 9;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            StockOnboardingItems stockOnboardingItemsIsEnabledMessage = IsEnabledMessage(parcel);
            if (i3 == 0) {
                int i4 = 84 / 0;
            }
            return stockOnboardingItemsIsEnabledMessage;
        }

        private static StockOnboardingItems IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = ColorUtils + 39;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    arrayList.add(StockOnboardingUIModel.CREATOR.createFromParcel(parcel));
                    i3 += 96;
                } else {
                    arrayList.add(StockOnboardingUIModel.CREATOR.createFromParcel(parcel));
                    i3++;
                }
            }
            return new StockOnboardingItems(arrayList);
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 41;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockOnboardingItems)) {
            int i4 = ColorUtilsCompanion + 65;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.onboardingItems, ((StockOnboardingItems) other).onboardingItems)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 47;
        int i7 = i6 % 128;
        FlutterError = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 33;
        ColorUtilsCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 95 / 0;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockOnboardingItems copy(List<StockOnboardingUIModel> onboardingItems) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(onboardingItems, "");
        StockOnboardingItems stockOnboardingItems = new StockOnboardingItems(onboardingItems);
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockOnboardingItems;
        }
        throw null;
    }

    public final List<StockOnboardingUIModel> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<StockOnboardingUIModel> list = this.onboardingItems;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StockOnboardingItems copy$default(StockOnboardingItems stockOnboardingItems, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 105;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            int i5 = i4 + 111;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            list = stockOnboardingItems.onboardingItems;
            if (i6 != 0) {
                int i7 = 99 / 0;
            }
        }
        return stockOnboardingItems.copy(list);
    }

    static {
        int i = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
