package br.com.xpinc.acquisition.widgets.pdf.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import br.com.xpinc.acquisition.analytics.domain.AcquisitionAnalyticsExtensionsKt;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventType;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.acquisition.commons.layout.AcquisitionState;
import br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding;
import br.com.xpinc.acquisition.widgets.databinding.PdfViewerErrorBinding;
import br.com.xpinc.acquisition.widgets.pdf.presentation.model.PdfViewerWidgetData;
import br.com.xpinc.acquisition.widgets.pdf.presentation.viewmodel.PdfViewerWidgetViewModel;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.mvp.R;
import com.dynatrace.android.callback.Callback;
import com.github.barteksc.pdfviewer.PDFView;
import com.google.android.material.internal.NavigationMenuPresenter;
import java.io.ByteArrayInputStream;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J!\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00180\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001fH\u0002¢\u0006\u0004\b\u001e\u0010 J\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\"H\u0002¢\u0006\u0004\b\u0016\u0010#R\u001b\u0010\u0016\u001a\u00020$8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010)R\u001d\u0010&\u001a\u0004\u0018\u00010+8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b*\u0010-R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010.R\"\u00100\u001a\u00020/8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/presentation/PdfViewerWidgetFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/OnPdfListener;", "FlutterError", "(Lbr/com/xpinc/acquisition/widgets/pdf/presentation/OnPdfListener;)V", "Messages_gKt", "WakelockPlusApi", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState;", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetVO;", "", "WakelockPlusApiCompanion", "()Lbr/com/xpinc/mobile/commons/livedata/SafeObserver;", "", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;", "(Lbr/com/xpinc/acquisition/commons/layout/AcquisitionState$Error;)V", "Lcom/github/barteksc/pdfviewer/PDFView;", "", "(Lcom/github/barteksc/pdfviewer/PDFView;[B)V", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/viewmodel/PdfViewerWidgetViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "ColorUtils", "()Lbr/com/xpinc/acquisition/widgets/pdf/presentation/viewmodel/PdfViewerWidgetViewModel;", "Lbr/com/xpinc/acquisition/widgets/databinding/FragmentPdfViewerWidgetBinding;", "Lbr/com/xpinc/acquisition/widgets/databinding/FragmentPdfViewerWidgetBinding;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetData;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetData;", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/OnPdfListener;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "analytics", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "getAnalytics", "()Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "setAnalytics", "(Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerWidgetFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(PdfViewerWidgetFragment.class, "pdfViewerViewModel", "getPdfViewerViewModel()Lbr/com/xpinc/acquisition/widgets/pdf/presentation/viewmodel/PdfViewerWidgetViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FragmentPdfViewerWidgetBinding IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment$$ExternalSyntheticLambda3
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            PdfViewerWidgetData pdfViewerWidgetDataColorUtilsCompanion = PdfViewerWidgetFragment.ColorUtilsCompanion(this.FlutterError);
            if (i3 != 0) {
                int i4 = 35 / 0;
            }
            return pdfViewerWidgetDataColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private OnPdfListener ColorUtilsCompanion;

    @Inject
    public IAcquisitionAnalytics analytics;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = i2 | i4;
        int i8 = ~((~i4) | i2);
        int i9 = ~i2;
        int i10 = i8 | (~(i9 | i5 | i4));
        int i11 = (~(i4 | i9)) | i5;
        int i12 = i2 + i5 + i3 + (2127773517 * i) + (1026174006 * i6);
        int i13 = i12 * i12;
        int i14 = (i2 * (-484454144)) + 743702528 + ((-484454144) * i5) + (i7 * (-1605095679)) + (1605095679 * i10) + ((-1605095679) * i11) + ((-2089549824) * i3) + (367263744 * i) + ((-1434976256) * i6) + (1105526784 * i13);
        int i15 = (i2 * 21308160) + 1622758390 + (i5 * 21308160) + (i7 * 947) + (i10 * (-947)) + (i11 * 947) + (i3 * 21309107) + (i * 1708896471) + (i6 * 664464834) + (i13 * 287244288);
        int i16 = i14 + (i15 * i15 * 966983680);
        if (i16 == 1) {
            return FlutterError(objArr);
        }
        if (i16 == 2) {
            return ColorUtils(objArr);
        }
        if (i16 == 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        final PdfViewerWidgetFragment pdfViewerWidgetFragment = (PdfViewerWidgetFragment) objArr[0];
        int i17 = 2 % 2;
        SafeObserver safeObserver = new SafeObserver(new Function1() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i18 = 2 % 2;
                int i19 = FlutterError + 77;
                ColorUtilsCompanion = i19 % 128;
                int i20 = i19 % 2;
                Unit unitIsEnabledMessageCompanion = PdfViewerWidgetFragment.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (AcquisitionState) obj);
                int i21 = FlutterError + 63;
                ColorUtilsCompanion = i21 % 128;
                if (i21 % 2 == 0) {
                    int i22 = 10 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        });
        int i18 = WakelockPlusApi + 67;
        Messages_gKt = i18 % 128;
        int i19 = i18 % 2;
        return safeObserver;
    }

    public PdfViewerWidgetFragment() {
        final PdfViewerWidgetFragment pdfViewerWidgetFragment = this;
        this.IsEnabledMessageCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(PdfViewerWidgetViewModel.class), pdfViewerWidgetFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 47;
                IsEnabledMessageCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    pdfViewerWidgetFragment.getFactory();
                    throw null;
                }
                DaggerViewModelFactory factory = pdfViewerWidgetFragment.getFactory();
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return factory;
                }
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessage;
            }
        });
    }

    static {
        int i = WakelockPlusApiCompanion + 41;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private final PdfViewerWidgetViewModel ColorUtils() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        PdfViewerWidgetFragment pdfViewerWidgetFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            pdfViewerWidgetFragment = this;
            kProperty = ColorUtils[1];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessageCompanion;
            pdfViewerWidgetFragment = this;
            kProperty = ColorUtils[0];
        }
        PdfViewerWidgetViewModel pdfViewerWidgetViewModel = (PdfViewerWidgetViewModel) fragmentViewModelDelegate.FlutterError(pdfViewerWidgetFragment, kProperty);
        int i3 = Messages_gKt + 71;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return pdfViewerWidgetViewModel;
    }

    private final PdfViewerWidgetData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        PdfViewerWidgetData pdfViewerWidgetData = (PdfViewerWidgetData) this.ColorUtils.getValue();
        int i3 = Messages_gKt + 91;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 38 / 0;
        }
        return pdfViewerWidgetData;
    }

    private static final PdfViewerWidgetData IsEnabledMessageCompanion(PdfViewerWidgetFragment pdfViewerWidgetFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerWidgetFragment, "");
        Bundle arguments = pdfViewerWidgetFragment.getArguments();
        if (arguments != null) {
            int i2 = Messages_gKt + 119;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            return (PdfViewerWidgetData) arguments.getParcelable("PDF_VIEWER_WIDGET_DATA_EXTRA");
        }
        int i4 = Messages_gKt + 63;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final IAcquisitionAnalytics getAnalytics() {
        int i = 2 % 2;
        IAcquisitionAnalytics iAcquisitionAnalytics = this.analytics;
        if (iAcquisitionAnalytics != null) {
            int i2 = WakelockPlusApi + 43;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return iAcquisitionAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApi + 45;
        Messages_gKt = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ViewFlipper viewFlipperIsEnabledMessageCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentPdfViewerWidgetBinding fragmentPdfViewerWidgetBindingColorUtilsCompanion = FragmentPdfViewerWidgetBinding.ColorUtilsCompanion(p0);
        this.IsEnabledMessage = fragmentPdfViewerWidgetBindingColorUtilsCompanion;
        if (fragmentPdfViewerWidgetBindingColorUtilsCompanion != null) {
            int i2 = WakelockPlusApi + 75;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            viewFlipperIsEnabledMessageCompanion = fragmentPdfViewerWidgetBindingColorUtilsCompanion.IsEnabledMessageCompanion();
            int i4 = WakelockPlusApi + 63;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 % 2;
            }
        } else {
            viewFlipperIsEnabledMessageCompanion = null;
        }
        return viewFlipperIsEnabledMessageCompanion;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        FlutterError();
        WakelockPlusApi();
        IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 41;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroyView();
        this.ColorUtilsCompanion = null;
        if (i3 == 0) {
            this.IsEnabledMessage = null;
            throw null;
        }
        this.IsEnabledMessage = null;
        int i4 = Messages_gKt + 111;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void Messages_gKt() {
        PdfViewerWidgetData pdfViewerWidgetDataIsEnabledMessage;
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            pdfViewerWidgetDataIsEnabledMessage = IsEnabledMessage();
            int i3 = 61 / 0;
            if (pdfViewerWidgetDataIsEnabledMessage == null) {
                return;
            }
        } else {
            pdfViewerWidgetDataIsEnabledMessage = IsEnabledMessage();
            if (pdfViewerWidgetDataIsEnabledMessage == null) {
                return;
            }
        }
        Object[] objArr = {ColorUtils(), pdfViewerWidgetDataIsEnabledMessage};
        PdfViewerWidgetViewModel.FlutterError(NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1739573793, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), objArr, -1739573791, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        int i4 = Messages_gKt + 11;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApi() {
        PdfViewerErrorBinding pdfViewerErrorBinding;
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FragmentPdfViewerWidgetBinding fragmentPdfViewerWidgetBinding = this.IsEnabledMessage;
        if (fragmentPdfViewerWidgetBinding != null && (pdfViewerErrorBinding = fragmentPdfViewerWidgetBinding.IsEnabledMessageCompanion) != null && (linearLayout = pdfViewerErrorBinding.IsEnabledMessageCompanion) != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment$$ExternalSyntheticLambda2
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 75;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    PdfViewerWidgetFragment.ColorUtils(this.ColorUtilsCompanion, view);
                    if (i5 != 0) {
                        return;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
        }
        int i3 = Messages_gKt + 33;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 38 / 0;
        }
    }

    private static final void ColorUtils(PdfViewerWidgetFragment pdfViewerWidgetFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pdfViewerWidgetFragment, "");
            pdfViewerWidgetFragment.Messages_gKt();
        } else {
            Intrinsics.checkNotNullParameter(pdfViewerWidgetFragment, "");
            pdfViewerWidgetFragment.Messages_gKt();
            int i3 = 59 / 0;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        OnBackPressedDispatcher dispatcher = requireActivity().getDispatcher();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        dispatcher.IsEnabledMessageCompanion(viewLifecycleOwner, new OnBackPressedCallback() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment$finishActivityOnBackPressed$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            public final void handleOnBackPressed() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                this.ColorUtils.requireActivity().finish();
                int i5 = ColorUtilsCompanion + 81;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 56 / 0;
                }
            }
        });
        int i2 = WakelockPlusApi + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = R.id.ColorUtils();
            ColorUtils().ColorUtilsCompanion().observe(getViewLifecycleOwner(), (SafeObserver) IsEnabledMessage(R.id.ColorUtils(), -821244689, R.id.ColorUtils(), iColorUtils, new Object[]{this}, 821244689, R.id.ColorUtils()));
            ColorUtils().ColorUtils().observe(getViewLifecycleOwner(), ColorUtilsCompanion());
            return;
        }
        int iColorUtils2 = R.id.ColorUtils();
        ColorUtils().ColorUtilsCompanion().observe(getViewLifecycleOwner(), (SafeObserver) IsEnabledMessage(R.id.ColorUtils(), -821244689, R.id.ColorUtils(), iColorUtils2, new Object[]{this}, 821244689, R.id.ColorUtils()));
        ColorUtils().ColorUtils().observe(getViewLifecycleOwner(), ColorUtilsCompanion());
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r13) {
        /*
            r0 = 0
            r1 = r13[r0]
            br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment r1 = (br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment) r1
            r2 = 1
            r13 = r13[r2]
            br.com.xpinc.acquisition.commons.layout.AcquisitionState r13 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState) r13
            r3 = 2
            int r4 = r3 % r3
            java.lang.String r4 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r4)
            br.com.xpinc.acquisition.widgets.databinding.FragmentPdfViewerWidgetBinding r5 = r1.IsEnabledMessage
            if (r5 == 0) goto Lbf
            int r6 = br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.Messages_gKt
            int r6 = r6 + 87
            int r7 = r6 % 128
            br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.WakelockPlusApi = r7
            int r6 = r6 % r3
            if (r6 != 0) goto L35
            android.widget.ViewFlipper r6 = r5.ColorUtilsCompanion
            int r7 = r13.IsEnabledMessageCompanion()
            r6.setDisplayedChild(r7)
            boolean r6 = r13 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Loading
            r7 = 61
            int r7 = r7 / r0
            if (r6 == r2) goto L43
            goto L54
        L35:
            android.widget.ViewFlipper r6 = r5.ColorUtilsCompanion
            int r7 = r13.IsEnabledMessageCompanion()
            r6.setDisplayedChild(r7)
            boolean r6 = r13 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Loading
            r6 = r6 ^ r2
            if (r6 == r2) goto L54
        L43:
            br.com.xpinc.acquisition.widgets.pdf.presentation.OnPdfListener r13 = r1.ColorUtilsCompanion
            if (r13 == 0) goto Lbf
            int r0 = br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.Messages_gKt
            int r0 = r0 + 93
            int r1 = r0 % 128
            br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.WakelockPlusApi = r1
            int r0 = r0 % r3
            r13.ColorUtilsCompanion()
            goto Lbf
        L54:
            boolean r6 = r13 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Success
            if (r6 == 0) goto La7
            int r6 = br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.WakelockPlusApi
            int r6 = r6 + 97
            int r7 = r6 % 128
            br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.Messages_gKt = r7
            int r6 = r6 % r3
            if (r6 != 0) goto La0
            br.com.xpinc.acquisition.widgets.pdf.presentation.OnPdfListener r6 = r1.ColorUtilsCompanion
            if (r6 == 0) goto L6a
            r6.IsEnabledMessage()
        L6a:
            br.com.xpinc.acquisition.widgets.databinding.PdfViewerDataBinding r5 = r5.IsEnabledMessage
            com.github.barteksc.pdfviewer.PDFView r5 = r5.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Success r13 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState.Success) r13
            java.lang.Object r13 = r13.FlutterError()
            br.com.xpinc.acquisition.widgets.pdf.presentation.model.PdfViewerWidgetVO r13 = (br.com.xpinc.acquisition.widgets.pdf.presentation.model.PdfViewerWidgetVO) r13
            byte[] r13 = r13.getPdfData()
            r4 = 3
            java.lang.Object[] r10 = new java.lang.Object[r4]
            r10[r0] = r1
            r10[r2] = r5
            r10[r3] = r13
            int r9 = br.com.xpinc.mobile.commons.mvp.R.id.ColorUtils()
            int r8 = br.com.xpinc.mobile.commons.mvp.R.id.ColorUtils()
            int r6 = br.com.xpinc.mobile.commons.mvp.R.id.ColorUtils()
            int r12 = br.com.xpinc.mobile.commons.mvp.R.id.ColorUtils()
            r7 = -335095567(0xffffffffec06d8f1, float:-6.5208215E26)
            r11 = 335095570(0x13f92712, float:6.2894963E-27)
            IsEnabledMessage(r6, r7, r8, r9, r10, r11, r12)
            goto Lbf
        La0:
            br.com.xpinc.acquisition.widgets.pdf.presentation.OnPdfListener r13 = r1.ColorUtilsCompanion
            r13 = 0
            r13.hashCode()
            throw r13
        La7:
            boolean r0 = r13 instanceof br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error
            if (r0 == 0) goto Lb8
            br.com.xpinc.acquisition.widgets.pdf.presentation.OnPdfListener r0 = r1.ColorUtilsCompanion
            if (r0 == 0) goto Lb2
            r0.ColorUtils()
        Lb2:
            br.com.xpinc.acquisition.commons.layout.AcquisitionState$Error r13 = (br.com.xpinc.acquisition.commons.layout.AcquisitionState.Error) r13
            r1.ColorUtilsCompanion(r13)
            goto Lbf
        Lb8:
            br.com.xpinc.acquisition.widgets.pdf.presentation.OnPdfListener r13 = r1.ColorUtilsCompanion
            if (r13 == 0) goto Lbf
            r13.ColorUtils()
        Lbf:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    private final SafeObserver<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        SafeObserver<Boolean> safeObserver = new SafeObserver<>(new Function1() { // from class: br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessage, Boolean.valueOf(((Boolean) obj).booleanValue())};
                Unit unit = (Unit) PdfViewerWidgetFragment.IsEnabledMessage(R.id.ColorUtils(), 124733899, R.id.ColorUtils(), R.id.ColorUtils(), objArr, -124733897, R.id.ColorUtils());
                int i5 = ColorUtils + 109;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        int i2 = WakelockPlusApi + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return safeObserver;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment r3, boolean r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.WakelockPlusApi
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.Messages_gKt = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 89
            int r1 = r1 / 0
            if (r4 == 0) goto L36
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            if (r4 == 0) goto L36
        L1f:
            int r4 = br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.Messages_gKt
            int r4 = r4 + 37
            int r1 = r4 % 128
            br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.WakelockPlusApi = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L2e
            r3.Messages_gKt()
            goto L36
        L2e:
            r3.Messages_gKt()
            r3 = 0
            r3.hashCode()
            throw r3
        L36:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment.ColorUtilsCompanion(br.com.xpinc.acquisition.widgets.pdf.presentation.PdfViewerWidgetFragment, boolean):kotlin.Unit");
    }

    private final void ColorUtilsCompanion(AcquisitionState.Error p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Throwable thColorUtilsCompanion = p0.ColorUtilsCompanion();
            if (thColorUtilsCompanion != null) {
                getAnalytics().ColorUtils(new AcquisitionSendErrorEventVO(thColorUtilsCompanion, "PdfViewerWidget"));
                int i3 = Messages_gKt + 7;
                WakelockPlusApi = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 / 5;
                    return;
                }
                return;
            }
            return;
        }
        p0.ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PdfViewerWidgetFragment pdfViewerWidgetFragment = (PdfViewerWidgetFragment) objArr[0];
        int i = 2 % 2;
        ((PDFView) objArr[1]).fromStream(new ByteArrayInputStream((byte[]) objArr[2])).enableSwipe(true).load();
        pdfViewerWidgetFragment.getAnalytics().IsEnabledMessage(AcquisitionAnalyticsExtensionsKt.ColorUtils(pdfViewerWidgetFragment, new AcquisitionAnalyticsEventVO("v2", AcquisitionAnalyticsEventType.SCREEN_VIEW, MapsKt.emptyMap())));
        int i2 = WakelockPlusApi + 95;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/presentation/PdfViewerWidgetFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetData;", "p0", "Lbr/com/xpinc/acquisition/widgets/pdf/presentation/PdfViewerWidgetFragment;", "ColorUtils", "(Lbr/com/xpinc/acquisition/widgets/pdf/presentation/model/PdfViewerWidgetData;)Lbr/com/xpinc/acquisition/widgets/pdf/presentation/PdfViewerWidgetFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static PdfViewerWidgetFragment ColorUtils(PdfViewerWidgetData p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            PdfViewerWidgetFragment pdfViewerWidgetFragment = new PdfViewerWidgetFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("PDF_VIEWER_WIDGET_DATA_EXTRA", p0);
            pdfViewerWidgetFragment.setArguments(bundle);
            int i2 = ColorUtilsCompanion + 125;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return pdfViewerWidgetFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PdfViewerWidgetFragment pdfViewerWidgetFragment = (PdfViewerWidgetFragment) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(pdfViewerWidgetFragment, zBooleanValue);
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public final void FlutterError(OnPdfListener p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.ColorUtilsCompanion = p0;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 123;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 67 / 0;
        }
    }

    public final void setAnalytics(IAcquisitionAnalytics iAcquisitionAnalytics) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAcquisitionAnalytics, "");
        this.analytics = iAcquisitionAnalytics;
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        int i5 = Messages_gKt + 43;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final Unit FlutterError(PdfViewerWidgetFragment pdfViewerWidgetFragment, AcquisitionState acquisitionState) {
        Object[] objArr = {pdfViewerWidgetFragment, acquisitionState};
        return (Unit) IsEnabledMessage(R.id.ColorUtils(), 1016908808, R.id.ColorUtils(), R.id.ColorUtils(), objArr, -1016908807, R.id.ColorUtils());
    }

    private final SafeObserver<AcquisitionState> WakelockPlusApiCompanion() {
        Object[] objArr = {this};
        return (SafeObserver) IsEnabledMessage(R.id.ColorUtils(), -821244689, R.id.ColorUtils(), R.id.ColorUtils(), objArr, 821244689, R.id.ColorUtils());
    }

    private static /* synthetic */ void IsEnabledMessage(PdfViewerWidgetFragment pdfViewerWidgetFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(pdfViewerWidgetFragment);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 71;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void IsEnabledMessageCompanion(PDFView p0, byte[] p1) {
        int iColorUtils = R.id.ColorUtils();
        IsEnabledMessage(R.id.ColorUtils(), -335095567, R.id.ColorUtils(), iColorUtils, new Object[]{this, p0, p1}, 335095570, R.id.ColorUtils());
    }

    public static /* synthetic */ Unit IsEnabledMessage(PdfViewerWidgetFragment pdfViewerWidgetFragment, boolean z) {
        Object[] objArr = {pdfViewerWidgetFragment, Boolean.valueOf(z)};
        return (Unit) IsEnabledMessage(R.id.ColorUtils(), 124733899, R.id.ColorUtils(), R.id.ColorUtils(), objArr, -124733897, R.id.ColorUtils());
    }

    public static /* synthetic */ void ColorUtils(PdfViewerWidgetFragment pdfViewerWidgetFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(pdfViewerWidgetFragment, view);
        int i4 = Messages_gKt + 61;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ PdfViewerWidgetData ColorUtilsCompanion(PdfViewerWidgetFragment pdfViewerWidgetFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        PdfViewerWidgetData pdfViewerWidgetDataIsEnabledMessageCompanion = IsEnabledMessageCompanion(pdfViewerWidgetFragment);
        int i4 = WakelockPlusApi + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return pdfViewerWidgetDataIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PdfViewerWidgetFragment pdfViewerWidgetFragment, AcquisitionState acquisitionState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = R.id.ColorUtils();
        Unit unit = (Unit) IsEnabledMessage(R.id.ColorUtils(), 1016908808, R.id.ColorUtils(), iColorUtils, new Object[]{pdfViewerWidgetFragment, acquisitionState}, -1016908807, R.id.ColorUtils());
        int i4 = WakelockPlusApi + 49;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 34 / 0;
        }
        return unit;
    }
}
