package br.com.xpinc.stock.analysis.watchlistdetail.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.analysis.watchlistdetail.di.WatchlistDetailModule;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistDetailModule_Companion_ProvidesloadingSelectionViewStateFactory implements Factory<MutableLiveData<LoadingSelectionViewModelState>> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final WatchlistDetailModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveDataIsEnabledMessage;
    }

    private MutableLiveData<LoadingSelectionViewModelState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveDataColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage);
        int i4 = FlutterError + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataColorUtilsCompanion;
        }
        throw null;
    }

    private static MutableLiveData<LoadingSelectionViewModelState> ColorUtilsCompanion(WatchlistDetailModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(companion.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 97 / 0;
        }
        return mutableLiveData;
    }
}
