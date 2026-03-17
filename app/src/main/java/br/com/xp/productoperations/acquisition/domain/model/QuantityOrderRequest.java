package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0016\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001d"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/QuantityOrderRequest;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderRequest;", "", FirebaseAnalytics.Param.QUANTITY, "newQuantity", "", "generalAgreementSigned", "assetAgreementSigned", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Integer;", "getQuantity", "()Ljava/lang/Integer;", "setQuantity", "(Ljava/lang/Integer;)V", "getNewQuantity", "setNewQuantity", "Ljava/lang/Boolean;", "getGeneralAgreementSigned", "()Ljava/lang/Boolean;", "setGeneralAgreementSigned", "(Ljava/lang/Boolean;)V", "getAssetAgreementSigned", "setAssetAgreementSigned"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class QuantityOrderRequest extends OrderRequest {
    public static final Parcelable.Creator<QuantityOrderRequest> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private Boolean assetAgreementSigned;
    private Boolean generalAgreementSigned;
    private Integer newQuantity;
    private Integer quantity;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuantityOrderRequest(Integer num, Integer num2, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        num = (i & 1) != 0 ? null : num;
        if ((i & 2) != 0) {
            int i2 = 2 % 2;
            num2 = null;
        }
        if ((i & 4) != 0) {
            int i3 = FlutterError + 17;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
            bool = null;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 21;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            bool2 = null;
        }
        this(num, num2, bool, bool2);
    }

    public QuantityOrderRequest(Integer num, Integer num2, Boolean bool, Boolean bool2) {
        super(null, null, null, null, 15, null);
        this.quantity = num;
        this.newQuantity = num2;
        this.generalAgreementSigned = bool;
        this.assetAgreementSigned = bool2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e A[PHI: r0
      0x002e: PHI (r0v21 java.lang.Integer) = (r0v4 java.lang.Integer), (r0v23 java.lang.Integer) binds: [B:8:0x001f, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void writeToParcel(android.os.Parcel r5, int r6) {
        /*
            r4 = this;
            r6 = 2
            int r0 = r6 % r6
            int r0 = br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.ColorUtilsCompanion
            int r0 = r0 + 27
            int r1 = r0 % 128
            br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.FlutterError = r1
            int r0 = r0 % r6
            java.lang.String r1 = ""
            r2 = 0
            r3 = 1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            if (r0 != 0) goto L1d
            java.lang.Integer r0 = r4.quantity
            r1 = 94
            int r1 = r1 / r2
            if (r0 != 0) goto L2e
            goto L21
        L1d:
            java.lang.Integer r0 = r4.quantity
            if (r0 != 0) goto L2e
        L21:
            int r0 = br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.FlutterError
            int r0 = r0 + 77
            int r1 = r0 % 128
            br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.ColorUtilsCompanion = r1
            int r0 = r0 % r6
            r5.writeInt(r2)
            goto L38
        L2e:
            r5.writeInt(r3)
            int r0 = r0.intValue()
            r5.writeInt(r0)
        L38:
            java.lang.Integer r0 = r4.newQuantity
            if (r0 != 0) goto L4f
            int r0 = br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.FlutterError
            int r0 = r0 + 57
            int r1 = r0 % 128
            br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.ColorUtilsCompanion = r1
            int r0 = r0 % r6
            if (r0 == 0) goto L4b
            r5.writeInt(r3)
            goto L59
        L4b:
            r5.writeInt(r2)
            goto L59
        L4f:
            r5.writeInt(r3)
            int r0 = r0.intValue()
            r5.writeInt(r0)
        L59:
            java.lang.Boolean r0 = r4.generalAgreementSigned
            if (r0 != 0) goto L61
            r5.writeInt(r2)
            goto L6b
        L61:
            r5.writeInt(r3)
            boolean r0 = r0.booleanValue()
            r5.writeInt(r0)
        L6b:
            java.lang.Boolean r0 = r4.assetAgreementSigned
            if (r0 != 0) goto L7c
            int r0 = br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.FlutterError
            int r0 = r0 + 101
            int r1 = r0 % 128
            br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.ColorUtilsCompanion = r1
            int r0 = r0 % r6
            r5.writeInt(r2)
            return
        L7c:
            r5.writeInt(r3)
            boolean r0 = r0.booleanValue()
            r5.writeInt(r0)
            int r5 = br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.FlutterError
            int r5 = r5 + 71
            int r0 = r5 % 128
            br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.ColorUtilsCompanion = r0
            int r5 = r5 % r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.writeToParcel(android.os.Parcel, int):void");
    }

    public final void setQuantity(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.quantity = num;
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 91 / 0;
        }
    }

    public final void setNewQuantity(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.newQuantity = num;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setGeneralAgreementSigned(Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.generalAgreementSigned = bool;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAssetAgreementSigned(Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.assetAgreementSigned = bool;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
    }

    public final Integer getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.quantity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuantityOrderRequest> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ QuantityOrderRequest[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            QuantityOrderRequest[] quantityOrderRequestArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtilsCompanion + 17;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return quantityOrderRequestArrIsEnabledMessageCompanion;
            }
            throw null;
        }

        private static QuantityOrderRequest[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 69;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            QuantityOrderRequest[] quantityOrderRequestArr = new QuantityOrderRequest[i];
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 67;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return quantityOrderRequestArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ QuantityOrderRequest createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            QuantityOrderRequest quantityOrderRequestIsEnabledMessage = IsEnabledMessage(parcel);
            if (i3 != 0) {
                int i4 = 12 / 0;
            }
            return quantityOrderRequestIsEnabledMessage;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest IsEnabledMessage(android.os.Parcel r8) {
            /*
                r0 = 2
                int r1 = r0 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
                int r1 = r8.readInt()
                r2 = 0
                if (r1 != 0) goto L11
                r1 = r2
                goto L19
            L11:
                int r1 = r8.readInt()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            L19:
                int r3 = r8.readInt()
                if (r3 != 0) goto L21
                r3 = r2
                goto L29
            L21:
                int r3 = r8.readInt()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            L29:
                int r4 = r8.readInt()
                r5 = 1
                r6 = 0
                if (r4 != 0) goto L3c
                int r4 = br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.Creator.IsEnabledMessage
                int r4 = r4 + 39
                int r7 = r4 % 128
                br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.Creator.ColorUtilsCompanion = r7
                int r4 = r4 % r0
                r4 = r2
                goto L49
            L3c:
                int r4 = r8.readInt()
                if (r4 == 0) goto L44
                r4 = r5
                goto L45
            L44:
                r4 = r6
            L45:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            L49:
                int r7 = r8.readInt()
                if (r7 != 0) goto L50
                goto L66
            L50:
                int r8 = r8.readInt()
                if (r8 == 0) goto L61
                int r8 = br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.Creator.IsEnabledMessage
                int r8 = r8 + 5
                int r2 = r8 % 128
                br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.Creator.ColorUtilsCompanion = r2
                int r8 = r8 % r0
                if (r8 == 0) goto L62
            L61:
                r5 = r6
            L62:
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r5)
            L66:
                br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest r8 = new br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest
                r8.<init>(r1, r3, r4, r2)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest.Creator.IsEnabledMessage(android.os.Parcel):br.com.xp.productoperations.acquisition.domain.model.QuantityOrderRequest");
        }
    }

    public final Integer getNewQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.newQuantity;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final Boolean getGeneralAgreementSigned() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.generalAgreementSigned;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return bool;
    }

    public final Boolean getAssetAgreementSigned() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.assetAgreementSigned;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.domain.model.OrderRequest, android.os.Parcelable
    public int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public QuantityOrderRequest() {
        this(null, null, null, null, 15, null);
    }

    static {
        int i = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
