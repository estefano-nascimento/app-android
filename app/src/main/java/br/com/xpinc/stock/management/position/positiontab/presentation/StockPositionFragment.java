package br.com.xpinc.stock.management.position.positiontab.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentManager;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelProvider;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionView;
import br.com.xpinc.stock.management.databinding.FragmentStockPositionBinding;
import br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragment;
import br.com.xpinc.stock.management.position.ordertable.presentation.StockPositionOrderTableActivity;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockContainerPositionState;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewFlipperState;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionState;
import br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragment;
import br.com.xpinc.stock.widget.xpviewcomponents.XPStatusView;
import br.com.xpinc.widgets.tabbar.R;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import com.xpinc.soma.dialog.SomaDialog;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J)\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\"\u0010\u001e\u001a\u00020\u001d8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010\u0014\u001a\u00020$8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0019\u0010'R\u0016\u0010\u0019\u001a\u00020(8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0014\u0010)R\u0014\u0010%\u001a\u00020*8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onStop", "onResume", "", "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "FlutterError", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;", "ColorUtils", "(Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionState;)V", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState$ShowTable;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockContainerPositionState$ShowTable;)V", "IsEnabledMessageCompanion", "onDestroy", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;", "loadingSelectionView", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;", "getLoadingSelectionView", "()Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;", "setLoadingSelectionView", "(Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionView;)V", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewModel;", "Lbr/com/xpinc/stock/management/databinding/FragmentStockPositionBinding;", "Lbr/com/xpinc/stock/management/databinding/FragmentStockPositionBinding;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(StockPositionFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable IsEnabledMessage = new CompositeDisposable();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private FragmentStockPositionBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate FlutterError;

    @Inject
    public LoadingSelectionView loadingSelectionView;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~((~i5) | i7 | i6);
        int i9 = ~i6;
        int i10 = (~(i7 | i5)) | (~(i7 | i9)) | (~(i9 | i5));
        int i11 = (~(i9 | i)) | i5;
        int i12 = i + i5 + i3 + ((-946781377) * i4) + ((-59450693) * i2);
        int i13 = i12 * i12;
        int i14 = (((-143250568) * i) - 346488832) + (357422218 * i5) + (i8 * (-1897147255)) + ((-1897147255) * i10) + (1897147255 * i11) + ((-2040397824) * i3) + ((-1205993472) * i4) + ((-1651113984) * i2) + ((-884408320) * i13);
        int i15 = ((i * 358501064) - 1042343473) + (i5 * 358500518) + (i8 * (-273)) + (i10 * (-273)) + (i11 * 273) + (i3 * 358500791) + (i4 * (-249165559)) + (i2 * 1905372845) + (i13 * 573505536);
        int i16 = i14 + (i15 * i15 * (-553189376));
        return i16 != 1 ? i16 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    public StockPositionFragment() {
        final StockPositionFragment stockPositionFragment = this;
        this.FlutterError = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(StockPositionFragmentViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory factoryFlutterError;
                int i = 2 % 2;
                int i2 = FlutterError + 113;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    factoryFlutterError = FlutterError();
                    int i3 = 23 / 0;
                } else {
                    factoryFlutterError = FlutterError();
                }
                int i4 = ColorUtilsCompanion + 101;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 83 / 0;
                }
                return factoryFlutterError;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = FlutterError + 71;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = stockPositionFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtilsCompanion + 3;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    public final LoadingSelectionView getLoadingSelectionView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        LoadingSelectionView loadingSelectionView = this.loadingSelectionView;
        if (loadingSelectionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i3 + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return loadingSelectionView;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragment;", "ColorUtils", "()Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static StockPositionFragment ColorUtils() {
            int i = 2 % 2;
            StockPositionFragment stockPositionFragment = new StockPositionFragment();
            int i2 = FlutterError + 89;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return stockPositionFragment;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 67;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private final StockPositionFragmentViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockPositionFragmentViewModel stockPositionFragmentViewModel = (StockPositionFragmentViewModel) this.FlutterError.IsEnabledMessage(this, ColorUtils[0]);
        int i4 = WakelockPlusApi + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return stockPositionFragmentViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentStockPositionBinding fragmentStockPositionBindingColorUtilsCompanion = FragmentStockPositionBinding.ColorUtilsCompanion(p0, p1);
        this.ColorUtilsCompanion = fragmentStockPositionBindingColorUtilsCompanion;
        FragmentStockPositionBinding fragmentStockPositionBinding = null;
        if (fragmentStockPositionBindingColorUtilsCompanion == null) {
            int i4 = WakelockPlusApi + 7;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionBindingColorUtilsCompanion = null;
        }
        fragmentStockPositionBindingColorUtilsCompanion.setLifecycleOwner(this);
        FragmentStockPositionBinding fragmentStockPositionBinding2 = this.ColorUtilsCompanion;
        if (fragmentStockPositionBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionBinding2 = null;
        }
        fragmentStockPositionBinding2.FlutterError(ColorUtilsCompanion());
        FragmentStockPositionBinding fragmentStockPositionBinding3 = this.ColorUtilsCompanion;
        if (fragmentStockPositionBinding3 == null) {
            int i5 = IsEnabledMessageCompanion + 1;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentStockPositionBinding = fragmentStockPositionBinding3;
        }
        View root = fragmentStockPositionBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionFragment stockPositionFragment = (StockPositionFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            stockPositionFragment.ColorUtilsCompanion().onStop();
            super.onStop();
            int i3 = 99 / 0;
            return null;
        }
        stockPositionFragment.ColorUtilsCompanion().onStop();
        super.onStop();
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        FlutterError();
        int i4 = WakelockPlusApi + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0 ? p0 == 1 : p0 == 0) {
            ColorUtilsCompanion().WakelockPlusApiCodec();
            int i3 = WakelockPlusApi + 33;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        super.onActivityResult(p0, p1, p2);
        int i5 = IsEnabledMessageCompanion + 85;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 18 / 0;
        }
    }

    private static final Unit FlutterError(StockPositionFragment stockPositionFragment, StockPositionState stockPositionState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionFragment, "");
            Intrinsics.checkNotNullParameter(stockPositionState, "");
            int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
            ColorUtilsCompanion(1781966732, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{stockPositionFragment, stockPositionState}, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1781966731, iIsEnabledMessageCompanion);
            StockPositionFragmentViewModel.WakelockPlusApi(stockPositionFragment.ColorUtilsCompanion());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stockPositionFragment, "");
        Intrinsics.checkNotNullParameter(stockPositionState, "");
        int iIsEnabledMessageCompanion2 = PresentationObserver.Companion.IsEnabledMessageCompanion();
        ColorUtilsCompanion(1781966732, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{stockPositionFragment, stockPositionState}, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1781966731, iIsEnabledMessageCompanion2);
        StockPositionFragmentViewModel.WakelockPlusApi(stockPositionFragment.ColorUtilsCompanion());
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(StockPositionFragment stockPositionFragment, StockPositionFragmentViewFlipperState stockPositionFragmentViewFlipperState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragment, "");
        FragmentStockPositionBinding fragmentStockPositionBinding = stockPositionFragment.ColorUtilsCompanion;
        Object obj = null;
        if (fragmentStockPositionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionBinding = null;
        }
        fragmentStockPositionBinding.Messages_gKt.setDisplayedChild(stockPositionFragmentViewFlipperState.IsEnabledMessage());
        if (stockPositionFragmentViewFlipperState instanceof StockPositionFragmentViewFlipperState.Success) {
            FragmentStockPositionBinding fragmentStockPositionBinding2 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding2 == null) {
                int i4 = IsEnabledMessageCompanion + 85;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i5 = 60 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                fragmentStockPositionBinding2 = null;
            }
            fragmentStockPositionBinding2.WakelockPlusApiCompanion.FlutterError.IsEnabledMessageCompanion();
        } else if (stockPositionFragmentViewFlipperState instanceof StockPositionFragmentViewFlipperState.Loading) {
            FragmentStockPositionBinding fragmentStockPositionBinding3 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding3 = null;
            }
            fragmentStockPositionBinding3.WakelockPlusApiCompanion.FlutterError.IsEnabledMessage();
        } else {
            if (!(stockPositionFragmentViewFlipperState instanceof StockPositionFragmentViewFlipperState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            FragmentStockPositionBinding fragmentStockPositionBinding4 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding4 = null;
            }
            fragmentStockPositionBinding4.WakelockPlusApiCompanion.FlutterError.IsEnabledMessageCompanion();
            FragmentStockPositionBinding fragmentStockPositionBinding5 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding5 = null;
            }
            StockPositionFragmentViewFlipperState.Error error = (StockPositionFragmentViewFlipperState.Error) stockPositionFragmentViewFlipperState;
            fragmentStockPositionBinding5.IsEnabledMessage.setFeedbackMessageTitle(error.ColorUtilsCompanion());
            FragmentStockPositionBinding fragmentStockPositionBinding6 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding6 = null;
            }
            fragmentStockPositionBinding6.IsEnabledMessage.setFeedbackMessageSubtitle(error.ColorUtils());
            FragmentStockPositionBinding fragmentStockPositionBinding7 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding7 = null;
            }
            fragmentStockPositionBinding7.IsEnabledMessage.setFeedbackMessageState(error.FlutterError());
            FragmentStockPositionBinding fragmentStockPositionBinding8 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding8 == null) {
                int i6 = IsEnabledMessageCompanion + 23;
                WakelockPlusApi = i6 % 128;
                if (i6 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding8 = null;
            }
            fragmentStockPositionBinding8.IsEnabledMessage.setFeedbackMessageIconAction(error.IsEnabledMessageCompanion());
        }
        Unit unit = Unit.INSTANCE;
        int i7 = IsEnabledMessageCompanion + 81;
        WakelockPlusApi = i7 % 128;
        if (i7 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(StockPositionFragment stockPositionFragment, Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragment, "");
        FragmentStockPositionBinding fragmentStockPositionBinding = stockPositionFragment.ColorUtilsCompanion;
        FragmentStockPositionBinding fragmentStockPositionBinding2 = null;
        if (fragmentStockPositionBinding == null) {
            int i2 = IsEnabledMessageCompanion + 93;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStockPositionBinding = null;
        }
        AppCompatImageView appCompatImageView = fragmentStockPositionBinding.ColorUtilsCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        Intrinsics.checkNotNull(bool);
        KotlinExtensionsKt.IsEnabledMessageCompanion(appCompatImageView, bool.booleanValue());
        FragmentStockPositionBinding fragmentStockPositionBinding3 = stockPositionFragment.ColorUtilsCompanion;
        if (fragmentStockPositionBinding3 == null) {
            int i4 = WakelockPlusApi + 65;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 55 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            fragmentStockPositionBinding2 = fragmentStockPositionBinding3;
        }
        SomaDialog somaDialog = fragmentStockPositionBinding2.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaDialog, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion(somaDialog, bool.booleanValue());
        return Unit.INSTANCE;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        Object[] objArr = {ColorUtilsCompanion()};
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StockPositionFragmentViewModel.ColorUtilsCompanion(R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), -504029168, R.string.IsEnabledMessage(), objArr, R.string.IsEnabledMessage(), 504029191);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEvent.observe(viewLifecycleOwner, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StockPositionFragment.ColorUtils(this.IsEnabledMessage, (StockPositionState) obj);
                int i5 = FlutterError + 13;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        }));
        ColorUtilsCompanion().ToggleMessageCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockPositionFragment.IsEnabledMessage(this.ColorUtilsCompanion, (StockPositionFragmentViewFlipperState) obj);
                int i5 = ColorUtils + 17;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        ColorUtilsCompanion().WakelockPlusApiCompanioncodec2().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragment$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StockPositionFragment.ColorUtilsCompanion(this.ColorUtilsCompanion, (Boolean) obj);
                int i5 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        ColorUtilsCompanion().ColorUtils().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 31;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockPositionFragment.IsEnabledMessage(this.ColorUtilsCompanion, (StockContainerPositionState) obj);
                if (i4 != 0) {
                    int i5 = 60 / 0;
                }
                return unitIsEnabledMessage;
            }
        }));
        int i2 = WakelockPlusApi + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 95 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockPositionFragment stockPositionFragment = (StockPositionFragment) objArr[0];
        StockContainerPositionState stockContainerPositionState = (StockContainerPositionState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionFragment, "");
        if (stockContainerPositionState instanceof StockContainerPositionState.ShowTable) {
            stockPositionFragment.ColorUtilsCompanion((StockContainerPositionState.ShowTable) stockContainerPositionState);
        } else if (Intrinsics.areEqual(stockContainerPositionState, StockContainerPositionState.ShowGraph.INSTANCE)) {
            int i4 = WakelockPlusApi + 17;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                stockPositionFragment.IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            stockPositionFragment.IsEnabledMessageCompanion();
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockPositionFragment stockPositionFragment = (StockPositionFragment) objArr[0];
        StockPositionState stockPositionState = (StockPositionState) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        int i4 = i3 % 128;
        WakelockPlusApi = i4;
        int i5 = i3 % 2;
        if (stockPositionState instanceof StockPositionState.ShowOrderTable) {
            stockPositionFragment.startActivityForResult(new Intent(stockPositionFragment.getContext(), (Class<?>) StockPositionOrderTableActivity.class), 1);
            int i6 = WakelockPlusApi + 11;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 5 / 0;
            }
            return null;
        }
        if (stockPositionState instanceof StockPositionState.FilterOptionView) {
            LoadingSelectionView loadingSelectionViewColorUtils = stockPositionFragment.getLoadingSelectionView().ColorUtils(new StockPositionFragment$environmentState$1(stockPositionFragment.ColorUtilsCompanion()));
            FragmentManager childFragmentManager = stockPositionFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
            loadingSelectionViewColorUtils.show(childFragmentManager, stockPositionFragment.getString(br.com.xpinc.stock.management.R.string.ITrustedWebActivityCallbackDefault));
            return null;
        }
        if (stockPositionState instanceof StockPositionState.Disconnect) {
            FragmentStockPositionBinding fragmentStockPositionBinding = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding == null) {
                int i8 = i4 + 123;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding = null;
            }
            XPStatusView xPStatusView = fragmentStockPositionBinding.ToggleMessage;
            String string = stockPositionFragment.getString(br.com.xpinc.stock.management.R.string.ToggleMessageCompanion);
            Intrinsics.checkNotNullExpressionValue(string, "");
            xPStatusView.setStatusText(string);
            FragmentStockPositionBinding fragmentStockPositionBinding2 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding2 == null) {
                int i10 = WakelockPlusApi + 19;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i11 = 46 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                fragmentStockPositionBinding2 = null;
            }
            fragmentStockPositionBinding2.ToggleMessage.ColorUtils();
            return null;
        }
        if (stockPositionState instanceof StockPositionState.Connecting) {
            int i12 = i2 + 75;
            WakelockPlusApi = i12 % 128;
            int i13 = i12 % 2;
            FragmentStockPositionBinding fragmentStockPositionBinding3 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding3 == null) {
                int i14 = i2 + 49;
                WakelockPlusApi = i14 % 128;
                if (i14 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding3 = null;
            }
            XPStatusView xPStatusView2 = fragmentStockPositionBinding3.ToggleMessage;
            String string2 = stockPositionFragment.getString(br.com.xpinc.stock.management.R.string.IsEnabledMessageCompanion);
            String strFlutterError = ((StockPositionState.Connecting) stockPositionState).FlutterError();
            StringBuilder sb = new StringBuilder();
            sb.append(string2);
            sb.append(" ");
            sb.append(strFlutterError);
            xPStatusView2.setStatusText(sb.toString());
            FragmentStockPositionBinding fragmentStockPositionBinding4 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding4 = null;
            }
            fragmentStockPositionBinding4.ToggleMessage.ColorUtils();
            return null;
        }
        if (stockPositionState instanceof StockPositionState.Connected) {
            FragmentStockPositionBinding fragmentStockPositionBinding5 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding5 == null) {
                int i15 = i2 + 65;
                WakelockPlusApi = i15 % 128;
                if (i15 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding5 = null;
            }
            XPStatusView xPStatusView3 = fragmentStockPositionBinding5.ToggleMessage;
            String string3 = stockPositionFragment.getString(br.com.xpinc.stock.management.R.string.IsEnabledMessage);
            StockPositionState.Connected connected = (StockPositionState.Connected) stockPositionState;
            String strFlutterError2 = connected.FlutterError();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string3);
            sb2.append(" ");
            sb2.append(strFlutterError2);
            xPStatusView3.setStatusText(sb2.toString());
            FragmentStockPositionBinding fragmentStockPositionBinding6 = stockPositionFragment.ColorUtilsCompanion;
            if (fragmentStockPositionBinding6 == null) {
                int i16 = IsEnabledMessageCompanion + 97;
                WakelockPlusApi = i16 % 128;
                int i17 = i16 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentStockPositionBinding6 = null;
            }
            fragmentStockPositionBinding6.ToggleMessage.ColorUtils();
            if (connected.FlutterError().length() == 0) {
                int i18 = IsEnabledMessageCompanion + 89;
                int i19 = i18 % 128;
                WakelockPlusApi = i19;
                int i20 = i18 % 2;
                FragmentStockPositionBinding fragmentStockPositionBinding7 = stockPositionFragment.ColorUtilsCompanion;
                if (fragmentStockPositionBinding7 == null) {
                    int i21 = i19 + 15;
                    IsEnabledMessageCompanion = i21 % 128;
                    int i22 = i21 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentStockPositionBinding7 = null;
                }
                fragmentStockPositionBinding7.ToggleMessage.ColorUtils(1000L);
                return null;
            }
        } else {
            if (stockPositionState instanceof StockPositionState.ConnectionError) {
                Toast.makeText(stockPositionFragment.getContext(), ((StockPositionState.ConnectionError) stockPositionState).FlutterError(), 1).show();
                return null;
            }
            Reflection.getOrCreateKotlinClass(stockPositionFragment.getClass()).getSimpleName();
        }
        return null;
    }

    private final void ColorUtilsCompanion(StockContainerPositionState.ShowTable p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNull(childFragmentManager);
            int i3 = br.com.xpinc.stock.management.R.id.ToggleMessage;
            StockPositionTableFragment.Companion companion = StockPositionTableFragment.INSTANCE;
            FragmentManagerExtensionsKt.FlutterError(childFragmentManager, i3, StockPositionTableFragment.Companion.FlutterError(p0.IsEnabledMessageCompanion()), "TAG_TABLE", null, 81);
            return;
        }
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        Intrinsics.checkNotNull(childFragmentManager2);
        int i4 = br.com.xpinc.stock.management.R.id.ToggleMessage;
        StockPositionTableFragment.Companion companion2 = StockPositionTableFragment.INSTANCE;
        FragmentManagerExtensionsKt.FlutterError(childFragmentManager2, i4, StockPositionTableFragment.Companion.FlutterError(p0.IsEnabledMessageCompanion()), "TAG_TABLE", null, 24);
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNull(childFragmentManager);
        int i2 = br.com.xpinc.stock.management.R.id.ToggleMessage;
        StockPositionGraphFragment stockPositionGraphFragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("TAG_GRAPH");
        if (stockPositionGraphFragmentFindFragmentByTag == null) {
            int i3 = WakelockPlusApi + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            StockPositionGraphFragment.Companion companion = StockPositionGraphFragment.INSTANCE;
            stockPositionGraphFragmentFindFragmentByTag = StockPositionGraphFragment.Companion.ColorUtilsCompanion();
        }
        FragmentManagerExtensionsKt.FlutterError(childFragmentManager, i2, stockPositionGraphFragmentFindFragmentByTag, "TAG_GRAPH", null, 24);
        int i5 = WakelockPlusApi + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.onDestroy();
            this.IsEnabledMessage.ColorUtilsCompanion();
        } else {
            super.onDestroy();
            this.IsEnabledMessage.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void setLoadingSelectionView(LoadingSelectionView loadingSelectionView) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(loadingSelectionView, "");
        this.loadingSelectionView = loadingSelectionView;
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 97;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 59 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
        ColorUtilsCompanion(-1384471232, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{this}, PresentationObserver.Companion.IsEnabledMessageCompanion(), 1384471234, iIsEnabledMessageCompanion);
    }

    private static final Unit IsEnabledMessageCompanion(StockPositionFragment stockPositionFragment, StockContainerPositionState stockContainerPositionState) {
        return (Unit) ColorUtilsCompanion(2102878474, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{stockPositionFragment, stockContainerPositionState}, PresentationObserver.Companion.IsEnabledMessageCompanion(), -2102878474, PresentationObserver.Companion.IsEnabledMessageCompanion());
    }

    private final void ColorUtils(StockPositionState p0) {
        int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
        ColorUtilsCompanion(1781966732, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{this, p0}, PresentationObserver.Companion.IsEnabledMessageCompanion(), -1781966731, iIsEnabledMessageCompanion);
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionFragment stockPositionFragment, StockContainerPositionState stockContainerPositionState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = stockPositionFragment;
            objArr[1] = stockContainerPositionState;
            int iIsEnabledMessageCompanion = PresentationObserver.Companion.IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        objArr[0] = stockPositionFragment;
        objArr[1] = stockContainerPositionState;
        int iIsEnabledMessageCompanion2 = PresentationObserver.Companion.IsEnabledMessageCompanion();
        Unit unit = (Unit) ColorUtilsCompanion(2102878474, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), objArr, PresentationObserver.Companion.IsEnabledMessageCompanion(), -2102878474, iIsEnabledMessageCompanion2);
        int i3 = WakelockPlusApi + 79;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockPositionFragment stockPositionFragment, StockPositionFragmentViewFlipperState stockPositionFragmentViewFlipperState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stockPositionFragment, stockPositionFragmentViewFlipperState);
        int i4 = IsEnabledMessageCompanion + 25;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionFragment stockPositionFragment, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(stockPositionFragment, bool);
            throw null;
        }
        Unit unitFlutterError = FlutterError(stockPositionFragment, bool);
        int i3 = IsEnabledMessageCompanion + 87;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(StockPositionFragment stockPositionFragment, StockPositionState stockPositionState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(stockPositionFragment, stockPositionState);
        }
        FlutterError(stockPositionFragment, stockPositionState);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
