package br.com.xp.productoperations.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPSuccessHeader;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellItemView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityAcquisitionSuccessBinding extends ViewDataBinding {
    public final View ArtificialStackFrames;
    public final LinearLayout ColorUtils;
    public final SomaCellItemView ColorUtilsCompanion;
    public final TextView FlutterError;
    public final SomaButton IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final Toolbar ToggleMessage;
    public final XPSuccessHeader ToggleMessageCompanion;
    public final LinearLayout WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    protected ActivityAcquisitionSuccessBinding(Object obj, View view, SomaButton somaButton, SomaCellItemView somaCellItemView, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, LinearLayout linearLayout3, XPSuccessHeader xPSuccessHeader, TextView textView2, Toolbar toolbar, View view2, View view3) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaButton;
        this.ColorUtilsCompanion = somaCellItemView;
        this.ColorUtils = linearLayout;
        this.IsEnabledMessageCompanion = linearLayout2;
        this.FlutterError = textView;
        this.WakelockPlusApi = linearLayout3;
        this.ToggleMessageCompanion = xPSuccessHeader;
        this.Messages_gKt = textView2;
        this.ToggleMessage = toolbar;
        this.WakelockPlusApiCompanion = view2;
        this.ArtificialStackFrames = view3;
    }
}
