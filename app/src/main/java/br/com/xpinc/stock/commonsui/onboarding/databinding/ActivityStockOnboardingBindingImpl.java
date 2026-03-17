package br.com.xpinc.stock.commonsui.onboarding.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.sliders.SomaXpPresentationSlider;
import br.com.xpinc.stock.commonsui.onboarding.R;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityStockOnboardingBindingImpl extends ActivityStockOnboardingBinding {
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private long ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.id.FlutterError, 1);
        int i = ToggleMessageCompanion + 75;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ActivityStockOnboardingBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessage, ColorUtils));
    }

    private ActivityStockOnboardingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaXpPresentationSlider) objArr[1]);
        this.ColorUtilsCompanion = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.FlutterError = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtilsCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtilsCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ColorUtilsCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 121;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage;
        int i5 = i4 + 103;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 111;
        Messages_gKt = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
