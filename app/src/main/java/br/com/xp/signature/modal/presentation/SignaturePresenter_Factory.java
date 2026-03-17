package br.com.xp.signature.modal.presentation;

import br.com.xp.signature.modal.domain.SignatureContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SignaturePresenter_Factory implements Factory<SignaturePresenter> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<SignatureContract.IView> FlutterError;
    private final Provider<SignatureContract.IInteractor> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SignaturePresenter signaturePresenterIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return signaturePresenterIsEnabledMessageCompanion;
    }

    private SignaturePresenter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SignaturePresenter signaturePresenter = new SignaturePresenter(this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApi + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return signaturePresenter;
    }
}
