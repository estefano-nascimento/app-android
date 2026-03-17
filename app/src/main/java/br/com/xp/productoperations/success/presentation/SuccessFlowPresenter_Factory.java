package br.com.xp.productoperations.success.presentation;

import br.com.xp.productoperations.success.domain.SuccessFlowContract;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SuccessFlowPresenter_Factory implements Factory<SuccessFlowPresenter> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<SuccessFlowContract.IInteractor> ColorUtils;
    private final Provider<SuccessFlowContract.IView> FlutterError;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SuccessFlowPresenter successFlowPresenterIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return successFlowPresenterIsEnabledMessageCompanion;
        }
        throw null;
    }

    private SuccessFlowPresenter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SuccessFlowPresenter successFlowPresenter = new SuccessFlowPresenter(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return successFlowPresenter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
