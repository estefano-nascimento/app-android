package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.analysis.watchlistdetail.BR;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightCustom;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetail;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.widget.xpviewcomponents.textview.XpTwoLineItemView;

/* JADX INFO: loaded from: classes3.dex */
public class IncludeDetailHeaderWatchlistBindingImpl extends IncludeDetailHeaderWatchlistBinding {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackStubProxy = 1;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCodec = null;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private static int _CREATION = 1;
    private long ArtificialStackFrames;
    private final ConstraintLayout ICustomTabsCallbackDefault;
    private final Group _BOUNDARY;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 8);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 9);
        sparseIntArray.put(R.id.ArtificialStackFrames, 10);
        sparseIntArray.put(R.id.ToggleMessage, 11);
        int i = _CREATION + 63;
        ICustomTabsCallback = i % 128;
        if (i % 2 != 0) {
            int i2 = 24 / 0;
        }
    }

    public IncludeDetailHeaderWatchlistBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 12, WakelockPlusApiCodec, WakelockPlusApiCompanioncodec2));
    }

    private IncludeDetailHeaderWatchlistBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XpTwoLineItemView) objArr[1], (View) objArr[9], (View) objArr[11], (View) objArr[8], (View) objArr[10], (XpTwoLineItemView) objArr[5], (XpTwoLineItemView) objArr[2], (XpTwoLineItemView) objArr[6], (XpTwoLineItemView) objArr[3], (XpTwoLineItemView) objArr[7]);
        this.ArtificialStackFrames = -1L;
        this.ColorUtilsCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ICustomTabsCallbackDefault = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[4];
        this._BOUNDARY = group;
        group.setTag(null);
        this.Messages_gKt.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ArtificialStackFrames = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ArtificialStackFrames != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 93;
        ICustomTabsCallbackStubProxy = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.IsEnabledMessageCompanion == i) {
                IsEnabledMessageCompanion((Boolean) obj);
                return true;
            }
            if (BR.IsEnabledMessage == i) {
                ColorUtils((WatchlistDetail) obj);
                return true;
            }
            int i4 = CoroutineDebuggingKt + 1;
            ICustomTabsCallbackStubProxy = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = BR.IsEnabledMessageCompanion;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.databinding.IncludeDetailHeaderWatchlistBinding
    public final void IsEnabledMessageCompanion(Boolean bool) {
        this.ToggleMessage = bool;
        synchronized (this) {
            this.ArtificialStackFrames |= 1;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.databinding.IncludeDetailHeaderWatchlistBinding
    public final void ColorUtils(WatchlistDetail watchlistDetail) {
        this.WakelockPlusApi = watchlistDetail;
        synchronized (this) {
            this.ArtificialStackFrames |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        Double netChange;
        String str;
        String str2;
        String netChangeString;
        String symbolName;
        String name;
        String recommendation;
        Quote quote;
        InsightContent insight;
        String valueString;
        synchronized (this) {
            j = this.ArtificialStackFrames;
            this.ArtificialStackFrames = 0L;
        }
        Boolean bool = this.ToggleMessage;
        WatchlistDetail watchlistDetail = this.WakelockPlusApi;
        long j2 = 5 & j;
        boolean zSafeUnbox = j2 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j3 = j & 6;
        String str3 = null;
        if (j3 != 0) {
            if (watchlistDetail != null) {
                quote = watchlistDetail.getQuote();
                insight = watchlistDetail.getInsight();
            } else {
                quote = null;
                insight = null;
            }
            if (quote != null) {
                valueString = quote.getValueString();
                netChangeString = quote.getNetChangeString();
                symbolName = quote.getSymbolName();
                name = quote.getName();
                netChange = quote.getNetChange();
            } else {
                netChange = null;
                valueString = null;
                netChangeString = null;
                symbolName = null;
                name = null;
            }
            InsightCustom customData = insight != null ? insight.getCustomData() : null;
            if (customData != null) {
                String potential = customData.getPotential();
                recommendation = customData.getRecommendation();
                String targetPrice = customData.getTargetPrice();
                str = potential;
                str3 = valueString;
                str2 = targetPrice;
            } else {
                str = null;
                recommendation = null;
                str3 = valueString;
                str2 = null;
            }
        } else {
            netChange = null;
            str = null;
            str2 = null;
            netChangeString = null;
            symbolName = null;
            name = null;
            recommendation = null;
        }
        if (j3 != 0) {
            this.ColorUtilsCompanion.setDescription(str3);
            this.Messages_gKt.setDescription(name);
            this.Messages_gKt.setTitle(symbolName);
            XpTwoLineItemView.setColorByValue(this.ToggleMessageCompanion, netChange);
            this.ToggleMessageCompanion.setDescription(netChangeString);
            this.WakelockPlusApiCompanion.setDescription(str);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.setDescription(recommendation);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.setDescription(str2);
        }
        if (j2 != 0) {
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1058059904, new Object[]{this._BOUNDARY, Boolean.valueOf(zSafeUnbox)}, 1058059905, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt + 71;
        ICustomTabsCallbackStubProxy = i4 % 128;
        return i4 % 2 == 0;
    }
}
