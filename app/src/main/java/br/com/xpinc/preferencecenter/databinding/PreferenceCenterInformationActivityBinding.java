package br.com.xpinc.preferencecenter.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.preferencecenter.information.presentation.PreferenceCenterInformationViewModel;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PreferenceCenterInformationActivityBinding extends ViewDataBinding {

    @Bindable
    protected PreferenceCenterInformationViewModel ColorUtils;
    public final SomaToolbar ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaXpErrorView IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;

    public abstract void ColorUtilsCompanion(PreferenceCenterInformationViewModel preferenceCenterInformationViewModel);

    protected PreferenceCenterInformationActivityBinding(Object obj, View view, SomaXpErrorView somaXpErrorView, RecyclerView recyclerView, LinearLayout linearLayout, SomaToolbar somaToolbar) {
        super(obj, view, 1);
        this.IsEnabledMessage = somaXpErrorView;
        this.IsEnabledMessageCompanion = recyclerView;
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = somaToolbar;
    }
}
