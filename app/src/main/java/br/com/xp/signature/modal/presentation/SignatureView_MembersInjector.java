package br.com.xp.signature.modal.presentation;

import br.com.xp.signature.modal.data.SignatureAnalytics;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerDialogFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SignatureView_MembersInjector implements MembersInjector<SignatureView> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<SignatureAnalytics> ColorUtilsCompanion;
    private final Provider<SignaturePresenter> IsEnabledMessage;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((SignatureView) obj);
        int i4 = ColorUtils + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private void ColorUtilsCompanion(SignatureView signatureView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DaggerDialogFragment_MembersInjector.ColorUtils(signatureView, this.IsEnabledMessageCompanion.get());
        IsEnabledMessage(signatureView, this.IsEnabledMessage.get());
        FlutterError(signatureView, this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void IsEnabledMessage(SignatureView signatureView, SignaturePresenter signaturePresenter) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        signatureView.presenter = signaturePresenter;
        if (i3 == 0) {
            throw null;
        }
    }

    public static void FlutterError(SignatureView signatureView, SignatureAnalytics signatureAnalytics) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        signatureView.analytics = signatureAnalytics;
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
