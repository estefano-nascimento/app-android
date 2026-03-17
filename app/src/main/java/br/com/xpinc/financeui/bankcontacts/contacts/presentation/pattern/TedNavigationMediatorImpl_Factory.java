package br.com.xpinc.financeui.bankcontacts.contacts.presentation.pattern;

import android.content.Context;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TedNavigationMediatorImpl_Factory implements Factory<TedNavigationMediatorImpl> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Moshi> ColorUtils;
    private final Provider<Navigator> ColorUtilsCompanion;
    private final Provider<Context> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TedNavigationMediatorImpl tedNavigationMediatorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return tedNavigationMediatorImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private TedNavigationMediatorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TedNavigationMediatorImpl tedNavigationMediatorImpl = new TedNavigationMediatorImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 99 / 0;
        }
        return tedNavigationMediatorImpl;
    }
}
