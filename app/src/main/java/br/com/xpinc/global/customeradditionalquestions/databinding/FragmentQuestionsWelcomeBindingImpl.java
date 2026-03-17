package br.com.xpinc.global.customeradditionalquestions.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.global.customeradditionalquestions.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentQuestionsWelcomeBindingImpl extends FragmentQuestionsWelcomeBinding {
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static int WakelockPlusApiCodec = 0;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final ConstraintLayout ToggleMessage;
    private long WakelockPlusApi;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 2);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 5);
        sparseIntArray.put(R.id.IsEnabledMessage, 6);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        int i2 = i % 2;
    }

    public FragmentQuestionsWelcomeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, ToggleMessageCompanion, WakelockPlusApiCompanion));
    }

    private FragmentQuestionsWelcomeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[6], (ConstraintLayout) objArr[1], (SomaTextView) objArr[5], (SomaFeedback) objArr[2], (SomaTextView) objArr[4], (SomaTextView) objArr[3]);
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
        int i3 = WakelockPlusApiCodec + 97;
        int i4 = i3 % 128;
        WakelockPlusApiCompanioncodec2 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 77;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        return i4 % 2 == 0;
    }
}
