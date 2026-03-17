package br.com.xpinc.stock.commonsui.booking.presentation.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.stock.commonsui.booking.databinding.StockBookingFragmentBinding;
import br.com.xpinc.stock.commonsui.booking.presentation.model.StockBookingState;
import br.com.xpinc.stock.commonsui.booking.presentation.view.adapter.StockBookingAdapter;
import br.com.xpinc.stock.commonsui.booking.presentation.viewmodel.StockBookingViewModel;
import br.com.xpinc.stock.shared.R;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0003R\u001b\u0010\u0011\u001a\u00020\u00108CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001b\u0010\u000f\u001a\u00020\u00188CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/view/StockBookingFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/commonsui/booking/presentation/viewmodel/StockBookingViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "ColorUtils", "()Lbr/com/xpinc/stock/commonsui/booking/presentation/viewmodel/StockBookingViewModel;", "Lbr/com/xpinc/stock/commonsui/booking/databinding/StockBookingFragmentBinding;", "Lbr/com/xpinc/stock/commonsui/booking/databinding/StockBookingFragmentBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/commonsui/booking/presentation/view/adapter/StockBookingAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/commonsui/booking/presentation/view/adapter/StockBookingAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockBookingFragment extends BaseMvvmFragment {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private StockBookingFragmentBinding IsEnabledMessage;
    private final FragmentViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 73;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Object[] objArr = {this.IsEnabledMessageCompanion};
                return (StockBookingAdapter) StockBookingFragment.IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 269062317, objArr, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -269062316);
            }
            Object[] objArr2 = {this.IsEnabledMessageCompanion};
            int i3 = 12 / 0;
            return (StockBookingAdapter) StockBookingFragment.IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 269062317, objArr2, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -269062316);
        }
    });
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(StockBookingFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/commonsui/booking/presentation/viewmodel/StockBookingViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public StockBookingFragment() {
        final StockBookingFragment stockBookingFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StockBookingViewModel.class), stockBookingFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment$special$$inlined$appViewModel$1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = FlutterError + 41;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stockBookingFragment.getFactory();
                int i4 = IsEnabledMessage + 9;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 115;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = IsEnabledMessage + 29;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    public static final /* synthetic */ StockBookingViewModel ColorUtils(StockBookingFragment stockBookingFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockBookingViewModel stockBookingViewModelColorUtils = stockBookingFragment.ColorUtils();
        if (i3 != 0) {
            int i4 = 4 / 0;
        }
        return stockBookingViewModelColorUtils;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/presentation/view/StockBookingFragment$Companion;", "", "<init>", "()V", "STOCK_QUOTE_NAME", "", "STOCK_BOOKING_THEME", "newInstance", "Lbr/com/xpinc/stock/commonsui/booking/presentation/view/StockBookingFragment;", "theme", "", "quoteName", "booking_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static /* synthetic */ StockBookingFragment IsEnabledMessage(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockBookingFragment stockBookingFragmentFlutterError = FlutterError(R.style.ColorUtilsCompanion, str);
            int i4 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return stockBookingFragmentFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static StockBookingFragment FlutterError(int i, String str) {
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            StockBookingFragment stockBookingFragment = new StockBookingFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("stock_booking_theme", i);
            bundle.putString("stock_quote", str);
            stockBookingFragment.setArguments(bundle);
            int i3 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 54 / 0;
            }
            return stockBookingFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 47;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    private final StockBookingViewModel ColorUtils() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StockBookingFragment stockBookingFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.FlutterError;
            stockBookingFragment = this;
            kProperty = IsEnabledMessage[0];
        } else {
            fragmentViewModelDelegate = this.FlutterError;
            stockBookingFragment = this;
            kProperty = IsEnabledMessage[0];
        }
        StockBookingViewModel stockBookingViewModel = (StockBookingViewModel) fragmentViewModelDelegate.FlutterError(stockBookingFragment, kProperty);
        int i3 = ColorUtils + 43;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 27 / 0;
        }
        return stockBookingViewModel;
    }

    private final StockBookingAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockBookingAdapter stockBookingAdapter = (StockBookingAdapter) this.ColorUtilsCompanion.getValue();
        int i4 = ColorUtils + 63;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockBookingAdapter;
        }
        throw null;
    }

    private static final StockBookingAdapter IsEnabledMessage(StockBookingFragment stockBookingFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockBookingFragment, "");
        StockBookingAdapter stockBookingAdapter = new StockBookingAdapter(stockBookingFragment.ColorUtils().ToggleMessage());
        int i2 = ColorUtils + 41;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 25 / 0;
        }
        return stockBookingAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockBookingFragmentBinding stockBookingFragmentBindingFlutterError = StockBookingFragmentBinding.FlutterError(p0.cloneInContext(new ContextThemeWrapper(getActivity(), ColorUtils().ColorUtils())), p1);
        this.IsEnabledMessage = stockBookingFragmentBindingFlutterError;
        StockBookingFragmentBinding stockBookingFragmentBinding = null;
        if (stockBookingFragmentBindingFlutterError == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ColorUtils + 125;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            stockBookingFragmentBindingFlutterError = null;
        }
        stockBookingFragmentBindingFlutterError.setLifecycleOwner(this);
        getLifecycle().addObserver(ColorUtils());
        StockBookingFragmentBinding stockBookingFragmentBinding2 = this.IsEnabledMessage;
        if (stockBookingFragmentBinding2 == null) {
            int i4 = ToggleMessageCompanion + 17;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockBookingFragmentBinding2 = null;
        }
        stockBookingFragmentBinding2.ColorUtils.setAdapter(IsEnabledMessage());
        ColorUtilsCompanion();
        IsEnabledMessageCompanion();
        StockBookingFragmentBinding stockBookingFragmentBinding3 = this.IsEnabledMessage;
        if (stockBookingFragmentBinding3 == null) {
            int i6 = ColorUtils + 103;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            stockBookingFragmentBinding3 = null;
        }
        RecyclerView.ItemAnimator itemAnimator = stockBookingFragmentBinding3.ColorUtils.getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        StockBookingFragmentBinding stockBookingFragmentBinding4 = this.IsEnabledMessage;
        if (stockBookingFragmentBinding4 == null) {
            int i8 = ColorUtils + 45;
            ToggleMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i9 == 0) {
                stockBookingFragmentBinding.hashCode();
                throw null;
            }
        } else {
            stockBookingFragmentBinding = stockBookingFragmentBinding4;
        }
        return stockBookingFragmentBinding.getRoot();
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ToggleMessageCompanion = i2 % 128;
        StockBookingFragmentBinding stockBookingFragmentBinding = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        StockBookingFragmentBinding stockBookingFragmentBinding2 = this.IsEnabledMessage;
        if (stockBookingFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ToggleMessageCompanion + 95;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        } else {
            stockBookingFragmentBinding = stockBookingFragmentBinding2;
        }
        stockBookingFragmentBinding.ColorUtils.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment$setupView$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView p0, int p1) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 35;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                super.onScrollStateChanged(p0, p1);
                if (p1 == 0) {
                    StockBookingFragment.ColorUtils(this.IsEnabledMessageCompanion).IsEnabledMessage();
                    return;
                }
                StockBookingFragment.ColorUtils(this.IsEnabledMessageCompanion).IsEnabledMessageCompanion();
                int i8 = ColorUtils + 107;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
        });
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        ColorUtils().FlutterError().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtils, (StockBookingState) obj};
                Unit unit = (Unit) StockBookingFragment.IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1669025100, objArr, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1669025100);
                int i5 = IsEnabledMessageCompanion + 63;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = ColorUtils + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment r5, br.com.xpinc.stock.commonsui.booking.presentation.model.StockBookingState r6) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment.ColorUtilsCompanion(br.com.xpinc.stock.commonsui.booking.presentation.view.StockBookingFragment, br.com.xpinc.stock.commonsui.booking.presentation.model.StockBookingState):kotlin.Unit");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = (~(i7 | i2)) | i6;
        int i9 = (~(i7 | (~i2))) | (~((~i6) | i7)) | (~(i6 | i4 | i2));
        int i10 = ~(i2 | i6);
        int i11 = i6 + i4 + i + ((-813770285) * i5) + (135932771 * i3);
        int i12 = i11 * i11;
        int i13 = (526900465 * i6) + 74317824 + ((-1745228167) * i4) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i) + (1331953664 * i5) + ((-366739456) * i3) + ((-1308753920) * i12);
        int i14 = (i6 * 1149714451) + 247108311 + (i4 * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i * 1149713731) + (i5 * 1918847289) + (i3 * (-2006650391)) + (i12 * 460980224);
        if (i13 + (i14 * i14 * (-1418592256)) != 1) {
            StockBookingFragment stockBookingFragment = (StockBookingFragment) objArr[0];
            StockBookingState stockBookingState = (StockBookingState) objArr[1];
            int i15 = 2 % 2;
            int i16 = ToggleMessageCompanion + 71;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockBookingFragment, stockBookingState);
            int i18 = ToggleMessageCompanion + 5;
            ColorUtils = i18 % 128;
            int i19 = i18 % 2;
            return unitColorUtilsCompanion;
        }
        StockBookingFragment stockBookingFragment2 = (StockBookingFragment) objArr[0];
        int i20 = 2 % 2;
        int i21 = ToggleMessageCompanion + 21;
        ColorUtils = i21 % 128;
        int i22 = i21 % 2;
        StockBookingAdapter stockBookingAdapterIsEnabledMessage = IsEnabledMessage(stockBookingFragment2);
        int i23 = ColorUtils + 89;
        ToggleMessageCompanion = i23 % 128;
        int i24 = i23 % 2;
        return stockBookingAdapterIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockBookingFragment stockBookingFragment, StockBookingState stockBookingState) {
        Object[] objArr = {stockBookingFragment, stockBookingState};
        return (Unit) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1669025100, objArr, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1669025100);
    }

    public static /* synthetic */ StockBookingAdapter IsEnabledMessageCompanion(StockBookingFragment stockBookingFragment) {
        Object[] objArr = {stockBookingFragment};
        return (StockBookingAdapter) IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 269062317, objArr, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -269062316);
    }
}
