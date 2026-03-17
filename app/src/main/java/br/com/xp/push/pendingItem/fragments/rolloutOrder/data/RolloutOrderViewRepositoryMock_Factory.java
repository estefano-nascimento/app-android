package br.com.xp.push.pendingItem.fragments.rolloutOrder.data;

import android.content.Context;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RolloutOrderViewRepositoryMock_Factory implements Factory<RolloutOrderViewRepositoryMock> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Context> FlutterError;
    private final Provider<Moshi> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewRepositoryMock rolloutOrderViewRepositoryMockIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rolloutOrderViewRepositoryMockIsEnabledMessageCompanion;
    }

    private RolloutOrderViewRepositoryMock IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RolloutOrderViewRepositoryMock rolloutOrderViewRepositoryMock = new RolloutOrderViewRepositoryMock(this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rolloutOrderViewRepositoryMock;
    }
}
