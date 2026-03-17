package br.com.xpinc.finance.transference.ui.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ui.components.R;
import br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomSheetTransferAccountConfirmationBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final SummaryContainerInfoView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ImageView IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;

    protected BottomSheetTransferAccountConfirmationBinding(Object obj, View view, SomaButton somaButton, LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView, SummaryContainerInfoView summaryContainerInfoView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaButton;
        this.IsEnabledMessageCompanion = linearLayout;
        this.IsEnabledMessage = imageView;
        this.FlutterError = somaTextView;
        this.ColorUtils = summaryContainerInfoView;
    }

    public static BottomSheetTransferAccountConfirmationBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetTransferAccountConfirmationBinding bottomSheetTransferAccountConfirmationBindingColorUtils = ColorUtils(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanion + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return bottomSheetTransferAccountConfirmationBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static BottomSheetTransferAccountConfirmationBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        return (BottomSheetTransferAccountConfirmationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, i2 % 2 != 0, obj);
    }
}
