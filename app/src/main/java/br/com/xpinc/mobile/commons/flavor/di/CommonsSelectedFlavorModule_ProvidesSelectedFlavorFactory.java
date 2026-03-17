package br.com.xpinc.mobile.commons.flavor.di;

import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsSelectedFlavorModule_ProvidesSelectedFlavorFactory implements Factory<SelectedFlavor> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final CommonsSelectedFlavorModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        SelectedFlavor selectedFlavorColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 99;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return selectedFlavorColorUtils;
        }
        throw null;
    }

    private CommonsSelectedFlavorModule_ProvidesSelectedFlavorFactory(CommonsSelectedFlavorModule commonsSelectedFlavorModule) {
        this.IsEnabledMessageCompanion = commonsSelectedFlavorModule;
    }

    private SelectedFlavor ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SelectedFlavor selectedFlavorFlutterError = FlutterError(this.IsEnabledMessageCompanion);
        int i4 = ColorUtilsCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return selectedFlavorFlutterError;
    }

    public static CommonsSelectedFlavorModule_ProvidesSelectedFlavorFactory IsEnabledMessage(CommonsSelectedFlavorModule commonsSelectedFlavorModule) {
        int i = 2 % 2;
        CommonsSelectedFlavorModule_ProvidesSelectedFlavorFactory commonsSelectedFlavorModule_ProvidesSelectedFlavorFactory = new CommonsSelectedFlavorModule_ProvidesSelectedFlavorFactory(commonsSelectedFlavorModule);
        int i2 = ColorUtilsCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return commonsSelectedFlavorModule_ProvidesSelectedFlavorFactory;
        }
        throw null;
    }

    private static SelectedFlavor FlutterError(CommonsSelectedFlavorModule commonsSelectedFlavorModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SelectedFlavor selectedFlavor = (SelectedFlavor) Preconditions.IsEnabledMessage(commonsSelectedFlavorModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return selectedFlavor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
