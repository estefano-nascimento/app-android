package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class SomaServiceShortcutBindingImpl extends SomaServiceShortcutBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.AudioAttributesCompatParcelizer, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatCallbackHandler, 2);
        sparseIntArray.put(R.id.IMediaSession, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatConnectionCallback, 4);
        sparseIntArray.put(R.id.write, 5);
        int i = ToggleMessageCompanion + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public SomaServiceShortcutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessage, Messages_gKt));
    }

    private SomaServiceShortcutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (CardView) objArr[0], (ConstraintLayout) objArr[1], (SomaTextView) objArr[5], (AppCompatImageView) objArr[2], (SomaTextView) objArr[4], (SomaTextView) objArr[3]);
        this.WakelockPlusApiCompanion = -1L;
        this.ColorUtilsCompanion.setTag(null);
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
        int i3 = WakelockPlusApiCodec + 97;
        int i4 = i3 % 128;
        ArtificialStackFrames = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 67;
        WakelockPlusApiCodec = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames + 49;
        WakelockPlusApiCodec = i4 % 128;
        return i4 % 2 != 0;
    }
}
