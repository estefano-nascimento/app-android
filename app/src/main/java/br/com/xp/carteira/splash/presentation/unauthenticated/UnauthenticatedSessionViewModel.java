package br.com.xp.carteira.splash.presentation.unauthenticated;

import androidx.view.LiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.monitor.log.logger.model.StackTraceErrorEvent;
import br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedClientException;
import br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex;
import br.com.xpinc.mobile.commons.session.auth.domain.CleanUserSession;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xp/carteira/splash/presentation/unauthenticated/UnauthenticatedSessionViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;", "cleanUserSession", "Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "mutex", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "logger", "<init>", "(Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;)V", "", "message", "", "logUnauthorizedSession", "(Ljava/lang/String;)V", "unlockAndNavigateToSplash", "()V", "Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;", "Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "Landroidx/lifecycle/LiveData;", "", "getGoToSplash", "()Landroidx/lifecycle/LiveData;", "goToSplash", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "_goToSplash", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnauthenticatedSessionViewModel extends BaseViewModel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final SingleLiveEvent<Boolean> _goToSplash;
    private final CleanUserSession cleanUserSession;
    private final Logger logger;
    private final UnauthorizedMutex mutex;

    @Inject
    public UnauthenticatedSessionViewModel(CleanUserSession cleanUserSession, UnauthorizedMutex unauthorizedMutex, Logger logger) {
        Intrinsics.checkNotNullParameter(cleanUserSession, "");
        Intrinsics.checkNotNullParameter(unauthorizedMutex, "");
        Intrinsics.checkNotNullParameter(logger, "");
        this.cleanUserSession = cleanUserSession;
        this.mutex = unauthorizedMutex;
        this.logger = logger;
        this._goToSplash = new SingleLiveEvent<>();
    }

    public final LiveData<Boolean> getGoToSplash() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SingleLiveEvent<Boolean> singleLiveEvent = this._goToSplash;
        int i5 = i3 + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    public final void logUnauthorizedSession(String message) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        this.logger.ColorUtilsCompanion(new StackTraceErrorEvent(message, new UnauthorizedClientException()));
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void unlockAndNavigateToSplash() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this._goToSplash.setValue(Boolean.TRUE);
        this.mutex.FlutterError();
        this.cleanUserSession.FlutterError();
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
