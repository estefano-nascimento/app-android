package br.com.xpinc.stock.trading.pretrading.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.LifecycleOwner;
import br.com.xpinc.stock.trading.pretrading.R;

/* JADX INFO: loaded from: classes4.dex */
public class OverviewDialogLoadingBindingImpl extends OverviewDialogLoadingBinding {
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion;
    private static final SparseIntArray ToggleMessage;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;
    private final OverviewDialogItemLoadingBinding ArtificialStackFrames;
    private final OverviewDialogItemLoadingBinding CoroutineDebuggingKt;
    private long Messages_gKt;
    private final LinearLayoutCompat ToggleMessageCompanion;
    private final LinearLayout WakelockPlusApi;
    private final OverviewDialogItemLoadingBinding WakelockPlusApiCodec;
    private final OverviewDialogItemLoadingBinding WakelockPlusApiCompanion;
    private final OverviewDialogItemLoadingBinding WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final OverviewDialogItemLoadingBinding WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final OverviewDialogItemLoadingBinding WakelockPlusApiCompanioncodec2;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(13);
        IsEnabledMessageCompanion = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"overview_dialog_item_loading", "overview_dialog_item_loading", "overview_dialog_item_loading", "overview_dialog_item_loading", "overview_dialog_item_loading", "overview_dialog_item_loading", "overview_dialog_item_loading"}, new int[]{2, 3, 4, 5, 6, 7, 8}, new int[]{R.layout.IsEnabledMessage, R.layout.IsEnabledMessage, R.layout.IsEnabledMessage, R.layout.IsEnabledMessage, R.layout.IsEnabledMessage, R.layout.IsEnabledMessage, R.layout.IsEnabledMessage});
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessage, 9);
        sparseIntArray.put(R.id.FlutterError, 10);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 11);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 12);
        int i = ICustomTabsCallback + 103;
        _CREATION = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public OverviewDialogLoadingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 13, IsEnabledMessageCompanion, ToggleMessage));
    }

    private OverviewDialogLoadingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (View) objArr[9], (ConstraintLayout) objArr[10], (CardView) objArr[11], (CardView) objArr[12]);
        this.Messages_gKt = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApi = linearLayout;
        linearLayout.setTag(null);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[1];
        this.ToggleMessageCompanion = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        OverviewDialogItemLoadingBinding overviewDialogItemLoadingBinding = (OverviewDialogItemLoadingBinding) objArr[2];
        this.WakelockPlusApiCompanion = overviewDialogItemLoadingBinding;
        setContainedBinding(overviewDialogItemLoadingBinding);
        OverviewDialogItemLoadingBinding overviewDialogItemLoadingBinding2 = (OverviewDialogItemLoadingBinding) objArr[3];
        this.WakelockPlusApiCodec = overviewDialogItemLoadingBinding2;
        setContainedBinding(overviewDialogItemLoadingBinding2);
        OverviewDialogItemLoadingBinding overviewDialogItemLoadingBinding3 = (OverviewDialogItemLoadingBinding) objArr[4];
        this.WakelockPlusApiCompanioncodec2 = overviewDialogItemLoadingBinding3;
        setContainedBinding(overviewDialogItemLoadingBinding3);
        OverviewDialogItemLoadingBinding overviewDialogItemLoadingBinding4 = (OverviewDialogItemLoadingBinding) objArr[5];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = overviewDialogItemLoadingBinding4;
        setContainedBinding(overviewDialogItemLoadingBinding4);
        OverviewDialogItemLoadingBinding overviewDialogItemLoadingBinding5 = (OverviewDialogItemLoadingBinding) objArr[6];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = overviewDialogItemLoadingBinding5;
        setContainedBinding(overviewDialogItemLoadingBinding5);
        OverviewDialogItemLoadingBinding overviewDialogItemLoadingBinding6 = (OverviewDialogItemLoadingBinding) objArr[7];
        this.ArtificialStackFrames = overviewDialogItemLoadingBinding6;
        setContainedBinding(overviewDialogItemLoadingBinding6);
        OverviewDialogItemLoadingBinding overviewDialogItemLoadingBinding7 = (OverviewDialogItemLoadingBinding) objArr[8];
        this.CoroutineDebuggingKt = overviewDialogItemLoadingBinding7;
        setContainedBinding(overviewDialogItemLoadingBinding7);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 1L;
        }
        this.WakelockPlusApiCompanion.invalidateAll();
        this.WakelockPlusApiCodec.invalidateAll();
        this.WakelockPlusApiCompanioncodec2.invalidateAll();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.invalidateAll();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.invalidateAll();
        this.ArtificialStackFrames.invalidateAll();
        this.CoroutineDebuggingKt.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.Messages_gKt != 0) {
                return true;
            }
            return this.WakelockPlusApiCompanion.hasPendingBindings() || this.WakelockPlusApiCodec.hasPendingBindings() || this.WakelockPlusApiCompanioncodec2.hasPendingBindings() || this.WakelockPlusApiCompanionExternalSyntheticLambda0.hasPendingBindings() || this.WakelockPlusApiCompanionExternalSyntheticLambda1.hasPendingBindings() || this.ArtificialStackFrames.hasPendingBindings() || this.CoroutineDebuggingKt.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 125;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        super.setLifecycleOwner(lifecycleOwner);
        this.WakelockPlusApiCompanion.setLifecycleOwner(lifecycleOwner);
        this.WakelockPlusApiCodec.setLifecycleOwner(lifecycleOwner);
        this.WakelockPlusApiCompanioncodec2.setLifecycleOwner(lifecycleOwner);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setLifecycleOwner(lifecycleOwner);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setLifecycleOwner(lifecycleOwner);
        this.ArtificialStackFrames.setLifecycleOwner(lifecycleOwner);
        this.CoroutineDebuggingKt.setLifecycleOwner(lifecycleOwner);
        int i4 = ICustomTabsCallbackDefault + 57;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.Messages_gKt = 0L;
        }
        executeBindingsOn(this.WakelockPlusApiCompanion);
        executeBindingsOn(this.WakelockPlusApiCodec);
        executeBindingsOn(this.WakelockPlusApiCompanioncodec2);
        executeBindingsOn(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        executeBindingsOn(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        executeBindingsOn(this.ArtificialStackFrames);
        executeBindingsOn(this.CoroutineDebuggingKt);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 115;
        int i4 = i3 % 128;
        ICustomTabsCallbackDefault = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 55;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault;
        int i5 = i4 + 93;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 77;
        _BOUNDARY = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
