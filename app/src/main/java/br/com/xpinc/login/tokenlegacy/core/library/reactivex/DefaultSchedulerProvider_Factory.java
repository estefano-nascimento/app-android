package br.com.xpinc.login.tokenlegacy.core.library.reactivex;

import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DefaultSchedulerProvider_Factory implements Factory<DefaultSchedulerProvider> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private DefaultSchedulerProvider IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DefaultSchedulerProvider defaultSchedulerProvider = new DefaultSchedulerProvider(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return defaultSchedulerProvider;
    }
}
