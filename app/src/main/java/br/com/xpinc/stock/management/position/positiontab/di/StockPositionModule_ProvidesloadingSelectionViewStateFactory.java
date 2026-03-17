package br.com.xpinc.stock.management.position.positiontab.di;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidesloadingSelectionViewStateFactory implements Factory<MutableLiveData<LoadingSelectionViewModelState>> {
    private static int ColorUtils = 1;
    private static final StockPositionModule_ProvidesloadingSelectionViewStateFactory ColorUtilsCompanion = new StockPositionModule_ProvidesloadingSelectionViewStateFactory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveDataIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveDataIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessage + 97;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static MutableLiveData<LoadingSelectionViewModelState> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveDataColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return mutableLiveDataColorUtilsCompanion;
    }

    private static MutableLiveData<LoadingSelectionViewModelState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveData = (MutableLiveData) Preconditions.IsEnabledMessage(StockPositionModule.Messages_gKt(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public static StockPositionModule_ProvidesloadingSelectionViewStateFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockPositionModule_ProvidesloadingSelectionViewStateFactory stockPositionModule_ProvidesloadingSelectionViewStateFactory = ColorUtilsCompanion;
        int i4 = i2 + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionModule_ProvidesloadingSelectionViewStateFactory;
    }
}
