package br.com.xpinc.finance.transference.ted.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.xpinc.soma.toolbar.SomaProgressBar;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityTransferenceUsingAgencyAndAccountBinding extends ViewDataBinding {
    public final SomaProgressBar ColorUtils;
    public final FragmentContainerView FlutterError;
    public final SomaToolbar IsEnabledMessage;

    protected ActivityTransferenceUsingAgencyAndAccountBinding(Object obj, View view, SomaProgressBar somaProgressBar, SomaToolbar somaToolbar, FragmentContainerView fragmentContainerView) {
        super(obj, view, 0);
        this.ColorUtils = somaProgressBar;
        this.IsEnabledMessage = somaToolbar;
        this.FlutterError = fragmentContainerView;
    }
}
