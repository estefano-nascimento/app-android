package br.com.xpinc.pix.pix_charge.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel;
import com.xpinc.soma.toolbar.SomaProgressBar;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityPixChargeFlowBinding extends ViewDataBinding {

    @Bindable
    protected PixChargeFlowViewModel ColorUtils;
    public final FragmentContainerView ColorUtilsCompanion;
    public final SomaProgressBar FlutterError;
    public final SomaToolbar IsEnabledMessageCompanion;

    public abstract void IsEnabledMessageCompanion(PixChargeFlowViewModel pixChargeFlowViewModel);

    protected ActivityPixChargeFlowBinding(Object obj, View view, FragmentContainerView fragmentContainerView, SomaProgressBar somaProgressBar, SomaToolbar somaToolbar) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = fragmentContainerView;
        this.FlutterError = somaProgressBar;
        this.IsEnabledMessageCompanion = somaToolbar;
    }
}
