package br.com.xp.carteira.wallet;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class WalletActivity_MembersInjector implements MembersInjector<WalletActivity> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<FlutterCrossingManager> ColorUtilsCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> FlutterError;
    private final Provider<IAdobe> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((WalletActivity) obj);
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils(WalletActivity walletActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(walletActivity, this.FlutterError.get());
        BaseActivity_MembersInjector.injectAdobe(walletActivity, this.IsEnabledMessage.get());
        FlutterError(walletActivity, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void FlutterError(WalletActivity walletActivity, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        walletActivity.flutterCrossingManager = flutterCrossingManager;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
