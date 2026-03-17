package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceViewBoxInfoBinding extends ViewDataBinding {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final AppCompatImageView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    protected FinanceViewBoxInfoBinding(Object obj, View view, LinearLayout linearLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, AppCompatImageView appCompatImageView2, SomaTextView somaTextView5, SomaTextView somaTextView6, SomaTextView somaTextView7) {
        super(obj, view, 0);
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
        this.IsEnabledMessageCompanion = somaTextView3;
        this.Messages_gKt = somaTextView4;
        this.WakelockPlusApi = appCompatImageView2;
        this.ToggleMessage = somaTextView5;
        this.WakelockPlusApiCompanion = somaTextView6;
        this.ToggleMessageCompanion = somaTextView7;
    }

    public static FinanceViewBoxInfoBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessage(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static FinanceViewBoxInfoBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i;
        boolean z2;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.CoroutineDebuggingKt;
            z2 = false;
        } else {
            i = R.layout.CoroutineDebuggingKt;
            z2 = true;
        }
        FinanceViewBoxInfoBinding financeViewBoxInfoBinding = (FinanceViewBoxInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, i, viewGroup, z2, obj);
        int i4 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return financeViewBoxInfoBinding;
    }
}
