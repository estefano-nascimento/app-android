package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.daimajia.swipe.SwipeLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceCardTextDefaultViewBinding extends ViewDataBinding {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final SomaTextView ColorUtils;
    public final Guideline ColorUtilsCompanion;
    public final CardView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    public final SwipeLayout WakelockPlusApiCompanionExternalSyntheticLambda0;

    protected FinanceCardTextDefaultViewBinding(Object obj, View view, CardView cardView, ConstraintLayout constraintLayout, Guideline guideline, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5, SomaTextView somaTextView6, View view2, SwipeLayout swipeLayout) {
        super(obj, view, 0);
        this.FlutterError = cardView;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = guideline;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
        this.ToggleMessageCompanion = somaTextView3;
        this.Messages_gKt = somaTextView4;
        this.ToggleMessage = somaTextView5;
        this.WakelockPlusApiCompanion = somaTextView6;
        this.WakelockPlusApi = view2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = swipeLayout;
    }

    public static FinanceCardTextDefaultViewBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 61;
        ArtificialStackFrames = i2 % 128;
        return IsEnabledMessageCompanion(layoutInflater, viewGroup, i2 % 2 == 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static FinanceCardTextDefaultViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        FinanceCardTextDefaultViewBinding financeCardTextDefaultViewBinding = (FinanceCardTextDefaultViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.WakelockPlusApiCodec, viewGroup, true, obj);
        int i4 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 53 / 0;
        }
        return financeCardTextDefaultViewBinding;
    }
}
