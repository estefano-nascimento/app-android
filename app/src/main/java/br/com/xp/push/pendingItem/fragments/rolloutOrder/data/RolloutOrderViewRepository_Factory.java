package br.com.xp.push.pendingItem.fragments.rolloutOrder.data;

import br.com.xp.push.pendingItem.fragments.rolloutOrder.data.service.RolloutOrderViewService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RolloutOrderViewRepository_Factory implements Factory<RolloutOrderViewRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<RolloutOrderViewService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewRepository rolloutOrderViewRepositoryFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
        return rolloutOrderViewRepositoryFlutterError;
    }

    private RolloutOrderViewRepository FlutterError() {
        int i = 2 % 2;
        RolloutOrderViewRepository rolloutOrderViewRepository = new RolloutOrderViewRepository(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rolloutOrderViewRepository;
    }
}
