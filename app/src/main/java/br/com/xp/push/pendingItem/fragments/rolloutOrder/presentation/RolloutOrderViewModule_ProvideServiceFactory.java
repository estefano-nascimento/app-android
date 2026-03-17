package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import br.com.xp.push.pendingItem.fragments.rolloutOrder.data.service.RolloutOrderViewService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class RolloutOrderViewModule_ProvideServiceFactory implements Factory<RolloutOrderViewService> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewService rolloutOrderViewServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return rolloutOrderViewServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RolloutOrderViewService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewService rolloutOrderViewServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return rolloutOrderViewServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static RolloutOrderViewService IsEnabledMessageCompanion(Retrofit retrofit) {
        RolloutOrderViewService rolloutOrderViewService;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(RolloutOrderViewModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            rolloutOrderViewService = (RolloutOrderViewService) objIsEnabledMessage;
            int i4 = 40 / 0;
        } else {
            rolloutOrderViewService = (RolloutOrderViewService) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 96 / 0;
        }
        return rolloutOrderViewService;
    }
}
