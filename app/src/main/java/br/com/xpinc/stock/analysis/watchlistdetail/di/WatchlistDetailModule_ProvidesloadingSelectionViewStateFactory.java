package br.com.xpinc.stock.analysis.watchlistdetail.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailModule_ProvidesloadingSelectionViewStateFactory implements Factory<MutableLiveData<LoadingSelectionViewModelState>> {
    private static final WatchlistDetailModule_ProvidesloadingSelectionViewStateFactory ColorUtils = new WatchlistDetailModule_ProvidesloadingSelectionViewStateFactory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveDataIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 89;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static MutableLiveData<LoadingSelectionViewModelState> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static MutableLiveData<LoadingSelectionViewModelState> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(WatchlistDetailModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return mutableLiveData;
    }

    public static WatchlistDetailModule_ProvidesloadingSelectionViewStateFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        WatchlistDetailModule_ProvidesloadingSelectionViewStateFactory watchlistDetailModule_ProvidesloadingSelectionViewStateFactory = ColorUtils;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return watchlistDetailModule_ProvidesloadingSelectionViewStateFactory;
    }
}
