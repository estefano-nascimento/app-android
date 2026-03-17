package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.view.MutableLiveData;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.HomeItemVO;
import br.com.xp.dynamic.generated.callback.OnClickListener;
import br.com.xp.dynamic.presentation.adapter.renderers.HomeItemControl;
import br.com.xp.shared.binding.BindingAdapters;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicTitleItemBindingImpl extends ViewDynamicTitleItemBinding implements OnClickListener.Listener {
    private static int ICustomTabsCallback = 1;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static final SparseIntArray WakelockPlusApiCodec;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY;
    private final View.OnClickListener ArtificialStackFrames;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCodec = sparseIntArray;
        sparseIntArray.put(R.id.MediaDescriptionCompatBuilder, 4);
        sparseIntArray.put(R.id.RatingCompat1, 5);
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 6);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicTitleItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, ToggleMessageCompanion, WakelockPlusApiCodec));
    }

    private ViewDynamicTitleItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[6], (ConstraintLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[3], (View) objArr[4], (ViewFlipper) objArr[2], (View) objArr[5]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        this.ColorUtils.setTag(null);
        this.FlutterError.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        this.ArtificialStackFrames = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = _BOUNDARY + 21;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        if (BR.WakelockPlusApiCodec == i) {
            ColorUtilsCompanion((HomeItemVO) obj);
        } else {
            if (BR.Messages_gKt != i) {
                return false;
            }
            int i5 = _BOUNDARY + 5;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            FlutterError((HomeItemControl) obj);
            if (i6 == 0) {
                int i7 = 24 / 0;
            }
        }
        return true;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicTitleItemBinding
    public final void ColorUtilsCompanion(HomeItemVO homeItemVO) {
        this.IsEnabledMessage = homeItemVO;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 2;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicTitleItemBinding
    public final void FlutterError(HomeItemControl homeItemControl) {
        this.ColorUtilsCompanion = homeItemControl;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 4;
        }
        notifyPropertyChanged(BR.Messages_gKt);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i != 0) {
            int i4 = ICustomTabsCallback + 67;
            _BOUNDARY = i4 % 128;
            return i4 % 2 != 0;
        }
        boolean zColorUtilsCompanion = ColorUtilsCompanion(i2);
        int i5 = ICustomTabsCallback + 45;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            return zColorUtilsCompanion;
        }
        throw null;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        double value;
        String title;
        synchronized (this) {
            j = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
        HomeItemVO homeItemVO = this.IsEnabledMessage;
        HomeItemControl homeItemControl = this.ColorUtilsCompanion;
        long j2 = 10 & j;
        if (j2 == 0 || homeItemVO == null) {
            value = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            title = null;
        } else {
            title = homeItemVO.getTitle();
            value = homeItemVO.getValue();
        }
        long j3 = 13 & j;
        int iSafeUnbox = 0;
        if (j3 != 0) {
            MutableLiveData<Integer> displayedChild = homeItemControl != null ? homeItemControl.getDisplayedChild() : null;
            updateLiveDataRegistration(0, displayedChild);
            iSafeUnbox = ViewDataBinding.safeUnbox(displayedChild != null ? displayedChild.getValue() : null);
        }
        if ((j & 8) != 0) {
            this.ColorUtils.setOnClickListener(this.ArtificialStackFrames);
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.FlutterError, title);
            BindingAdapters.IsEnabledMessageCompanion(this.WakelockPlusApi, Double.valueOf(value));
        }
        if (j3 != 0) {
            BindingAdapters.ColorUtils(this.WakelockPlusApiCompanion, Integer.valueOf(iSafeUnbox));
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        HomeItemVO homeItemVO = this.IsEnabledMessage;
        HomeItemControl homeItemControl = this.ColorUtilsCompanion;
        if (homeItemControl != null) {
            int i3 = _BOUNDARY + 15;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
            if (homeItemVO != null) {
                homeItemControl.onActionSelected(homeItemVO.getAction());
            }
        }
        int i5 = _BOUNDARY + 47;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
    }
}
