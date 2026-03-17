package br.com.xpinc.preferencecenter.preferencecenterworker.di;

import br.com.xpinc.preferencecenter.preferencecenterworker.data.WarmupService;
import br.com.xpinc.preferencecenter.preferencecenterworker.di.WarmupModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class WarmupModule_Companion_ProvideWarmupServiceFactory implements Factory<WarmupService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtils;
    private final WarmupModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private WarmupService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static WarmupService ColorUtilsCompanion(WarmupModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WarmupService warmupService = (WarmupService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return warmupService;
    }
}
