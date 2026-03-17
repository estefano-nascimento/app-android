package br.com.xpinc.mobile.facialbiometrics.shared.rx;

import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "", "Lio/reactivex/Scheduler;", "p0", "p1", "p2", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "()Lio/reactivex/Scheduler;", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AppSchedulers {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler ColorUtils;
    private final Scheduler IsEnabledMessageCompanion;

    private AppSchedulers(Scheduler scheduler, Scheduler scheduler2, Scheduler scheduler3) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(scheduler3, "");
        this.FlutterError = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ColorUtils = scheduler3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AppSchedulers(Scheduler scheduler, Scheduler scheduler2, Scheduler scheduler3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        scheduler = (i & 1) != 0 ? Schedulers.ColorUtilsCompanion() : scheduler;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            scheduler2 = AndroidSchedulers.ColorUtilsCompanion();
            int i4 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        if ((i & 4) != 0) {
            scheduler3 = Schedulers.IsEnabledMessageCompanion();
            int i7 = 2 % 2;
        }
        this(scheduler, scheduler2, scheduler3);
    }

    public final String toString() {
        int i = 2 % 2;
        Scheduler scheduler = this.FlutterError;
        Scheduler scheduler2 = this.IsEnabledMessageCompanion;
        Scheduler scheduler3 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("AppSchedulers(FlutterError=");
        sb.append(scheduler);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(scheduler2);
        sb.append(", ColorUtils=");
        sb.append(scheduler3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.FlutterError.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtils.hashCode();
        int i4 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return iHashCode;
    }

    public final Scheduler IsEnabledMessageCompanion() {
        Scheduler scheduler;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            scheduler = this.IsEnabledMessageCompanion;
            int i4 = 80 / 0;
        } else {
            scheduler = this.IsEnabledMessageCompanion;
        }
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return scheduler;
    }

    public final Scheduler ColorUtilsCompanion() {
        Scheduler scheduler;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            scheduler = this.FlutterError;
            int i4 = 38 / 0;
        } else {
            scheduler = this.FlutterError;
        }
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return scheduler;
    }

    public final Scheduler ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Scheduler scheduler = this.ColorUtils;
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        return scheduler;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.FlutterError, r6.FlutterError) == true) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, r6.IsEnabledMessageCompanion) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.IsEnabledMessage + 31;
        br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtils, r6.ColorUtils) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        r6 = br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.IsEnabledMessage + 41;
        br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if ((r6 % 2) == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return true;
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
            int r1 = br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.ColorUtilsCompanion
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 20
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers r6 = (br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers) r6
            io.reactivex.Scheduler r1 = r5.FlutterError
            io.reactivex.Scheduler r4 = r6.FlutterError
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 == r2) goto L2b
            return r3
        L2b:
            io.reactivex.Scheduler r1 = r5.IsEnabledMessageCompanion
            io.reactivex.Scheduler r4 = r6.IsEnabledMessageCompanion
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L3f
            int r6 = br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.IsEnabledMessage
            int r6 = r6 + 31
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r3
        L3f:
            io.reactivex.Scheduler r1 = r5.ColorUtils
            io.reactivex.Scheduler r6 = r6.ColorUtils
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L56
            int r6 = br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.IsEnabledMessage
            int r6 = r6 + 41
            int r1 = r6 % 128
            br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L55
            goto L56
        L55:
            r2 = r3
        L56:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers.equals(java.lang.Object):boolean");
    }

    public AppSchedulers() {
        this(null, null, null, 7, null);
    }
}
