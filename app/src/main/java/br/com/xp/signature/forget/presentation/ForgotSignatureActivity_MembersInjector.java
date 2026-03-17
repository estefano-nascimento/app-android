package br.com.xp.signature.forget.presentation;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xp.signature.modal.data.SignatureAnalytics;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ForgotSignatureActivity_MembersInjector implements MembersInjector<ForgotSignatureActivity> {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<XpIncBrandsRepository> ColorUtilsCompanion;
    private final Provider<IAdobe> FlutterError;
    private final Provider<SignatureAnalytics> IsEnabledMessage;
    private final Provider<ForgotSignaturePresenter> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage((ForgotSignatureActivity) obj);
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        int i5 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private void IsEnabledMessage(ForgotSignatureActivity forgotSignatureActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(forgotSignatureActivity, this.ColorUtils.get());
        BaseActivity_MembersInjector.injectAdobe(forgotSignatureActivity, this.FlutterError.get());
        IsEnabledMessage(forgotSignatureActivity, this.IsEnabledMessageCompanion.get());
        ColorUtilsCompanion(forgotSignatureActivity, this.IsEnabledMessage.get());
        FlutterError(forgotSignatureActivity, this.ColorUtilsCompanion.get());
        int i4 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void IsEnabledMessage(ForgotSignatureActivity forgotSignatureActivity, ForgotSignaturePresenter forgotSignaturePresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        forgotSignatureActivity.presenter = forgotSignaturePresenter;
        int i4 = WakelockPlusApiCompanion + 91;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void ColorUtilsCompanion(ForgotSignatureActivity forgotSignatureActivity, SignatureAnalytics signatureAnalytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        forgotSignatureActivity.analytics = signatureAnalytics;
        int i4 = WakelockPlusApi + 41;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static void FlutterError(ForgotSignatureActivity forgotSignatureActivity, XpIncBrandsRepository xpIncBrandsRepository) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        forgotSignatureActivity.brandsRepository = xpIncBrandsRepository;
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
    }
}
