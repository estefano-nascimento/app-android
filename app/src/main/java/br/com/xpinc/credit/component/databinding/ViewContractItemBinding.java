package br.com.xpinc.credit.component.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.R;
import br.com.xpinc.credit.component.ui.LoadingIconButton;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewContractItemBinding extends ViewDataBinding {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaBadgeNotification ColorUtils;
    public final LoadingIconButton ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final RecyclerView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    protected ViewContractItemBinding(Object obj, View view, SomaBadgeNotification somaBadgeNotification, LoadingIconButton loadingIconButton, SomaButton somaButton, RecyclerView recyclerView, SomaTextView somaTextView, SomaTextView somaTextView2, View view2) {
        super(obj, view, 0);
        this.ColorUtils = somaBadgeNotification;
        this.ColorUtilsCompanion = loadingIconButton;
        this.FlutterError = somaButton;
        this.IsEnabledMessage = recyclerView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.WakelockPlusApi = somaTextView2;
        this.WakelockPlusApiCompanion = view2;
    }

    public static ViewContractItemBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ViewContractItemBinding viewContractItemBindingFlutterError = FlutterError(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = ToggleMessageCompanion + 85;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewContractItemBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static ViewContractItemBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return (ViewContractItemBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.FlutterError, viewGroup, false, obj);
    }
}
