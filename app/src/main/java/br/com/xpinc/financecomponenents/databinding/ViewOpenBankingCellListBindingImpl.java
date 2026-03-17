package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewOpenBankingCellListBindingImpl extends ViewOpenBankingCellListBinding {
    private static int ArtificialStackFrames = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static int WakelockPlusApiCodec = 1;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final CardView Messages_gKt;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackDefault, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatSearchCallback, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi214, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase4, 4);
        sparseIntArray.put(R.id.MediaBrowserCompatItemCallbackItemCallbackApi23, 5);
        sparseIntArray.put(R.id.IPostMessageService, 6);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public ViewOpenBankingCellListBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, ToggleMessage, WakelockPlusApiCompanion));
    }

    private ViewOpenBankingCellListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (AppCompatImageView) objArr[6], (AppCompatImageView) objArr[1], (SomaTextView) objArr[5], (SomaTextView) objArr[3], (SomaTextView) objArr[4], (SomaTextView) objArr[2]);
        this.ToggleMessageCompanion = -1L;
        CardView cardView = (CardView) objArr[0];
        this.Messages_gKt = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ToggleMessageCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ToggleMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.ToggleMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 121;
        int i4 = i3 % 128;
        ArtificialStackFrames = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 21;
        WakelockPlusApiCodec = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 61;
        int i5 = i4 % 128;
        ArtificialStackFrames = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 125;
        WakelockPlusApiCodec = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
