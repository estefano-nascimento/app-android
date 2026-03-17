package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.xpinc.soma.toolbar.SomaProgressBar;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityToOtherOwnershipDigitalAccountTransferenceBinding extends ViewDataBinding {
    public final SomaToolbar ColorUtils;
    public final SomaProgressBar ColorUtilsCompanion;
    public final FragmentContainerView FlutterError;

    protected ActivityToOtherOwnershipDigitalAccountTransferenceBinding(Object obj, View view, SomaProgressBar somaProgressBar, SomaToolbar somaToolbar, FragmentContainerView fragmentContainerView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaProgressBar;
        this.ColorUtils = somaToolbar;
        this.FlutterError = fragmentContainerView;
    }
}
