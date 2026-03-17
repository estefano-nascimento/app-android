package br.com.xpinc.widgets.core.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class WidgetRepositoryImp_Factory implements Factory<WidgetRepositoryImp> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<WidgetService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private WidgetRepositoryImp ColorUtils() {
        int i = 2 % 2;
        WidgetRepositoryImp widgetRepositoryImp = new WidgetRepositoryImp(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return widgetRepositoryImp;
    }
}
