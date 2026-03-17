package br.com.xp.signature.forget.presentation;

import br.com.xp.signature.forget.domain.ForgotSignatureContract;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ForgotSignaturePresenter_Factory implements Factory<ForgotSignaturePresenter> {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;
    private final Provider<ForgotSignatureContract.IInteractor> ColorUtils;
    private final Provider<ForgotSignatureContract.IView> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ForgotSignaturePresenter forgotSignaturePresenterFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            forgotSignaturePresenterFlutterError = FlutterError();
            int i3 = 82 / 0;
        } else {
            forgotSignaturePresenterFlutterError = FlutterError();
        }
        int i4 = ColorUtilsCompanion + 119;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return forgotSignaturePresenterFlutterError;
    }

    private ForgotSignaturePresenter FlutterError() {
        int i = 2 % 2;
        ForgotSignaturePresenter forgotSignaturePresenter = new ForgotSignaturePresenter(this.FlutterError.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = Messages_gKt + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return forgotSignaturePresenter;
        }
        throw null;
    }
}
