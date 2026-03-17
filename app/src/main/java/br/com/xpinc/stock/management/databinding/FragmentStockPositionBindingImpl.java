package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.LifecycleOwner;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.management.BR;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import com.xpinc.soma.dialog.SomaDialog;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentStockPositionBindingImpl extends FragmentStockPositionBinding {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY;
    private static int _CREATION;
    private final ConstraintLayout ArtificialStackFrames;
    private final ConstraintLayout ICustomTabsCallback;
    private long WakelockPlusApiCodec;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(12);
        WakelockPlusApiCompanionExternalSyntheticLambda0 = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"fragment_stock_position_loading_state"}, new int[]{7}, new int[]{R.layout.WakelockPlusApiCompanion});
        includedLayouts.setIncludes(2, new String[]{"include_stock_position_header", "include_stock_position_footer"}, new int[]{4, 6}, new int[]{R.layout.WakelockPlusApiCodec, R.layout.WakelockPlusApiCompanioncodec2});
        includedLayouts.setIncludes(3, new String[]{"view_position_diaolog_description"}, new int[]{5}, new int[]{R.layout.ICustomTabsCallback});
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 8);
        sparseIntArray.put(R.id.IPostMessageService, 9);
        sparseIntArray.put(R.id.ToggleMessage, 10);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 11);
        int i = _CREATION + 121;
        ICustomTabsCallbackDefault = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public FragmentStockPositionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 12, WakelockPlusApiCompanionExternalSyntheticLambda0, WakelockPlusApiCompanioncodec2));
    }

    private FragmentStockPositionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (FrameLayout) objArr[10], (ViewPositionDiaologDescriptionBinding) objArr[5], (SomaXpFeedbackMessageView) objArr[11], (IncludeStockPositionFooterBinding) objArr[6], (IncludeStockPositionHeaderBinding) objArr[4], (XPStatusView) objArr[8], (FragmentStockPositionLoadingStateBinding) objArr[7], (SomaDialog) objArr[9], (ViewFlipper) objArr[1], (FrameLayout) objArr[3]);
        this.WakelockPlusApiCodec = -1L;
        setContainedBinding(this.IsEnabledMessageCompanion);
        setContainedBinding(this.ColorUtilsCompanion);
        setContainedBinding(this.FlutterError);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ArtificialStackFrames = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[2];
        this.ICustomTabsCallback = constraintLayout2;
        constraintLayout2.setTag(null);
        setContainedBinding(this.WakelockPlusApiCompanion);
        this.Messages_gKt.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 32L;
        }
        this.FlutterError.invalidateAll();
        this.IsEnabledMessageCompanion.invalidateAll();
        this.ColorUtilsCompanion.invalidateAll();
        this.WakelockPlusApiCompanion.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.WakelockPlusApiCodec != 0) {
                return true;
            }
            return this.FlutterError.hasPendingBindings() || this.IsEnabledMessageCompanion.hasPendingBindings() || this.ColorUtilsCompanion.hasPendingBindings() || this.WakelockPlusApiCompanion.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 91;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.IsEnabledMessage == i) {
                int i4 = CoroutineDebuggingKt + 107;
                _BOUNDARY = i4 % 128;
                int i5 = i4 % 2;
                z = true;
                FlutterError((StockPositionFragmentViewModel) obj);
            } else {
                z = false;
            }
            int i6 = _BOUNDARY + 39;
            CoroutineDebuggingKt = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 8 / 0;
            }
            return z;
        }
        int i8 = BR.IsEnabledMessage;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.databinding.FragmentStockPositionBinding
    public final void FlutterError(StockPositionFragmentViewModel stockPositionFragmentViewModel) {
        this.WakelockPlusApi = stockPositionFragmentViewModel;
        synchronized (this) {
            this.WakelockPlusApiCodec |= 16;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 19;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        super.setLifecycleOwner(lifecycleOwner);
        this.FlutterError.setLifecycleOwner(lifecycleOwner);
        this.IsEnabledMessageCompanion.setLifecycleOwner(lifecycleOwner);
        this.ColorUtilsCompanion.setLifecycleOwner(lifecycleOwner);
        this.WakelockPlusApiCompanion.setLifecycleOwner(lifecycleOwner);
        int i4 = _BOUNDARY + 83;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _BOUNDARY;
        int i5 = i4 + 89;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        if (i == 0) {
            return ColorUtils(i2);
        }
        if (i == 1) {
            return FlutterError(i2);
        }
        if (i == 2) {
            return IsEnabledMessage(i2);
        }
        int i7 = i4 + 47;
        CoroutineDebuggingKt = i7 % 128;
        int i8 = i7 % 2;
        if (i == 3) {
            return ColorUtilsCompanion(i2);
        }
        int i9 = i4 + 9;
        CoroutineDebuggingKt = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCodec |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCodec |= 2;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCodec |= 4;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCodec |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApiCodec;
            this.WakelockPlusApiCodec = 0L;
        }
        StockPositionFragmentViewModel stockPositionFragmentViewModel = this.WakelockPlusApi;
        if ((j & 48) != 0) {
            this.IsEnabledMessageCompanion.ColorUtils(stockPositionFragmentViewModel);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(stockPositionFragmentViewModel);
            this.FlutterError.FlutterError(stockPositionFragmentViewModel);
        }
        executeBindingsOn(this.FlutterError);
        executeBindingsOn(this.IsEnabledMessageCompanion);
        executeBindingsOn(this.ColorUtilsCompanion);
        executeBindingsOn(this.WakelockPlusApiCompanion);
    }
}
