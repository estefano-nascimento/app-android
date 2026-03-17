package br.com.xp.productoperations.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.OrderHeader;
import br.com.xp.components.XPNotify;
import br.com.xp.components.XPOrderDatePickerView;
import br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerInvestmentFlowViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentInvestmentFlowDatePickerBinding extends ViewDataBinding {

    @Bindable
    protected DatePickerInvestmentFlowViewModel ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final TextView FlutterError;
    public final OrderHeader IsEnabledMessage;
    public final XPOrderDatePickerView IsEnabledMessageCompanion;
    public final SomaLoadingButton Messages_gKt;
    public final XPNotify WakelockPlusApi;

    public abstract void FlutterError(DatePickerInvestmentFlowViewModel datePickerInvestmentFlowViewModel);

    protected FragmentInvestmentFlowDatePickerBinding(Object obj, View view, XPOrderDatePickerView xPOrderDatePickerView, LinearLayout linearLayout, OrderHeader orderHeader, TextView textView, SomaLoadingButton somaLoadingButton, XPNotify xPNotify) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = xPOrderDatePickerView;
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessage = orderHeader;
        this.FlutterError = textView;
        this.Messages_gKt = somaLoadingButton;
        this.WakelockPlusApi = xPNotify;
    }
}
