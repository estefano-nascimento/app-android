package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u000f"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/MaxRedemptionAmountAvailable;", "Landroid/os/Parcelable;", "", "amount", "", "message", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "informative", "<init>", "(DLjava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;)V", "component1", "()D", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "copy", "(DLjava/lang/String;Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;)Lbr/com/xp/productoperations/acquisition/domain/model/MaxRedemptionAmountAvailable;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "D", "getAmount", "Ljava/lang/String;", "getMessage", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "getInformative"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MaxRedemptionAmountAvailable implements Parcelable {
    public static final Parcelable.Creator<MaxRedemptionAmountAvailable> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final double amount;
    private final RedemptionInformative informative;
    private final String message;

    public MaxRedemptionAmountAvailable(double d, String str, RedemptionInformative redemptionInformative) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(redemptionInformative, "");
        this.amount = d;
        this.message = str;
        this.informative = redemptionInformative;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeDouble(this.amount);
        dest.writeString(this.message);
        this.informative.writeToParcel(dest, flags);
        int i4 = ColorUtils + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.amount;
        String str = this.message;
        RedemptionInformative redemptionInformative = this.informative;
        StringBuilder sb = new StringBuilder("MaxRedemptionAmountAvailable(amount=");
        sb.append(d);
        sb.append(", message=");
        sb.append(str);
        sb.append(", informative=");
        sb.append(redemptionInformative);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iM;
        RedemptionInformative redemptionInformative;
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            iM = ((ResponseStatus$$ExternalSyntheticBackport0.m(this.amount) >>> 16) >> this.message.hashCode()) * 13;
            redemptionInformative = this.informative;
        } else {
            iM = ((ResponseStatus$$ExternalSyntheticBackport0.m(this.amount) * 31) + this.message.hashCode()) * 31;
            redemptionInformative = this.informative;
        }
        int iHashCode = iM + redemptionInformative.hashCode();
        int i3 = IsEnabledMessage + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final RedemptionInformative getInformative() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        RedemptionInformative redemptionInformative = this.informative;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return redemptionInformative;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.amount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r8 instanceof br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r1 = r1 + 71;
        br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable.IsEnabledMessage = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        r8 = (br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable) r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        if (java.lang.Double.compare(r7.amount, r8.amount) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.message, r8.message) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7.informative, r8.informative) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable.ColorUtils
            int r2 = r1 + 53
            int r3 = r2 % 128
            br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L15
            r2 = 2
            int r2 = r2 / r4
            if (r7 != r8) goto L18
            goto L17
        L15:
            if (r7 != r8) goto L18
        L17:
            return r3
        L18:
            boolean r2 = r8 instanceof br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable
            if (r2 != 0) goto L24
            int r1 = r1 + 71
            int r8 = r1 % 128
            br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable.IsEnabledMessage = r8
            int r1 = r1 % r0
            return r4
        L24:
            br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable r8 = (br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable) r8
            double r0 = r7.amount
            double r5 = r8.amount
            int r0 = java.lang.Double.compare(r0, r5)
            if (r0 == 0) goto L31
            return r4
        L31:
            java.lang.String r0 = r7.message
            java.lang.String r1 = r8.message
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L3c
            return r4
        L3c:
            br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative r0 = r7.informative
            br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative r8 = r8.informative
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r8 != 0) goto L47
            return r4
        L47:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        return 1 ^ (i2 % 2 == 0 ? 0 : 1);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MaxRedemptionAmountAvailable> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MaxRedemptionAmountAvailable[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            MaxRedemptionAmountAvailable[] maxRedemptionAmountAvailableArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = FlutterError + 107;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return maxRedemptionAmountAvailableArrIsEnabledMessage;
            }
            throw null;
        }

        private static MaxRedemptionAmountAvailable[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 49;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            MaxRedemptionAmountAvailable[] maxRedemptionAmountAvailableArr = new MaxRedemptionAmountAvailable[i];
            int i6 = i4 + 45;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return maxRedemptionAmountAvailableArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MaxRedemptionAmountAvailable createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            MaxRedemptionAmountAvailable maxRedemptionAmountAvailableIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = FlutterError + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return maxRedemptionAmountAvailableIsEnabledMessage;
        }

        private static MaxRedemptionAmountAvailable IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            MaxRedemptionAmountAvailable maxRedemptionAmountAvailable = new MaxRedemptionAmountAvailable(parcel.readDouble(), parcel.readString(), RedemptionInformative.CREATOR.createFromParcel(parcel));
            int i2 = IsEnabledMessage + 99;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 54 / 0;
            }
            return maxRedemptionAmountAvailable;
        }
    }

    public final MaxRedemptionAmountAvailable copy(double amount, String message, RedemptionInformative informative) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(informative, "");
        MaxRedemptionAmountAvailable maxRedemptionAmountAvailable = new MaxRedemptionAmountAvailable(amount, message, informative);
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return maxRedemptionAmountAvailable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final RedemptionInformative component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        RedemptionInformative redemptionInformative = this.informative;
        int i4 = i3 + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return redemptionInformative;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.message;
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
        return str;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ MaxRedemptionAmountAvailable copy$default(MaxRedemptionAmountAvailable maxRedemptionAmountAvailable, double d, String str, RedemptionInformative redemptionInformative, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 17;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            d = maxRedemptionAmountAvailable.amount;
        }
        if ((i & 2) != 0) {
            str = maxRedemptionAmountAvailable.message;
        }
        if ((i & 4) != 0) {
            int i6 = i4 + 35;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            redemptionInformative = maxRedemptionAmountAvailable.informative;
        }
        return maxRedemptionAmountAvailable.copy(d, str, redemptionInformative);
    }

    static {
        int i = IsEnabledMessageCompanion + 85;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
