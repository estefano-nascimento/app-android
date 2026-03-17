package br.com.xpinc.stock.widget.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class OverviewDialogBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    public final SomaLoadingButton ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final View FlutterError;
    public final SomaDialog IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final RecyclerView ToggleMessage;
    public final SomaTextView WakelockPlusApiCompanion;

    protected OverviewDialogBinding(Object obj, View view, View view2, ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaDialog somaDialog, SomaLoadingButton somaLoadingButton, RecyclerView recyclerView, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.FlutterError = view2;
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = appCompatImageView;
        this.IsEnabledMessage = somaDialog;
        this.ColorUtils = somaLoadingButton;
        this.ToggleMessage = recyclerView;
        this.WakelockPlusApiCompanion = somaTextView;
    }

    public static OverviewDialogBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DataBindingComponent defaultComponent = DataBindingUtil.getDefaultComponent();
        if (i3 == 0) {
            return IsEnabledMessage(view, defaultComponent);
        }
        IsEnabledMessage(view, defaultComponent);
        throw null;
    }

    @Deprecated
    private static OverviewDialogBinding IsEnabledMessage(View view, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        OverviewDialogBinding overviewDialogBinding = (OverviewDialogBinding) bind(obj, view, R.layout.IEngagementSignalsCallback);
        int i4 = Messages_gKt + 57;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return overviewDialogBinding;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
