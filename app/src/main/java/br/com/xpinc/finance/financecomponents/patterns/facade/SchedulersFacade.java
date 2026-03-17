package br.com.xpinc.finance.financecomponents.patterns.facade;

import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/patterns/facade/SchedulersFacade;", "Lbr/com/xpinc/finance/financecomponents/patterns/facade/ISchedulersFacade;", "<init>", "()V", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "()Lio/reactivex/Scheduler;", "IsEnabledMessage", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SchedulersFacade implements ISchedulersFacade {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    @Inject
    public SchedulersFacade() {
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        this.ColorUtilsCompanion = schedulerColorUtilsCompanion;
        Scheduler schedulerIsEnabledMessageCompanion = Schedulers.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerIsEnabledMessageCompanion, "");
        this.ColorUtils = schedulerIsEnabledMessageCompanion;
        Scheduler schedulerColorUtilsCompanion2 = AndroidSchedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion2, "");
        this.FlutterError = schedulerColorUtilsCompanion2;
    }

    @Override // br.com.xpinc.finance.financecomponents.patterns.facade.ISchedulersFacade
    public final Scheduler IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Scheduler scheduler = this.ColorUtilsCompanion;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return scheduler;
    }
}
