package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class CardShareOptionViewBindingImpl extends CardShareOptionViewBinding {
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts FlutterError = null;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private long IsEnabledMessage;
    private final LinearLayout WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.id.MediaDescriptionCompatApi23Impl, 1);
        sparseIntArray.put(R.id.MediaDescriptionCompatApi21Impl, 2);
        int i = WakelockPlusApiCompanion + 123;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public CardShareOptionViewBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, FlutterError, ColorUtils));
    }

    private CardShareOptionViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (AppCompatImageView) objArr[2], (SomaTextView) objArr[1]);
        this.IsEnabledMessage = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApi = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessage = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessage != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.IsEnabledMessage = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage;
        int i4 = i3 + 31;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 73;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt;
        int i5 = i4 + 107;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 105;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
