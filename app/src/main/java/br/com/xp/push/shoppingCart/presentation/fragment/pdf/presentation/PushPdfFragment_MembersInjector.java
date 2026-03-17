package br.com.xp.push.shoppingCart.presentation.fragment.pdf.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushPdfFragment_MembersInjector implements MembersInjector<PushPdfFragment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<DaggerViewModelFactory> ColorUtilsCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError((PushPdfFragment) obj);
        int i4 = IsEnabledMessage + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private void FlutterError(PushPdfFragment pushPdfFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            DaggerFragment_MembersInjector.FlutterError(pushPdfFragment, this.ColorUtils.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(pushPdfFragment, this.ColorUtilsCompanion.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DaggerFragment_MembersInjector.FlutterError(pushPdfFragment, this.ColorUtils.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(pushPdfFragment, this.ColorUtilsCompanion.get());
        int i3 = FlutterError + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}
