package br.com.xpinc.stock.commonsui.selectionfilter;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic;
import dagger.internal.Factory;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LoadingSelectionViewModel_Factory implements Factory<LoadingSelectionViewModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Dynamic> ColorUtils;
    private final Provider<SingleLiveEvent<List<SimpleVO>>> ColorUtilsCompanion;
    private final Provider<MutableLiveData<LoadingSelectionViewModelState>> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        LoadingSelectionViewModel loadingSelectionViewModelIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            loadingSelectionViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 43 / 0;
        } else {
            loadingSelectionViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessage + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return loadingSelectionViewModelIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LoadingSelectionViewModel_Factory(Provider<Dynamic> provider, Provider<SingleLiveEvent<List<SimpleVO>>> provider2, Provider<MutableLiveData<LoadingSelectionViewModelState>> provider3) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private LoadingSelectionViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        LoadingSelectionViewModel loadingSelectionViewModel = new LoadingSelectionViewModel(this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 72 / 0;
        }
        return loadingSelectionViewModel;
    }

    public static LoadingSelectionViewModel_Factory IsEnabledMessageCompanion(Provider<Dynamic> provider, Provider<SingleLiveEvent<List<SimpleVO>>> provider2, Provider<MutableLiveData<LoadingSelectionViewModelState>> provider3) {
        int i = 2 % 2;
        LoadingSelectionViewModel_Factory loadingSelectionViewModel_Factory = new LoadingSelectionViewModel_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return loadingSelectionViewModel_Factory;
    }
}
