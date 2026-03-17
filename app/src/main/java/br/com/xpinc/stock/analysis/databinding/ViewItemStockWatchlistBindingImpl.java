package br.com.xpinc.stock.analysis.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.analysis.BR;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.generated.callback.OnClickListener;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO;
import br.com.xpinc.stock.dynamic.domain.ActionControl;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewItemStockWatchlistBindingImpl extends ViewItemStockWatchlistBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts CoroutineDebuggingKt = null;
    private static int ICustomTabsCallbackStub = 1;
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsServiceDefault = 0;
    private static int IEngagementSignalsCallbackDefault = 1;
    private static final SparseIntArray _BOUNDARY;
    private final View.OnClickListener ICustomTabsCallbackDefault;
    private final ConstraintLayout ICustomTabsCallbackStubProxy;
    private long ICustomTabsService;
    private final View.OnClickListener _CREATION;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        _BOUNDARY = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCodec, 10);
        sparseIntArray.put(R.id.ITrustedWebActivityServiceDefault, 11);
        sparseIntArray.put(R.id.IPostMessageServiceStub, 12);
        sparseIntArray.put(R.id.WakelockPlusApiCompanion, 13);
        sparseIntArray.put(R.id.AudioAttributesImplApi21Parcelizer, 14);
        int i = ICustomTabsCallbackStub + 97;
        ICustomTabsServiceDefault = i % 128;
        int i2 = i % 2;
    }

    public ViewItemStockWatchlistBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 15, CoroutineDebuggingKt, _BOUNDARY));
    }

    private ViewItemStockWatchlistBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[8], (SomaButton) objArr[9], (CardView) objArr[13], (FrameLayout) objArr[10], (AppCompatImageView) objArr[1], (ConstraintLayout) objArr[12], (ShimmerFrameLayout) objArr[11], (AppCompatImageView) objArr[5], (SomaTextView) objArr[7], (SomaTextView) objArr[6], (SomaTextView) objArr[3], (SomaTextView) objArr[4], (SomaTextView) objArr[2], (View) objArr[14]);
        this.ICustomTabsService = -1L;
        this.ColorUtils.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ICustomTabsCallbackStubProxy = constraintLayout;
        constraintLayout.setTag(null);
        this.ToggleMessage.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        this.ArtificialStackFrames.setTag(null);
        this.WakelockPlusApiCompanioncodec2.setTag(null);
        this.WakelockPlusApiCodec.setTag(null);
        setRootTag(view);
        this._CREATION = new OnClickListener(this, 2);
        this.ICustomTabsCallbackDefault = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsService = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsService != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.Messages_gKt == i) {
            ColorUtils((ExchangeItemVO) obj);
        } else {
            if (BR.ColorUtils != i) {
                return false;
            }
            int i3 = IEngagementSignalsCallbackDefault + 27;
            ICustomTabsCallback_Parcel = i3 % 128;
            int i4 = i3 % 2;
            FlutterError((ActionControl) obj);
            int i5 = ICustomTabsCallback_Parcel + 49;
            IEngagementSignalsCallbackDefault = i5 % 128;
            int i6 = i5 % 2;
        }
        return true;
    }

    @Override // br.com.xpinc.stock.analysis.databinding.ViewItemStockWatchlistBinding
    public final void ColorUtils(ExchangeItemVO exchangeItemVO) {
        this.Messages_gKt = exchangeItemVO;
        synchronized (this) {
            this.ICustomTabsService |= 1;
        }
        notifyPropertyChanged(BR.Messages_gKt);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.analysis.databinding.ViewItemStockWatchlistBinding
    public final void FlutterError(ActionControl actionControl) {
        this.ToggleMessageCompanion = actionControl;
        synchronized (this) {
            this.ICustomTabsService |= 2;
        }
        notifyPropertyChanged(BR.ColorUtils);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        boolean zSafeUnbox;
        boolean zIsPositive;
        Double valuePercentage;
        String value;
        String str;
        String symbolName;
        String text;
        String time;
        String assetImageUrl;
        synchronized (this) {
            j = this.ICustomTabsService;
            this.ICustomTabsService = 0L;
        }
        ExchangeItemVO exchangeItemVO = this.Messages_gKt;
        ActionControl actionControl = this.ToggleMessageCompanion;
        long j2 = 5 & j;
        String str2 = null;
        Boolean boolIsSale = null;
        if (j2 != 0) {
            if (exchangeItemVO != null) {
                boolIsSale = exchangeItemVO.isSale();
                valuePercentage = exchangeItemVO.getValuePercentage();
                value = exchangeItemVO.getValue();
                assetImageUrl = exchangeItemVO.getAssetImageUrl();
                symbolName = exchangeItemVO.getSymbolName();
                text = exchangeItemVO.getText();
                zIsPositive = exchangeItemVO.isPositive();
                time = exchangeItemVO.getTime();
            } else {
                zIsPositive = false;
                time = null;
                valuePercentage = null;
                value = null;
                assetImageUrl = null;
                symbolName = null;
                text = null;
            }
            String str3 = assetImageUrl;
            str = time;
            zSafeUnbox = ViewDataBinding.safeUnbox(boolIsSale);
            str2 = str3;
        } else {
            zSafeUnbox = false;
            zIsPositive = false;
            valuePercentage = null;
            value = null;
            str = null;
            symbolName = null;
            text = null;
        }
        if ((j & 4) != 0) {
            this.ColorUtils.setOnClickListener(this.ICustomTabsCallbackDefault);
            this.IsEnabledMessageCompanion.setOnClickListener(this._CREATION);
        }
        if (j2 != 0) {
            BindingAdapters.IsEnabledMessage(this.ColorUtilsCompanion, str2, AppCompatResources.ColorUtilsCompanion(this.ColorUtilsCompanion.getContext(), R.drawable.WakelockPlusApi));
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1058059904, new Object[]{this.ToggleMessage, Boolean.valueOf(zSafeUnbox)}, 1058059905, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanionExternalSyntheticLambda0, value);
            BindingAdapters.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, zIsPositive);
            BindingAdapters.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1, valuePercentage);
            TextViewBindingAdapter.setText(this.ArtificialStackFrames, str);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanioncodec2, symbolName);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCodec, text);
        }
    }

    @Override // br.com.xpinc.stock.analysis.generated.callback.OnClickListener.Listener
    public final void ColorUtilsCompanion(int i) {
        ExchangeItemVO exchangeItemVO;
        ActionControl actionControl;
        int i2 = 2 % 2;
        if (i == 1) {
            ExchangeItemVO exchangeItemVO2 = this.Messages_gKt;
            ActionControl actionControl2 = this.ToggleMessageCompanion;
            if (actionControl2 != null) {
                int i3 = ICustomTabsCallback_Parcel + 123;
                IEngagementSignalsCallbackDefault = i3 % 128;
                if (i3 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (exchangeItemVO2 != null) {
                    actionControl2.FlutterError(exchangeItemVO2.getText(), false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 2) {
            int i4 = ICustomTabsCallback_Parcel + 111;
            IEngagementSignalsCallbackDefault = i4 % 128;
            if (i4 % 2 == 0) {
                exchangeItemVO = this.Messages_gKt;
                actionControl = this.ToggleMessageCompanion;
                int i5 = 1 / 0;
                if (actionControl == null) {
                    return;
                }
            } else {
                exchangeItemVO = this.Messages_gKt;
                actionControl = this.ToggleMessageCompanion;
                if (actionControl == null) {
                    return;
                }
            }
            if (exchangeItemVO != null) {
                actionControl.FlutterError(exchangeItemVO.getText(), true);
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = IEngagementSignalsCallbackDefault + 31;
        int i5 = i4 % 128;
        ICustomTabsCallback_Parcel = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 119;
        IEngagementSignalsCallbackDefault = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }
}
