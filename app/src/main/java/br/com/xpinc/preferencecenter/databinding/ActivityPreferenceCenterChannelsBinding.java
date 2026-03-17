package br.com.xpinc.preferencecenter.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityPreferenceCenterChannelsBinding extends ViewDataBinding {
    public final LinearLayout ColorUtils;
    public final SomaXpErrorView ColorUtilsCompanion;
    public final SomaLoadingButton FlutterError;
    public final RecyclerView IsEnabledMessage;

    @Bindable
    protected PreferenceCenterChannelsViewModel IsEnabledMessageCompanion;
    public final SomaToolbar WakelockPlusApiCompanion;

    public abstract void ColorUtilsCompanion(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel);

    protected ActivityPreferenceCenterChannelsBinding(Object obj, View view, SomaLoadingButton somaLoadingButton, SomaXpErrorView somaXpErrorView, LinearLayout linearLayout, RecyclerView recyclerView, SomaToolbar somaToolbar) {
        super(obj, view, 3);
        this.FlutterError = somaLoadingButton;
        this.ColorUtilsCompanion = somaXpErrorView;
        this.ColorUtils = linearLayout;
        this.IsEnabledMessage = recyclerView;
        this.WakelockPlusApiCompanion = somaToolbar;
    }
}
