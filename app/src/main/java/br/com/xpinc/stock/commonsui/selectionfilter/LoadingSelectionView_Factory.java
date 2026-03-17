package br.com.xpinc.stock.commonsui.selectionfilter;

import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.stock.widget.xpviewcomponents.DaggerBottomSheetDialogFragment_MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LoadingSelectionView_Factory implements Factory<LoadingSelectionView> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<DaggerViewModelFactory> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private LoadingSelectionView FlutterError() {
        int i = 2 % 2;
        LoadingSelectionView loadingSelectionView = new LoadingSelectionView();
        DaggerBottomSheetDialogFragment_MembersInjector.FlutterError(loadingSelectionView, this.ColorUtils.get());
        LoadingSelectionView_MembersInjector.IsEnabledMessageCompanion(loadingSelectionView, this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return loadingSelectionView;
    }

    public static LoadingSelectionView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        LoadingSelectionView loadingSelectionView = new LoadingSelectionView();
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return loadingSelectionView;
    }
}
