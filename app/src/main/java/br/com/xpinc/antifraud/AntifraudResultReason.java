package br.com.xpinc.antifraud;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.antifraud.domain.models.BiometryState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudResultReason;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "facialBiometricRegisterReason", "", "throwable", "<init>", "(Lbr/com/xpinc/antifraud/domain/models/BiometryState;Ljava/lang/Throwable;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "getFacialBiometricRegisterReason", "()Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudResultReason implements Parcelable {
    public static final Parcelable.Creator<AntifraudResultReason> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final BiometryState facialBiometricRegisterReason;
    private final Throwable throwable;

    public AntifraudResultReason(BiometryState biometryState, Throwable th) {
        this.facialBiometricRegisterReason = biometryState;
        this.throwable = th;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudResultReason(BiometryState biometryState, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 29;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 83 / 0;
            }
            int i4 = 2 % 2;
            biometryState = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 121;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i6 = 2 % 2;
            th = null;
        }
        this(biometryState, th);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeParcelable(this.facialBiometricRegisterReason, p1);
        p0.writeSerializable(this.throwable);
        int i4 = ColorUtilsCompanion + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        BiometryState biometryState = this.facialBiometricRegisterReason;
        Throwable th = this.throwable;
        StringBuilder sb = new StringBuilder("AntifraudResultReason(facialBiometricRegisterReason=");
        sb.append(biometryState);
        sb.append(", throwable=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        BiometryState biometryState = this.facialBiometricRegisterReason;
        int iHashCode2 = 0;
        if (biometryState == null) {
            iHashCode = 0;
        } else {
            iHashCode = biometryState.hashCode();
            int i2 = ColorUtils + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        Throwable th = this.throwable;
        if (th != null) {
            int i4 = ColorUtils + 103;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int iHashCode3 = th.hashCode();
                int i5 = 87 / 0;
                iHashCode2 = iHashCode3;
            } else {
                iHashCode2 = th.hashCode();
            }
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AntifraudResultReason> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AntifraudResultReason[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            AntifraudResultReason[] antifraudResultReasonArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return antifraudResultReasonArrColorUtilsCompanion;
        }

        private static AntifraudResultReason[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 43;
            ColorUtilsCompanion = i4 % 128;
            AntifraudResultReason[] antifraudResultReasonArr = new AntifraudResultReason[i];
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = i3 + 89;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return antifraudResultReasonArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AntifraudResultReason createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AntifraudResultReason antifraudResultReasonIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            if (i3 != 0) {
                int i4 = 7 / 0;
            }
            return antifraudResultReasonIsEnabledMessageCompanion;
        }

        private static AntifraudResultReason IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            AntifraudResultReason antifraudResultReason = new AntifraudResultReason((BiometryState) parcel.readParcelable(AntifraudResultReason.class.getClassLoader()), (Throwable) parcel.readSerializable());
            int i2 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return antifraudResultReason;
            }
            throw null;
        }
    }

    public final Throwable getThrowable() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Throwable th = this.throwable;
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 93 / 0;
        }
        return th;
    }

    public final BiometryState getFacialBiometricRegisterReason() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        BiometryState biometryState = this.facialBiometricRegisterReason;
        int i4 = i2 + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return biometryState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xpinc.antifraud.AntifraudResultReason) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r3 = r3 + 13;
        br.com.xpinc.antifraud.AntifraudResultReason.ColorUtilsCompanion = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r7 = (br.com.xpinc.antifraud.AntifraudResultReason) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.facialBiometricRegisterReason, r7.facialBiometricRegisterReason) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.throwable, r7.throwable) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        r7 = br.com.xpinc.antifraud.AntifraudResultReason.ColorUtilsCompanion + 125;
        br.com.xpinc.antifraud.AntifraudResultReason.ColorUtils = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if ((r7 % 2) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 121;
        br.com.xpinc.antifraud.AntifraudResultReason.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xpinc.antifraud.AntifraudResultReason.ColorUtilsCompanion
            int r2 = r1 + 75
            int r3 = r2 % 128
            br.com.xpinc.antifraud.AntifraudResultReason.ColorUtils = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 27
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r1 = r1 + 121
            int r7 = r1 % 128
            br.com.xpinc.antifraud.AntifraudResultReason.ColorUtils = r7
            int r1 = r1 % r0
            return r4
        L20:
            boolean r1 = r7 instanceof br.com.xpinc.antifraud.AntifraudResultReason
            if (r1 != 0) goto L2c
            int r3 = r3 + 13
            int r7 = r3 % 128
            br.com.xpinc.antifraud.AntifraudResultReason.ColorUtilsCompanion = r7
            int r3 = r3 % r0
            return r5
        L2c:
            br.com.xpinc.antifraud.AntifraudResultReason r7 = (br.com.xpinc.antifraud.AntifraudResultReason) r7
            br.com.xpinc.antifraud.domain.models.BiometryState r1 = r6.facialBiometricRegisterReason
            br.com.xpinc.antifraud.domain.models.BiometryState r2 = r7.facialBiometricRegisterReason
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L39
            return r5
        L39:
            java.lang.Throwable r1 = r6.throwable
            java.lang.Throwable r7 = r7.throwable
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r7 != 0) goto L50
            int r7 = br.com.xpinc.antifraud.AntifraudResultReason.ColorUtilsCompanion
            int r7 = r7 + 125
            int r1 = r7 % 128
            br.com.xpinc.antifraud.AntifraudResultReason.ColorUtils = r1
            int r7 = r7 % r0
            if (r7 != 0) goto L4f
            return r4
        L4f:
            return r5
        L50:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.AntifraudResultReason.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2 != 0 ? 1 : 0;
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public AntifraudResultReason() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    static {
        int i = FlutterError + 37;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
