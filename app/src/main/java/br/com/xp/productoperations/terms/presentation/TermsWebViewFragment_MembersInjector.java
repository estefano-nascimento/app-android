package br.com.xp.productoperations.terms.presentation;

import br.com.xp.productoperations.terms.domain.TermsWebViewContract;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TermsWebViewFragment_MembersInjector implements MembersInjector<TermsWebViewFragment> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<TermsWebViewContract.IPresenter> IsEnabledMessage;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage((TermsWebViewFragment) obj);
        int i4 = ColorUtilsCompanion + 123;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
    }

    private void IsEnabledMessage(TermsWebViewFragment termsWebViewFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            DaggerFragment_MembersInjector.FlutterError(termsWebViewFragment, this.IsEnabledMessageCompanion.get());
            IsEnabledMessageCompanion(termsWebViewFragment, this.IsEnabledMessage.get());
        } else {
            DaggerFragment_MembersInjector.FlutterError(termsWebViewFragment, this.IsEnabledMessageCompanion.get());
            IsEnabledMessageCompanion(termsWebViewFragment, this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static void IsEnabledMessageCompanion(TermsWebViewFragment termsWebViewFragment, TermsWebViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        termsWebViewFragment.presenter = iPresenter;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
