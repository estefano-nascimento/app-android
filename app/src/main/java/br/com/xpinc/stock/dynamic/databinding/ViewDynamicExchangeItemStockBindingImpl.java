package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.data.model.ExchangeItemVO;
import br.com.xpinc.stock.dynamic.data.model.GraphVO;
import br.com.xpinc.stock.dynamic.domain.ActionControl;
import br.com.xpinc.stock.dynamic.generated.callback.OnClickListener;
import br.com.xpinc.stock.widget.xpviewcomponents.chart.line.LineChartView;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicExchangeItemStockBindingImpl extends ViewDynamicExchangeItemStockBinding implements OnClickListener.Listener {
    private static final ViewDataBinding.IncludedLayouts ArtificialStackFrames = null;
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsServiceDefault = 1;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY;
    private long ICustomTabsCallbackDefault;
    private final View.OnClickListener _CREATION;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.ToggleMessageCompanion, 8);
        sparseIntArray.put(R.id.ToggleMessage, 9);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 10);
        int i = ICustomTabsCallback + 121;
        _BOUNDARY = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ViewDynamicExchangeItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, ArtificialStackFrames, WakelockPlusApiCompanioncodec2));
    }

    private ViewDynamicExchangeItemStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (CardView) objArr[0], (LineChartView) objArr[7], (ConstraintLayout) objArr[9], (ShimmerFrameLayout) objArr[8], (ImageView) objArr[4], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[3], (View) objArr[10]);
        this.ICustomTabsCallbackDefault = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.Messages_gKt.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        this.ToggleMessage.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setTag(null);
        this.WakelockPlusApiCodec.setTag(null);
        setRootTag(view);
        this._CREATION = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallbackDefault = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallbackDefault != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceDefault + 9;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.FlutterError != i) {
                if (BR.IsEnabledMessageCompanion != i) {
                    return false;
                }
                ColorUtils((ActionControl) obj);
            } else {
                int i4 = ICustomTabsServiceDefault + 63;
                CoroutineDebuggingKt = i4 % 128;
                int i5 = i4 % 2;
                FlutterError((ExchangeItemVO) obj);
            }
            int i6 = ICustomTabsServiceDefault + 125;
            CoroutineDebuggingKt = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        int i8 = BR.FlutterError;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private void FlutterError(ExchangeItemVO exchangeItemVO) {
        this.ColorUtilsCompanion = exchangeItemVO;
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    private void ColorUtils(ActionControl actionControl) {
        this.ColorUtils = actionControl;
        synchronized (this) {
            this.ICustomTabsCallbackDefault |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessageCompanion);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        float[] fArr;
        Integer marcoIndex;
        String str;
        Double valuePercentage;
        String value;
        Double previousClosing;
        String str2;
        String symbolName;
        boolean z;
        boolean z2;
        String time;
        GraphVO graph;
        Boolean boolIsSale;
        Integer maxLength;
        String text;
        boolean zIsPositive;
        synchronized (this) {
            j = this.ICustomTabsCallbackDefault;
            this.ICustomTabsCallbackDefault = 0L;
        }
        ExchangeItemVO exchangeItemVO = this.ColorUtilsCompanion;
        ActionControl actionControl = this.ColorUtils;
        long j2 = 5 & j;
        Integer num = null;
        float[] points = null;
        if (j2 != 0) {
            if (exchangeItemVO != null) {
                graph = exchangeItemVO.getGraph();
                boolIsSale = exchangeItemVO.isSale();
                valuePercentage = exchangeItemVO.getValuePercentage();
                value = exchangeItemVO.getValue();
                previousClosing = exchangeItemVO.getPreviousClosing();
                maxLength = exchangeItemVO.getMaxLength();
                symbolName = exchangeItemVO.getSymbolName();
                text = exchangeItemVO.getText();
                zIsPositive = exchangeItemVO.isPositive();
                time = exchangeItemVO.getTime();
            } else {
                time = null;
                graph = null;
                boolIsSale = null;
                valuePercentage = null;
                value = null;
                previousClosing = null;
                maxLength = null;
                symbolName = null;
                text = null;
                zIsPositive = false;
            }
            if (graph != null) {
                points = graph.getPoints();
                marcoIndex = graph.getMarcoIndex();
            } else {
                marcoIndex = null;
            }
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(boolIsSale);
            z = zIsPositive;
            str = time;
            fArr = points;
            num = maxLength;
            str2 = text;
            z2 = zSafeUnbox;
        } else {
            fArr = null;
            marcoIndex = null;
            str = null;
            valuePercentage = null;
            value = null;
            previousClosing = null;
            str2 = null;
            symbolName = null;
            z = false;
            z2 = false;
        }
        if ((j & 4) != 0) {
            this.IsEnabledMessageCompanion.setOnClickListener(this._CREATION);
        }
        if (j2 != 0) {
            LineChartView.setLineChartColor(this.IsEnabledMessage, z);
            LineChartView.setMaxlengthAdapterMaxLength(this.IsEnabledMessage, num);
            LineChartView.setMaxlengthAdapterData(this.IsEnabledMessage, fArr, previousClosing, marcoIndex);
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1058059904, new Object[]{this.Messages_gKt, Boolean.valueOf(z2)}, 1058059905, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanion, value);
            BindingAdapters.ColorUtilsCompanion(this.ToggleMessage, z);
            BindingAdapters.FlutterError(this.ToggleMessage, valuePercentage);
            TextViewBindingAdapter.setText(this.WakelockPlusApi, str);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanionExternalSyntheticLambda0, symbolName);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCodec, str2);
        }
    }

    @Override // br.com.xpinc.stock.dynamic.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        ExchangeItemVO exchangeItemVO = this.ColorUtilsCompanion;
        ActionControl actionControl = this.ColorUtils;
        if (actionControl != null && exchangeItemVO != null) {
            int i3 = ICustomTabsServiceDefault + 125;
            CoroutineDebuggingKt = i3 % 128;
            if (i3 % 2 != 0) {
                actionControl.FlutterError(exchangeItemVO.getText(), true);
            } else {
                actionControl.FlutterError(exchangeItemVO.getText(), false);
            }
        }
        int i4 = ICustomTabsServiceDefault + 59;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt;
        int i5 = i4 + 123;
        ICustomTabsServiceDefault = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 11;
        ICustomTabsServiceDefault = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
