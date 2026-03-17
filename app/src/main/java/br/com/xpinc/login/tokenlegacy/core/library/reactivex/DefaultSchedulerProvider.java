package br.com.xpinc.login.tokenlegacy.core.library.reactivex;

import io.reactivex.Scheduler;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/DefaultSchedulerProvider;", "Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;", "Lio/reactivex/Scheduler;", "p0", "p1", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "ColorUtilsCompanion", "()Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion", "ColorUtils", "Lio/reactivex/Scheduler;", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultSchedulerProvider implements SchedulerProvider {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    @Inject
    public DefaultSchedulerProvider(@Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.FlutterError = scheduler;
        this.IsEnabledMessage = scheduler2;
    }

    @Override // br.com.xpinc.login.tokenlegacy.core.library.reactivex.SchedulerProvider
    public final Scheduler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }

    @Override // br.com.xpinc.login.tokenlegacy.core.library.reactivex.SchedulerProvider
    public final Scheduler IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Scheduler scheduler = this.IsEnabledMessage;
        int i5 = i3 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return scheduler;
    }
}
