package br.com.xpinc.credit.component.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.credit.component.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewBulletBindingImpl extends ViewBulletBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long ColorUtilsCompanion;
    private final RelativeLayout ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtils, 1);
        sparseIntArray.put(R.id.FlutterError, 2);
        int i = Messages_gKt + 13;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public ViewBulletBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtils, IsEnabledMessage));
    }

    private ViewBulletBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[1], (SomaTextView) objArr[2]);
        this.ColorUtilsCompanion = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.ToggleMessage = relativeLayout;
        relativeLayout.setTag(null);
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
        int i3 = WakelockPlusApiCompanion;
        int i4 = i3 + 103;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 101;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 53;
        int i5 = i4 % 128;
        WakelockPlusApiCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 7;
        ToggleMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 16 / 0;
        }
        return false;
    }
}
