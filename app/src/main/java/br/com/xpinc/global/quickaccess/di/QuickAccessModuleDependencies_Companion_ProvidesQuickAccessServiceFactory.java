package br.com.xpinc.global.quickaccess.di;

import br.com.xpinc.global.quickaccess.data.service.QuickAccessService;
import br.com.xpinc.global.quickaccess.di.QuickAccessModuleDependencies;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class QuickAccessModuleDependencies_Companion_ProvidesQuickAccessServiceFactory implements Factory<QuickAccessService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;
    private final QuickAccessModuleDependencies.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return quickAccessServiceColorUtils;
        }
        throw null;
    }

    private QuickAccessService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessServiceIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion, this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessServiceIsEnabledMessage;
    }

    private static QuickAccessService IsEnabledMessage(QuickAccessModuleDependencies.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessService = (QuickAccessService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessService;
    }
}
