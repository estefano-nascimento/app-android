package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.view.LifecycleOwner;
import br.com.xpinc.financecomponenents.BR;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetFutureInformationBindingImpl extends BottomSheetFutureInformationBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final LinearLayout ToggleMessageCompanion;
    private long WakelockPlusApi;
    private final LinearLayout WakelockPlusApiCompanioncodec2;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(8);
        ToggleMessage = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"finance_view_title_and_description", "finance_view_title_and_description", "finance_view_title_and_description", "finance_view_title_and_description"}, new int[]{2, 3, 4, 5}, new int[]{R.layout.ICustomTabsServiceDefault, R.layout.ICustomTabsServiceDefault, R.layout.ICustomTabsServiceDefault, R.layout.ICustomTabsServiceDefault});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 6);
        sparseIntArray.put(R.id.RatingCompatStarStyle, 7);
        int i = WakelockPlusApiCodec + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public BottomSheetFutureInformationBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, ToggleMessage, Messages_gKt));
    }

    private BottomSheetFutureInformationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[6], (FinanceViewTitleAndDescriptionBinding) objArr[5], (FinanceViewTitleAndDescriptionBinding) objArr[4], (FinanceViewTitleAndDescriptionBinding) objArr[2], (FinanceViewTitleAndDescriptionBinding) objArr[3], (SomaTextView) objArr[7]);
        this.WakelockPlusApi = -1L;
        setContainedBinding(this.IsEnabledMessageCompanion);
        setContainedBinding(this.IsEnabledMessage);
        setContainedBinding(this.FlutterError);
        setContainedBinding(this.ColorUtils);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ToggleMessageCompanion = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[1];
        this.WakelockPlusApiCompanioncodec2 = linearLayout2;
        linearLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApi = 16L;
        }
        this.FlutterError.invalidateAll();
        this.ColorUtils.invalidateAll();
        this.IsEnabledMessage.invalidateAll();
        this.IsEnabledMessageCompanion.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.WakelockPlusApi != 0) {
                return true;
            }
            return this.FlutterError.hasPendingBindings() || this.ColorUtils.hasPendingBindings() || this.IsEnabledMessage.hasPendingBindings() || this.IsEnabledMessageCompanion.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        super.setLifecycleOwner(lifecycleOwner);
        this.FlutterError.setLifecycleOwner(lifecycleOwner);
        this.ColorUtils.setLifecycleOwner(lifecycleOwner);
        this.IsEnabledMessage.setLifecycleOwner(lifecycleOwner);
        this.IsEnabledMessageCompanion.setLifecycleOwner(lifecycleOwner);
        int i4 = ArtificialStackFrames + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        if (i == 1) {
            return IsEnabledMessage(i2);
        }
        if (i == 2) {
            return FlutterError(i2);
        }
        if (i != 3) {
            return false;
        }
        boolean zColorUtils = ColorUtils(i2);
        int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 != 0) {
            return zColorUtils;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApi |= 1;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApi |= 2;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApi |= 4;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.IsEnabledMessageCompanion) {
            return false;
        }
        synchronized (this) {
            this.WakelockPlusApi |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApi = 0L;
        }
        executeBindingsOn(this.FlutterError);
        executeBindingsOn(this.ColorUtils);
        executeBindingsOn(this.IsEnabledMessage);
        executeBindingsOn(this.IsEnabledMessageCompanion);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        int i4 = i3 % 128;
        ArtificialStackFrames = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }
}
