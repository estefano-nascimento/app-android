package br.com.xpinc.finance.digitalaccount.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.databinding.BindingAdapters;
import br.com.xpinc.finance.digitalaccount.BR;
import br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class FragmentLoadingHomeBindingImpl extends FragmentLoadingHomeBinding {
    private static final SparseIntArray FlutterError = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private Function0Impl ColorUtilsCompanion;
    private long IsEnabledMessageCompanion;
    private final ViewFlipper ToggleMessage;
    private final SomaXpErrorView WakelockPlusApiCompanion;

    public FragmentLoadingHomeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 2, IsEnabledMessage, FlutterError));
    }

    private FragmentLoadingHomeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view);
        this.IsEnabledMessageCompanion = -1L;
        ViewFlipper viewFlipper = (ViewFlipper) objArr[0];
        this.ToggleMessage = viewFlipper;
        viewFlipper.setTag(null);
        SomaXpErrorView somaXpErrorView = (SomaXpErrorView) objArr[1];
        this.WakelockPlusApiCompanion = somaXpErrorView;
        somaXpErrorView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.FlutterError != i) {
                return false;
            }
            ColorUtils((LoadingHomeViewModel) obj);
            int i4 = ToggleMessageCompanion + 21;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = BR.FlutterError;
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBinding
    public final void ColorUtils(LoadingHomeViewModel loadingHomeViewModel) {
        this.ColorUtils = loadingHomeViewModel;
        synchronized (this) {
            this.IsEnabledMessageCompanion |= 2;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        if (i == 0) {
            return IsEnabledMessageCompanion(i2);
        }
        int i4 = WakelockPlusApi;
        int i5 = i4 + 55;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 117;
        ToggleMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (i != BR.ColorUtils) {
            return false;
        }
        synchronized (this) {
            this.IsEnabledMessageCompanion |= 1;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        Function0Impl function0ImplFlutterError;
        SingleLiveEvent singleLiveEvent;
        synchronized (this) {
            j = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = 0L;
        }
        LoadingHomeViewModel loadingHomeViewModel = this.ColorUtils;
        long j2 = 7 & j;
        Integer num = null;
        if (j2 != 0) {
            if ((j & 6) == 0 || loadingHomeViewModel == null) {
                function0ImplFlutterError = null;
            } else {
                Function0Impl function0Impl = this.ColorUtilsCompanion;
                if (function0Impl == null) {
                    function0Impl = new Function0Impl();
                    this.ColorUtilsCompanion = function0Impl;
                }
                function0ImplFlutterError = function0Impl.FlutterError(loadingHomeViewModel);
            }
            if (loadingHomeViewModel != null) {
                singleLiveEvent = (SingleLiveEvent) LoadingHomeViewModel.IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), new Object[]{loadingHomeViewModel}, 1985676154, PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -1985676152, PdfViewerRepositoryImpl.FlutterError());
            } else {
                singleLiveEvent = null;
            }
            updateLiveDataRegistration(0, singleLiveEvent);
            if (singleLiveEvent != null) {
                num = (Integer) singleLiveEvent.getValue();
            }
        } else {
            function0ImplFlutterError = null;
        }
        if (j2 != 0) {
            BindingAdapters.IsEnabledMessageCompanion(this.ToggleMessage, num);
        }
        if ((j & 6) != 0) {
            BindingAdapters.FlutterError(this.WakelockPlusApiCompanion, function0ImplFlutterError);
        }
    }

    public static class Function0Impl implements Function0<Unit> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private LoadingHomeViewModel ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public /* synthetic */ Unit invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 81;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessage();
            }
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private Unit IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 87;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                this.ColorUtilsCompanion.onCreate();
                obj.hashCode();
                throw null;
            }
            this.ColorUtilsCompanion.onCreate();
            int i3 = IsEnabledMessage + 27;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
        
            return r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
        
            if (r5 == null) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
        
            if (r5 == null) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            r1 = r1 + 23;
            r5 = r1 % 128;
            br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl.Function0Impl.IsEnabledMessage = r5;
            r1 = r1 % 2;
            r5 = r5 + 33;
            br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl.Function0Impl.ColorUtils = r5 % 128;
            r5 = r5 % 2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl.Function0Impl FlutterError(br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl.Function0Impl.ColorUtils
                int r2 = r1 + 65
                int r3 = r2 % 128
                br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl.Function0Impl.IsEnabledMessage = r3
                int r2 = r2 % r0
                r4.ColorUtilsCompanion = r5
                if (r2 != 0) goto L17
                r2 = 45
                int r2 = r2 / 0
                if (r5 != 0) goto L29
                goto L19
            L17:
                if (r5 != 0) goto L29
            L19:
                int r1 = r1 + 23
                int r5 = r1 % 128
                br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl.Function0Impl.IsEnabledMessage = r5
                int r1 = r1 % r0
                int r5 = r5 + 33
                int r1 = r5 % 128
                br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl.Function0Impl.ColorUtils = r1
                int r5 = r5 % r0
                r5 = 0
                goto L2a
            L29:
                r5 = r4
            L2a:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl.Function0Impl.FlutterError(br.com.xpinc.finance.loading.presentation.LoadingHomeViewModel):br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl$Function0Impl");
        }
    }
}
