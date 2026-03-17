package br.com.xpinc.antifraud;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/antifraud/MFAResultStatus;", "status", "<init>", "(Lbr/com/xpinc/antifraud/MFAResultStatus;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/antifraud/MFAResultStatus;", "getStatus", "()Lbr/com/xpinc/antifraud/MFAResultStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MFAEnrollmentResult implements Parcelable {
    public static final Parcelable.Creator<MFAEnrollmentResult> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final MFAResultStatus status;

    public MFAEnrollmentResult(MFAResultStatus mFAResultStatus) {
        Intrinsics.checkNotNullParameter(mFAResultStatus, "");
        this.status = mFAResultStatus;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeParcelable(this.status, p1);
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MFAEnrollmentResult> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MFAEnrollmentResult[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            MFAEnrollmentResult[] mFAEnrollmentResultArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = IsEnabledMessage + 45;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return mFAEnrollmentResultArrIsEnabledMessageCompanion;
        }

        private static MFAEnrollmentResult[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 47;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            MFAEnrollmentResult[] mFAEnrollmentResultArr = new MFAEnrollmentResult[i];
            int i6 = i3 + 97;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return mFAEnrollmentResultArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ MFAEnrollmentResult createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            MFAEnrollmentResult mFAEnrollmentResultColorUtils = ColorUtils(parcel);
            if (i3 == 0) {
                int i4 = 54 / 0;
            }
            int i5 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return mFAEnrollmentResultColorUtils;
        }

        private static MFAEnrollmentResult ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            MFAEnrollmentResult mFAEnrollmentResult = new MFAEnrollmentResult((MFAResultStatus) parcel.readParcelable(MFAEnrollmentResult.class.getClassLoader()));
            int i2 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return mFAEnrollmentResult;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        MFAResultStatus mFAResultStatus = this.status;
        StringBuilder sb = new StringBuilder("MFAEnrollmentResult(status=");
        sb.append(mFAResultStatus);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.status.hashCode();
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final MFAResultStatus getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        MFAResultStatus mFAResultStatus = this.status;
        int i5 = i2 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return mFAResultStatus;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.antifraud.MFAEnrollmentResult) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r2 = r2 + 73;
        br.com.xpinc.antifraud.MFAEnrollmentResult.ColorUtilsCompanion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r2 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.status, ((br.com.xpinc.antifraud.MFAEnrollmentResult) r6).status) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r6 = br.com.xpinc.antifraud.MFAEnrollmentResult.IsEnabledMessageCompanion + 51;
        br.com.xpinc.antifraud.MFAEnrollmentResult.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 19;
        br.com.xpinc.antifraud.MFAEnrollmentResult.ColorUtilsCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.antifraud.MFAEnrollmentResult.ColorUtilsCompanion
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.antifraud.MFAEnrollmentResult.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 18
            int r1 = r1 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r2 = r2 + 19
            int r6 = r2 % 128
            br.com.xpinc.antifraud.MFAEnrollmentResult.ColorUtilsCompanion = r6
            int r2 = r2 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.antifraud.MFAEnrollmentResult
            if (r1 != 0) goto L33
            int r2 = r2 + 73
            int r6 = r2 % 128
            br.com.xpinc.antifraud.MFAEnrollmentResult.ColorUtilsCompanion = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L2e
            return r4
        L2e:
            r6 = 0
            r6.hashCode()
            throw r6
        L33:
            br.com.xpinc.antifraud.MFAEnrollmentResult r6 = (br.com.xpinc.antifraud.MFAEnrollmentResult) r6
            br.com.xpinc.antifraud.MFAResultStatus r1 = r5.status
            br.com.xpinc.antifraud.MFAResultStatus r6 = r6.status
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L49
            int r6 = br.com.xpinc.antifraud.MFAEnrollmentResult.IsEnabledMessageCompanion
            int r6 = r6 + 51
            int r1 = r6 % 128
            br.com.xpinc.antifraud.MFAEnrollmentResult.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r4
        L49:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.MFAEnrollmentResult.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    static {
        int i = IsEnabledMessage + 31;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
