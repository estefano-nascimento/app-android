package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import br.com.xp.push.pendingItem.fragments.rolloutOrder.data.service.RolloutOrderViewService;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class RolloutOrderViewModule_Companion_ProvideServiceFactory implements Factory<RolloutOrderViewService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final RolloutOrderViewModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RolloutOrderViewService IsEnabledMessage() {
        RolloutOrderViewService rolloutOrderViewServiceFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            rolloutOrderViewServiceFlutterError = FlutterError(this.FlutterError, this.IsEnabledMessageCompanion.get());
            int i3 = 98 / 0;
        } else {
            rolloutOrderViewServiceFlutterError = FlutterError(this.FlutterError, this.IsEnabledMessageCompanion.get());
        }
        int i4 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rolloutOrderViewServiceFlutterError;
    }

    private static RolloutOrderViewService FlutterError(RolloutOrderViewModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewService rolloutOrderViewService = (RolloutOrderViewService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return rolloutOrderViewService;
    }
}
