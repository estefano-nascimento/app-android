package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.toggles.SomaXpCheckboxTermConditionsView;
import com.xpinc.soma.toggles.SomaCheckBox;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CheckboxDigitalAccountActivationBinding extends ViewDataBinding {
    public final SomaCheckBox ColorUtilsCompanion;
    public final SomaXpCheckboxTermConditionsView FlutterError;
    public final LinearLayout IsEnabledMessageCompanion;

    protected CheckboxDigitalAccountActivationBinding(Object obj, View view, LinearLayout linearLayout, SomaCheckBox somaCheckBox, SomaXpCheckboxTermConditionsView somaXpCheckboxTermConditionsView) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = somaCheckBox;
        this.FlutterError = somaXpCheckboxTermConditionsView;
    }
}
