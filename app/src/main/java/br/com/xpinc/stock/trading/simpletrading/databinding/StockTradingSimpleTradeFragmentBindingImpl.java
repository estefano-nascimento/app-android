package br.com.xpinc.stock.trading.simpletrading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.simpletrading.R;
import br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import br.com.xpinc.stock.widget.input.stepper.InputStepperView;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingSimpleTradeFragmentBindingImpl extends StockTradingSimpleTradeFragmentBinding {
    private static int ICustomTabsCallbackDefault = 1;
    private static final SparseIntArray ToggleMessageCompanion;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int WakelockPlusApiCompanioncodec2;
    private long ArtificialStackFrames;
    private final ConstraintLayout WakelockPlusApiCodec;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessageCompanion, 1);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 3);
        sparseIntArray.put(R.id.ToggleMessage, 4);
        sparseIntArray.put(R.id.ColorUtils, 5);
        sparseIntArray.put(R.id.FlutterError, 6);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 7);
        sparseIntArray.put(R.id.IsEnabledMessage, 8);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 == 0) {
            int i2 = 84 / 0;
        }
    }

    public StockTradingSimpleTradeFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, WakelockPlusApi, ToggleMessageCompanion));
    }

    private StockTradingSimpleTradeFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaEditText) objArr[6], (SomaTextView) objArr[7], (SomaTextView) objArr[8], (SomaInputLayout) objArr[5], (InputPriceView) objArr[2], (InputStepperView) objArr[1], (InputBottomSheetOptionsView) objArr[4], (View) objArr[3]);
        this.ArtificialStackFrames = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCodec = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ArtificialStackFrames = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ArtificialStackFrames != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ArtificialStackFrames = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallbackDefault + 63;
        int i4 = i3 % 128;
        WakelockPlusApiCompanioncodec2 = i4;
        boolean z = i3 % 2 == 0;
        int i5 = i4 + 125;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault + 35;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 57;
        ICustomTabsCallbackDefault = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 36 / 0;
        }
        return false;
    }
}
