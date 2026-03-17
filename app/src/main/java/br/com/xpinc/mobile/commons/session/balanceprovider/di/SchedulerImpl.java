package br.com.xpinc.mobile.commons.session.balanceprovider.di;

import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/SchedulerImpl;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/di/IScheduler;", "<init>", "()V", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "Lio/reactivex/Scheduler;", "IsEnabledMessage", "()Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SchedulerImpl implements IScheduler {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    @Inject
    public SchedulerImpl() {
        Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
        this.IsEnabledMessageCompanion = schedulerColorUtilsCompanion;
        Scheduler schedulerIsEnabledMessageCompanion = Schedulers.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(schedulerIsEnabledMessageCompanion, "");
        this.ColorUtilsCompanion = schedulerIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.mobile.commons.session.balanceprovider.di.IScheduler
    public final Scheduler IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Scheduler scheduler = this.IsEnabledMessageCompanion;
        int i5 = i2 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 84 / 0;
        }
        return scheduler;
    }
}
