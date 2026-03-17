package br.com.xpinc.global.customeradditionalquestions.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.global.customeradditionalquestions.R;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public class ViewQuestionsDynamicFormEditTextBindingImpl extends ViewQuestionsDynamicFormEditTextBinding {
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessageCompanion = null;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;
    private long ColorUtilsCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApi, 1);
        int i = ToggleMessage + 75;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ViewQuestionsDynamicFormEditTextBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessageCompanion, ColorUtils));
    }

    private ViewQuestionsDynamicFormEditTextBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaEditText) objArr[1], (SomaInputLayout) objArr[0]);
        this.ColorUtilsCompanion = -1L;
        this.IsEnabledMessage.setTag(null);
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
        int i3 = WakelockPlusApi + 41;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 71;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 11;
        int i5 = i4 % 128;
        WakelockPlusApi = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 117;
        Messages_gKt = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
