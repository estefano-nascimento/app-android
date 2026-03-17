package br.com.xpinc.stock.home.quickaccess.di;

import br.com.xpinc.stock.home.quickaccess.data.QuickAccessService;
import br.com.xpinc.stock.home.quickaccess.di.QuickAccessModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class QuickAccessModule_Companion_ProvideServiceFactory implements Factory<QuickAccessService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> FlutterError;
    private final QuickAccessModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return quickAccessServiceIsEnabledMessageCompanion;
    }

    private QuickAccessService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.IsEnabledMessage, this.FlutterError.get());
            throw null;
        }
        QuickAccessService quickAccessServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.FlutterError.get());
        int i3 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return quickAccessServiceIsEnabledMessageCompanion;
    }

    private static QuickAccessService IsEnabledMessageCompanion(QuickAccessModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessService = (QuickAccessService) Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return quickAccessService;
        }
        throw null;
    }
}
