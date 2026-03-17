package br.com.xp.productoperations.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.XPSuccessHeader;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cells.SomaCellItemView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityAcquisitionSuccessBindingImpl extends ActivityAcquisitionSuccessBinding {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCodec = null;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY = 1;
    private static int _CREATION = 1;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.MediaBrowserCompatSearchResultReceiver, 1);
        sparseIntArray.put(R.id.MediaBrowserCompatCustomActionResultReceiver, 2);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi213, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatSubscription, 4);
        sparseIntArray.put(R.id.INotificationSideChannel, 5);
        sparseIntArray.put(R.id.MediaBrowserCompatServiceBinderWrapper, 6);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStubProxy, 7);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 8);
        sparseIntArray.put(R.id._BOUNDARY, 9);
        sparseIntArray.put(R.id.ICustomTabsService, 10);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 11);
        int i = ICustomTabsCallback + 49;
        _BOUNDARY = i % 128;
        if (i % 2 == 0) {
            int i2 = 98 / 0;
        }
    }

    public ActivityAcquisitionSuccessBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 12, WakelockPlusApiCodec, WakelockPlusApiCompanioncodec2));
    }

    private ActivityAcquisitionSuccessBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[11], (SomaCellItemView) objArr[9], (LinearLayout) objArr[10], (LinearLayout) objArr[7], (TextView) objArr[8], (LinearLayout) objArr[5], (XPSuccessHeader) objArr[2], (TextView) objArr[3], (Toolbar) objArr[1], (View) objArr[4], (View) objArr[6]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = _CREATION + 125;
        int i4 = i3 % 128;
        CoroutineDebuggingKt = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 43;
        _CREATION = i6 % 128;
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
        int i4 = CoroutineDebuggingKt + 87;
        _CREATION = i4 % 128;
        return i4 % 2 == 0;
    }
}
