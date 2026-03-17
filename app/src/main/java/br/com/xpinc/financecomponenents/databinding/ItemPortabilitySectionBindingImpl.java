package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.cards.SomaCardBankInfo;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemPortabilitySectionBindingImpl extends ItemPortabilitySectionBinding {
    private static int ArtificialStackFrames = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static final SparseIntArray WakelockPlusApi;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private long ToggleMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.INotificationSideChannelStub, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase6, 2);
        sparseIntArray.put(R.id.INotificationSideChannelStubProxy, 3);
        sparseIntArray.put(R.id.Messages_gKt, 4);
        int i = Messages_gKt + 21;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public ItemPortabilitySectionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, WakelockPlusApiCompanion, WakelockPlusApi));
    }

    private ItemPortabilitySectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinkText) objArr[4], (LinearLayout) objArr[1], (SomaCardBankInfo) objArr[3], (SomaTextView) objArr[2], (FrameLayout) objArr[0]);
        this.ToggleMessageCompanion = -1L;
        this.FlutterError.setTag(null);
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
        int i3 = ArtificialStackFrames + 55;
        int i4 = i3 % 128;
        WakelockPlusApiCompanioncodec2 = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 87;
        ArtificialStackFrames = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2;
        int i5 = i4 + 117;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 125;
        ArtificialStackFrames = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
