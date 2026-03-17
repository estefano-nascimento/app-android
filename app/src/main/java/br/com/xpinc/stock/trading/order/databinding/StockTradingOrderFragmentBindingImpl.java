package br.com.xpinc.stock.trading.order.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.trading.order.R;
import br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView;
import br.com.xpinc.stock.widget.card.TradingCountCardView;
import br.com.xpinc.stock.widget.databinding.TradingCountCardLoadingBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.stock.widget.xpviewcomponents.banner.ServiceDialog;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public class StockTradingOrderFragmentBindingImpl extends StockTradingOrderFragmentBinding {
    private static final ViewDataBinding.IncludedLayouts ArtificialStackFrames = null;
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackStubProxy = 0;
    private static int ICustomTabsService = 1;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private final StockTradingOrderLoadingBinding ICustomTabsCallbackDefault;
    private final NestedScrollView _BOUNDARY;
    private long _CREATION;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id._BOUNDARY, 3);
        sparseIntArray.put(R.id.WakelockPlusApiCompanioncodec2, 5);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackDefault, 6);
        sparseIntArray.put(R.id.WakelockPlusApi, 7);
        sparseIntArray.put(R.id.CoroutineDebuggingKt, 8);
        sparseIntArray.put(R.id.Messages_gKt, 9);
        sparseIntArray.put(R.id.ArtificialStackFrames, 10);
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 11);
        sparseIntArray.put(R.id.IPostMessageServiceStubProxy, 12);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 13);
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 14);
        int i = CoroutineDebuggingKt + 7;
        ICustomTabsCallback = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public StockTradingOrderFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 15, ArtificialStackFrames, WakelockPlusApiCompanioncodec2));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private StockTradingOrderFragmentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        TradingCountCardLoadingBinding tradingCountCardLoadingBinding;
        StockTradingOrderLoadingBinding stockTradingOrderLoadingBindingIsEnabledMessage;
        TradingCountCardLoadingBinding tradingCountCardLoadingBindingColorUtils;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[7];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[1];
        SomaTextView somaTextView = (SomaTextView) objArr[9];
        ServiceDialog serviceDialog = (ServiceDialog) objArr[10];
        StockTradingOrderFeedbackView stockTradingOrderFeedbackView = (StockTradingOrderFeedbackView) objArr[14];
        XPStatusView xPStatusView = (XPStatusView) objArr[5];
        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) objArr[8];
        FrameLayout frameLayout = (FrameLayout) objArr[2];
        Object obj = objArr[3];
        if (obj != null) {
            int i = ICustomTabsCallbackStubProxy + 119;
            ICustomTabsService = i % 128;
            if (i % 2 == 0) {
                tradingCountCardLoadingBindingColorUtils = TradingCountCardLoadingBinding.ColorUtils((View) obj);
                int i2 = 80 / 0;
            } else {
                tradingCountCardLoadingBindingColorUtils = TradingCountCardLoadingBinding.ColorUtils((View) obj);
            }
            tradingCountCardLoadingBinding = tradingCountCardLoadingBindingColorUtils;
        } else {
            int i3 = ICustomTabsService + 83;
            ICustomTabsCallbackStubProxy = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            tradingCountCardLoadingBinding = null;
        }
        super(dataBindingComponent, view, constraintLayout, linearLayoutCompat, somaTextView, serviceDialog, stockTradingOrderFeedbackView, xPStatusView, linearLayoutCompat2, frameLayout, tradingCountCardLoadingBinding, (RecyclerView) objArr[13], (RecyclerView) objArr[11], (TradingCountCardView) objArr[6], (SomaTextView) objArr[12]);
        this._CREATION = -1L;
        this.ColorUtils.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this._BOUNDARY = nestedScrollView;
        nestedScrollView.setTag(null);
        Object obj2 = objArr[4];
        if (obj2 != null) {
            stockTradingOrderLoadingBindingIsEnabledMessage = StockTradingOrderLoadingBinding.IsEnabledMessage((View) obj2);
        } else {
            int i6 = 2 % 2;
            stockTradingOrderLoadingBindingIsEnabledMessage = null;
        }
        this.ICustomTabsCallbackDefault = stockTradingOrderLoadingBindingIsEnabledMessage;
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this._CREATION = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this._CREATION != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this._CREATION = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsService;
        int i4 = i3 + 123;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 47;
        ICustomTabsCallbackStubProxy = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackStubProxy + 79;
        int i5 = i4 % 128;
        ICustomTabsService = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 7;
        ICustomTabsCallbackStubProxy = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
