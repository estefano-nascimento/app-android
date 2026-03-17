package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.data.service.RolloutOrderViewService;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RolloutOrderViewModule_Companion_ProvideRepositoryFactory implements Factory<RolloutOrderViewContract.IRepository> {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private final Provider<Moshi> ColorUtils;
    private final RolloutOrderViewModule.Companion ColorUtilsCompanion;
    private final Provider<RolloutOrderViewService> IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewContract.IRepository iRepositoryColorUtils = ColorUtils();
        int i4 = ToggleMessage + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryColorUtils;
    }

    private RolloutOrderViewContract.IRepository ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewContract.IRepository iRepositoryIsEnabledMessage = IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i4 = FlutterError + 93;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iRepositoryIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RolloutOrderViewContract.IRepository IsEnabledMessage(RolloutOrderViewModule.Companion companion, RolloutOrderViewService rolloutOrderViewService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewContract.IRepository iRepository = (RolloutOrderViewContract.IRepository) Preconditions.IsEnabledMessage(companion.FlutterError(rolloutOrderViewService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return iRepository;
    }
}
