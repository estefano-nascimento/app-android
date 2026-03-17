package br.com.xp.push.pendingItem.presentation.view;

import br.com.xp.base.BaseActivity_MembersInjector;
import br.com.xp.push.pendingItem.domain.PendingItemsViewContract;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerAppCompatActivity_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PendingItemsViewActivity_MembersInjector implements MembersInjector<PendingItemsViewActivity> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<IAdobe> ColorUtilsCompanion;
    private final Provider<PendingItemsViewContract.IPresenter> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils((PendingItemsViewActivity) obj);
        int i4 = FlutterError + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 88 / 0;
        }
    }

    private void ColorUtils(PendingItemsViewActivity pendingItemsViewActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerAppCompatActivity_MembersInjector.FlutterError(pendingItemsViewActivity, this.ColorUtils.get());
        BaseActivity_MembersInjector.injectAdobe(pendingItemsViewActivity, this.ColorUtilsCompanion.get());
        FlutterError(pendingItemsViewActivity, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static void FlutterError(PendingItemsViewActivity pendingItemsViewActivity, PendingItemsViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        pendingItemsViewActivity.presenter = iPresenter;
        int i4 = FlutterError + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
