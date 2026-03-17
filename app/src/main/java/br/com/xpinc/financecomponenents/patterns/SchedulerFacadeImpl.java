package br.com.xpinc.financecomponenents.patterns;

import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001a\u0010\u0007\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacadeImpl;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "<init>", "()V", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "Lio/reactivex/Scheduler;", "ColorUtils", "()Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SchedulerFacadeImpl implements SchedulerFacade {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    @Inject
    public SchedulerFacadeImpl() {
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        this.IsEnabledMessage = schedulerColorUtilsCompanion;
        Scheduler schedulerIsEnabledMessageCompanion = Schedulers.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = schedulerIsEnabledMessageCompanion;
        Scheduler schedulerColorUtilsCompanion2 = AndroidSchedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion2, "");
        this.ColorUtils = schedulerColorUtilsCompanion2;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.SchedulerFacade
    public final Scheduler IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Scheduler scheduler = this.ColorUtils;
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return scheduler;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.SchedulerFacade
    public final Scheduler ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.SchedulerFacade
    public final Scheduler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Scheduler scheduler = this.IsEnabledMessageCompanion;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return scheduler;
    }
}
