package br.com.xpinc.mobile.commons.widgets.presentation.adapter;

import br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetBuilder;
import dagger.internal.Factory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class WidgetsAdapter_Factory implements Factory<WidgetsAdapter> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<List<? extends WidgetBuilder>> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WidgetsAdapter widgetsAdapterColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return widgetsAdapterColorUtils;
    }

    private WidgetsAdapter ColorUtils() {
        int i = 2 % 2;
        WidgetsAdapter widgetsAdapter = new WidgetsAdapter(this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return widgetsAdapter;
    }
}
