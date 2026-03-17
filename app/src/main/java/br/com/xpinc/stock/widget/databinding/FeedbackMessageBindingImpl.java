package br.com.xpinc.stock.widget.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class FeedbackMessageBindingImpl extends FeedbackMessageBinding {
    private static int ArtificialStackFrames = 0;
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static final SparseIntArray ToggleMessage;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final LinearLayout WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 1);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 2);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaItem1, 4);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackDefault, 5);
        sparseIntArray.put(R.id.MediaBrowserCompatConnectionCallback, 6);
        int i = ArtificialStackFrames + 105;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public FeedbackMessageBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, Messages_gKt, ToggleMessage));
    }

    private FeedbackMessageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (View) objArr[1], (ConstraintLayout) objArr[2], (AppCompatImageView) objArr[3], (SomaTextView) objArr[5], (LinkText) objArr[6], (SomaTextView) objArr[4]);
        this.WakelockPlusApiCompanion = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.WakelockPlusApi = linearLayout;
        linearLayout.setTag(null);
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
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i3 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 7 / 0;
        }
        return false;
    }
}
