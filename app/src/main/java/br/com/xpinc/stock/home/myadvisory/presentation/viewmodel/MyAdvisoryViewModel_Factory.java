package br.com.xpinc.stock.home.myadvisory.presentation.viewmodel;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class MyAdvisoryViewModel_Factory implements Factory<MyAdvisoryViewModel> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final MyAdvisoryViewModel_Factory FlutterError = new MyAdvisoryViewModel_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        MyAdvisoryViewModel myAdvisoryViewModelColorUtils = ColorUtils();
        int i3 = ColorUtils + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return myAdvisoryViewModelColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 105;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static MyAdvisoryViewModel ColorUtils() {
        int i = 2 % 2;
        MyAdvisoryViewModel myAdvisoryViewModel = new MyAdvisoryViewModel();
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
        return myAdvisoryViewModel;
    }

    public static MyAdvisoryViewModel_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MyAdvisoryViewModel_Factory myAdvisoryViewModel_Factory = FlutterError;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return myAdvisoryViewModel_Factory;
    }
}
