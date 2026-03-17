package br.com.xpinc.global.quickaccess.data;

import br.com.xpinc.global.quickaccess.data.service.QuickAccessService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class QuickAccessRepositoryImpl_Factory implements Factory<QuickAccessRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<QuickAccessService> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        QuickAccessRepositoryImpl quickAccessRepositoryImplColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            quickAccessRepositoryImplColorUtils = ColorUtils();
            int i3 = 83 / 0;
        } else {
            quickAccessRepositoryImplColorUtils = ColorUtils();
        }
        int i4 = FlutterError + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return quickAccessRepositoryImplColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private QuickAccessRepositoryImpl ColorUtils() {
        int i = 2 % 2;
        QuickAccessRepositoryImpl quickAccessRepositoryImpl = new QuickAccessRepositoryImpl(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessRepositoryImpl;
    }
}
