package br.com.xp.productoperations.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.components.OrderHeader;
import br.com.xp.components.XPNotify;
import br.com.xp.components.XPOrderDatePickerView;
import br.com.xp.productoperations.BR;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.flow.dateSelector.presentation.DatePickerInvestmentFlowViewModel;
import com.xpinc.soma.buttons.SomaLoadingButton;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentInvestmentFlowDatePickerBindingImpl extends FragmentInvestmentFlowDatePickerBinding {
    private static int ArtificialStackFrames = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray ToggleMessageCompanion;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private long WakelockPlusApiCompanion;
    private final RelativeLayout WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.id.RemoteActionCompatParcelizer, 1);
        sparseIntArray.put(R.id.MediaMetadataCompat, 2);
        sparseIntArray.put(R.id.IPostMessageServiceStubProxy, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1, 4);
        sparseIntArray.put(R.id.ITrustedWebActivityServiceStub, 5);
        sparseIntArray.put(R.id.MediaDescriptionCompatApi21Impl, 6);
        int i = ArtificialStackFrames + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public FragmentInvestmentFlowDatePickerBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, ToggleMessage, ToggleMessageCompanion));
    }

    private FragmentInvestmentFlowDatePickerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPOrderDatePickerView) objArr[3], (LinearLayout) objArr[5], (OrderHeader) objArr[1], (TextView) objArr[4], (SomaLoadingButton) objArr[6], (XPNotify) objArr[2]);
        this.WakelockPlusApiCompanion = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            if (BR.IsEnabledMessageCompanion == i) {
                FlutterError((DatePickerInvestmentFlowViewModel) obj);
                return true;
            }
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = BR.IsEnabledMessageCompanion;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.databinding.FragmentInvestmentFlowDatePickerBinding
    public final void FlutterError(DatePickerInvestmentFlowViewModel datePickerInvestmentFlowViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = datePickerInvestmentFlowViewModel;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }
}
