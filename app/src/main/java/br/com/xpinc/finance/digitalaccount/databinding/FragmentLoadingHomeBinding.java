package br.com.xpinc.finance.digitalaccount.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentLoadingHomeBinding extends ViewDataBinding {

    @Bindable
    protected LoadingHomeViewModel ColorUtils;

    public abstract void ColorUtils(LoadingHomeViewModel loadingHomeViewModel);

    protected FragmentLoadingHomeBinding(Object obj, View view) {
        super(obj, view, 1);
    }
}
