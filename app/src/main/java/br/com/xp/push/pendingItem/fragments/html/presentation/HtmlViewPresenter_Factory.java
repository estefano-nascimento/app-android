package br.com.xp.push.pendingItem.fragments.html.presentation;

import android.content.res.Resources;
import br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class HtmlViewPresenter_Factory implements Factory<HtmlViewPresenter> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final Provider<RemoteConfig> ColorUtils;
    private final Provider<String> ColorUtilsCompanion;
    private final Provider<HtmlViewContract.IView> FlutterError;
    private final Provider<HtmlViewContract.IInteractor> IsEnabledMessage;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private HtmlViewPresenter ColorUtilsCompanion() {
        int i = 2 % 2;
        HtmlViewPresenter htmlViewPresenter = new HtmlViewPresenter(this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = ToggleMessage + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return htmlViewPresenter;
    }
}
