package br.com.xpinc.preferencecenter.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PreferenceCenterCategoriesActivityBinding extends ViewDataBinding {
    public final LinearLayoutCompat ColorUtils;
    public final ItemPreferenceCenterBellBinding ColorUtilsCompanion;

    @Bindable
    protected PreferenceCenterCategoriesViewModel FlutterError;
    public final SomaXpErrorView IsEnabledMessage;
    public final SomaLoadingButton IsEnabledMessageCompanion;
    public final RecyclerView Messages_gKt;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaToolbar WakelockPlusApiCompanion;

    public abstract void IsEnabledMessage(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel);

    protected PreferenceCenterCategoriesActivityBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, SomaXpErrorView somaXpErrorView, ItemPreferenceCenterBellBinding itemPreferenceCenterBellBinding, LinearLayoutCompat linearLayoutCompat, RecyclerView recyclerView, SomaToolbar somaToolbar, SomaTextView somaTextView) {
        super(obj, view, 4);
        this.IsEnabledMessageCompanion = somaLoadingButton;
        this.IsEnabledMessage = somaXpErrorView;
        this.ColorUtilsCompanion = itemPreferenceCenterBellBinding;
        this.ColorUtils = linearLayoutCompat;
        this.Messages_gKt = recyclerView;
        this.WakelockPlusApiCompanion = somaToolbar;
        this.ToggleMessageCompanion = somaTextView;
    }
}
