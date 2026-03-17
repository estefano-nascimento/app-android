package br.com.xpinc.stock.commonsui.selectionfilter;

import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerDialogFragment_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class SelectionView_Factory implements Factory<SelectionView> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SelectionView selectionViewColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return selectionViewColorUtils;
    }

    private SelectionView ColorUtils() {
        int i = 2 % 2;
        SelectionView selectionView = new SelectionView();
        DaggerDialogFragment_MembersInjector.ColorUtils(selectionView, this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return selectionView;
    }
}
