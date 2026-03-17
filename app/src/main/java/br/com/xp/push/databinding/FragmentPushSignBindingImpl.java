package br.com.xp.push.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.view.MutableLiveData;
import br.com.xp.push.BR;
import br.com.xp.push.generated.callback.OnClickListener;
import br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignViewModel;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentPushSignBindingImpl extends FragmentPushSignBinding implements OnClickListener.Listener {
    private static final SparseIntArray ColorUtils = null;
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final View.OnClickListener IsEnabledMessage;
    private final View.OnClickListener Messages_gKt;
    private final ConstraintLayout ToggleMessage;
    private final TextView ToggleMessageCompanion;
    private long WakelockPlusApi;

    public FragmentPushSignBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtilsCompanion, ColorUtils));
    }

    private FragmentPushSignBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (CheckBox) objArr[1]);
        this.WakelockPlusApi = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ToggleMessage = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.ToggleMessageCompanion = textView;
        textView.setTag(null);
        setRootTag(view);
        this.IsEnabledMessage = new OnClickListener(this, 1);
        this.Messages_gKt = new OnClickListener(this, 2);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApi != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError != i) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        ColorUtilsCompanion((PushSignViewModel) obj);
        int i7 = WakelockPlusApiCompanion + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 4 % 4;
        }
        return true;
    }

    @Override // br.com.xp.push.databinding.FragmentPushSignBinding
    public final void ColorUtilsCompanion(PushSignViewModel pushSignViewModel) {
        this.FlutterError = pushSignViewModel;
        synchronized (this) {
            this.WakelockPlusApi |= 4;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanion + 39;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        int i6 = i4 % 2;
        if (i == 0) {
            return IsEnabledMessage(i2);
        }
        int i7 = i5 + 83;
        int i8 = i7 % 128;
        WakelockPlusApiCompanion = i8;
        if (i7 % 2 == 0 ? i == 1 : i == 1) {
            return ColorUtils(i2);
        }
        int i9 = i8 + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApi |= 1;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApi |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.WakelockPlusApi;
            this.WakelockPlusApi = 0L;
        }
        PushSignViewModel pushSignViewModel = this.FlutterError;
        boolean zSafeUnbox = false;
        String value = null;
        if ((15 & j) != 0) {
            if ((j & 13) != 0) {
                MutableLiveData<Boolean> mutableLiveDataColorUtils = pushSignViewModel != null ? pushSignViewModel.ColorUtils() : null;
                updateLiveDataRegistration(0, mutableLiveDataColorUtils);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataColorUtils != null ? mutableLiveDataColorUtils.getValue() : null);
            }
            if ((j & 14) != 0) {
                MutableLiveData<String> mutableLiveDataIsEnabledMessageCompanion = pushSignViewModel != null ? pushSignViewModel.IsEnabledMessageCompanion() : null;
                updateLiveDataRegistration(1, mutableLiveDataIsEnabledMessageCompanion);
                if (mutableLiveDataIsEnabledMessageCompanion != null) {
                    value = mutableLiveDataIsEnabledMessageCompanion.getValue();
                }
            }
        }
        if ((8 & j) != 0) {
            this.IsEnabledMessageCompanion.setOnClickListener(this.IsEnabledMessage);
            this.ToggleMessageCompanion.setOnClickListener(this.Messages_gKt);
        }
        if ((j & 13) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.IsEnabledMessageCompanion, zSafeUnbox);
        }
        if ((j & 14) != 0) {
            TextViewBindingAdapter.setText(this.ToggleMessageCompanion, value);
        }
    }

    @Override // br.com.xp.push.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i4 = i3 + 99;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (i == 1) {
            PushSignViewModel pushSignViewModel = this.FlutterError;
            if (pushSignViewModel != null) {
                pushSignViewModel.ColorUtilsCompanion();
                return;
            }
            return;
        }
        if (i == 2) {
            int i6 = i3 + 99;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            PushSignViewModel pushSignViewModel2 = this.FlutterError;
            if (pushSignViewModel2 != null) {
                pushSignViewModel2.ColorUtilsCompanion();
            }
        }
    }
}
