package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicFavoriteAssetsEmptyBindingImpl extends ViewDynamicFavoriteAssetsEmptyBinding {
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static final SparseIntArray Messages_gKt;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long ToggleMessage;
    private final LinearLayout ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26, 2);
        sparseIntArray.put(R.id.ICustomTabsService, 3);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 4);
        int i = WakelockPlusApiCompanion + 99;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicFavoriteAssetsEmptyBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, IsEnabledMessage, Messages_gKt));
    }

    private ViewDynamicFavoriteAssetsEmptyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[4], (SomaTextView) objArr[3], (ImageView) objArr[1], (SomaTextView) objArr[2]);
        this.ToggleMessage = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ToggleMessageCompanion = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessage = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessage = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 13;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 75;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 15 / 0;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        int i5 = i4 % 128;
        WakelockPlusApiCodec = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
