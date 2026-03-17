package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.cell.futurestatement.view.FinanceCellFutureStatementItemView;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class FinanceViewFutureInformationBindingImpl extends FinanceViewFutureInformationBinding {
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static final SparseIntArray WakelockPlusApi;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final LinearLayout ArtificialStackFrames;
    private long WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApi = sparseIntArray;
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi217, 1);
        sparseIntArray.put(R.id.IPostMessageService_Parcel, 2);
        sparseIntArray.put(R.id.IPostMessageServiceStubProxy, 3);
        sparseIntArray.put(R.id._CREATION, 4);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 5);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 6);
        sparseIntArray.put(R.id.INotificationSideChannel_Parcel, 7);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 8);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        int i2 = i % 2;
    }

    public FinanceViewFutureInformationBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, ToggleMessageCompanion, WakelockPlusApi));
    }

    private FinanceViewFutureInformationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (FinanceCellFutureStatementItemView) objArr[8], (FinanceCellFutureStatementItemView) objArr[6], (FinanceCellFutureStatementItemView) objArr[4], (FinanceCellFutureStatementItemView) objArr[5], (ImageView) objArr[3], (LinearLayout) objArr[2], (LinkText) objArr[7], (SomaTextView) objArr[1]);
        this.WakelockPlusApiCompanioncodec2 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ArtificialStackFrames = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanioncodec2 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 15;
        ICustomTabsCallbackDefault = i3 % 128;
        return i3 % 2 != 0;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec;
        int i5 = i4 + 59;
        ICustomTabsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 65;
        ICustomTabsCallbackDefault = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
