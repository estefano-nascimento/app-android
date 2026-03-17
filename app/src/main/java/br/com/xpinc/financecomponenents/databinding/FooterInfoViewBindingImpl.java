package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FooterInfoViewBindingImpl extends FooterInfoViewBinding {
    private static final SparseIntArray ColorUtilsCompanion;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;
    private final RelativeLayout FlutterError;
    private long IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.id.IMediaControllerCallback, 1);
        int i = WakelockPlusApiCompanion + 85;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public FooterInfoViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessage, ColorUtilsCompanion));
    }

    private FooterInfoViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaTextView) objArr[1]);
        this.IsEnabledMessageCompanion = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.FlutterError = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 35;
        int i4 = i3 % 128;
        WakelockPlusApi = i4;
        boolean z = !(i3 % 2 != 0);
        int i5 = i4 + 125;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 37;
        WakelockPlusApi = i4 % 128;
        return i4 % 2 != 0;
    }
}
