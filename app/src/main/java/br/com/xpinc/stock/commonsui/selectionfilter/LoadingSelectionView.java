package br.com.xpinc.stock.commonsui.selectionfilter;

import android.app.Dialog;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.Observer;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.commonsui.R;
import br.com.xpinc.stock.commonsui.databinding.ViewLoaderBottomSheetSelectionBinding;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.widget.xpviewcomponents.DaggerBottomSheetDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u0000 72\u00020\u0001:\u00017B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0019\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00100\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u001b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010$R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\"\u0010)\u001a\u00020(8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u0010#\u001a\u00020/8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u0002028\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b'\u00103R$\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u00105R$\u00100\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u00105"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/DaggerBottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "Lkotlin/Function1;", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;", "Landroidx/fragment/app/FragmentManager;", "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "ToggleMessageCompanion", "Ljava/lang/String;", "FlutterError", "Lkotlin/Function0;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "Messages_gKt", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "factory", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "getFactory", "()Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "setFactory", "(Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;)V", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModel;", "WakelockPlusApi", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModel;", "Lbr/com/xpinc/stock/commonsui/databinding/ViewLoaderBottomSheetSelectionBinding;", "Lbr/com/xpinc/stock/commonsui/databinding/ViewLoaderBottomSheetSelectionBinding;", "WakelockPlusApiCompanion", "Lkotlin/jvm/functions/Function1;", "Landroid/net/Uri;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingSelectionView extends DaggerBottomSheetDialogFragment {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function1<? super OptionFilterVO, Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ViewLoaderBottomSheetSelectionBinding WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Function0<Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function0<Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function1<? super Uri, Unit> WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private String FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private LoadingSelectionViewModel IsEnabledMessage;

    @Inject
    public DaggerViewModelFactory factory;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i;
        int i9 = ~(i7 | i8 | i2);
        int i10 = ~i2;
        int i11 = (~(i7 | i10)) | (~(i8 | i6 | i2));
        int i12 = (~(i2 | i7)) | (~(i8 | i10));
        int i13 = i6 + i + i4 + ((-1255669517) * i3) + (533247121 * i5);
        int i14 = i13 * i13;
        int i15 = ((i6 * (-1895547823)) - 858849280) + ((-1895547823) * i) + (i9 * (-204618832)) + (i11 * (-204618832)) + ((-204618832) * i12) + ((-2100166656) * i4) + (760610816 * i3) + ((-1057882112) * i5) + (1344208896 * i14);
        int i16 = ((i6 * (-122328301)) - 2132886715) + (i * (-122328301)) + (i9 * 272) + (i11 * 272) + (i12 * 272) + (i4 * (-122328029)) + (i3 * (-1196579527)) + (i5 * 656595923) + (i14 * 138215424);
        return i15 + ((i16 * i16) * (-833028096)) != 1 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public LoadingSelectionView() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final DaggerViewModelFactory getFactory() {
        int i = 2 % 2;
        DaggerViewModelFactory daggerViewModelFactory = this.factory;
        if (daggerViewModelFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = ToggleMessage + 103;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = i3 + 41;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return daggerViewModelFactory;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.WakelockPlusApiCompanion = (ViewLoaderBottomSheetSelectionBinding) DataBindingUtil.inflate(p0, R.layout.ToggleMessage, p1, false);
        this.IsEnabledMessage = (LoadingSelectionViewModel) new ViewModelProvider(this, getFactory()).get(LoadingSelectionViewModel.class);
        ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding = this.WakelockPlusApiCompanion;
        ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding2 = null;
        if (viewLoaderBottomSheetSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApiCompanion + 63;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 4 % 3;
            }
            viewLoaderBottomSheetSelectionBinding = null;
        }
        viewLoaderBottomSheetSelectionBinding.setLifecycleOwner(this);
        Lifecycle lifecycle = getLifecycle();
        LoadingSelectionViewModel loadingSelectionViewModel = this.IsEnabledMessage;
        if (loadingSelectionViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            loadingSelectionViewModel = null;
        }
        lifecycle.addObserver(loadingSelectionViewModel);
        ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding3 = this.WakelockPlusApiCompanion;
        if (viewLoaderBottomSheetSelectionBinding3 == null) {
            int i4 = ToggleMessage + 23;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 70 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            viewLoaderBottomSheetSelectionBinding3 = null;
        }
        LoadingSelectionViewModel loadingSelectionViewModel2 = this.IsEnabledMessage;
        if (loadingSelectionViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            loadingSelectionViewModel2 = null;
        }
        viewLoaderBottomSheetSelectionBinding3.FlutterError(loadingSelectionViewModel2);
        ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding4 = this.WakelockPlusApiCompanion;
        if (viewLoaderBottomSheetSelectionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewLoaderBottomSheetSelectionBinding2 = viewLoaderBottomSheetSelectionBinding4;
        }
        return viewLoaderBottomSheetSelectionBinding2.getRoot();
    }

    @Override // br.com.xpinc.stock.widget.xpviewcomponents.DaggerBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.IsEnabledMessage);
        int i2 = ToggleMessage + 1;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 26 / 0;
        }
        return bottomSheetDialog;
    }

    private static final void ColorUtils(LoadingSelectionView loadingSelectionView, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(loadingSelectionView, "");
        Intrinsics.checkNotNullParameter(list, "");
        LoadingSelectionViewModel loadingSelectionViewModel = loadingSelectionView.IsEnabledMessage;
        if (loadingSelectionViewModel == null) {
            int i4 = ToggleMessage + 97;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                throw null;
            }
            loadingSelectionViewModel = null;
        }
        loadingSelectionViewModel.IsEnabledMessage();
        int i6 = ToggleMessage + 111;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 38 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final LoadingSelectionView loadingSelectionView = (LoadingSelectionView) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding = loadingSelectionView.WakelockPlusApiCompanion;
        if (viewLoaderBottomSheetSelectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewLoaderBottomSheetSelectionBinding = null;
        }
        viewLoaderBottomSheetSelectionBinding.WakelockPlusApi.setText(loadingSelectionView.FlutterError);
        LoadingSelectionViewModel loadingSelectionViewModel = loadingSelectionView.IsEnabledMessage;
        if (loadingSelectionViewModel == null) {
            int i2 = ToggleMessage + 103;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            loadingSelectionViewModel = null;
        }
        SingleLiveEvent<List<SimpleVO>> singleLiveEventColorUtilsCompanion = loadingSelectionViewModel.ColorUtilsCompanion();
        LifecycleOwner viewLifecycleOwner = loadingSelectionView.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventColorUtilsCompanion.observe(viewLifecycleOwner, new Observer() { // from class: br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 109;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                LoadingSelectionView.ColorUtilsCompanion(-1919225290, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), 1919225291, new Object[]{this.ColorUtilsCompanion, (List) obj});
                int i7 = ColorUtils + 33;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        LoadingSelectionViewModel loadingSelectionViewModel2 = loadingSelectionView.IsEnabledMessage;
        if (loadingSelectionViewModel2 == null) {
            int i4 = WakelockPlusApiCompanion + 69;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                throw null;
            }
            int i6 = WakelockPlusApiCompanion + 65;
            ToggleMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 3 % 5;
            }
            loadingSelectionViewModel2 = null;
        }
        loadingSelectionViewModel2.IsEnabledMessageCompanion().observe(loadingSelectionView.getViewLifecycleOwner(), new Observer() { // from class: br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionView$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 41;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                LoadingSelectionView loadingSelectionView2 = this.IsEnabledMessage;
                LoadingSelectionViewModelState loadingSelectionViewModelState = (LoadingSelectionViewModelState) obj;
                if (i10 != 0) {
                    LoadingSelectionView.IsEnabledMessageCompanion(loadingSelectionView2, loadingSelectionViewModelState);
                } else {
                    LoadingSelectionView.IsEnabledMessageCompanion(loadingSelectionView2, loadingSelectionViewModelState);
                    int i11 = 53 / 0;
                }
            }
        });
        return null;
    }

    private static final void IsEnabledMessage(LoadingSelectionView loadingSelectionView, LoadingSelectionViewModelState loadingSelectionViewModelState) {
        Function0<Unit> function0;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(loadingSelectionView, "");
        if (loadingSelectionViewModelState instanceof LoadingSelectionViewModelState.TryAgain) {
            int i2 = WakelockPlusApiCompanion + 113;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                function0 = loadingSelectionView.ColorUtilsCompanion;
                int i3 = 72 / 0;
                if (function0 == null) {
                    return;
                }
            } else {
                function0 = loadingSelectionView.ColorUtilsCompanion;
                if (function0 == null) {
                    return;
                }
            }
            function0.invoke();
            return;
        }
        ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding = null;
        if (loadingSelectionViewModelState instanceof LoadingSelectionViewModelState.Success) {
            int i4 = ToggleMessage + 89;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding2 = loadingSelectionView.WakelockPlusApiCompanion;
            if (viewLoaderBottomSheetSelectionBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewLoaderBottomSheetSelectionBinding2 = null;
            }
            viewLoaderBottomSheetSelectionBinding2.FlutterError.setVisibility(8);
            ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding3 = loadingSelectionView.WakelockPlusApiCompanion;
            if (viewLoaderBottomSheetSelectionBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = ToggleMessage + 91;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
                viewLoaderBottomSheetSelectionBinding3 = null;
            }
            viewLoaderBottomSheetSelectionBinding3.ToggleMessage.setVisibility(0);
            ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding4 = loadingSelectionView.WakelockPlusApiCompanion;
            if (viewLoaderBottomSheetSelectionBinding4 == null) {
                int i8 = WakelockPlusApiCompanion + 3;
                ToggleMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                viewLoaderBottomSheetSelectionBinding = viewLoaderBottomSheetSelectionBinding4;
            }
            viewLoaderBottomSheetSelectionBinding.IsEnabledMessageCompanion.setVisibility(8);
            return;
        }
        if (loadingSelectionViewModelState instanceof LoadingSelectionViewModelState.Loading) {
            ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding5 = loadingSelectionView.WakelockPlusApiCompanion;
            if (viewLoaderBottomSheetSelectionBinding5 == null) {
                int i9 = ToggleMessage + 89;
                WakelockPlusApiCompanion = i9 % 128;
                int i10 = i9 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewLoaderBottomSheetSelectionBinding5 = null;
            }
            viewLoaderBottomSheetSelectionBinding5.FlutterError.setVisibility(8);
            ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding6 = loadingSelectionView.WakelockPlusApiCompanion;
            if (viewLoaderBottomSheetSelectionBinding6 == null) {
                int i11 = WakelockPlusApiCompanion + 33;
                ToggleMessage = i11 % 128;
                if (i11 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                viewLoaderBottomSheetSelectionBinding6 = null;
            }
            viewLoaderBottomSheetSelectionBinding6.ToggleMessage.setVisibility(8);
            ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding7 = loadingSelectionView.WakelockPlusApiCompanion;
            if (viewLoaderBottomSheetSelectionBinding7 == null) {
                int i12 = WakelockPlusApiCompanion + 37;
                ToggleMessage = i12 % 128;
                int i13 = i12 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                viewLoaderBottomSheetSelectionBinding = viewLoaderBottomSheetSelectionBinding7;
            }
            viewLoaderBottomSheetSelectionBinding.IsEnabledMessageCompanion.setVisibility(0);
            return;
        }
        if (!(loadingSelectionViewModelState instanceof LoadingSelectionViewModelState.Error)) {
            if (loadingSelectionViewModelState instanceof LoadingSelectionViewModelState.FilterItemSelected) {
                Function1<? super OptionFilterVO, Unit> function1 = loadingSelectionView.ToggleMessageCompanion;
                if (function1 != null) {
                    function1.invoke(((LoadingSelectionViewModelState.FilterItemSelected) loadingSelectionViewModelState).IsEnabledMessage());
                }
                loadingSelectionView.dismiss();
                return;
            }
            if (!(loadingSelectionViewModelState instanceof LoadingSelectionViewModelState.AddMoreSelected)) {
                throw new NoWhenBranchMatchedException();
            }
            Function1<? super Uri, Unit> function12 = loadingSelectionView.WakelockPlusApi;
            if (function12 != null) {
                function12.invoke(((LoadingSelectionViewModelState.AddMoreSelected) loadingSelectionViewModelState).IsEnabledMessageCompanion());
            }
            loadingSelectionView.dismiss();
            return;
        }
        int i14 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i14 % 128;
        if (i14 % 2 != 0) {
            ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding8 = loadingSelectionView.WakelockPlusApiCompanion;
            viewLoaderBottomSheetSelectionBinding.hashCode();
            throw null;
        }
        ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding9 = loadingSelectionView.WakelockPlusApiCompanion;
        if (viewLoaderBottomSheetSelectionBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            viewLoaderBottomSheetSelectionBinding9 = null;
        }
        viewLoaderBottomSheetSelectionBinding9.FlutterError.setVisibility(0);
        ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding10 = loadingSelectionView.WakelockPlusApiCompanion;
        if (viewLoaderBottomSheetSelectionBinding10 == null) {
            int i15 = WakelockPlusApiCompanion + 61;
            ToggleMessage = i15 % 128;
            if (i15 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i16 = 77 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            viewLoaderBottomSheetSelectionBinding10 = null;
        }
        viewLoaderBottomSheetSelectionBinding10.ToggleMessage.setVisibility(8);
        ViewLoaderBottomSheetSelectionBinding viewLoaderBottomSheetSelectionBinding11 = loadingSelectionView.WakelockPlusApiCompanion;
        if (viewLoaderBottomSheetSelectionBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            viewLoaderBottomSheetSelectionBinding = viewLoaderBottomSheetSelectionBinding11;
        }
        viewLoaderBottomSheetSelectionBinding.IsEnabledMessageCompanion.setVisibility(8);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Function0<Unit> function0 = this.IsEnabledMessageCompanion;
        if (function0 != null) {
            function0.invoke();
        }
        super.onCancel(p0);
        int i3 = WakelockPlusApiCompanion + 27;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Function0<Unit> function0 = this.ColorUtils;
        if (function0 != null) {
            int i4 = ToggleMessage + 13;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                function0.invoke();
                throw null;
            }
            function0.invoke();
        }
        super.onDismiss(p0);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (isAdded()) {
            return;
        }
        int i4 = ToggleMessage + 3;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (p0.findFragmentByTag("LoadingSelectionView") == null) {
            this.FlutterError = p1;
            super.show(p0, "LoadingSelectionView");
            int i6 = ToggleMessage + 75;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        LoadingSelectionView loadingSelectionView = (LoadingSelectionView) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(loadingSelectionView, list);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 119;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    public final void setFactory(DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(daggerViewModelFactory, "");
        this.factory = daggerViewModelFactory;
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 23;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        ColorUtilsCompanion(-473852247, SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), SingleDoOnDispose.ColorUtils(), 473852247, new Object[]{this, p0, p1});
    }

    public final LoadingSelectionView ColorUtils(Function1<? super OptionFilterVO, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessageCompanion = p0;
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = WakelockPlusApiCodec + 87;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            int i2 = 1 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(LoadingSelectionView loadingSelectionView, LoadingSelectionViewModelState loadingSelectionViewModelState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(loadingSelectionView, loadingSelectionViewModelState);
        int i4 = WakelockPlusApiCompanion + 13;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
