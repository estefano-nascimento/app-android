package br.com.xpinc.finance.navigations.model.payment;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/BilletAntifraudData;", "Landroid/os/Parcelable;", "", "productId", "", "identification", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/finance/navigations/model/payment/BilletAntifraudData;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getProductId", "Ljava/lang/String;", "getIdentification"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BilletAntifraudData implements Parcelable {
    public static final Parcelable.Creator<BilletAntifraudData> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String identification;
    private final int productId;

    public BilletAntifraudData(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.productId = i;
        this.identification = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.productId);
        dest.writeString(this.identification);
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.productId;
        String str = this.identification;
        StringBuilder sb = new StringBuilder("BilletAntifraudData(productId=");
        sb.append(i2);
        sb.append(", identification=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.productId;
        return i3 != 0 ? (i4 >> 3) >> this.identification.hashCode() : (i4 * 31) + this.identification.hashCode();
    }

    public final int getProductId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.productId;
        if (i3 != 0) {
            int i5 = 93 / 0;
        }
        return i4;
    }

    public final String getIdentification() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.identification;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 49;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!(other instanceof BilletAntifraudData)) {
            int i7 = i4 + 123;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        BilletAntifraudData billetAntifraudData = (BilletAntifraudData) other;
        if (this.productId == billetAntifraudData.productId) {
            return Intrinsics.areEqual(this.identification, billetAntifraudData.identification);
        }
        int i9 = i2 + 27;
        IsEnabledMessageCompanion = i9 % 128;
        return i9 % 2 == 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BilletAntifraudData> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BilletAntifraudData[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 53;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            BilletAntifraudData[] billetAntifraudDataArrColorUtils = ColorUtils(i);
            int i5 = FlutterError + 123;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 33 / 0;
            }
            return billetAntifraudDataArrColorUtils;
        }

        private static BilletAntifraudData[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            BilletAntifraudData[] billetAntifraudDataArr = new BilletAntifraudData[i];
            int i6 = i3 + 63;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return billetAntifraudDataArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BilletAntifraudData createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            BilletAntifraudData billetAntifraudDataFlutterError = FlutterError(parcel);
            int i4 = FlutterError + 101;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return billetAntifraudDataFlutterError;
        }

        private static BilletAntifraudData FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            BilletAntifraudData billetAntifraudData = new BilletAntifraudData(parcel.readInt(), parcel.readString());
            int i2 = FlutterError + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return billetAntifraudData;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final BilletAntifraudData copy(int productId, String identification) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(identification, "");
        BilletAntifraudData billetAntifraudData = new BilletAntifraudData(productId, identification);
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return billetAntifraudData;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.identification;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.productId;
        if (i3 == 0) {
            int i5 = 86 / 0;
        }
        return i4;
    }

    public static /* synthetic */ BilletAntifraudData copy$default(BilletAntifraudData billetAntifraudData, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = billetAntifraudData.productId;
        }
        if ((i2 & 2) != 0) {
            int i4 = ColorUtilsCompanion + 87;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            int i6 = i4 % 2;
            str = billetAntifraudData.identification;
            int i7 = i5 + 85;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        return billetAntifraudData.copy(i, str);
    }

    static {
        int i = FlutterError + 25;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 20 / 0;
        }
    }
}
