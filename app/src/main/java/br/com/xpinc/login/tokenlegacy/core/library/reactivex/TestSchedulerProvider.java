package br.com.xpinc.login.tokenlegacy.core.library.reactivex;

import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/TestSchedulerProvider;", "Lbr/com/xpinc/login/tokenlegacy/core/library/reactivex/SchedulerProvider;", "<init>", "()V", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "()Lio/reactivex/Scheduler;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TestSchedulerProvider implements SchedulerProvider {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Override // br.com.xpinc.login.tokenlegacy.core.library.reactivex.SchedulerProvider
    public final Scheduler ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(Schedulers.FlutterError(), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Scheduler schedulerFlutterError = Schedulers.FlutterError();
        Intrinsics.checkNotNullExpressionValue(schedulerFlutterError, "");
        int i3 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 44 / 0;
        }
        return schedulerFlutterError;
    }

    @Override // br.com.xpinc.login.tokenlegacy.core.library.reactivex.SchedulerProvider
    public final Scheduler IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(Schedulers.FlutterError(), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Scheduler schedulerFlutterError = Schedulers.FlutterError();
        Intrinsics.checkNotNullExpressionValue(schedulerFlutterError, "");
        int i3 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 76 / 0;
        }
        return schedulerFlutterError;
    }
}
