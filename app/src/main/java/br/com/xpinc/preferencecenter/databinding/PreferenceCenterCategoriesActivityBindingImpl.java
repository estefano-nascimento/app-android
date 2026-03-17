package br.com.xpinc.preferencecenter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.preferencecenter.BR;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel;
import br.com.xpinc.preferencecenter.core.bindingadapters.PreferenceCenterBindingAdapter;
import br.com.xpinc.preferencecenter.generated.callback.OnClickListener;
import br.com.xpinc.preferencecenter.information.presentation.bindingadapters.PreferenceCenterInformationBindingAdapter;
import com.google.android.gms.measurement.internal.zzga;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class PreferenceCenterCategoriesActivityBindingImpl extends PreferenceCenterCategoriesActivityBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 1;
    private static final SparseIntArray ToggleMessage;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int _BOUNDARY = 1;
    private final ViewFlipper ArtificialStackFrames;
    private final LinearLayoutCompat WakelockPlusApiCodec;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(9);
        WakelockPlusApi = includedLayouts;
        includedLayouts.setIncludes(2, new String[]{"item_preference_center_bell"}, new int[]{4}, new int[]{R.layout.FlutterError});
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 5);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 6);
        sparseIntArray.put(R.id.ToggleMessage, 7);
        sparseIntArray.put(R.id.IsEnabledMessage, 8);
        int i = _BOUNDARY + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public PreferenceCenterCategoriesActivityBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, WakelockPlusApi, ToggleMessage));
    }

    private PreferenceCenterCategoriesActivityBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[3], (SomaXpErrorView) objArr[8], (ItemPreferenceCenterBellBinding) objArr[4], (LinearLayoutCompat) objArr[0], (RecyclerView) objArr[7], (SomaToolbar) objArr[5], (SomaTextView) objArr[6]);
        this.WakelockPlusApiCompanioncodec2 = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        setContainedBinding(this.ColorUtilsCompanion);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.ArtificialStackFrames = viewFlipper;
        viewFlipper.setTag(null);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[2];
        this.WakelockPlusApiCodec = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        this.ColorUtils.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new OnClickListener(this);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 = 32L;
        }
        this.ColorUtilsCompanion.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.WakelockPlusApiCompanioncodec2 != 0) {
                return true;
            }
            return this.ColorUtilsCompanion.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 43;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = BR.FlutterError;
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (BR.FlutterError != i) {
            int i5 = ICustomTabsCallback + 71;
            CoroutineDebuggingKt = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        IsEnabledMessage((PreferenceCenterCategoriesViewModel) obj);
        return true;
    }

    @Override // br.com.xpinc.preferencecenter.databinding.PreferenceCenterCategoriesActivityBinding
    public final void IsEnabledMessage(PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel) {
        this.FlutterError = preferenceCenterCategoriesViewModel;
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 16;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 61;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        super.setLifecycleOwner(lifecycleOwner);
        this.ColorUtilsCompanion.setLifecycleOwner(lifecycleOwner);
        int i4 = CoroutineDebuggingKt + 61;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return FlutterError(i2);
        }
        if (i == 1) {
            return ColorUtils(i2);
        }
        if (i == 2) {
            return ColorUtilsCompanion(i2);
        }
        int i4 = ICustomTabsCallback + 1;
        int i5 = i4 % 128;
        CoroutineDebuggingKt = i5;
        int i6 = i4 % 2;
        if (i == 3) {
            return IsEnabledMessageCompanion(i2);
        }
        int i7 = i5 + 121;
        ICustomTabsCallback = i7 % 128;
        int i8 = i7 % 2;
        int i9 = i5 + 73;
        ICustomTabsCallback = i9 % 128;
        if (i9 % 2 != 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 1;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 2;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 4;
        }
        return true;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanioncodec2 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        int iSafeUnbox;
        boolean zSafeUnbox;
        boolean zSafeUnbox2;
        synchronized (this) {
            j = this.WakelockPlusApiCompanioncodec2;
            this.WakelockPlusApiCompanioncodec2 = 0L;
        }
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = this.FlutterError;
        if ((62 & j) != 0) {
            if ((j & 50) != 0) {
                MutableLiveData<Boolean> mutableLiveDataToggleMessageCompanion = preferenceCenterCategoriesViewModel != null ? preferenceCenterCategoriesViewModel.ToggleMessageCompanion() : null;
                updateLiveDataRegistration(1, mutableLiveDataToggleMessageCompanion);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataToggleMessageCompanion != null ? mutableLiveDataToggleMessageCompanion.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j & 52) != 0) {
                MutableLiveData<Boolean> mutableLiveDataColorUtils = preferenceCenterCategoriesViewModel != null ? preferenceCenterCategoriesViewModel.ColorUtils() : null;
                updateLiveDataRegistration(2, mutableLiveDataColorUtils);
                zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveDataColorUtils != null ? mutableLiveDataColorUtils.getValue() : null);
            } else {
                zSafeUnbox2 = false;
            }
            if ((j & 56) != 0) {
                MutableLiveData<Integer> mutableLiveDataColorUtilsCompanion = preferenceCenterCategoriesViewModel != null ? preferenceCenterCategoriesViewModel.ColorUtilsCompanion() : null;
                updateLiveDataRegistration(3, mutableLiveDataColorUtilsCompanion);
                iSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataColorUtilsCompanion != null ? mutableLiveDataColorUtilsCompanion.getValue() : null);
            } else {
                iSafeUnbox = 0;
            }
        } else {
            iSafeUnbox = 0;
            zSafeUnbox = false;
            zSafeUnbox2 = false;
        }
        if ((52 & j) != 0) {
            this.IsEnabledMessageCompanion.setEnabled(zSafeUnbox2);
        }
        if ((32 & j) != 0) {
            this.IsEnabledMessageCompanion.setOnClickListener(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        if ((j & 50) != 0) {
            PreferenceCenterBindingAdapter.ColorUtils(this.IsEnabledMessageCompanion, zSafeUnbox);
        }
        if ((j & 56) != 0) {
            PreferenceCenterInformationBindingAdapter.IsEnabledMessage(this.ArtificialStackFrames, iSafeUnbox);
        }
        executeBindingsOn(this.ColorUtilsCompanion);
    }

    @Override // br.com.xpinc.preferencecenter.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 57;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesViewModel preferenceCenterCategoriesViewModel = this.FlutterError;
        if (preferenceCenterCategoriesViewModel != null) {
            int i4 = ICustomTabsCallback + 1;
            CoroutineDebuggingKt = i4 % 128;
            if (i4 % 2 == 0) {
                PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 350634825, new Object[]{preferenceCenterCategoriesViewModel}, zzga.ColorUtils(), -350634819, zzga.ColorUtils());
            } else {
                PreferenceCenterCategoriesViewModel.FlutterError(zzga.ColorUtils(), zzga.ColorUtils(), 350634825, new Object[]{preferenceCenterCategoriesViewModel}, zzga.ColorUtils(), -350634819, zzga.ColorUtils());
                int i5 = 33 / 0;
            }
        }
    }
}
