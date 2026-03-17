package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J>\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010&R\"\u0010\u0006\u001a\u00020\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010*R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010+\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010."}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;", "Landroid/os/Parcelable;", "", "initialDateOperation", "", "codeBond", "", "assetValue", FirebaseAnalytics.Param.QUANTITY, "<init>", "(Ljava/lang/String;ILjava/lang/Double;Ljava/lang/Double;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Ljava/lang/Double;", "component4", "copy", "(Ljava/lang/String;ILjava/lang/Double;Ljava/lang/Double;)Lbr/com/xp/productoperations/acquisition/domain/model/TreasuryOrderRequest;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getInitialDateOperation", "setInitialDateOperation", "(Ljava/lang/String;)V", "I", "getCodeBond", "setCodeBond", "(I)V", "Ljava/lang/Double;", "getAssetValue", "setAssetValue", "(Ljava/lang/Double;)V", "getQuantity", "setQuantity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TreasuryOrderRequest extends OrderRequest implements Parcelable {
    public static final Parcelable.Creator<TreasuryOrderRequest> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private Double assetValue;
    private int codeBond;
    private String initialDateOperation;
    private Double quantity;

    public TreasuryOrderRequest(String str, int i, Double d, Double d2) {
        super(null, null, null, null, 15, null);
        this.initialDateOperation = str;
        this.codeBond = i;
        this.assetValue = d;
        this.quantity = d2;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeString(this.initialDateOperation);
            dest.writeInt(this.codeBond);
            throw null;
        }
        dest.writeString(this.initialDateOperation);
        dest.writeInt(this.codeBond);
        Double d = this.assetValue;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.quantity;
        if (d2 != null) {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        } else {
            int i4 = IsEnabledMessage + 45;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            dest.writeInt(0);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.initialDateOperation;
        int i2 = this.codeBond;
        Double d = this.assetValue;
        Double d2 = this.quantity;
        StringBuilder sb = new StringBuilder("TreasuryOrderRequest(initialDateOperation=");
        sb.append(str);
        sb.append(", codeBond=");
        sb.append(i2);
        sb.append(", assetValue=");
        sb.append(d);
        sb.append(", quantity=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setQuantity(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.quantity = d;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 57 / 0;
        }
    }

    public final void setInitialDateOperation(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.initialDateOperation = str;
        if (i4 == 0) {
            int i5 = 45 / 0;
        }
        int i6 = i2 + 83;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void setCodeBond(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 17;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        this.codeBond = i;
        int i6 = i4 + 101;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 77 / 0;
        }
    }

    public final void setAssetValue(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.assetValue = d;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.initialDateOperation;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        int i2 = this.codeBond;
        Double d = this.assetValue;
        if (d == null) {
            int i3 = IsEnabledMessage + 125;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = d.hashCode();
        }
        Double d2 = this.quantity;
        if (d2 != null) {
            int i5 = ColorUtils + 61;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 28 / 0;
                iHashCode2 = d2.hashCode();
            } else {
                iHashCode2 = d2.hashCode();
            }
        }
        int i7 = (((((iHashCode3 * 31) + i2) * 31) + iHashCode) * 31) + iHashCode2;
        int i8 = IsEnabledMessage + 21;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            return i7;
        }
        throw null;
    }

    public final Double getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.quantity;
        int i5 = i2 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getInitialDateOperation() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.initialDateOperation;
            int i4 = 22 / 0;
        } else {
            str = this.initialDateOperation;
        }
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getCodeBond() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.codeBond;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double getAssetValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.assetValue;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 45 / 0;
        }
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TreasuryOrderRequest)) {
            return false;
        }
        TreasuryOrderRequest treasuryOrderRequest = (TreasuryOrderRequest) other;
        if (!Intrinsics.areEqual(this.initialDateOperation, treasuryOrderRequest.initialDateOperation)) {
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        if (this.codeBond != treasuryOrderRequest.codeBond) {
            return false;
        }
        if (Intrinsics.areEqual((Object) this.assetValue, (Object) treasuryOrderRequest.assetValue)) {
            return Intrinsics.areEqual((Object) this.quantity, (Object) treasuryOrderRequest.quantity);
        }
        int i3 = ColorUtils;
        int i4 = i3 + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 1;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TreasuryOrderRequest copy(String initialDateOperation, int codeBond, Double assetValue, Double quantity) {
        int i = 2 % 2;
        TreasuryOrderRequest treasuryOrderRequest = new TreasuryOrderRequest(initialDateOperation, codeBond, assetValue, quantity);
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return treasuryOrderRequest;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TreasuryOrderRequest> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TreasuryOrderRequest[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            TreasuryOrderRequest[] treasuryOrderRequestArrColorUtils = ColorUtils(i);
            if (i4 == 0) {
                int i5 = 28 / 0;
            }
            int i6 = FlutterError + 19;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return treasuryOrderRequestArrColorUtils;
        }

        private static TreasuryOrderRequest[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 27;
            FlutterError = i3 % 128;
            TreasuryOrderRequest[] treasuryOrderRequestArr = new TreasuryOrderRequest[i];
            if (i3 % 2 != 0) {
                return treasuryOrderRequestArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TreasuryOrderRequest createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                FlutterError(parcel);
                throw null;
            }
            TreasuryOrderRequest treasuryOrderRequestFlutterError = FlutterError(parcel);
            int i3 = IsEnabledMessage + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return treasuryOrderRequestFlutterError;
        }

        private static TreasuryOrderRequest FlutterError(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            int i4 = parcel.readInt();
            Double dValueOf = null;
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                int i5 = FlutterError + 79;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            return new TreasuryOrderRequest(string, i4, dValueOf2, dValueOf);
        }
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.quantity;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.assetValue;
        int i5 = i2 + 69;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.codeBond;
        if (i3 == 0) {
            int i5 = 11 / 0;
        }
        return i4;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.initialDateOperation;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ TreasuryOrderRequest copy$default(TreasuryOrderRequest treasuryOrderRequest, String str, int i, Double d, Double d2, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessage + 123;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str = treasuryOrderRequest.initialDateOperation;
        }
        if ((i2 & 2) != 0) {
            int i6 = IsEnabledMessage + 33;
            int i7 = i6 % 128;
            ColorUtils = i7;
            if (i6 % 2 != 0) {
                int i8 = treasuryOrderRequest.codeBond;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            i = treasuryOrderRequest.codeBond;
            int i9 = i7 + 123;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 4 / 4;
            }
        }
        if ((i2 & 4) != 0) {
            d = treasuryOrderRequest.assetValue;
        }
        if ((i2 & 8) != 0) {
            d2 = treasuryOrderRequest.quantity;
        }
        return treasuryOrderRequest.copy(str, i, d, d2);
    }

    static {
        int i = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 6 / 0;
        }
    }
}
