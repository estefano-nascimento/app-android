package br.com.xpinc.stock.home.footerlinks.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.home.footerlinks.R;
import br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding;
import br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksFragmentBinding;
import br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.FooterLinksViewModel;
import br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.ScreenState;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.dynatrace.android.callback.Callback;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001aJ\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0012\u0010\u001cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u001b\u0010\u0013\u001a\u00020\u001f8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010\u0017\u001a\u00020#8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b\u0017\u0010%"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/view/OnFooterLinksItemClicked;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "FlutterError", "IsEnabledMessageCompanion", "IsEnabledMessage", "WakelockPlusApi", "Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinks;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinks;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "Lbr/com/xpinc/stock/home/footerlinks/databinding/FooterLinksFragmentBinding;", "Lbr/com/xpinc/stock/home/footerlinks/databinding/FooterLinksFragmentBinding;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "ColorUtils", "()Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FooterLinksFragment extends BaseMvvmFragment implements OnFooterLinksItemClicked {
    private static int ColorUtils = 0;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(FooterLinksFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment$$ExternalSyntheticLambda3
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FooterLinksFragment footerLinksFragment = this.FlutterError;
            if (i3 != 0) {
                return FooterLinksFragment.IsEnabledMessage(footerLinksFragment);
            }
            FooterLinksFragment.IsEnabledMessage(footerLinksFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FooterLinksFragmentBinding FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = (~(i7 | i6)) | i2;
        int i9 = (~(i7 | (~i6))) | (~((~i2) | i7)) | (~(i2 | i4 | i6));
        int i10 = ~(i6 | i2);
        int i11 = i2 + i4 + i + ((-813770285) * i5) + (135932771 * i3);
        int i12 = i11 * i11;
        int i13 = (526900465 * i2) + 74317824 + ((-1745228167) * i4) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i) + (1331953664 * i5) + ((-366739456) * i3) + ((-1308753920) * i12);
        int i14 = (i2 * 1149714451) + 247108311 + (i4 * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i * 1149713731) + (i5 * 1918847289) + (i3 * (-2006650391)) + (i12 * 460980224);
        int i15 = i13 + (i14 * i14 * (-1418592256));
        return i15 != 1 ? i15 != 2 ? i15 != 3 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    public FooterLinksFragment() {
        final FooterLinksFragment footerLinksFragment = this;
        this.IsEnabledMessageCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(FooterLinksViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 25;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = IsEnabledMessageCompanion + 53;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return factoryColorUtilsCompanion;
            }

            private ViewModelProvider.Factory ColorUtilsCompanion() {
                DaggerViewModelFactory vmFactory;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 87;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    vmFactory = footerLinksFragment.requireBaseActivity().getVmFactory();
                    int i3 = 73 / 0;
                } else {
                    vmFactory = footerLinksFragment.requireBaseActivity().getVmFactory();
                }
                int i4 = IsEnabledMessageCompanion + 113;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        int i = ToggleMessageCompanion + 39;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 32 / 0;
        }
    }

    private final FooterLinksViewModel ColorUtils() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        FooterLinksFragment footerLinksFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = this.IsEnabledMessageCompanion;
            footerLinksFragment = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            activityVMFragmentDelegate = this.IsEnabledMessageCompanion;
            footerLinksFragment = this;
            kProperty = ColorUtilsCompanion[0];
        }
        return (FooterLinksViewModel) activityVMFragmentDelegate.IsEnabledMessage(footerLinksFragment, kProperty);
    }

    private final FooterLinksAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksAdapter footerLinksAdapter = (FooterLinksAdapter) this.ColorUtilsCompanion.getValue();
        int i4 = ToggleMessage + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return footerLinksAdapter;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FooterLinksFragment footerLinksFragment = (FooterLinksFragment) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(footerLinksFragment, "");
        FooterLinksAdapter footerLinksAdapter = new FooterLinksAdapter(footerLinksFragment);
        int i2 = ToggleMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 0;
        }
        return footerLinksAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            FooterLinksFragmentBinding footerLinksFragmentBindingIsEnabledMessageCompanion = FooterLinksFragmentBinding.IsEnabledMessageCompanion(p0, p1);
            this.FlutterError = footerLinksFragmentBindingIsEnabledMessageCompanion;
            ConstraintLayout constraintLayoutColorUtils = footerLinksFragmentBindingIsEnabledMessageCompanion.ColorUtils();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
            return constraintLayoutColorUtils;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FooterLinksFragmentBinding footerLinksFragmentBindingIsEnabledMessageCompanion2 = FooterLinksFragmentBinding.IsEnabledMessageCompanion(p0, p1);
        this.FlutterError = footerLinksFragmentBindingIsEnabledMessageCompanion2;
        Intrinsics.checkNotNullExpressionValue(footerLinksFragmentBindingIsEnabledMessageCompanion2.ColorUtils(), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = ToggleMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtilsCompanion(new Object[]{this}, BinarySearchSeeker.ColorUtils(), -1291771633, BinarySearchSeeker.ColorUtils(), 1291771633, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
        IsEnabledMessageCompanion();
        FooterLinksFragmentBinding footerLinksFragmentBinding = this.FlutterError;
        if (footerLinksFragmentBinding != null && (somaTextView = footerLinksFragmentBinding.IsEnabledMessageCompanion) != null) {
            int i4 = ToggleMessage + 111;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                somaTextView.setText(getString(R.string.FlutterError));
                int i5 = 84 / 0;
            } else {
                somaTextView.setText(getString(R.string.FlutterError));
            }
        }
        FooterLinksFragmentBinding footerLinksFragmentBinding2 = this.FlutterError;
        if (footerLinksFragmentBinding2 != null) {
            int i6 = ToggleMessage + 77;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            RecyclerView recyclerView = footerLinksFragmentBinding2.FlutterError;
            if (recyclerView != null) {
                recyclerView.setAdapter(ColorUtilsCompanion());
                int i8 = ColorUtils + 79;
                ToggleMessage = i8 % 128;
                int i9 = i8 % 2;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        this.FlutterError = null;
        int i4 = ColorUtils + 37;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(FooterLinksFragment footerLinksFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(footerLinksFragment, "");
        footerLinksFragment.ColorUtils().IsEnabledMessage();
        int i4 = ColorUtils + 37;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FooterLinksErrorBinding footerLinksErrorBinding;
        final FooterLinksFragment footerLinksFragment = (FooterLinksFragment) objArr[0];
        int i = 2 % 2;
        FooterLinksFragmentBinding footerLinksFragmentBinding = footerLinksFragment.FlutterError;
        if (footerLinksFragmentBinding == null || (footerLinksErrorBinding = footerLinksFragmentBinding.ColorUtilsCompanion) == null) {
            return null;
        }
        int i2 = ToggleMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CardView cardView = footerLinksErrorBinding.FlutterError;
        if (i3 != 0) {
            int i4 = 66 / 0;
            if (cardView == null) {
                return null;
            }
        } else if (cardView == null) {
            return null;
        }
        cardView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 115;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                FooterLinksFragment.ColorUtilsCompanion(this.IsEnabledMessage, view);
                if (i7 == 0) {
                    throw null;
                }
            }
        });
        int i5 = ToggleMessage + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(FooterLinksFragment footerLinksFragment, ScreenState screenState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(footerLinksFragment, "");
            Intrinsics.areEqual(screenState, ScreenState.Error.INSTANCE);
            throw null;
        }
        Intrinsics.checkNotNullParameter(footerLinksFragment, "");
        if (Intrinsics.areEqual(screenState, ScreenState.Error.INSTANCE)) {
            int i3 = ColorUtils + 107;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            ColorUtilsCompanion(new Object[]{footerLinksFragment}, BinarySearchSeeker.ColorUtils(), -2020767841, BinarySearchSeeker.ColorUtils(), 2020767842, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
        } else if (!(!Intrinsics.areEqual(screenState, ScreenState.Loading.INSTANCE))) {
            int i5 = ToggleMessage + 53;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            footerLinksFragment.WakelockPlusApi();
            int i7 = ColorUtils + 97;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            if (!(screenState instanceof ScreenState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            int i9 = ToggleMessage + 105;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            footerLinksFragment.ColorUtilsCompanion(((ScreenState.Success) screenState).ColorUtils());
        }
        Unit unit = Unit.INSTANCE;
        int i11 = ToggleMessage + 105;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return unit;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ColorUtils().FlutterError().observe(getViewLifecycleOwner(), new FooterLinksFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 25;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FooterLinksFragment footerLinksFragment = this.ColorUtils;
                ScreenState screenState = (ScreenState) obj;
                if (i4 == 0) {
                    return FooterLinksFragment.FlutterError(footerLinksFragment, screenState);
                }
                Unit unitFlutterError = FooterLinksFragment.FlutterError(footerLinksFragment, screenState);
                int i5 = 21 / 0;
                return unitFlutterError;
            }
        }));
        ColorUtils().ColorUtilsCompanion().observe(getViewLifecycleOwner(), new FooterLinksFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = FooterLinksFragment.IsEnabledMessage(this.IsEnabledMessage, (Uri) obj);
                int i5 = IsEnabledMessageCompanion + 67;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        int i2 = ColorUtils + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(FooterLinksFragment footerLinksFragment, Uri uri) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(footerLinksFragment, "");
        Intrinsics.checkNotNull(uri);
        footerLinksFragment.FlutterError(uri);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 121;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FooterLinksFragment footerLinksFragment = (FooterLinksFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksFragmentBinding footerLinksFragmentBinding = footerLinksFragment.FlutterError;
        if (footerLinksFragmentBinding == null) {
            return null;
        }
        CardView cardView = footerLinksFragmentBinding.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        KotlinExtensionsKt.ColorUtilsCompanion(cardView);
        SomaTextView somaTextView = footerLinksFragmentBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        KotlinExtensionsKt.ColorUtilsCompanion(somaTextView);
        RecyclerView recyclerView = footerLinksFragmentBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) recyclerView);
        LinearLayout linearLayout = footerLinksFragmentBinding.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) linearLayout);
        int i4 = ColorUtils + 121;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        FooterLinksFragmentBinding footerLinksFragmentBinding = this.FlutterError;
        if (footerLinksFragmentBinding == null) {
            int i5 = i3 + 43;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        LinearLayout linearLayout = footerLinksFragmentBinding.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        KotlinExtensionsKt.ColorUtilsCompanion(linearLayout);
        SomaTextView somaTextView = footerLinksFragmentBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) somaTextView);
        RecyclerView recyclerView = footerLinksFragmentBinding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) recyclerView);
        CardView cardView = footerLinksFragmentBinding.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(cardView, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) cardView);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if ((r2 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r5 = 67 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r2 = r1.FlutterError;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r2);
        r2 = r1.IsEnabledMessageCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r2);
        r2 = r1.ColorUtils.FlutterError;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion((android.view.View) r2);
        r2 = r1.ColorUtilsCompanion.FlutterError;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "");
        br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion((android.view.View) r2);
        r1.IsEnabledMessageCompanion.setText(r5.getTitle());
        ColorUtilsCompanion().ColorUtilsCompanion(r5.getItems());
        r5 = br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment.ColorUtils + 19;
        br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment.ToggleMessage = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0076, code lost:
    
        if ((r5 % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0078, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2 = r2 + 17;
        br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment.ColorUtils = r2 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(br.com.xpinc.stock.home.footerlinks.data.model.FooterLinks r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment.ColorUtils
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksFragmentBinding r1 = r4.FlutterError
            r3 = 23
            int r3 = r3 / 0
            if (r1 != 0) goto L29
            goto L1b
        L17:
            br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksFragmentBinding r1 = r4.FlutterError
            if (r1 != 0) goto L29
        L1b:
            int r2 = r2 + 17
            int r5 = r2 % 128
            br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment.ColorUtils = r5
            int r2 = r2 % r0
            if (r2 == 0) goto L28
            r5 = 67
            int r5 = r5 / 0
        L28:
            return
        L29:
            androidx.recyclerview.widget.RecyclerView r2 = r1.FlutterError
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.view.View r2 = (android.view.View) r2
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r2)
            com.xpinc.soma.typography.SomaTextView r2 = r1.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.view.View r2 = (android.view.View) r2
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r2)
            br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksLoadingBinding r2 = r1.ColorUtils
            android.widget.LinearLayout r2 = r2.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.view.View r2 = (android.view.View) r2
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r2)
            br.com.xpinc.stock.home.footerlinks.databinding.FooterLinksErrorBinding r2 = r1.ColorUtilsCompanion
            androidx.cardview.widget.CardView r2 = r2.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.view.View r2 = (android.view.View) r2
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r2)
            com.xpinc.soma.typography.SomaTextView r1 = r1.IsEnabledMessageCompanion
            java.lang.String r2 = r5.getTitle()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r1.setText(r2)
            br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksAdapter r1 = r4.ColorUtilsCompanion()
            java.util.List r5 = r5.getItems()
            r1.ColorUtilsCompanion(r5)
            int r5 = br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment.ColorUtils
            int r5 = r5 + 19
            int r1 = r5 % 128
            br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment.ToggleMessage = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L79
            return
        L79:
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment.ColorUtilsCompanion(br.com.xpinc.stock.home.footerlinks.data.model.FooterLinks):void");
    }

    @Override // br.com.xpinc.stock.home.footerlinks.presentation.view.OnFooterLinksItemClicked
    public final void ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ColorUtils().IsEnabledMessage(p1);
            ColorUtils().ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ColorUtils().IsEnabledMessage(p1);
        ColorUtils().ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
        int i3 = 96 / 0;
    }

    private final void FlutterError(Uri p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(p0);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        int i4 = ToggleMessage + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksFragment;", "FlutterError", "()Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static FooterLinksFragment FlutterError() {
            int i = 2 % 2;
            FooterLinksFragment footerLinksFragment = new FooterLinksFragment();
            int i2 = ColorUtils + 23;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 90 / 0;
            }
            return footerLinksFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FooterLinksFragment footerLinksFragment = (FooterLinksFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(footerLinksFragment);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 101;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 78 / 0;
            }
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void IsEnabledMessage() {
        ColorUtilsCompanion(new Object[]{this}, BinarySearchSeeker.ColorUtils(), -2020767841, BinarySearchSeeker.ColorUtils(), 2020767842, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
    }

    private final void FlutterError() {
        ColorUtilsCompanion(new Object[]{this}, BinarySearchSeeker.ColorUtils(), -1291771633, BinarySearchSeeker.ColorUtils(), 1291771633, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
    }

    private static final FooterLinksAdapter FlutterError(FooterLinksFragment footerLinksFragment) {
        return (FooterLinksAdapter) ColorUtilsCompanion(new Object[]{footerLinksFragment}, BinarySearchSeeker.ColorUtils(), -2108331719, BinarySearchSeeker.ColorUtils(), 2108331722, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
    }

    public static /* synthetic */ FooterLinksAdapter IsEnabledMessage(FooterLinksFragment footerLinksFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return (FooterLinksAdapter) ColorUtilsCompanion(new Object[]{footerLinksFragment}, BinarySearchSeeker.ColorUtils(), -2108331719, BinarySearchSeeker.ColorUtils(), 2108331722, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(FooterLinksFragment footerLinksFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(new Object[]{footerLinksFragment, view}, BinarySearchSeeker.ColorUtils(), 339452175, BinarySearchSeeker.ColorUtils(), -339452173, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils());
        int i4 = ColorUtils + 21;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(FooterLinksFragment footerLinksFragment, ScreenState screenState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(footerLinksFragment, screenState);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(footerLinksFragment, screenState);
        int i3 = ToggleMessage + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FooterLinksFragment footerLinksFragment, Uri uri) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(footerLinksFragment, uri);
        }
        ColorUtils(footerLinksFragment, uri);
        throw null;
    }
}
