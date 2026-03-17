package br.com.xpinc.global.quickaccess.di;

import br.com.xpinc.global.quickaccess.data.service.QuickAccessService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class QuickAccessModuleDependencies_ProvidesQuickAccessServiceFactory implements Factory<QuickAccessService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private QuickAccessService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.IsEnabledMessage.get());
            obj.hashCode();
            throw null;
        }
        QuickAccessService quickAccessServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage.get());
        int i3 = IsEnabledMessageCompanion + 29;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return quickAccessServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static QuickAccessService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(QuickAccessModuleDependencies.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (QuickAccessService) objIsEnabledMessage;
        }
        int i4 = 57 / 0;
        return (QuickAccessService) objIsEnabledMessage;
    }
}
