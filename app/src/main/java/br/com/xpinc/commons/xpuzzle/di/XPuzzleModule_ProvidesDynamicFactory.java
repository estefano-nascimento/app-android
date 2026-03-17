package br.com.xpinc.commons.xpuzzle.di;

import br.com.xpinc.commons.xpuzzle.dynamic.adapter.Dynamic;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class XPuzzleModule_ProvidesDynamicFactory implements Factory<Dynamic> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Set<ViewRenderer<?>>> FlutterError;
    private final Provider<IAnalytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private Dynamic IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(this.IsEnabledMessage.get(), this.FlutterError.get());
            throw null;
        }
        Dynamic dynamicIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i3 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return dynamicIsEnabledMessage;
    }

    private static Dynamic IsEnabledMessage(IAnalytics iAnalytics, Set<ViewRenderer<?>> set) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Dynamic dynamic = (Dynamic) Preconditions.IsEnabledMessage(XPuzzleModule.ColorUtilsCompanion(iAnalytics, set), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return dynamic;
        }
        throw null;
    }
}
