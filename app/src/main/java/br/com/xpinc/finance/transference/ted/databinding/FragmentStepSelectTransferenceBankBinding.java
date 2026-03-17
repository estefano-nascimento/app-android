package br.com.xpinc.finance.transference.ted.databinding;

import android.view.View;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankViewModel;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStepSelectTransferenceBankBinding extends ViewDataBinding {
    public final SomaXpErrorView ColorUtils;
    public final SomaXpSimpleFilterView ColorUtilsCompanion;

    @Bindable
    protected StepSelectTransferenceBankViewModel FlutterError;
    public final Guideline IsEnabledMessage;
    public final Guideline IsEnabledMessageCompanion;
    public final RecyclerView WakelockPlusApi;

    public abstract void FlutterError(StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel);

    protected FragmentStepSelectTransferenceBankBinding(Object obj, View view, SomaXpErrorView somaXpErrorView, SomaXpSimpleFilterView somaXpSimpleFilterView, Guideline guideline, Guideline guideline2, RecyclerView recyclerView) {
        super(obj, view, 1);
        this.ColorUtils = somaXpErrorView;
        this.ColorUtilsCompanion = somaXpSimpleFilterView;
        this.IsEnabledMessage = guideline;
        this.IsEnabledMessageCompanion = guideline2;
        this.WakelockPlusApi = recyclerView;
    }
}
