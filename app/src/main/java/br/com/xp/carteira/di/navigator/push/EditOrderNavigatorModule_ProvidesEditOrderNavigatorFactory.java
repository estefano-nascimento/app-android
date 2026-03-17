package br.com.xp.carteira.di.navigator.push;

import br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewNavigation;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class EditOrderNavigatorModule_ProvidesEditOrderNavigatorFactory implements Factory<EditOrderViewNavigation> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final EditOrderNavigatorModule ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private EditOrderViewNavigation IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewNavigation editOrderViewNavigationFlutterError = FlutterError(this.ColorUtilsCompanion);
        int i4 = ColorUtils + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
        return editOrderViewNavigationFlutterError;
    }

    public static EditOrderViewNavigation FlutterError(EditOrderNavigatorModule editOrderNavigatorModule) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewNavigation editOrderViewNavigation = (EditOrderViewNavigation) Preconditions.IsEnabledMessage(editOrderNavigatorModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return editOrderViewNavigation;
    }
}
