package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetFilterSelectionBindingImpl extends BottomSheetFilterSelectionBinding {
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ToggleMessage;
    private final LinearLayout WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21, 1);
        sparseIntArray.put(R.id.AudioAttributesImplApi21Parcelizer, 2);
        sparseIntArray.put(R.id.AudioAttributesImplBaseParcelizer, 3);
        int i = WakelockPlusApiCompanion + 111;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public BottomSheetFilterSelectionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, IsEnabledMessageCompanion, ColorUtils));
    }

    private BottomSheetFilterSelectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (RadioGroup) objArr[2], (SomaButton) objArr[3], (SomaTextView) objArr[1]);
        this.ToggleMessage = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApi = linearLayout;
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
        int i3 = Messages_gKt + 115;
        int i4 = i3 % 128;
        WakelockPlusApiCompanioncodec2 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 103;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2 + 9;
        int i5 = i4 % 128;
        Messages_gKt = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 7;
        WakelockPlusApiCompanioncodec2 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
