package br.com.xpinc.stock.trading.termtrading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import br.com.xpinc.stock.trading.termtrading.BR;
import br.com.xpinc.stock.trading.termtrading.R;
import br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import br.com.xpinc.stock.widget.input.stepper.InputStepperView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingTermTradeFragmentBindingImpl extends StockTradingTermTradeFragmentBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray ToggleMessage;
    private static int WakelockPlusApiCodec = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long Messages_gKt;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(8);
        WakelockPlusApiCompanion = includedLayouts;
        includedLayouts.setIncludes(0, new String[]{"stock_trading_term_trade_list_loading_state"}, new int[]{1}, new int[]{R.layout.ColorUtilsCompanion});
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 2);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 3);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 4);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 5);
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 6);
        sparseIntArray.put(R.id.ICustomTabsService, 7);
        int i = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public StockTradingTermTradeFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, WakelockPlusApiCompanion, ToggleMessage));
    }

    private StockTradingTermTradeFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (InputPriceView) objArr[3], (InputStepperView) objArr[2], (FeedbackLayoutView) objArr[7], (StockTradingTermTradeListLoadingStateBinding) objArr[1], (RecyclerView) objArr[6], (SomaTextView) objArr[4], (SomaTextView) objArr[5]);
        this.Messages_gKt = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = constraintLayout;
        constraintLayout.setTag(null);
        setContainedBinding(this.IsEnabledMessageCompanion);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 2L;
        }
        this.IsEnabledMessageCompanion.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.Messages_gKt != 0) {
                return true;
            }
            return this.IsEnabledMessageCompanion.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.setLifecycleOwner(lifecycleOwner);
        this.IsEnabledMessageCompanion.setLifecycleOwner(lifecycleOwner);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames;
        int i5 = i4 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
        if (i != 0) {
            int i6 = i4 + 35;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        boolean zColorUtils = ColorUtils(i2);
        int i8 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 32 / 0;
        }
        return zColorUtils;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.Messages_gKt = 0L;
        }
        executeBindingsOn(this.IsEnabledMessageCompanion);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        int i4 = i3 % 128;
        ArtificialStackFrames = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }
}
