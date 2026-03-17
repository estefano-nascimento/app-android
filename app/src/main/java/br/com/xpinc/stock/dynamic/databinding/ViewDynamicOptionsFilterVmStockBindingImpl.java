package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.generated.callback.OnClickListener;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionFilterControl;
import br.com.xpinc.stock.widget.xpviewcomponents.XPCheckboxButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicOptionsFilterVmStockBindingImpl extends ViewDynamicOptionsFilterVmStockBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallbackDefault = 0;
    private static final SparseIntArray Messages_gKt;
    private static int WakelockPlusApiCodec = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long ArtificialStackFrames;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final View.OnClickListener WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.ColorUtilsCompanion, 5);
        int i = WakelockPlusApiCodec + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicOptionsFilterVmStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, WakelockPlusApiCompanion, Messages_gKt));
    }

    private ViewDynamicOptionsFilterVmStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPCheckboxButton) objArr[4], (ConstraintLayout) objArr[5], (ImageView) objArr[1], (ConstraintLayout) objArr[0], (SomaTextView) objArr[2], (TextView) objArr[3]);
        this.ArtificialStackFrames = -1L;
        this.ColorUtilsCompanion.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.ToggleMessage.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        this.WakelockPlusApi.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanioncodec2 = new OnClickListener(this, 1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new OnClickListener(this, 2);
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
        int i3 = ICustomTabsCallbackDefault + 67;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.FlutterError != i) {
                if (BR.IsEnabledMessage != i) {
                    return false;
                }
                int i4 = CoroutineDebuggingKt + 3;
                ICustomTabsCallbackDefault = i4 % 128;
                int i5 = i4 % 2;
                IsEnabledMessage((OptionFilterControl) obj);
            } else {
                int i6 = ICustomTabsCallbackDefault + 45;
                CoroutineDebuggingKt = i6 % 128;
                if (i6 % 2 == 0) {
                    IsEnabledMessage((OptionFilterVO) obj);
                    int i7 = 19 / 0;
                } else {
                    IsEnabledMessage((OptionFilterVO) obj);
                }
            }
            return true;
        }
        int i8 = BR.FlutterError;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionsFilterVmStockBinding
    public final void IsEnabledMessage(OptionFilterVO optionFilterVO) {
        this.ColorUtils = optionFilterVO;
        synchronized (this) {
            this.ArtificialStackFrames |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionsFilterVmStockBinding
    public final void IsEnabledMessage(OptionFilterControl optionFilterControl) {
        this.FlutterError = optionFilterControl;
        synchronized (this) {
            this.ArtificialStackFrames |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        boolean selectable;
        boolean z;
        String title;
        String icon;
        String str;
        Boolean bool;
        synchronized (this) {
            j = this.ArtificialStackFrames;
            this.ArtificialStackFrames = 0L;
        }
        OptionFilterVO optionFilterVO = this.ColorUtils;
        OptionFilterControl optionFilterControl = this.FlutterError;
        long j2 = 5 & j;
        Boolean bool2 = null;
        String str2 = null;
        if (j2 != 0) {
            if (optionFilterVO != null) {
                Boolean selected = optionFilterVO.getSelected();
                title = optionFilterVO.getTitle();
                icon = optionFilterVO.getIcon();
                String description = optionFilterVO.getDescription();
                selectable = optionFilterVO.getSelectable();
                bool = selected;
                str2 = description;
            } else {
                selectable = false;
                title = null;
                icon = null;
                bool = null;
            }
            z = !(str2 != null ? str2.isEmpty() : false);
            Boolean bool3 = bool;
            str = str2;
            bool2 = bool3;
        } else {
            selectable = false;
            z = false;
            title = null;
            icon = null;
            str = null;
        }
        if ((j & 4) != 0) {
            this.ColorUtilsCompanion.setOnClickListener(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            this.ToggleMessage.setOnClickListener(this.WakelockPlusApiCompanioncodec2);
        }
        if (j2 != 0) {
            XPCheckboxButton.setSelected(this.ColorUtilsCompanion, bool2);
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1058059904, new Object[]{this.ColorUtilsCompanion, Boolean.valueOf(selectable)}, 1058059905, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -74378619, new Object[]{this.IsEnabledMessage, icon}, 74378619, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
            TextViewBindingAdapter.setText(this.ToggleMessageCompanion, title);
            TextViewBindingAdapter.setText(this.WakelockPlusApi, str);
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -1058059904, new Object[]{this.WakelockPlusApi, Boolean.valueOf(z)}, 1058059905, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        }
    }

    @Override // br.com.xpinc.stock.dynamic.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        if (i != 1) {
            int i3 = ICustomTabsCallbackDefault + 31;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            if (i == 2) {
                OptionFilterVO optionFilterVO = this.ColorUtils;
                OptionFilterControl optionFilterControl = this.FlutterError;
                if (optionFilterControl != null) {
                    optionFilterControl.FlutterError(optionFilterVO);
                    return;
                }
                return;
            }
            return;
        }
        OptionFilterVO optionFilterVO2 = this.ColorUtils;
        OptionFilterControl optionFilterControl2 = this.FlutterError;
        if (optionFilterControl2 != null) {
            int i5 = CoroutineDebuggingKt + 31;
            ICustomTabsCallbackDefault = i5 % 128;
            int i6 = i5 % 2;
            optionFilterControl2.FlutterError(optionFilterVO2);
            if (i6 != 0) {
                int i7 = 34 / 0;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault + 99;
        int i5 = i4 % 128;
        CoroutineDebuggingKt = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 119;
        ICustomTabsCallbackDefault = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
