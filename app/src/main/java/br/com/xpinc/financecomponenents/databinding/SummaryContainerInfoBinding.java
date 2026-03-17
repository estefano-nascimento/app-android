package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SummaryContainerInfoBinding extends ViewDataBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView ToggleMessageCompanion;

    protected SummaryContainerInfoBinding(Object obj, View view, LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4) {
        super(obj, view, 0);
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtils = somaTextView2;
        this.IsEnabledMessageCompanion = somaTextView3;
        this.ToggleMessageCompanion = somaTextView4;
    }

    public static SummaryContainerInfoBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i2 % 128;
        SummaryContainerInfoBinding summaryContainerInfoBindingColorUtils = i2 % 2 == 0 ? ColorUtils(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent()) : ColorUtils(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i3 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return summaryContainerInfoBindingColorUtils;
        }
        throw null;
    }

    @Deprecated
    private static SummaryContainerInfoBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SummaryContainerInfoBinding summaryContainerInfoBinding = (SummaryContainerInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ITrustedWebActivityServiceDefault, viewGroup, true, obj);
        int i4 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return summaryContainerInfoBinding;
    }
}
