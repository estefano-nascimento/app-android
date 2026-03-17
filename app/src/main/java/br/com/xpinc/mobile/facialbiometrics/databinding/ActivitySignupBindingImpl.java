package br.com.xpinc.mobile.facialbiometrics.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.LifecycleOwner;
import br.com.xpinc.mobile.facialbiometrics.BR;
import br.com.xpinc.mobile.facialbiometrics.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivitySignupBindingImpl extends ActivitySignupBinding {
    private static final ViewDataBinding.IncludedLayouts ICustomTabsCallbackDefault;
    private static int ICustomTabsCallbackStub = 1;
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int ICustomTabsServiceDefault;
    private static final SparseIntArray _BOUNDARY;
    private static int _CREATION;
    private long CoroutineDebuggingKt;
    private final ConstraintLayout ICustomTabsCallback;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(16);
        ICustomTabsCallbackDefault = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"view_signup_result"}, new int[]{2}, new int[]{R.layout.ColorUtils});
        SparseIntArray sparseIntArray = new SparseIntArray();
        _BOUNDARY = sparseIntArray;
        sparseIntArray.put(R.id.IEngagementSignalsCallback_Parcel, 3);
        sparseIntArray.put(R.id.ICustomTabsService_Parcel, 4);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackDefault, 5);
        sparseIntArray.put(R.id.ICustomTabsServiceStubProxy, 6);
        sparseIntArray.put(R.id.ICustomTabsCallbackStubProxy, 7);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackDefault, 8);
        sparseIntArray.put(R.id._BOUNDARY, 9);
        sparseIntArray.put(R.id.IEngagementSignalsCallbackStub, 10);
        sparseIntArray.put(R.id.ICustomTabsCallbackDefault, 11);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 12);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 13);
        sparseIntArray.put(R.id.IPostMessageServiceStub, 14);
        sparseIntArray.put(R.id.ColorUtilsCompanion, 15);
        int i = ICustomTabsCallbackStub + 61;
        _CREATION = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ActivitySignupBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 16, ICustomTabsCallbackDefault, _BOUNDARY));
    }

    private ActivitySignupBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[15], (ViewSignupResultBinding) objArr[2], (LinearLayoutCompat) objArr[11], (LinearLayoutCompat) objArr[9], (LinearLayoutCompat) objArr[13], (LinearLayoutCompat) objArr[7], (SomaTextView) objArr[6], (SomaTextView) objArr[4], (SomaDialog) objArr[5], (SomaToolbar) objArr[3], (SomaTextView) objArr[12], (SomaTextView) objArr[10], (SomaTextView) objArr[14], (SomaTextView) objArr[8], (ViewFlipper) objArr[1]);
        this.CoroutineDebuggingKt = -1L;
        setContainedBinding(this.ColorUtils);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.ICustomTabsCallback = constraintLayout;
        constraintLayout.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.CoroutineDebuggingKt = 2L;
        }
        this.ColorUtils.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.CoroutineDebuggingKt != 0) {
                return true;
            }
            return this.ColorUtils.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 95;
        ICustomTabsCallbackStubProxy = i2 % 128;
        if (i2 % 2 != 0) {
            super.setLifecycleOwner(lifecycleOwner);
            this.ColorUtils.setLifecycleOwner(lifecycleOwner);
            int i3 = ICustomTabsCallbackStubProxy + 65;
            ICustomTabsServiceDefault = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        super.setLifecycleOwner(lifecycleOwner);
        this.ColorUtils.setLifecycleOwner(lifecycleOwner);
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsServiceDefault + 125;
        ICustomTabsCallbackStubProxy = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            obj2.hashCode();
            throw null;
        }
        if (i != 0) {
            return false;
        }
        boolean zColorUtilsCompanion = ColorUtilsCompanion(i2);
        int i5 = ICustomTabsServiceDefault + 31;
        ICustomTabsCallbackStubProxy = i5 % 128;
        if (i5 % 2 != 0) {
            return zColorUtilsCompanion;
        }
        throw null;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.FlutterError) {
            return false;
        }
        synchronized (this) {
            this.CoroutineDebuggingKt |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.CoroutineDebuggingKt = 0L;
        }
        executeBindingsOn(this.ColorUtils);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceDefault;
        int i4 = i3 + 47;
        ICustomTabsCallbackStubProxy = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 51;
        ICustomTabsCallbackStubProxy = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
