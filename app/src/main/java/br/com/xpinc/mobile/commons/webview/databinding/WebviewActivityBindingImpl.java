package br.com.xpinc.mobile.commons.webview.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.commons.webview.R;
import br.com.xpinc.mobile.commons.webview.component.WebView;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public class WebviewActivityBindingImpl extends WebviewActivityBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final ConstraintLayout ToggleMessage;
    private long WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 2);
        sparseIntArray.put(R.id.ColorUtils, 3);
        sparseIntArray.put(R.id.IsEnabledMessage, 4);
        int i = Messages_gKt + 31;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public WebviewActivityBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ColorUtilsCompanion, WakelockPlusApiCompanion));
    }

    private WebviewActivityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaProgressView) objArr[3], (SomaXpErrorView) objArr[4], (SomaToolbar) objArr[1], (WebView) objArr[2]);
        this.WakelockPlusApi = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApi != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApi = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        int i4 = i3 % 128;
        WakelockPlusApiCompanioncodec2 = i4;
        boolean z = i3 % 2 == 0;
        int i5 = i4 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        int i5 = i4 % 128;
        WakelockPlusApiCompanioncodec2 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
