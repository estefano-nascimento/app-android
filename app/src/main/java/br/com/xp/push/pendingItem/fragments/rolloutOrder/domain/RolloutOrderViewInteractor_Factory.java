package br.com.xp.push.pendingItem.fragments.rolloutOrder.domain;

import android.content.SharedPreferences;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RolloutOrderViewInteractor_Factory implements Factory<RolloutOrderViewInteractor> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<RolloutOrderViewContract.IRepository> ColorUtils;
    private final Provider<SharedPreferences> FlutterError;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewInteractor rolloutOrderViewInteractorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return rolloutOrderViewInteractorColorUtilsCompanion;
    }

    private RolloutOrderViewInteractor ColorUtilsCompanion() {
        int i = 2 % 2;
        RolloutOrderViewInteractor rolloutOrderViewInteractor = new RolloutOrderViewInteractor(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rolloutOrderViewInteractor;
    }
}
