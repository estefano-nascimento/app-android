package br.com.xpinc.preferencecenter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.preferencecenter.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemPreferenceCenterDescriptionBindingImpl extends ItemPreferenceCenterDescriptionBinding {
    private static final SparseIntArray FlutterError;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;
    private long ColorUtils;
    private final FrameLayout ColorUtilsCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.id.Messages_gKt, 1);
        int i = ToggleMessageCompanion + 17;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public ItemPreferenceCenterDescriptionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessageCompanion, FlutterError));
    }

    private ItemPreferenceCenterDescriptionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1]);
        this.ColorUtils = -1L;
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.ColorUtilsCompanion = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ColorUtils = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ColorUtils != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ColorUtils = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 83;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApi + 117;
        int i5 = i4 % 128;
        Messages_gKt = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 117;
        WakelockPlusApi = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 77 / 0;
        }
        return false;
    }
}
