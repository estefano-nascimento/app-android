package br.com.xpinc.antifraud.common.rx;

import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012"}, d2 = {"Lbr/com/xpinc/antifraud/common/rx/AppSchedulers;", "", "Lio/reactivex/Scheduler;", "p0", "p1", "p2", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lio/reactivex/Scheduler;", "FlutterError", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AppSchedulers {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Scheduler ColorUtils;
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    private AppSchedulers(Scheduler scheduler, Scheduler scheduler2, Scheduler scheduler3) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(scheduler3, "");
        this.ColorUtils = scheduler;
        this.FlutterError = scheduler2;
        this.IsEnabledMessageCompanion = scheduler3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AppSchedulers(Scheduler scheduler, Scheduler scheduler2, Scheduler scheduler3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            scheduler = Schedulers.ColorUtilsCompanion();
            int i2 = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            scheduler2 = AndroidSchedulers.ColorUtilsCompanion();
        }
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            scheduler3 = Schedulers.IsEnabledMessageCompanion();
            int i8 = 2 % 2;
        }
        this(scheduler, scheduler2, scheduler3);
    }

    public final String toString() {
        int i = 2 % 2;
        Scheduler scheduler = this.ColorUtils;
        Scheduler scheduler2 = this.FlutterError;
        Scheduler scheduler3 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("AppSchedulers(ColorUtils=");
        sb.append(scheduler);
        sb.append(", FlutterError=");
        sb.append(scheduler2);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(scheduler3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.ColorUtils.hashCode() >> 35) + this.FlutterError.hashCode()) - 117) >>> this.IsEnabledMessageCompanion.hashCode() : (((this.ColorUtils.hashCode() * 31) + this.FlutterError.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode();
        int i3 = ColorUtilsCompanion + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(p0 instanceof AppSchedulers)) {
            return false;
        }
        AppSchedulers appSchedulers = (AppSchedulers) p0;
        if (!Intrinsics.areEqual(this.ColorUtils, appSchedulers.ColorUtils)) {
            int i3 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.FlutterError, appSchedulers.FlutterError)) {
            int i5 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, appSchedulers.IsEnabledMessageCompanion)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public AppSchedulers() {
        this(null, null, null, 7, null);
    }
}
