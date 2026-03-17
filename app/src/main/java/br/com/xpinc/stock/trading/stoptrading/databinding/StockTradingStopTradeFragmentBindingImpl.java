package br.com.xpinc.stock.trading.stoptrading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.trading.stoptrading.R;
import br.com.xpinc.stock.widget.input.options.InputBottomSheetOptionsView;
import br.com.xpinc.stock.widget.input.price.InputPriceView;
import br.com.xpinc.stock.widget.input.stepper.InputStepperView;
import com.xpinc.soma.buttons.SomaIconButton;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.toggles.SomaSwitch;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingStopTradeFragmentBindingImpl extends StockTradingStopTradeFragmentBinding {
    private static final SparseIntArray CoroutineDebuggingKt;
    private static final ViewDataBinding.IncludedLayouts ICustomTabsCallback = null;
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsService = 1;
    private long ICustomTabsCallbackDefault;
    private final ConstraintLayout _BOUNDARY;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        CoroutineDebuggingKt = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 3);
        sparseIntArray.put(R.id.ColorUtils, 4);
        sparseIntArray.put(R.id.ArtificialStackFrames, 5);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 6);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 7);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 8);
        sparseIntArray.put(R.id.Messages_gKt, 9);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 10);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 11);
        sparseIntArray.put(R.id.ICustomTabsCallback, 12);
        sparseIntArray.put(R.id.WakelockPlusApi, 13);
        sparseIntArray.put(R.id.ToggleMessage, 14);
        sparseIntArray.put(R.id.FlutterError, 15);
        sparseIntArray.put(R.id.IsEnabledMessage, 16);
        int i = ICustomTabsCallback_Parcel + 87;
        ICustomTabsCallbackStubProxy = i % 128;
        int i2 = i % 2;
    }

    public StockTradingStopTradeFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 17, ICustomTabsCallback, CoroutineDebuggingKt));
    }

    private StockTradingStopTradeFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaEditText) objArr[4], (SomaTextView) objArr[15], (SomaTextView) objArr[16], (SomaIconButton) objArr[11], (SomaIconButton) objArr[6], (SomaInputLayout) objArr[3], (InputPriceView) objArr[13], (InputPriceView) objArr[7], (InputPriceView) objArr[14], (InputPriceView) objArr[9], (InputStepperView) objArr[1], (InputBottomSheetOptionsView) objArr[2], (SomaTextView) objArr[10], (SomaTextView) objArr[5], (View) objArr[8], (SomaSwitch) objArr[12]);
        this.ICustomTabsCallbackDefault = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this._BOUNDARY = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallbackDefault = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallbackDefault != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ICustomTabsCallbackDefault = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsService + 55;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackStub;
        int i5 = i4 + 43;
        ICustomTabsService = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 73;
        ICustomTabsService = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
