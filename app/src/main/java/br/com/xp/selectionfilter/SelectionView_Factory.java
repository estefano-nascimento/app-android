package br.com.xp.selectionfilter;

import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerDialogFragment_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SelectionView_Factory implements Factory<SelectionView> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SelectionView selectionViewColorUtils = ColorUtils();
        int i4 = FlutterError + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return selectionViewColorUtils;
    }

    private SelectionView ColorUtils() {
        int i = 2 % 2;
        SelectionView selectionView = new SelectionView();
        DaggerDialogFragment_MembersInjector.ColorUtils(selectionView, this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return selectionView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
