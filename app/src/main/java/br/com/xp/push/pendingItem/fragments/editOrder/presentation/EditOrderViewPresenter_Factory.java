package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import android.content.res.Resources;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.eventbus.Eventbus;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class EditOrderViewPresenter_Factory implements Factory<EditOrderViewPresenter> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<Eventbus> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<IReporter> IsEnabledMessage;
    private final Provider<EditOrderViewContract.IInteractor> IsEnabledMessageCompanion;
    private final Provider<EditOrderViewContract.IView> ToggleMessage;
    private final Provider<Resources> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        EditOrderViewPresenter editOrderViewPresenterFlutterError = FlutterError();
        int i3 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return editOrderViewPresenterFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private EditOrderViewPresenter FlutterError() {
        int i = 2 % 2;
        EditOrderViewPresenter editOrderViewPresenter = new EditOrderViewPresenter(this.ToggleMessage.get(), this.IsEnabledMessageCompanion.get(), this.ToggleMessageCompanion.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return editOrderViewPresenter;
    }
}
