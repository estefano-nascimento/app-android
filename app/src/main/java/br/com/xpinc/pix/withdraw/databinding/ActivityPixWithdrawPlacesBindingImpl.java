package br.com.xpinc.pix.withdraw.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xpinc.databinding.BindingAdapters;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.pix.withdraw.BR;
import br.com.xpinc.pix.withdraw.R;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesViewModel;
import com.appsamurai.storyly.j;
import com.xpinc.soma.toolbar.SomaToolbar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityPixWithdrawPlacesBindingImpl extends ActivityPixWithdrawPlacesBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray ColorUtils;
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long Messages_gKt;
    private final ViewFlipper ToggleMessage;
    private final LinearLayout ToggleMessageCompanion;
    private final SomaXpErrorView WakelockPlusApi;
    private Function0Impl WakelockPlusApiCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.id.Messages_gKt, 3);
        sparseIntArray.put(R.id.ColorUtils, 4);
        int i = ArtificialStackFrames + 101;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public ActivityPixWithdrawPlacesBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ColorUtilsCompanion, ColorUtils));
    }

    private ActivityPixWithdrawPlacesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (RecyclerView) objArr[4], (SomaToolbar) objArr[3]);
        this.Messages_gKt = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ToggleMessageCompanion = linearLayout;
        linearLayout.setTag(null);
        ViewFlipper viewFlipper = (ViewFlipper) objArr[1];
        this.ToggleMessage = viewFlipper;
        viewFlipper.setTag(null);
        SomaXpErrorView somaXpErrorView = (SomaXpErrorView) objArr[2];
        this.WakelockPlusApi = somaXpErrorView;
        somaXpErrorView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 4L;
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
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        Object obj2 = null;
        if (i3 % 2 == 0) {
            if (BR.IsEnabledMessage == i) {
                FlutterError((PixWithdrawPlacesViewModel) obj);
                z = true;
            } else {
                z = false;
            }
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                return z;
            }
            throw null;
        }
        int i5 = BR.IsEnabledMessage;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.pix.withdraw.databinding.ActivityPixWithdrawPlacesBinding
    public final void FlutterError(PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel) {
        this.FlutterError = pixWithdrawPlacesViewModel;
        synchronized (this) {
            this.Messages_gKt |= 2;
        }
        notifyPropertyChanged(BR.IsEnabledMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5;
        int i6 = i4 % 2;
        if (i == 0) {
            return ColorUtilsCompanion(i2);
        }
        int i7 = i5 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        Function0Impl function0ImplColorUtils;
        synchronized (this) {
            j = this.Messages_gKt;
            this.Messages_gKt = 0L;
        }
        PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel = this.FlutterError;
        long j2 = 7 & j;
        ScreenState value = null;
        if (j2 != 0) {
            if ((j & 6) == 0 || pixWithdrawPlacesViewModel == null) {
                function0ImplColorUtils = null;
            } else {
                Function0Impl function0Impl = this.WakelockPlusApiCompanion;
                if (function0Impl == null) {
                    function0Impl = new Function0Impl();
                    this.WakelockPlusApiCompanion = function0Impl;
                }
                function0ImplColorUtils = function0Impl.ColorUtils(pixWithdrawPlacesViewModel);
            }
            MutableLiveData<ScreenState> mutableLiveDataFlutterError = pixWithdrawPlacesViewModel != null ? pixWithdrawPlacesViewModel.FlutterError() : null;
            updateLiveDataRegistration(0, mutableLiveDataFlutterError);
            if (mutableLiveDataFlutterError != null) {
                value = mutableLiveDataFlutterError.getValue();
            }
        } else {
            function0ImplColorUtils = null;
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(j.ColorUtils(), j.ColorUtils(), j.ColorUtils(), new Object[]{this.ToggleMessage, value}, j.ColorUtils(), 1834606209, -1834606209);
        }
        if ((j & 6) != 0) {
            BindingAdapters.FlutterError(this.WakelockPlusApi, function0ImplColorUtils);
        }
    }

    public static class Function0Impl implements Function0<Unit> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private PixWithdrawPlacesViewModel ColorUtils;

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ Unit invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitColorUtils = ColorUtils();
            int i4 = ColorUtilsCompanion + 41;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 6 / 0;
            }
            return unitColorUtils;
        }

        private Unit ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtils.IsEnabledMessageCompanion();
            int i4 = ColorUtilsCompanion + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }

        public final Function0Impl ColorUtils(PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel) {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            this.ColorUtils = pixWithdrawPlacesViewModel;
            if (pixWithdrawPlacesViewModel != null) {
                return this;
            }
            int i5 = i3 + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return null;
        }
    }
}
