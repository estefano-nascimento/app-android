package br.com.xpinc.stock.management.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.management.BR;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.generated.callback.OnClickListener;
import br.com.xpinc.stock.management.position.faq.presentation.StockPositionFaqViewModel;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityStockPositionFaqBindingImpl extends ActivityStockPositionFaqBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallbackDefault = 0;
    private static int ICustomTabsCallbackStub = 1;
    private static final SparseIntArray WakelockPlusApiCodec;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanioncodec2 = null;
    private static int _CREATION = 1;
    private long ICustomTabsCallback;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ScrollView _BOUNDARY;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCodec = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 2);
        sparseIntArray.put(R.id.ICustomTabsServiceStub, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 4);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 5);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStub, 6);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 7);
        sparseIntArray.put(R.id.ICustomTabsService_Parcel, 8);
        sparseIntArray.put(R.id.IEngagementSignalsCallback, 9);
        sparseIntArray.put(R.id.ICustomTabsServiceStubProxy, 10);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 11);
        int i = ICustomTabsCallbackDefault + 5;
        _CREATION = i % 128;
        int i2 = i % 2;
    }

    public ActivityStockPositionFaqBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 12, WakelockPlusApiCompanioncodec2, WakelockPlusApiCodec));
    }

    private ActivityStockPositionFaqBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (View) objArr[4], (View) objArr[5], (SomaTextView) objArr[1], (SomaTextView) objArr[9], (SomaTextView) objArr[8], (SomaTextView) objArr[11], (SomaTextView) objArr[10], (SomaTextView) objArr[3], (SomaTextView) objArr[6], (SomaTextView) objArr[7], (SomaToolbar) objArr[2]);
        this.ICustomTabsCallback = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this._BOUNDARY = scrollView;
        scrollView.setTag(null);
        this.ColorUtils.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallback = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallback != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 77;
        ICustomTabsCallbackStub = i3 % 128;
        int i4 = i3 % 2;
        if (BR.IsEnabledMessage != i) {
            return false;
        }
        ColorUtils((StockPositionFaqViewModel) obj);
        int i5 = CoroutineDebuggingKt + 85;
        ICustomTabsCallbackStub = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.stock.management.databinding.ActivityStockPositionFaqBinding
    public final void ColorUtils(StockPositionFaqViewModel stockPositionFaqViewModel) {
        this.ColorUtilsCompanion = stockPositionFaqViewModel;
        synchronized (this) {
            this.ICustomTabsCallback |= 1;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ICustomTabsCallback;
            this.ICustomTabsCallback = 0L;
        }
        StockPositionFaqViewModel stockPositionFaqViewModel = this.ColorUtilsCompanion;
        if ((j & 2) != 0) {
            this.ColorUtils.setOnClickListener(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    @Override // br.com.xpinc.stock.management.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 9;
        ICustomTabsCallbackStub = i3 % 128;
        if (i3 % 2 == 0) {
            StockPositionFaqViewModel stockPositionFaqViewModel = this.ColorUtilsCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockPositionFaqViewModel stockPositionFaqViewModel2 = this.ColorUtilsCompanion;
        if (stockPositionFaqViewModel2 != null) {
            stockPositionFaqViewModel2.ColorUtils();
        }
        int i4 = CoroutineDebuggingKt + 31;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt + 115;
        int i5 = i4 % 128;
        ICustomTabsCallbackStub = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 33;
        CoroutineDebuggingKt = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
