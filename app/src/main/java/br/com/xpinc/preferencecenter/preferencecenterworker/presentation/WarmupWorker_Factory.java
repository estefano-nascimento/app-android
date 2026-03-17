package br.com.xpinc.preferencecenter.preferencecenterworker.presentation;

import br.com.xpinc.preferencecenter.preferencecenterworker.data.WarmupRepository;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class WarmupWorker_Factory implements Factory<WarmupWorker> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<WarmupRepository> ColorUtils;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WarmupWorker warmupWorkerIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return warmupWorkerIsEnabledMessage;
    }

    private WarmupWorker_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<WarmupRepository> provider3) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtils = provider3;
    }

    private WarmupWorker IsEnabledMessage() {
        int i = 2 % 2;
        WarmupWorker warmupWorker = new WarmupWorker(this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return warmupWorker;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static WarmupWorker_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<WarmupRepository> provider3) {
        int i = 2 % 2;
        WarmupWorker_Factory warmupWorker_Factory = new WarmupWorker_Factory(provider, provider2, provider3);
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return warmupWorker_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
