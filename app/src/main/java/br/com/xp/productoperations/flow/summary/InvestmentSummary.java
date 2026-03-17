package br.com.xp.productoperations.flow.summary;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;", "Landroid/os/Parcelable;", "", "", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/util/List;)V", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getItems", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentSummary implements Parcelable {
    public static final Parcelable.Creator<InvestmentSummary> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private final List<List<String>> items;

    /* JADX WARN: Multi-variable type inference failed */
    public InvestmentSummary(List<? extends List<String>> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.items = list;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (!(p0 instanceof InvestmentSummary)) {
            return super.equals(p0);
        }
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        boolean zAreEqual = Intrinsics.areEqual(this.items, ((InvestmentSummary) p0).items);
        int i7 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 19 / 0;
        }
        return zAreEqual;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.items.hashCode();
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InvestmentSummary> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ InvestmentSummary[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 53;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            InvestmentSummary[] investmentSummaryArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = IsEnabledMessageCompanion + 15;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return investmentSummaryArrIsEnabledMessageCompanion;
        }

        private static InvestmentSummary[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 15;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            InvestmentSummary[] investmentSummaryArr = new InvestmentSummary[i];
            int i6 = i3 + 15;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return investmentSummaryArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ InvestmentSummary createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                IsEnabledMessage(parcel);
                throw null;
            }
            InvestmentSummary investmentSummaryIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = FlutterError + 125;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 31 / 0;
            }
            return investmentSummaryIsEnabledMessage;
        }

        private static InvestmentSummary IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                int i4 = IsEnabledMessageCompanion + 19;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    arrayList.add(parcel.createStringArrayList());
                    i3 += 90;
                } else {
                    arrayList.add(parcel.createStringArrayList());
                    i3++;
                }
            }
            InvestmentSummary investmentSummary = new InvestmentSummary(arrayList);
            int i5 = FlutterError + 65;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return investmentSummary;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<List<String>> list = this.items;
        p0.writeInt(list.size());
        Iterator<List<String>> it = list.iterator();
        while (it.hasNext()) {
            int i4 = ColorUtilsCompanion + 107;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            p0.writeStringList(it.next());
            int i6 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public final List<List<String>> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<List<String>> list = this.items;
        int i4 = i3 + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 19 / 0;
        }
        return 0;
    }

    static {
        int i = FlutterError + 77;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
