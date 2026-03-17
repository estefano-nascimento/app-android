package br.com.xpinc.stock.home.quickaccess.presentation.view;

import android.content.Context;
import android.content.Intent;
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
import br.com.xpinc.stock.home.quickaccess.R;
import br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessErrorBinding;
import br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding;
import br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessLoadingBinding;
import br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.QuickAccessViewModel;
import br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.ScreenState;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.view.StateComponent;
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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0013\u0010\u0017J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0015\u0010\u0019R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR\u001b\u0010\u0013\u001a\u00020\u001c8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020 8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/view/OnQuickAccessItemClicked;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;", "(Lbr/com/xpinc/stock/home/quickaccess/data/model/QuickAccess;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/home/quickaccess/databinding/QuickAccessFragmentBinding;", "Lbr/com/xpinc/stock/home/quickaccess/databinding/QuickAccessFragmentBinding;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/QuickAccessViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "ToggleMessageCompanion", "()Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/QuickAccessViewModel;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessAdapter;", "Lkotlin/Lazy;", "ColorUtils", "()Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessFragment extends BaseMvvmFragment implements OnQuickAccessItemClicked {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(QuickAccessFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/QuickAccessViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private QuickAccessFragmentBinding FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessFragment$$ExternalSyntheticLambda2
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            QuickAccessAdapter quickAccessAdapterFlutterError = QuickAccessFragment.FlutterError(this.ColorUtilsCompanion);
            int i4 = IsEnabledMessage + 65;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 74 / 0;
            }
            return quickAccessAdapterFlutterError;
        }
    });
    private final ActivityVMFragmentDelegate IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i4);
        int i11 = ~i4;
        int i12 = i11 | i;
        int i13 = ~(i6 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i + i4 + i5 + ((-573665793) * i3) + ((-1595597844) * i2);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i) + 959184896 + (1033409659 * i4) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i5) + (1316749312 * i3) + (833617920 * i2) + (497221632 * i18);
        int i20 = ((i * 2143800573) - 1595758) + (i4 * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i5 * 2143800411) + (i3 * 1405922725) + (i2 * (-1943733020)) + (i18 * 1827733504);
        int i21 = i19 + (i20 * i20 * (-911933440));
        if (i21 != 1) {
            return i21 != 2 ? FlutterError(objArr) : ColorUtils(objArr);
        }
        QuickAccessFragment quickAccessFragment = (QuickAccessFragment) objArr[0];
        int i22 = 2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessFragment, "");
        QuickAccessAdapter quickAccessAdapter = new QuickAccessAdapter(quickAccessFragment);
        int i23 = WakelockPlusApiCompanion + 5;
        IsEnabledMessage = i23 % 128;
        int i24 = i23 % 2;
        return quickAccessAdapter;
    }

    public QuickAccessFragment() {
        final QuickAccessFragment quickAccessFragment = this;
        this.IsEnabledMessageCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(QuickAccessViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 71;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = ColorUtils + 101;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 23 / 0;
                }
                return factoryIsEnabledMessageCompanion;
            }

            private ViewModelProvider.Factory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 93;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = quickAccessFragment.requireBaseActivity().getVmFactory();
                int i4 = ColorUtils + 19;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    static {
        int i = ToggleMessage + 75;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private QuickAccessViewModel ToggleMessageCompanion() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        QuickAccessFragment quickAccessFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            activityVMFragmentDelegate = this.IsEnabledMessageCompanion;
            quickAccessFragment = this;
            kProperty = ColorUtils[0];
        } else {
            activityVMFragmentDelegate = this.IsEnabledMessageCompanion;
            quickAccessFragment = this;
            kProperty = ColorUtils[0];
        }
        QuickAccessViewModel quickAccessViewModel = (QuickAccessViewModel) activityVMFragmentDelegate.IsEnabledMessage(quickAccessFragment, kProperty);
        int i3 = WakelockPlusApiCompanion + 87;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return quickAccessViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final QuickAccessAdapter ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (QuickAccessAdapter) this.ColorUtils.getValue();
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        QuickAccessFragmentBinding quickAccessFragmentBindingFlutterError = QuickAccessFragmentBinding.FlutterError(p0, p1);
        this.FlutterError = quickAccessFragmentBindingFlutterError;
        ConstraintLayout constraintLayoutColorUtils = quickAccessFragmentBindingFlutterError.ColorUtils();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
        ConstraintLayout constraintLayout = constraintLayoutColorUtils;
        int i4 = IsEnabledMessage + 83;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IsEnabledMessage(601140176, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -601140176, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
        IsEnabledMessageCompanion();
        QuickAccessFragmentBinding quickAccessFragmentBinding = this.FlutterError;
        if (quickAccessFragmentBinding != null && (somaTextView = quickAccessFragmentBinding.ColorUtils) != null) {
            somaTextView.setText(getString(R.string.IsEnabledMessageCompanion));
        }
        QuickAccessFragmentBinding quickAccessFragmentBinding2 = this.FlutterError;
        if (quickAccessFragmentBinding2 != null) {
            int i2 = WakelockPlusApiCompanion + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            RecyclerView recyclerView = quickAccessFragmentBinding2.ColorUtilsCompanion;
            if (recyclerView != null) {
                recyclerView.setAdapter(ColorUtils());
            }
        }
        int i4 = WakelockPlusApiCompanion + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.FlutterError = null;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        QuickAccessFragment quickAccessFragment = (QuickAccessFragment) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessFragment, "");
        quickAccessFragment.ToggleMessageCompanion().IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        QuickAccessErrorBinding quickAccessErrorBinding;
        final QuickAccessFragment quickAccessFragment = (QuickAccessFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            QuickAccessFragmentBinding quickAccessFragmentBinding = quickAccessFragment.FlutterError;
            throw null;
        }
        QuickAccessFragmentBinding quickAccessFragmentBinding2 = quickAccessFragment.FlutterError;
        if (quickAccessFragmentBinding2 != null && (quickAccessErrorBinding = quickAccessFragmentBinding2.IsEnabledMessage) != null) {
            int i3 = WakelockPlusApiCompanion + 121;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            CardView cardView = quickAccessErrorBinding.IsEnabledMessageCompanion;
            if (cardView != null) {
                cardView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessFragment$$ExternalSyntheticLambda0
                    private static int ColorUtilsCompanion = 1;
                    private static int IsEnabledMessageCompanion;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i5 = 2 % 2;
                        int i6 = ColorUtilsCompanion + 39;
                        IsEnabledMessageCompanion = i6 % 128;
                        Object obj = null;
                        if (i6 % 2 != 0) {
                            QuickAccessFragment.IsEnabledMessage(this.IsEnabledMessage, view);
                            throw null;
                        }
                        QuickAccessFragment.IsEnabledMessage(this.IsEnabledMessage, view);
                        int i7 = IsEnabledMessageCompanion + 79;
                        ColorUtilsCompanion = i7 % 128;
                        if (i7 % 2 != 0) {
                            return;
                        }
                        obj.hashCode();
                        throw null;
                    }
                });
            }
        }
        return null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ToggleMessageCompanion().IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), new QuickAccessFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = QuickAccessFragment.FlutterError(this.IsEnabledMessage, (ScreenState) obj);
                int i5 = ColorUtils + 51;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }));
        int i2 = IsEnabledMessage + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(QuickAccessFragment quickAccessFragment, ScreenState screenState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quickAccessFragment, "");
        if (Intrinsics.areEqual(screenState, ScreenState.Error.INSTANCE)) {
            quickAccessFragment.ColorUtilsCompanion();
            int i4 = WakelockPlusApiCompanion + 55;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else if (Intrinsics.areEqual(screenState, ScreenState.Loading.INSTANCE)) {
            int i6 = IsEnabledMessage + 3;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                quickAccessFragment.FlutterError();
                int i7 = 14 / 0;
            } else {
                quickAccessFragment.FlutterError();
            }
        } else {
            if (!(screenState instanceof ScreenState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            int i8 = WakelockPlusApiCompanion + 91;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            quickAccessFragment.IsEnabledMessageCompanion(((ScreenState.Success) screenState).ColorUtilsCompanion());
        }
        return Unit.INSTANCE;
    }

    private final void ColorUtilsCompanion() {
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        SomaTextView somaTextView;
        QuickAccessErrorBinding quickAccessErrorBinding;
        CardView cardView;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessFragmentBinding quickAccessFragmentBinding = this.FlutterError;
        if (quickAccessFragmentBinding != null && (quickAccessErrorBinding = quickAccessFragmentBinding.IsEnabledMessage) != null && (cardView = quickAccessErrorBinding.IsEnabledMessageCompanion) != null) {
            int i4 = IsEnabledMessage + 81;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                KotlinExtensionsKt.ColorUtilsCompanion(cardView);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            KotlinExtensionsKt.ColorUtilsCompanion(cardView);
        }
        if (quickAccessFragmentBinding != null && (somaTextView = quickAccessFragmentBinding.ColorUtils) != null) {
            KotlinExtensionsKt.ColorUtilsCompanion(somaTextView);
        }
        if (quickAccessFragmentBinding != null && (recyclerView = quickAccessFragmentBinding.ColorUtilsCompanion) != null) {
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) recyclerView);
        }
        if (quickAccessFragmentBinding != null) {
            int i5 = IsEnabledMessage + 67;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            QuickAccessLoadingBinding quickAccessLoadingBinding = quickAccessFragmentBinding.FlutterError;
            if (quickAccessLoadingBinding != null && (linearLayout = quickAccessLoadingBinding.ColorUtilsCompanion) != null) {
                KotlinExtensionsKt.IsEnabledMessageCompanion((View) linearLayout);
            }
        }
        ToggleMessageCompanion().ColorUtils();
    }

    private final void FlutterError() {
        QuickAccessLoadingBinding quickAccessLoadingBinding;
        QuickAccessErrorBinding quickAccessErrorBinding;
        CardView cardView;
        SomaTextView somaTextView;
        int i = 2 % 2;
        QuickAccessFragmentBinding quickAccessFragmentBinding = this.FlutterError;
        if (quickAccessFragmentBinding == null || (quickAccessLoadingBinding = quickAccessFragmentBinding.FlutterError) == null) {
            return;
        }
        LinearLayout linearLayout = quickAccessLoadingBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "");
        KotlinExtensionsKt.ColorUtilsCompanion(linearLayout);
        quickAccessLoadingBinding.ColorUtils.setCurrentState(StateComponent.State.WakelockPlusApi);
        quickAccessLoadingBinding.IsEnabledMessageCompanion.setCurrentState(StateComponent.State.WakelockPlusApi);
        QuickAccessFragmentBinding quickAccessFragmentBinding2 = this.FlutterError;
        if (quickAccessFragmentBinding2 != null && (somaTextView = quickAccessFragmentBinding2.ColorUtils) != null) {
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) somaTextView);
        }
        if (quickAccessFragmentBinding2 != null) {
            int i2 = WakelockPlusApiCompanion + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            RecyclerView recyclerView = quickAccessFragmentBinding2.ColorUtilsCompanion;
            if (recyclerView != null) {
                KotlinExtensionsKt.IsEnabledMessageCompanion((View) recyclerView);
            }
        }
        if (quickAccessFragmentBinding2 != null && (quickAccessErrorBinding = quickAccessFragmentBinding2.IsEnabledMessage) != null && (cardView = quickAccessErrorBinding.IsEnabledMessageCompanion) != null) {
            int i4 = WakelockPlusApiCompanion + 1;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) cardView);
        }
        ToggleMessageCompanion().FlutterError();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007f A[PHI: r0
      0x007f: PHI (r0v8 com.xpinc.soma.typography.SomaTextView) = (r0v7 com.xpinc.soma.typography.SomaTextView), (r0v9 com.xpinc.soma.typography.SomaTextView) binds: [B:39:0x007d, B:36:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a2 A[PHI: r0
      0x00a2: PHI (r0v2 com.xpinc.soma.typography.SomaTextView) = (r0v1 com.xpinc.soma.typography.SomaTextView), (r0v4 com.xpinc.soma.typography.SomaTextView) binds: [B:48:0x00a0, B:45:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(br.com.xpinc.stock.home.quickaccess.data.model.QuickAccess r12) {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessFragment.IsEnabledMessageCompanion(br.com.xpinc.stock.home.quickaccess.data.model.QuickAccess):void");
    }

    @Override // br.com.xpinc.stock.home.quickaccess.presentation.view.OnQuickAccessItemClicked
    public final void FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ToggleMessageCompanion().ColorUtilsCompanion(p1);
            Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
            int i3 = 99 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ToggleMessageCompanion().ColorUtilsCompanion(p1);
            Intent intentColorUtils2 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils2, contextRequireContext2);
        }
        int i4 = IsEnabledMessage + 83;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessFragment;", "ColorUtils", "()Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static QuickAccessFragment ColorUtils() {
            int i = 2 % 2;
            QuickAccessFragment quickAccessFragment = new QuickAccessFragment();
            int i2 = ColorUtils + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return quickAccessFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final void ColorUtilsCompanion(QuickAccessFragment quickAccessFragment) {
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessage(2029291217, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{quickAccessFragment}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -2029291215, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
    }

    private final void IsEnabledMessage() {
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        IsEnabledMessage(601140176, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{this}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -601140176, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessageCompanion(QuickAccessFragment quickAccessFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
                IsEnabledMessage(2029291217, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{quickAccessFragment}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -2029291215, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iIsEnabledMessage2 = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
            IsEnabledMessage(2029291217, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{quickAccessFragment}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -2029291215, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage2);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 71;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 80 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final QuickAccessAdapter IsEnabledMessageCompanion(QuickAccessFragment quickAccessFragment) {
        Object[] objArr = {quickAccessFragment};
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        return (QuickAccessAdapter) IsEnabledMessage(856509869, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -856509868, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ QuickAccessAdapter FlutterError(QuickAccessFragment quickAccessFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage();
        QuickAccessAdapter quickAccessAdapter = (QuickAccessAdapter) IsEnabledMessage(856509869, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{quickAccessFragment}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -856509868, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
        int i4 = IsEnabledMessage + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return quickAccessAdapter;
    }

    public static /* synthetic */ Unit FlutterError(QuickAccessFragment quickAccessFragment, ScreenState screenState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(quickAccessFragment, screenState);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(quickAccessFragment, screenState);
        int i3 = WakelockPlusApiCompanion + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessage(QuickAccessFragment quickAccessFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(quickAccessFragment, view);
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
    }
}
