package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FinanceXpCardBalanceViewBinding extends ViewDataBinding {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final SomaHideableTextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final ImageView IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final SomaHideableTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    protected FinanceXpCardBalanceViewBinding(Object obj, View view, CardView cardView, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, SomaHideableTextView somaHideableTextView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaHideableTextView somaHideableTextView2, SomaTextView somaTextView3, View view2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = cardView;
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessage = imageView2;
        this.ColorUtils = somaHideableTextView;
        this.ToggleMessageCompanion = somaTextView;
        this.WakelockPlusApi = somaTextView2;
        this.ToggleMessage = somaHideableTextView2;
        this.WakelockPlusApiCompanion = somaTextView3;
        this.Messages_gKt = view2;
    }

    public static FinanceXpCardBalanceViewBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        FinanceXpCardBalanceViewBinding financeXpCardBalanceViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return financeXpCardBalanceViewBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static FinanceXpCardBalanceViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        FinanceXpCardBalanceViewBinding financeXpCardBalanceViewBinding = (FinanceXpCardBalanceViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ICustomTabsCallbackStubProxy, viewGroup, true, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return financeXpCardBalanceViewBinding;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
