package br.com.xpinc.stock.commonsui.selectionfilter;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.databinding.ViewBottomSheetSelectionBinding;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic;
import br.com.xpinc.stock.dynamic.presentation.adapter.DynamicAdapter;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import dagger.android.support.DaggerDialogFragment;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ,2\u00020\u0001:\u0001,B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\"\u0010\u0019\u001a\u00020\u00168\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u0019\u0010\u001bR\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\u001e\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010'\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0010\u0018\u00010*8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010+"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/SelectionView;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lbr/com/xpinc/stock/commonsui/databinding/ViewBottomSheetSelectionBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/commonsui/databinding/ViewBottomSheetSelectionBinding;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/DynamicAdapter;", "IsEnabledMessage", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/DynamicAdapter;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/dynamic/presentation/adapter/DynamicAdapter;", "(Lbr/com/xpinc/stock/dynamic/presentation/adapter/DynamicAdapter;)V", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "FlutterError", "Ljava/util/List;", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "", "Messages_gKt", "I", "ColorUtils", "", "WakelockPlusApiCompanion", "Ljava/lang/String;", "WakelockPlusApi", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectionView extends DaggerDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function1<? super OptionFilterVO, Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private OptionFilterVO FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public List<? extends SimpleVO> IsEnabledMessage = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public DynamicAdapter ColorUtilsCompanion;
    private ViewBottomSheetSelectionBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String WakelockPlusApi;

    @Inject
    public SelectionView() {
    }

    public static final /* synthetic */ void ColorUtilsCompanion(SelectionView selectionView, OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 101;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        selectionView.FlutterError = optionFilterVO;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 73;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ void FlutterError(SelectionView selectionView, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 103;
        int i4 = i3 % 128;
        WakelockPlusApi = i4;
        int i5 = i3 % 2;
        selectionView.ColorUtils = i;
        if (i5 == 0) {
            throw null;
        }
        int i6 = i4 + 19;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/SelectionView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SelectionView selectionView = (SelectionView) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            DynamicAdapter dynamicAdapter = selectionView.ColorUtilsCompanion;
            obj.hashCode();
            throw null;
        }
        DynamicAdapter dynamicAdapter2 = selectionView.ColorUtilsCompanion;
        if (dynamicAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i3 + 39;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return dynamicAdapter2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ViewBottomSheetSelectionBinding viewBottomSheetSelectionBindingColorUtilsCompanion = ViewBottomSheetSelectionBinding.ColorUtilsCompanion(p0, p1);
        this.IsEnabledMessageCompanion = viewBottomSheetSelectionBindingColorUtilsCompanion;
        if (viewBottomSheetSelectionBindingColorUtilsCompanion == null) {
            int i2 = WakelockPlusApi + 89;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewBottomSheetSelectionBindingColorUtilsCompanion = null;
        }
        ConstraintLayout constraintLayoutColorUtils = viewBottomSheetSelectionBindingColorUtilsCompanion.ColorUtils();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
        ConstraintLayout constraintLayout = constraintLayoutColorUtils;
        int i4 = WakelockPlusApi + 97;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.IsEnabledMessage);
        int i2 = WakelockPlusApi + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetDialog;
    }

    private static final void IsEnabledMessageCompanion(SelectionView selectionView) {
        OptionFilterVO optionFilterVO;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(selectionView, "");
            optionFilterVO = selectionView.FlutterError;
            int i3 = 88 / 0;
            if (optionFilterVO == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(selectionView, "");
            optionFilterVO = selectionView.FlutterError;
            if (optionFilterVO == null) {
                return;
            }
        }
        ViewRenderer<RecyclerView.ViewHolder> viewRendererColorUtils = ((DynamicAdapter) IsEnabledMessageCompanion(-1884450791, zzqq.ColorUtilsCompanion(), 1884450792, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{selectionView}, zzqq.ColorUtilsCompanion())).ColorUtils(DynamicComponent.ToggleMessageCompanion.IsEnabledMessage());
        Intrinsics.checkNotNull(viewRendererColorUtils, "");
        ((OptionsFilterRenderer) viewRendererColorUtils).ColorUtils(selectionView.ColorUtils);
        Function1<? super OptionFilterVO, Unit> function1 = selectionView.WakelockPlusApiCompanion;
        if (function1 != null) {
            int i4 = WakelockPlusApi + 111;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(optionFilterVO);
        }
        ViewBottomSheetSelectionBinding viewBottomSheetSelectionBinding = selectionView.IsEnabledMessageCompanion;
        if (viewBottomSheetSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewBottomSheetSelectionBinding = null;
        }
        viewBottomSheetSelectionBinding.ColorUtils.setLoading(true);
        int i6 = ToggleMessage + 37;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Context context = getContext();
        ViewBottomSheetSelectionBinding viewBottomSheetSelectionBinding = null;
        if (context != null) {
            ColorUtilsCompanion(new DynamicAdapter());
            ViewBottomSheetSelectionBinding viewBottomSheetSelectionBinding2 = this.IsEnabledMessageCompanion;
            if (viewBottomSheetSelectionBinding2 == null) {
                int i4 = ToggleMessage + 51;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewBottomSheetSelectionBinding2 = null;
            }
            viewBottomSheetSelectionBinding2.IsEnabledMessageCompanion.setAdapter((DynamicAdapter) IsEnabledMessageCompanion(-1884450791, zzqq.ColorUtilsCompanion(), 1884450792, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion()));
            ViewBottomSheetSelectionBinding viewBottomSheetSelectionBinding3 = this.IsEnabledMessageCompanion;
            if (viewBottomSheetSelectionBinding3 == null) {
                int i5 = WakelockPlusApi + 31;
                ToggleMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i6 = 83 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                viewBottomSheetSelectionBinding3 = null;
            }
            viewBottomSheetSelectionBinding3.IsEnabledMessageCompanion.setLayoutManager(new LinearLayoutManager(context));
            ((DynamicAdapter) IsEnabledMessageCompanion(-1884450791, zzqq.ColorUtilsCompanion(), 1884450792, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion())).FlutterError(new OptionsFilterRenderer(new OptionsFilterRenderer.OptionSelectedListener() { // from class: br.com.xpinc.stock.commonsui.selectionfilter.SelectionView$onViewCreated$1$1
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.OptionsFilterRenderer.OptionSelectedListener
                public final void FlutterError(OptionFilterVO p02, int p12) {
                    int i7 = 2 % 2;
                    int i8 = ColorUtilsCompanion + 113;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    SelectionView.ColorUtilsCompanion(this.FlutterError, p02);
                    SelectionView.FlutterError(this.FlutterError, p12);
                    int i10 = IsEnabledMessage + 23;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                }
            }));
            ViewRenderer<RecyclerView.ViewHolder> viewRendererColorUtils = ((DynamicAdapter) IsEnabledMessageCompanion(-1884450791, zzqq.ColorUtilsCompanion(), 1884450792, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion())).ColorUtils(DynamicComponent.ToggleMessageCompanion.IsEnabledMessage());
            Intrinsics.checkNotNull(viewRendererColorUtils, "");
            ((OptionsFilterRenderer) viewRendererColorUtils).ColorUtils(this.ColorUtils);
            Dynamic.DefaultImpls.IsEnabledMessageCompanion((DynamicAdapter) IsEnabledMessageCompanion(-1884450791, zzqq.ColorUtilsCompanion(), 1884450792, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion()), this.IsEnabledMessage);
        }
        ViewBottomSheetSelectionBinding viewBottomSheetSelectionBinding4 = this.IsEnabledMessageCompanion;
        if (viewBottomSheetSelectionBinding4 == null) {
            int i7 = WakelockPlusApi + 55;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewBottomSheetSelectionBinding4 = null;
        }
        viewBottomSheetSelectionBinding4.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.commonsui.selectionfilter.SelectionView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 107;
                FlutterError = i10 % 128;
                if (i10 % 2 == 0) {
                    SelectionView.IsEnabledMessageCompanion(-643042085, zzqq.ColorUtilsCompanion(), 643042085, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this.ColorUtils, view}, zzqq.ColorUtilsCompanion());
                } else {
                    SelectionView.IsEnabledMessageCompanion(-643042085, zzqq.ColorUtilsCompanion(), 643042085, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this.ColorUtils, view}, zzqq.ColorUtilsCompanion());
                    throw null;
                }
            }
        });
        ViewBottomSheetSelectionBinding viewBottomSheetSelectionBinding5 = this.IsEnabledMessageCompanion;
        if (viewBottomSheetSelectionBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewBottomSheetSelectionBinding = viewBottomSheetSelectionBinding5;
        }
        viewBottomSheetSelectionBinding.FlutterError.setText(this.WakelockPlusApi);
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = i | i7;
        int i9 = (~(i3 | i2)) | i;
        int i10 = ~i3;
        int i11 = (~(i2 | i3 | i)) | (~(i7 | i10)) | (~((~i) | i10));
        int i12 = i3 + i + i5 + (1609234610 * i4) + (1307081305 * i6);
        int i13 = i12 * i12;
        int i14 = (((-490261092) * i3) - 1772093440) + (1576585830 * i) + (i8 * 1033423461) + ((-2066846922) * i9) + (1033423461 * i11) + (543162368 * i5) + ((-2101346304) * i4) + (23068672 * i6) + ((-2103967744) * i13);
        int i15 = (i3 * 273352028) + 245730370 + (i * 273352646) + (i8 * 309) + (i9 * (-618)) + (i11 * 309) + (i5 * 273352337) + (i4 * (-770635566)) + (i6 * (-73506199)) + (i13 * (-2011693056));
        if (i14 + (i15 * i15 * 1080557568) == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        SelectionView selectionView = (SelectionView) objArr[0];
        View view = (View) objArr[1];
        int i16 = 2 % 2;
        int i17 = WakelockPlusApi + 57;
        ToggleMessage = i17 % 128;
        int i18 = i17 % 2;
        FlutterError(selectionView, view);
        int i19 = WakelockPlusApi + 23;
        ToggleMessage = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    private void ColorUtilsCompanion(DynamicAdapter dynamicAdapter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dynamicAdapter, "");
        this.ColorUtilsCompanion = dynamicAdapter;
        int i4 = ToggleMessage + 113;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private DynamicAdapter ColorUtilsCompanion() {
        return (DynamicAdapter) IsEnabledMessageCompanion(-1884450791, zzqq.ColorUtilsCompanion(), 1884450792, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), new Object[]{this}, zzqq.ColorUtilsCompanion());
    }

    private static /* synthetic */ void FlutterError(SelectionView selectionView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(selectionView);
                return;
            }
            IsEnabledMessageCompanion(selectionView);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    static {
        int i = ToggleMessageCompanion + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }
}
