package br.com.xp.dynamic.presentation;

import br.com.xp.dynamic.domain.DynamicContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class DynamicPresenter_Factory implements Factory<DynamicPresenter> {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<DynamicContract.IInteractor> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<DynamicContract.IView> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        DynamicPresenter dynamicPresenterFlutterError = FlutterError();
        int i3 = ColorUtils + 45;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return dynamicPresenterFlutterError;
    }

    private DynamicPresenter FlutterError() {
        int i = 2 % 2;
        DynamicPresenter dynamicPresenter = new DynamicPresenter(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return dynamicPresenter;
    }
}
