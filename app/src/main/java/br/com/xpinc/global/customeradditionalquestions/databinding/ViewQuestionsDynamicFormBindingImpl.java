package br.com.xpinc.global.customeradditionalquestions.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.global.customeradditionalquestions.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewQuestionsDynamicFormBindingImpl extends ViewQuestionsDynamicFormBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static final SparseIntArray IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessageCompanion, 1);
        sparseIntArray.put(R.id.ColorUtils, 2);
        int i = ToggleMessage + 119;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 60 / 0;
        }
    }

    public ViewQuestionsDynamicFormBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtilsCompanion, IsEnabledMessage));
    }

    private ViewQuestionsDynamicFormBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[0], (SomaTextView) objArr[2], (SomaTextView) objArr[1]);
        this.WakelockPlusApiCompanion = -1L;
        this.FlutterError.setTag(TtmlNode.RUBY_CONTAINER);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 105;
        Messages_gKt = i3 % 128;
        return true ^ (i3 % 2 != 0);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt;
        int i5 = i4 + 31;
        WakelockPlusApi = i5 % 128;
        boolean z = i5 % 2 == 0;
        int i6 = i4 + 41;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 46 / 0;
        }
        return z;
    }
}
