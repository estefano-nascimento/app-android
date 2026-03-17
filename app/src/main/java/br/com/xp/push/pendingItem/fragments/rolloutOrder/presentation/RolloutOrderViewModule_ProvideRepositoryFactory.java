package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.data.service.RolloutOrderViewService;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RolloutOrderViewModule_ProvideRepositoryFactory implements Factory<RolloutOrderViewContract.IRepository> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Moshi> FlutterError;
    private final Provider<RolloutOrderViewService> IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewContract.IRepository iRepositoryFlutterError = FlutterError();
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return iRepositoryFlutterError;
    }

    private RolloutOrderViewContract.IRepository FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewContract.IRepository iRepositoryIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return iRepositoryIsEnabledMessage;
    }

    public static RolloutOrderViewContract.IRepository IsEnabledMessage(RolloutOrderViewService rolloutOrderViewService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewContract.IRepository iRepository = (RolloutOrderViewContract.IRepository) Preconditions.IsEnabledMessage(RolloutOrderViewModule.IsEnabledMessageCompanion(rolloutOrderViewService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return iRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
