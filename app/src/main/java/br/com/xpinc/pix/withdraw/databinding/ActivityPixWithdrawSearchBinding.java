package br.com.xpinc.pix.withdraw.databinding;

import android.view.View;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.textfield.SomaAutoCompleteTextView;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputDropdown;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityPixWithdrawSearchBinding extends ViewDataBinding {
    public final SomaAutoCompleteTextView ColorUtils;

    @Bindable
    protected PixWithdrawSearchViewModel ColorUtilsCompanion;
    public final SomaAutoCompleteTextView FlutterError;
    public final SomaButton IsEnabledMessage;
    public final SomaCheckBox IsEnabledMessageCompanion;
    public final SomaEditText Messages_gKt;
    public final SomaInputDropdown ToggleMessage;
    public final SomaCheckBox ToggleMessageCompanion;
    public final SomaInputDropdown WakelockPlusApi;
    public final SomaToolbar WakelockPlusApiCompanion;
    public final SomaInputLayout WakelockPlusApiCompanionExternalSyntheticLambda1;

    public abstract void IsEnabledMessageCompanion(PixWithdrawSearchViewModel pixWithdrawSearchViewModel);

    protected ActivityPixWithdrawSearchBinding(Object obj, View view, SomaAutoCompleteTextView somaAutoCompleteTextView, SomaAutoCompleteTextView somaAutoCompleteTextView2, SomaButton somaButton, SomaCheckBox somaCheckBox, SomaCheckBox somaCheckBox2, SomaEditText somaEditText, SomaInputDropdown somaInputDropdown, SomaInputDropdown somaInputDropdown2, SomaToolbar somaToolbar, SomaInputLayout somaInputLayout) {
        super(obj, view, 3);
        this.ColorUtils = somaAutoCompleteTextView;
        this.FlutterError = somaAutoCompleteTextView2;
        this.IsEnabledMessage = somaButton;
        this.IsEnabledMessageCompanion = somaCheckBox;
        this.ToggleMessageCompanion = somaCheckBox2;
        this.Messages_gKt = somaEditText;
        this.WakelockPlusApi = somaInputDropdown;
        this.ToggleMessage = somaInputDropdown2;
        this.WakelockPlusApiCompanion = somaToolbar;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaInputLayout;
    }
}
