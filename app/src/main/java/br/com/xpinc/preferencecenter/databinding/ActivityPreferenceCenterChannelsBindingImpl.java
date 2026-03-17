package br.com.xpinc.preferencecenter.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.preferencecenter.BR;
import br.com.xpinc.preferencecenter.R;
import br.com.xpinc.preferencecenter.channels.presentation.PreferenceCenterChannelsViewModel;
import br.com.xpinc.preferencecenter.core.bindingadapters.PreferenceCenterBindingAdapter;
import br.com.xpinc.preferencecenter.generated.callback.OnClickListener;
import br.com.xpinc.preferencecenter.information.presentation.bindingadapters.PreferenceCenterInformationBindingAdapter;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import io.ktor.client.request.BuildersKt;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityPreferenceCenterChannelsBindingImpl extends ActivityPreferenceCenterChannelsBinding implements OnClickListener.Listener {
    private static int ArtificialStackFrames = 0;
    private static final SparseIntArray ToggleMessage;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long Messages_gKt;
    private final View.OnClickListener WakelockPlusApi;
    private final ViewFlipper WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 3);
        sparseIntArray.put(R.id.ToggleMessageCompanion, 4);
        sparseIntArray.put(R.id.IsEnabledMessage, 5);
        int i = WakelockPlusApiCodec + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public ActivityPreferenceCenterChannelsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessageCompanion, ToggleMessage));
    }

    private ActivityPreferenceCenterChannelsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaLoadingButton) objArr[2], (SomaXpErrorView) objArr[5], (LinearLayout) objArr[0], (RecyclerView) objArr[4], (SomaToolbar) objArr[3]);
        this.Messages_gKt = -1L;
        this.FlutterError.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.WakelockPlusApiCompanioncodec2 = viewFlipper;
        viewFlipper.setTag(null);
        this.ColorUtils.setTag(null);
        setRootTag(view);
        this.WakelockPlusApi = new OnClickListener(this);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Messages_gKt != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        if (BR.FlutterError != i) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        ColorUtilsCompanion((PreferenceCenterChannelsViewModel) obj);
        int i7 = ArtificialStackFrames + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    @Override // br.com.xpinc.preferencecenter.databinding.ActivityPreferenceCenterChannelsBinding
    public final void ColorUtilsCompanion(PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel) {
        this.IsEnabledMessageCompanion = preferenceCenterChannelsViewModel;
        synchronized (this) {
            this.Messages_gKt |= 8;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return ColorUtilsCompanion(i2);
        }
        int i4 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0 ? i != 1 : i != 1) {
            if (i != 2) {
                return false;
            }
            return ColorUtils(i2);
        }
        boolean zFlutterError = FlutterError(i2);
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return zFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.Messages_gKt |= 2;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.IsEnabledMessage) {
            return false;
        }
        synchronized (this) {
            this.Messages_gKt |= 4;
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
            j = this.Messages_gKt;
            this.Messages_gKt = 0L;
        }
        PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel = this.IsEnabledMessageCompanion;
        if ((31 & j) != 0) {
            if ((j & 25) != 0) {
                MutableLiveData<Boolean> mutableLiveDataIsEnabledMessage = preferenceCenterChannelsViewModel != null ? preferenceCenterChannelsViewModel.IsEnabledMessage() : null;
                updateLiveDataRegistration(0, mutableLiveDataIsEnabledMessage);
                zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataIsEnabledMessage != null ? mutableLiveDataIsEnabledMessage.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j & 26) != 0) {
                MutableLiveData<Boolean> mutableLiveDataIsEnabledMessageCompanion = preferenceCenterChannelsViewModel != null ? preferenceCenterChannelsViewModel.IsEnabledMessageCompanion() : null;
                updateLiveDataRegistration(1, mutableLiveDataIsEnabledMessageCompanion);
                zSafeUnbox2 = ViewDataBinding.safeUnbox(mutableLiveDataIsEnabledMessageCompanion != null ? mutableLiveDataIsEnabledMessageCompanion.getValue() : null);
            } else {
                zSafeUnbox2 = false;
            }
            if ((j & 28) != 0) {
                MutableLiveData<Integer> mutableLiveDataColorUtilsCompanion = preferenceCenterChannelsViewModel != null ? preferenceCenterChannelsViewModel.ColorUtilsCompanion() : null;
                updateLiveDataRegistration(2, mutableLiveDataColorUtilsCompanion);
                iSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveDataColorUtilsCompanion != null ? mutableLiveDataColorUtilsCompanion.getValue() : null);
            } else {
                iSafeUnbox = 0;
            }
        } else {
            iSafeUnbox = 0;
            zSafeUnbox = false;
            zSafeUnbox2 = false;
        }
        if ((16 & j) != 0) {
            this.FlutterError.setOnClickListener(this.WakelockPlusApi);
        }
        if ((26 & j) != 0) {
            this.FlutterError.setEnabled(zSafeUnbox2);
        }
        if ((j & 25) != 0) {
            PreferenceCenterBindingAdapter.ColorUtils(this.FlutterError, zSafeUnbox);
        }
        if ((j & 28) != 0) {
            PreferenceCenterInformationBindingAdapter.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2, iSafeUnbox);
        }
    }

    @Override // br.com.xpinc.preferencecenter.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PreferenceCenterChannelsViewModel preferenceCenterChannelsViewModel = this.IsEnabledMessageCompanion;
        if (preferenceCenterChannelsViewModel != null) {
            int i2 = ArtificialStackFrames + 25;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            int iIsEnabledMessage = BuildersKt.IsEnabledMessage();
            PreferenceCenterChannelsViewModel.IsEnabledMessage(1510422637, -1510422633, BuildersKt.IsEnabledMessage(), new Object[]{preferenceCenterChannelsViewModel}, BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), iIsEnabledMessage);
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }
}
