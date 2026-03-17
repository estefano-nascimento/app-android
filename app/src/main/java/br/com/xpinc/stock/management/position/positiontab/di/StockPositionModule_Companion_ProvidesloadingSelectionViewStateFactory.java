package br.com.xpinc.stock.management.position.positiontab.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidesloadingSelectionViewStateFactory implements Factory<MutableLiveData<LoadingSelectionViewModelState>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final StockPositionModule.Companion ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveDataColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return mutableLiveDataColorUtilsCompanion;
    }

    private MutableLiveData<LoadingSelectionViewModelState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveDataColorUtilsCompanion = ColorUtilsCompanion(this.ColorUtilsCompanion);
        int i4 = IsEnabledMessage + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveDataColorUtilsCompanion;
        }
        throw null;
    }

    private static MutableLiveData<LoadingSelectionViewModelState> ColorUtilsCompanion(StockPositionModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(companion.WakelockPlusApiCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
