package br.com.xpinc.stock.commonsui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.BR;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.generated.callback.OnClickListener;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModel;
import br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic;
import br.com.xpinc.stock.dynamic.presentation.adapter.DynamicAdapter;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;
import io.flutter.plugins.webviewflutter.ResultCompat;

/* JADX INFO: loaded from: classes3.dex */
public class ViewLoaderBottomSheetSelectionBindingImpl extends ViewLoaderBottomSheetSelectionBinding implements OnClickListener.Listener {
    private static int CoroutineDebuggingKt = 1;
    private static int ICustomTabsCallback = 1;
    private static final ViewDataBinding.IncludedLayouts Messages_gKt = null;
    private static int WakelockPlusApiCodec;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int _BOUNDARY;
    private long ArtificialStackFrames;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final View.OnClickListener WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda0 = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsCallback, 4);
        sparseIntArray.put(R.id.ICustomTabsCallbackStub, 5);
        sparseIntArray.put(R.id.ICustomTabsCallback_Parcel, 6);
        sparseIntArray.put(R.id.ITrustedWebActivityCallbackDefault, 7);
        int i = ICustomTabsCallback + 61;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public ViewLoaderBottomSheetSelectionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 8, Messages_gKt, WakelockPlusApiCompanionExternalSyntheticLambda0));
    }

    private ViewLoaderBottomSheetSelectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaButton) objArr[3], (ConstraintLayout) objArr[0], (Group) objArr[2], (ProgressBar) objArr[4], (RecyclerView) objArr[1], (SomaTextView) objArr[6], (SomaTextView) objArr[5], (View) objArr[7]);
        this.ArtificialStackFrames = -1L;
        this.ColorUtils.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.FlutterError.setTag(null);
        this.ToggleMessage.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new OnClickListener(this, 1);
        this.WakelockPlusApiCompanioncodec2 = new OnClickListener(this, 2);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ArtificialStackFrames = 2L;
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
        boolean z;
        int i2 = 2 % 2;
        if (BR.WakelockPlusApi == i) {
            int i3 = _BOUNDARY + 75;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            FlutterError((LoadingSelectionViewModel) obj);
            z = true;
        } else {
            z = false;
        }
        int i5 = _BOUNDARY + 123;
        CoroutineDebuggingKt = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.commonsui.databinding.ViewLoaderBottomSheetSelectionBinding
    public final void FlutterError(LoadingSelectionViewModel loadingSelectionViewModel) {
        this.ColorUtilsCompanion = loadingSelectionViewModel;
        synchronized (this) {
            this.ArtificialStackFrames |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApi);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        synchronized (this) {
            j = this.ArtificialStackFrames;
            this.ArtificialStackFrames = 0L;
        }
        LoadingSelectionViewModel loadingSelectionViewModel = this.ColorUtilsCompanion;
        long j2 = 3 & j;
        Dynamic dynamicColorUtils = (j2 == 0 || loadingSelectionViewModel == null) ? null : loadingSelectionViewModel.ColorUtils();
        if ((j & 2) != 0) {
            this.ColorUtils.setOnClickListener(this.WakelockPlusApiCompanioncodec2);
            this.FlutterError.setOnClickListener(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        if (j2 != 0) {
            DynamicAdapter.ColorUtilsCompanion(112531702, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), new Object[]{this.ToggleMessage, dynamicColorUtils}, ResultCompat.Companion.IsEnabledMessage(), -112531702, ResultCompat.Companion.IsEnabledMessage());
        }
    }

    @Override // br.com.xpinc.stock.commonsui.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        if (i != 1) {
            int i3 = CoroutineDebuggingKt + 53;
            _BOUNDARY = i3 % 128;
            if (i3 % 2 == 0 ? i == 2 : i == 5) {
                LoadingSelectionViewModel loadingSelectionViewModel = this.ColorUtilsCompanion;
                if (loadingSelectionViewModel != null) {
                    int i4 = CoroutineDebuggingKt + 3;
                    _BOUNDARY = i4 % 128;
                    if (i4 % 2 == 0) {
                        loadingSelectionViewModel.FlutterError();
                        return;
                    } else {
                        loadingSelectionViewModel.FlutterError();
                        int i5 = 60 / 0;
                        return;
                    }
                }
            }
        } else {
            LoadingSelectionViewModel loadingSelectionViewModel2 = this.ColorUtilsCompanion;
            if (loadingSelectionViewModel2 != null) {
                int i6 = CoroutineDebuggingKt + 103;
                _BOUNDARY = i6 % 128;
                int i7 = i6 % 2;
                loadingSelectionViewModel2.FlutterError();
            }
        }
        int i8 = CoroutineDebuggingKt + 123;
        _BOUNDARY = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 83 / 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt;
        int i5 = i4 + 37;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 89;
        _BOUNDARY = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        throw null;
    }
}
