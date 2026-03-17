package br.com.xpinc.finance.navigations.model.pix.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixCurrentLimit;", "pixCurrentLimit", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitConsumed;", "consumed", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixRequestedLimit;", "requested", "<init>", "(Lbr/com/xpinc/finance/navigations/model/pix/model/PixCurrentLimit;Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitConsumed;Lbr/com/xpinc/finance/navigations/model/pix/model/PixRequestedLimit;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/pix/model/PixCurrentLimit;", "component2", "()Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitConsumed;", "component3", "()Lbr/com/xpinc/finance/navigations/model/pix/model/PixRequestedLimit;", "copy", "(Lbr/com/xpinc/finance/navigations/model/pix/model/PixCurrentLimit;Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitConsumed;Lbr/com/xpinc/finance/navigations/model/pix/model/PixRequestedLimit;)Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitDayTime;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixCurrentLimit;", "getPixCurrentLimit", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixLimitConsumed;", "getConsumed", "Lbr/com/xpinc/finance/navigations/model/pix/model/PixRequestedLimit;", "getRequested"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixLimitDayTime implements Parcelable {
    public static final Parcelable.Creator<PixLimitDayTime> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final PixLimitConsumed consumed;
    private final PixCurrentLimit pixCurrentLimit;
    private final PixRequestedLimit requested;

    public PixLimitDayTime(PixCurrentLimit pixCurrentLimit, PixLimitConsumed pixLimitConsumed, PixRequestedLimit pixRequestedLimit) {
        Intrinsics.checkNotNullParameter(pixCurrentLimit, "");
        this.pixCurrentLimit = pixCurrentLimit;
        this.consumed = pixLimitConsumed;
        this.requested = pixRequestedLimit;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixLimitDayTime(PixCurrentLimit pixCurrentLimit, PixLimitConsumed pixLimitConsumed, PixRequestedLimit pixRequestedLimit, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 71;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            pixLimitConsumed = null;
        }
        this(pixCurrentLimit, pixLimitConsumed, pixRequestedLimit);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        this.pixCurrentLimit.writeToParcel(dest, flags);
        PixLimitConsumed pixLimitConsumed = this.consumed;
        if (pixLimitConsumed == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            pixLimitConsumed.writeToParcel(dest, flags);
            int i2 = ColorUtils + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        PixRequestedLimit pixRequestedLimit = this.requested;
        if (pixRequestedLimit != null) {
            dest.writeInt(1);
            pixRequestedLimit.writeToParcel(dest, flags);
        } else {
            dest.writeInt(0);
            int i4 = IsEnabledMessageCompanion + 25;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        PixCurrentLimit pixCurrentLimit = this.pixCurrentLimit;
        PixLimitConsumed pixLimitConsumed = this.consumed;
        PixRequestedLimit pixRequestedLimit = this.requested;
        StringBuilder sb = new StringBuilder("PixLimitDayTime(pixCurrentLimit=");
        sb.append(pixCurrentLimit);
        sb.append(", consumed=");
        sb.append(pixLimitConsumed);
        sb.append(", requested=");
        sb.append(pixRequestedLimit);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026 A[PHI: r1 r3
      0x0026: PHI (r1v12 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r3v3 br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed) = 
      (r3v0 br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed)
      (r3v5 br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed)
     binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r1
      0x0024: PHI (r1v6 int) = (r1v5 int), (r1v14 int) binds: [B:8:0x0022, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.ColorUtils
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L1a
            br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit r1 = r6.pixCurrentLimit
            int r1 = r1.hashCode()
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed r3 = r6.consumed
            if (r3 != 0) goto L26
            goto L24
        L1a:
            br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit r1 = r6.pixCurrentLimit
            int r1 = r1.hashCode()
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed r3 = r6.consumed
            if (r3 != 0) goto L26
        L24:
            r3 = r2
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            br.com.xpinc.finance.navigations.model.pix.model.PixRequestedLimit r4 = r6.requested
            if (r4 == 0) goto L3b
            int r2 = r4.hashCode()
            int r4 = br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.ColorUtils
            int r4 = r4 + 33
            int r5 = r4 % 128
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
        L3b:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.hashCode():int");
    }

    public final PixRequestedLimit getRequested() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PixRequestedLimit pixRequestedLimit = this.requested;
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixRequestedLimit;
    }

    public final PixCurrentLimit getPixCurrentLimit() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixCurrentLimit pixCurrentLimit = this.pixCurrentLimit;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return pixCurrentLimit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PixLimitConsumed getConsumed() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixLimitConsumed pixLimitConsumed = this.consumed;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return pixLimitConsumed;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if ((!(r6 instanceof br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime)) == true) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r6 = (br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.pixCurrentLimit, r6.pixCurrentLimit)) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        r6 = br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.IsEnabledMessageCompanion + 63;
        br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.consumed, r6.consumed) == true) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.requested, r6.requested) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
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
            int r1 = br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.ColorUtils
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L16
            r1 = 74
            int r1 = r1 / r2
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime
            r1 = r1 ^ r3
            if (r1 == r3) goto L4c
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime r6 = (br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime) r6
            br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit r1 = r5.pixCurrentLimit
            br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit r4 = r6.pixCurrentLimit
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r1 = r1 ^ r3
            if (r1 == 0) goto L35
            int r6 = br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.IsEnabledMessageCompanion
            int r6 = r6 + 63
            int r1 = r6 % 128
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.ColorUtils = r1
            int r6 = r6 % r0
            return r2
        L35:
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed r0 = r5.consumed
            br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed r1 = r6.consumed
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == r3) goto L40
            return r2
        L40:
            br.com.xpinc.finance.navigations.model.pix.model.PixRequestedLimit r0 = r5.requested
            br.com.xpinc.finance.navigations.model.pix.model.PixRequestedLimit r6 = r6.requested
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L4b
            return r2
        L4b:
            return r3
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.equals(java.lang.Object):boolean");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PixLimitDayTime> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixLimitDayTime[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 57;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            PixLimitDayTime[] pixLimitDayTimeArrColorUtils = ColorUtils(i);
            if (i4 != 0) {
                int i5 = 39 / 0;
            }
            return pixLimitDayTimeArrColorUtils;
        }

        private static PixLimitDayTime[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 87;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            PixLimitDayTime[] pixLimitDayTimeArr = new PixLimitDayTime[i];
            int i6 = i4 + 51;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return pixLimitDayTimeArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PixLimitDayTime createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtilsCompanion(parcel);
            }
            ColorUtilsCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0042 A[PHI: r1
          0x0042: PHI (r1v9 br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit) = 
          (r1v6 br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit)
          (r1v12 br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit)
         binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[PHI: r1
          0x0034: PHI (r1v7 br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit) = 
          (r1v6 br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit)
          (r1v12 br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit)
         binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime ColorUtilsCompanion(android.os.Parcel r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.Creator.ColorUtilsCompanion
                r2 = 97
                int r1 = r1 + r2
                int r3 = r1 % 128
                br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.Creator.IsEnabledMessageCompanion = r3
                int r1 = r1 % r0
                java.lang.String r3 = ""
                r4 = 0
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                if (r1 != 0) goto L26
                android.os.Parcelable$Creator<br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit> r1 = br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit.CREATOR
                java.lang.Object r1 = r1.createFromParcel(r5)
                br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit r1 = (br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit) r1
                int r3 = r5.readInt()
                int r2 = r2 / 0
                if (r3 != 0) goto L42
                goto L34
            L26:
                android.os.Parcelable$Creator<br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit> r1 = br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit.CREATOR
                java.lang.Object r1 = r1.createFromParcel(r5)
                br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit r1 = (br.com.xpinc.finance.navigations.model.pix.model.PixCurrentLimit) r1
                int r2 = r5.readInt()
                if (r2 != 0) goto L42
            L34:
                int r2 = br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.Creator.ColorUtilsCompanion
                int r2 = r2 + 7
                int r3 = r2 % 128
                br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.Creator.IsEnabledMessageCompanion = r3
                int r2 = r2 % r0
                if (r2 == 0) goto L41
                r0 = r4
                goto L48
            L41:
                throw r4
            L42:
                android.os.Parcelable$Creator<br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed> r0 = br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed.CREATOR
                java.lang.Object r0 = r0.createFromParcel(r5)
            L48:
                br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed r0 = (br.com.xpinc.finance.navigations.model.pix.model.PixLimitConsumed) r0
                int r2 = r5.readInt()
                if (r2 != 0) goto L51
                goto L57
            L51:
                android.os.Parcelable$Creator<br.com.xpinc.finance.navigations.model.pix.model.PixRequestedLimit> r2 = br.com.xpinc.finance.navigations.model.pix.model.PixRequestedLimit.CREATOR
                java.lang.Object r4 = r2.createFromParcel(r5)
            L57:
                br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime r5 = new br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime
                br.com.xpinc.finance.navigations.model.pix.model.PixRequestedLimit r4 = (br.com.xpinc.finance.navigations.model.pix.model.PixRequestedLimit) r4
                r5.<init>(r1, r0, r4)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime.Creator.ColorUtilsCompanion(android.os.Parcel):br.com.xpinc.finance.navigations.model.pix.model.PixLimitDayTime");
        }
    }

    public final PixLimitDayTime copy(PixCurrentLimit pixCurrentLimit, PixLimitConsumed consumed, PixRequestedLimit requested) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixCurrentLimit, "");
        PixLimitDayTime pixLimitDayTime = new PixLimitDayTime(pixCurrentLimit, consumed, requested);
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixLimitDayTime;
    }

    public final PixRequestedLimit component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PixRequestedLimit pixRequestedLimit = this.requested;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixRequestedLimit;
    }

    public final PixLimitConsumed component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixLimitConsumed pixLimitConsumed = this.consumed;
        int i4 = i3 + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
        return pixLimitConsumed;
    }

    public final PixCurrentLimit component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixCurrentLimit pixCurrentLimit = this.pixCurrentLimit;
        int i5 = i2 + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 0 / 0;
        }
        return pixCurrentLimit;
    }

    public static /* synthetic */ PixLimitDayTime copy$default(PixLimitDayTime pixLimitDayTime, PixCurrentLimit pixCurrentLimit, PixLimitConsumed pixLimitConsumed, PixRequestedLimit pixRequestedLimit, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 75;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            pixCurrentLimit = pixLimitDayTime.pixCurrentLimit;
        }
        if ((i & 2) != 0) {
            pixLimitConsumed = pixLimitDayTime.consumed;
        }
        if ((i & 4) != 0) {
            pixRequestedLimit = pixLimitDayTime.requested;
            int i5 = IsEnabledMessageCompanion + 45;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        PixLimitDayTime pixLimitDayTimeCopy = pixLimitDayTime.copy(pixCurrentLimit, pixLimitConsumed, pixRequestedLimit);
        int i7 = IsEnabledMessageCompanion + 79;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return pixLimitDayTimeCopy;
    }

    static {
        int i = FlutterError + 121;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 2 / 0;
        }
    }
}
