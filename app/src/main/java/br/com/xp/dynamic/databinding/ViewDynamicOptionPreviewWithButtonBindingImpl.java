package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.OptionPreviewVO;
import br.com.xp.dynamic.generated.callback.OnClickListener;
import br.com.xp.dynamic.presentation.adapter.renderers.OptionPreviewWithButtonControl;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicOptionPreviewWithButtonBindingImpl extends ViewDynamicOptionPreviewWithButtonBinding implements OnClickListener.Listener {
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static int WakelockPlusApiCodec = 0;
    private static final SparseIntArray WakelockPlusApiCompanion;
    private static int _CREATION = 1;
    private final ConstraintLayout ArtificialStackFrames;
    private final View.OnClickListener ToggleMessage;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanion = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsServiceStub, 5);
        int i = _CREATION + 73;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicOptionPreviewWithButtonBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessageCompanion, WakelockPlusApiCompanion));
    }

    private ViewDynamicOptionPreviewWithButtonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[2], (ImageView) objArr[5], (ImageView) objArr[1], (TextView) objArr[4], (TextView) objArr[3]);
        this.WakelockPlusApiCompanioncodec2 = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ArtificialStackFrames = constraintLayout;
        constraintLayout.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.Messages_gKt.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new OnClickListener(this, 2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new OnClickListener(this, 3);
        this.ToggleMessage = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 4L;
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
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.WakelockPlusApiCodec != i) {
            if (BR.Messages_gKt != i) {
                return false;
            }
            ColorUtilsCompanion((OptionPreviewWithButtonControl) obj);
        } else {
            int i3 = ICustomTabsCallbackDefault + 111;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
            IsEnabledMessage((OptionPreviewVO) obj);
        }
        int i5 = ICustomTabsCallbackDefault + 97;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewWithButtonBinding
    public final void IsEnabledMessage(OptionPreviewVO optionPreviewVO) {
        this.FlutterError = optionPreviewVO;
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewWithButtonBinding
    public final void ColorUtilsCompanion(OptionPreviewWithButtonControl optionPreviewWithButtonControl) {
        this.IsEnabledMessage = optionPreviewWithButtonControl;
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 2;
        }
        notifyPropertyChanged(BR.Messages_gKt);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String title;
        String name;
        synchronized (this) {
            j = this.WakelockPlusApiCompanioncodec2;
            this.WakelockPlusApiCompanioncodec2 = 0L;
        }
        OptionPreviewVO optionPreviewVO = this.FlutterError;
        OptionPreviewWithButtonControl optionPreviewWithButtonControl = this.IsEnabledMessage;
        long j2 = 5 & j;
        if (j2 == 0 || optionPreviewVO == null) {
            title = null;
            name = null;
        } else {
            title = optionPreviewVO.getTitle();
            name = optionPreviewVO.getName();
        }
        if ((j & 4) != 0) {
            this.IsEnabledMessageCompanion.setOnClickListener(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            this.ColorUtilsCompanion.setOnClickListener(this.ToggleMessage);
            this.WakelockPlusApi.setOnClickListener(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.WakelockPlusApi, name);
            TextViewBindingAdapter.setText(this.Messages_gKt, title);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        OptionPreviewWithButtonControl optionPreviewWithButtonControl;
        int i2 = 2 % 2;
        if (i != 1) {
            int i3 = ICustomTabsCallbackDefault + 43;
            int i4 = i3 % 128;
            ICustomTabsCallback = i4;
            if (i3 % 2 == 0 ? i == 2 : i == 3) {
                OptionPreviewWithButtonControl optionPreviewWithButtonControl2 = this.IsEnabledMessage;
                if (optionPreviewWithButtonControl2 != null) {
                    optionPreviewWithButtonControl2.onHintClicked();
                    return;
                }
                return;
            }
            int i5 = i4 + 31;
            ICustomTabsCallbackDefault = i5 % 128;
            if (i5 % 2 == 0) {
                if (i != 2) {
                    return;
                }
            } else if (i != 3) {
                return;
            }
            int i6 = i4 + 49;
            ICustomTabsCallbackDefault = i6 % 128;
            if (i6 % 2 == 0) {
                optionPreviewWithButtonControl = this.IsEnabledMessage;
                int i7 = 92 / 0;
                if (optionPreviewWithButtonControl == null) {
                    return;
                }
            } else {
                optionPreviewWithButtonControl = this.IsEnabledMessage;
                if (optionPreviewWithButtonControl == null) {
                    return;
                }
            }
            int i8 = ICustomTabsCallback + 57;
            ICustomTabsCallbackDefault = i8 % 128;
            if (i8 % 2 != 0) {
                optionPreviewWithButtonControl.onFilterOptionClicked();
                return;
            }
            optionPreviewWithButtonControl.onFilterOptionClicked();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OptionPreviewVO optionPreviewVO = this.FlutterError;
        OptionPreviewWithButtonControl optionPreviewWithButtonControl3 = this.IsEnabledMessage;
        if (optionPreviewWithButtonControl3 != null) {
            optionPreviewWithButtonControl3.onMoreOptionClicked(optionPreviewVO);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault;
        int i5 = i4 + 57;
        ICustomTabsCallback = i5 % 128;
        boolean z = i5 % 2 != 0;
        int i6 = i4 + 43;
        ICustomTabsCallback = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }
}
