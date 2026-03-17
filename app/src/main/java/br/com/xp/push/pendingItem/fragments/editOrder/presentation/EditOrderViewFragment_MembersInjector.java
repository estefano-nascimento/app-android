package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import br.com.xp.push.pendingItem.fragments.editOrder.data.EditOrderAnalytics;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class EditOrderViewFragment_MembersInjector implements MembersInjector<EditOrderViewFragment> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<FlutterCrossingManager> ColorUtils;
    private final Provider<Navigator> ColorUtilsCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> FlutterError;
    private final Provider<EditOrderAnalytics> IsEnabledMessage;
    private final Provider<EditOrderViewNavigation> IsEnabledMessageCompanion;
    private final Provider<EditOrderViewContract.IPresenter> Messages_gKt;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IsEnabledMessageCompanion((EditOrderViewFragment) obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ToggleMessage + 59;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private void IsEnabledMessageCompanion(EditOrderViewFragment editOrderViewFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(editOrderViewFragment, this.FlutterError.get());
        IsEnabledMessage(editOrderViewFragment, this.Messages_gKt.get());
        IsEnabledMessage(editOrderViewFragment, this.ColorUtils.get());
        IsEnabledMessage(editOrderViewFragment, this.IsEnabledMessageCompanion.get());
        IsEnabledMessage(editOrderViewFragment, this.IsEnabledMessage.get());
        FlutterError(editOrderViewFragment, this.ColorUtilsCompanion.get());
        int i4 = ToggleMessage + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
    }

    public static void IsEnabledMessage(EditOrderViewFragment editOrderViewFragment, EditOrderViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        editOrderViewFragment.presenter = iPresenter;
        int i4 = ToggleMessageCompanion + 61;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
    }

    public static void IsEnabledMessage(EditOrderViewFragment editOrderViewFragment, FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        editOrderViewFragment.flutterCrossingManager = flutterCrossingManager;
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        int i5 = ToggleMessageCompanion + 47;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static void IsEnabledMessage(EditOrderViewFragment editOrderViewFragment, EditOrderViewNavigation editOrderViewNavigation) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        editOrderViewFragment.navigator = editOrderViewNavigation;
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
    }

    public static void IsEnabledMessage(EditOrderViewFragment editOrderViewFragment, EditOrderAnalytics editOrderAnalytics) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        editOrderViewFragment.analytics = editOrderAnalytics;
        int i4 = ToggleMessageCompanion + 45;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static void FlutterError(EditOrderViewFragment editOrderViewFragment, Navigator navigator) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        editOrderViewFragment.navDirecionNavigator = navigator;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
