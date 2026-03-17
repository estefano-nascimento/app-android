package br.com.xpinc.commons.xpuzzle.di;

import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class CommonsXPuzzleComponentsModule_ProvideComponentsFactory implements Factory<Set<ViewRenderer<?>>> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CommonsXPuzzleComponentsModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Set<ViewRenderer<?>> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Set<ViewRenderer<?>> setIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError);
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return setIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Set<ViewRenderer<?>> IsEnabledMessageCompanion(CommonsXPuzzleComponentsModule commonsXPuzzleComponentsModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Set<ViewRenderer<?>> set = (Set) Preconditions.IsEnabledMessage(commonsXPuzzleComponentsModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return set;
    }
}
