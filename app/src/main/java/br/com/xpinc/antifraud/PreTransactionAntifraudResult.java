package br.com.xpinc.antifraud;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/PreTransactionAntifraudResult;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/antifraud/PreTransactionStatus;", "status", "<init>", "(Lbr/com/xpinc/antifraud/PreTransactionStatus;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/antifraud/PreTransactionStatus;", "getStatus", "()Lbr/com/xpinc/antifraud/PreTransactionStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreTransactionAntifraudResult implements Parcelable {
    public static final Parcelable.Creator<PreTransactionAntifraudResult> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final PreTransactionStatus status;

    public PreTransactionAntifraudResult(PreTransactionStatus preTransactionStatus) {
        Intrinsics.checkNotNullParameter(preTransactionStatus, "");
        this.status = preTransactionStatus;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PreTransactionStatus preTransactionStatus = this.status;
        if (i3 != 0) {
            p0.writeString(preTransactionStatus.name());
            return;
        }
        p0.writeString(preTransactionStatus.name());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PreTransactionAntifraudResult> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PreTransactionAntifraudResult[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 101;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            PreTransactionAntifraudResult[] preTransactionAntifraudResultArrColorUtils = ColorUtils(i);
            int i5 = IsEnabledMessageCompanion + 65;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return preTransactionAntifraudResultArrColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static PreTransactionAntifraudResult[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 27;
            int i4 = i3 % 128;
            ColorUtils = i4;
            PreTransactionAntifraudResult[] preTransactionAntifraudResultArr = new PreTransactionAntifraudResult[i];
            if (i3 % 2 == 0) {
                int i5 = 73 / 0;
            }
            int i6 = i4 + 99;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return preTransactionAntifraudResultArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PreTransactionAntifraudResult createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PreTransactionAntifraudResult preTransactionAntifraudResultColorUtils = ColorUtils(parcel);
            int i4 = ColorUtils + 81;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return preTransactionAntifraudResultColorUtils;
        }

        private static PreTransactionAntifraudResult ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            PreTransactionAntifraudResult preTransactionAntifraudResult = new PreTransactionAntifraudResult(PreTransactionStatus.valueOf(parcel.readString()));
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return preTransactionAntifraudResult;
            }
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        PreTransactionStatus preTransactionStatus = this.status;
        StringBuilder sb = new StringBuilder("PreTransactionAntifraudResult(status=");
        sb.append(preTransactionStatus);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.status.hashCode();
        int i4 = IsEnabledMessage + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PreTransactionStatus getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.status;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r7 instanceof br.com.xpinc.antifraud.PreTransactionAntifraudResult) == true) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r3 = r3 + 47;
        br.com.xpinc.antifraud.PreTransactionAntifraudResult.FlutterError = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if ((r3 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r6.status == ((br.com.xpinc.antifraud.PreTransactionAntifraudResult) r7).status) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        r1 = r1 + 5;
        br.com.xpinc.antifraud.PreTransactionAntifraudResult.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if ((r1 % 2) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.antifraud.PreTransactionAntifraudResult.FlutterError
            int r2 = r1 + 79
            int r3 = r2 % 128
            br.com.xpinc.antifraud.PreTransactionAntifraudResult.IsEnabledMessage = r3
            int r2 = r2 % r0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L16
            r2 = 40
            int r2 = r2 / r4
            if (r6 != r7) goto L19
            goto L18
        L16:
            if (r6 != r7) goto L19
        L18:
            return r5
        L19:
            boolean r2 = r7 instanceof br.com.xpinc.antifraud.PreTransactionAntifraudResult
            if (r2 == r5) goto L28
            int r3 = r3 + 47
            int r7 = r3 % 128
            br.com.xpinc.antifraud.PreTransactionAntifraudResult.FlutterError = r7
            int r3 = r3 % r0
            if (r3 != 0) goto L27
            return r5
        L27:
            return r4
        L28:
            br.com.xpinc.antifraud.PreTransactionAntifraudResult r7 = (br.com.xpinc.antifraud.PreTransactionAntifraudResult) r7
            br.com.xpinc.antifraud.PreTransactionStatus r2 = r6.status
            br.com.xpinc.antifraud.PreTransactionStatus r7 = r7.status
            if (r2 == r7) goto L3b
            int r1 = r1 + 5
            int r7 = r1 % 128
            br.com.xpinc.antifraud.PreTransactionAntifraudResult.IsEnabledMessage = r7
            int r1 = r1 % r0
            if (r1 == 0) goto L3a
            r4 = r5
        L3a:
            return r4
        L3b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.PreTransactionAntifraudResult.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 97;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
