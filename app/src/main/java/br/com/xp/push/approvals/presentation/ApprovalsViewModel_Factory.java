package br.com.xp.push.approvals.presentation;

import br.com.xp.push.approvals.data.ApprovalsAnalytics;
import br.com.xp.push.approvals.domain.ApprovalsInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ApprovalsViewModel_Factory implements Factory<ApprovalsViewModel> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<ApprovalsAnalytics> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<ApprovalsInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsViewModel approvalsViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = ToggleMessage + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return approvalsViewModelIsEnabledMessage;
    }

    private ApprovalsViewModel_Factory(Provider<ApprovalsInteractor> provider, Provider<ApprovalsAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.FlutterError = provider3;
        this.ColorUtils = provider4;
    }

    private ApprovalsViewModel IsEnabledMessage() {
        int i = 2 % 2;
        ApprovalsViewModel approvalsViewModel = new ApprovalsViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return approvalsViewModel;
    }

    public static ApprovalsViewModel_Factory ColorUtilsCompanion(Provider<ApprovalsInteractor> provider, Provider<ApprovalsAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        int i = 2 % 2;
        ApprovalsViewModel_Factory approvalsViewModel_Factory = new ApprovalsViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = ToggleMessage + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return approvalsViewModel_Factory;
    }
}
