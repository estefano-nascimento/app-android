package br.com.xpinc.mobile.commons.session.id.data;

import br.com.xpinc.mobile.commons.session.id.data.repository.AppSessionIdRepository;
import br.com.xpinc.mobile.commons.session.id.data.repository.model.AppSessionIdBuilder;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class UserSessionManager_Factory implements Factory<UserSessionManager> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Scheduler> FlutterError;
    private final Provider<AppSessionIdBuilder> IsEnabledMessage;
    private final Provider<AppSessionIdRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UserSessionManager userSessionManagerFlutterError = FlutterError();
        int i3 = ColorUtils + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return userSessionManagerFlutterError;
    }

    private UserSessionManager FlutterError() {
        int i = 2 % 2;
        UserSessionManager userSessionManager = new UserSessionManager(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return userSessionManager;
        }
        throw null;
    }
}
