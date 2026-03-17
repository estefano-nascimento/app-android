package br.com.xpinc.stock.services.list.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.services.databinding.NewServicesTabFragmentBinding;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem;
import br.com.xpinc.stock.services.list.presentation.view.landingPage.NewServicesTabLandingPageActivity;
import br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModel;
import br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModelState;
import br.com.xpinc.stock.services.list.presentation.viewmodel.Services;
import br.com.xpinc.stock.services.list.presentation.viewmodel.ServicesStatus;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.infoview.SomaInfoView;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0002¢\u0006\u0004\b\u0010\u0010\u0016J'\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0012\u0010\u0018J/\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010\u001f\u001a\u00020!8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b\u001c\u0010#R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u001b\u0010\u0012\u001a\u00020'8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b\u001f\u0010)R\u001b\u0010\u0010\u001a\u00020'8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b\u0012\u0010)"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onResume", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/view/StateComponent$State;", "ColorUtilsCompanion", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/soma/feedbackmessage/SomaXpFeedbackMessageView$State;)V", "", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;", "p3", "IsEnabledMessage", "(ILjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;)V", "(Ljava/lang/String;)V", "ColorUtils", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModel;", "Lbr/com/xpinc/stock/services/databinding/NewServicesTabFragmentBinding;", "Lbr/com/xpinc/stock/services/databinding/NewServicesTabFragmentBinding;", "FlutterError", "Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabFragment extends BaseMvvmFragment implements NewServicesTabListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(NewServicesTabFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/services/list/presentation/viewmodel/NewServicesTabViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabFragment$$ExternalSyntheticLambda1
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            NewServicesTabAdapter newServicesTabAdapterFlutterError = NewServicesTabFragment.FlutterError(this.ColorUtilsCompanion);
            if (i3 == 0) {
                int i4 = 96 / 0;
            }
            return newServicesTabAdapterFlutterError;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabFragment$$ExternalSyntheticLambda2
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            NewServicesTabAdapter newServicesTabAdapterIsEnabledMessageCompanion;
            int i = 2 % 2;
            int i2 = FlutterError + 3;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                newServicesTabAdapterIsEnabledMessageCompanion = NewServicesTabFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                int i3 = 71 / 0;
            } else {
                newServicesTabAdapterIsEnabledMessageCompanion = NewServicesTabFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
            }
            int i4 = ColorUtils + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return newServicesTabAdapterIsEnabledMessageCompanion;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private NewServicesTabFragmentBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i);
        int i9 = (~(i7 | i2)) | i8;
        int i10 = ~i;
        int i11 = ~i2;
        int i12 = i9 | (~(i10 | i11 | i4));
        int i13 = ~(i7 | i10 | i11);
        int i14 = i10 | i4;
        int i15 = (~(i2 | i14)) | i13;
        int i16 = (~i14) | i8;
        int i17 = i4 + i + i6 + ((-327997910) * i5) + ((-604038433) * i3);
        int i18 = i17 * i17;
        int i19 = ((i4 * 234895570) - 128974848) + (234895570 * i) + (i12 * 695176798) + (695176798 * i15) + ((-347588399) * i16) + (582483968 * i6) + (36700160 * i5) + ((-297271296) * i3) + (1302134784 * i18);
        int i20 = (i4 * (-238133666)) + 182491156 + (i * (-238133666)) + (i12 * (-1294)) + (i15 * (-1294)) + (i16 * 647) + (i6 * (-238134313)) + (i5 * (-1022231738)) + (i3 * 4118089) + (i18 * (-35979264));
        int i21 = i19 + (i20 * i20 * 1404239872);
        return i21 != 1 ? i21 != 2 ? i21 != 3 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
    }

    public NewServicesTabFragment() {
        final NewServicesTabFragment newServicesTabFragment = this;
        this.ColorUtils = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(NewServicesTabViewModel.class), newServicesTabFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 67;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = newServicesTabFragment.getFactory();
                int i4 = ColorUtils + 89;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return factory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 9;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                if (i3 == 0) {
                    int i4 = 78 / 0;
                }
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/list/presentation/view/NewServicesTabFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessageCompanion + 65;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private NewServicesTabViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabViewModel newServicesTabViewModel = (NewServicesTabViewModel) this.ColorUtils.FlutterError(this, ColorUtils[0]);
        int i4 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return newServicesTabViewModel;
    }

    private final NewServicesTabAdapter ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabAdapter newServicesTabAdapter = (NewServicesTabAdapter) this.ColorUtilsCompanion.getValue();
        int i4 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return newServicesTabAdapter;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        NewServicesTabFragment newServicesTabFragment = (NewServicesTabFragment) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabFragment, "");
        NewServicesTabAdapter newServicesTabAdapter = new NewServicesTabAdapter(newServicesTabFragment);
        int i2 = WakelockPlusApi + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return newServicesTabAdapter;
    }

    private final NewServicesTabAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        NewServicesTabAdapter newServicesTabAdapter = (NewServicesTabAdapter) this.IsEnabledMessageCompanion.getValue();
        int i3 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return newServicesTabAdapter;
    }

    private static final NewServicesTabAdapter IsEnabledMessage(NewServicesTabFragment newServicesTabFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabFragment, "");
        NewServicesTabAdapter newServicesTabAdapter = new NewServicesTabAdapter(newServicesTabFragment);
        int i2 = WakelockPlusApi + 75;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 18 / 0;
        }
        return newServicesTabAdapter;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        NewServicesTabFragmentBinding newServicesTabFragmentBinding;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        NewServicesTabFragmentBinding newServicesTabFragmentBindingColorUtils = NewServicesTabFragmentBinding.ColorUtils(p0, p1);
        this.FlutterError = newServicesTabFragmentBindingColorUtils;
        NewServicesTabFragmentBinding newServicesTabFragmentBinding2 = null;
        if (newServicesTabFragmentBindingColorUtils == null) {
            int i2 = WakelockPlusApi + 47;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesTabFragmentBinding = null;
        } else {
            int i4 = WakelockPlusApiCompanion + 111;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            newServicesTabFragmentBinding = newServicesTabFragmentBindingColorUtils;
        }
        newServicesTabFragmentBinding.ColorUtils.setAdapter(ColorUtils());
        NewServicesTabFragmentBinding newServicesTabFragmentBinding3 = this.FlutterError;
        if (newServicesTabFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = WakelockPlusApiCompanion + 89;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 4;
            }
        } else {
            newServicesTabFragmentBinding2 = newServicesTabFragmentBinding3;
        }
        newServicesTabFragmentBinding2.ColorUtilsCompanion.setAdapter(ColorUtilsCompanion());
        LinearLayout linearLayoutIsEnabledMessage = newServicesTabFragmentBindingColorUtils.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(linearLayoutIsEnabledMessage, "");
        return linearLayoutIsEnabledMessage;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            super.onResume();
            IsEnabledMessageCompanion();
            NewServicesTabViewModel.FlutterError(1042040667, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{IsEnabledMessage()}, -1042040664);
            int i3 = WakelockPlusApi + 71;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 20 / 0;
                return;
            }
            return;
        }
        super.onResume();
        IsEnabledMessageCompanion();
        NewServicesTabViewModel.FlutterError(1042040667, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{IsEnabledMessage()}, -1042040664);
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        IsEnabledMessage().ColorUtils().observe(getViewLifecycleOwner(), new NewServicesTabFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                NewServicesTabFragment newServicesTabFragment = this.ColorUtilsCompanion;
                NewServicesTabViewModelState newServicesTabViewModelState = (NewServicesTabViewModelState) obj;
                if (i4 != 0) {
                    return NewServicesTabFragment.IsEnabledMessage(newServicesTabFragment, newServicesTabViewModelState);
                }
                NewServicesTabFragment.IsEnabledMessage(newServicesTabFragment, newServicesTabViewModelState);
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        NewServicesTabFragment newServicesTabFragment = (NewServicesTabFragment) objArr[0];
        NewServicesTabViewModelState newServicesTabViewModelState = (NewServicesTabViewModelState) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabFragment, "");
        NewServicesTabFragmentBinding newServicesTabFragmentBinding = newServicesTabFragment.FlutterError;
        NewServicesTabFragmentBinding newServicesTabFragmentBinding2 = null;
        if (newServicesTabFragmentBinding == null) {
            int i2 = WakelockPlusApi + 13;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesTabFragmentBinding = null;
        }
        newServicesTabFragmentBinding.WakelockPlusApi.setDisplayedChild(newServicesTabViewModelState.ColorUtils());
        if (Intrinsics.areEqual(newServicesTabViewModelState, NewServicesTabViewModelState.Loading.INSTANCE)) {
            newServicesTabFragment.ColorUtilsCompanion(StateComponent.State.WakelockPlusApi);
        } else if (newServicesTabViewModelState instanceof NewServicesTabViewModelState.Success) {
            int i4 = WakelockPlusApi + 79;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            newServicesTabFragment.ColorUtilsCompanion(StateComponent.State.ColorUtilsCompanion);
            NewServicesTabAdapter newServicesTabAdapterColorUtils = newServicesTabFragment.ColorUtils();
            newServicesTabFragment.IsEnabledMessage();
            NewServicesTabViewModelState.Success success = (NewServicesTabViewModelState.Success) newServicesTabViewModelState;
            newServicesTabAdapterColorUtils.ColorUtilsCompanion(NewServicesTabViewModel.ColorUtilsCompanion(success.ColorUtilsCompanion().getItems(), ServicesStatus.ColorUtilsCompanion.FlutterError()));
            NewServicesTabAdapter newServicesTabAdapterColorUtilsCompanion = newServicesTabFragment.ColorUtilsCompanion();
            newServicesTabFragment.IsEnabledMessage();
            newServicesTabAdapterColorUtilsCompanion.ColorUtilsCompanion(NewServicesTabViewModel.ColorUtilsCompanion(success.ColorUtilsCompanion().getItems(), ServicesStatus.ColorUtils.FlutterError()));
            NewServicesTabFragmentBinding newServicesTabFragmentBinding3 = newServicesTabFragment.FlutterError;
            if (newServicesTabFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesTabFragmentBinding3 = null;
            }
            newServicesTabFragmentBinding3.IsEnabledMessage.setText(success.ColorUtilsCompanion().getTitleContractedServices());
            NewServicesTabFragmentBinding newServicesTabFragmentBinding4 = newServicesTabFragment.FlutterError;
            if (newServicesTabFragmentBinding4 == null) {
                int i6 = WakelockPlusApiCompanion + 59;
                WakelockPlusApi = i6 % 128;
                int i7 = i6 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i8 = WakelockPlusApiCompanion + 103;
                WakelockPlusApi = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 4 / 2;
                }
            } else {
                newServicesTabFragmentBinding2 = newServicesTabFragmentBinding4;
            }
            newServicesTabFragmentBinding2.WakelockPlusApiCompanion.setText(success.ColorUtilsCompanion().getTitleUncontractedServices());
        } else {
            if (!(newServicesTabViewModelState instanceof NewServicesTabViewModelState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            newServicesTabFragment.ColorUtilsCompanion(StateComponent.State.ColorUtilsCompanion);
            NewServicesTabViewModelState.Error error = (NewServicesTabViewModelState.Error) newServicesTabViewModelState;
            newServicesTabFragment.IsEnabledMessageCompanion(error.IsEnabledMessage(), error.FlutterError(), new NewServicesTabFragment$setupObservers$1$1(newServicesTabFragment.IsEnabledMessage()));
        }
        return Unit.INSTANCE;
    }

    private final void ColorUtilsCompanion(StateComponent.State p0) {
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        NewServicesTabFragmentBinding newServicesTabFragmentBinding = null;
        if (i2 != 1) {
            int i3 = WakelockPlusApiCompanion;
            int i4 = i3 + 115;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0 ? i2 == 2 : i2 == 5) {
                NewServicesTabFragmentBinding newServicesTabFragmentBinding2 = this.FlutterError;
                if (newServicesTabFragmentBinding2 == null) {
                    int i5 = i3 + 23;
                    WakelockPlusApi = i5 % 128;
                    int i6 = i5 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    newServicesTabFragmentBinding2 = null;
                }
                LinearLayout linearLayout = newServicesTabFragmentBinding2.FlutterError.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(linearLayout, "");
                KotlinExtensionsKt.ColorUtilsCompanion(linearLayout);
            }
        } else {
            NewServicesTabFragmentBinding newServicesTabFragmentBinding3 = this.FlutterError;
            if (newServicesTabFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesTabFragmentBinding3 = null;
            }
            LinearLayout linearLayout2 = newServicesTabFragmentBinding3.FlutterError.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
            ExtentionsKt.IsEnabledMessage(linearLayout2);
        }
        NewServicesTabFragmentBinding newServicesTabFragmentBinding4 = this.FlutterError;
        if (newServicesTabFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesTabFragmentBinding4 = null;
        }
        newServicesTabFragmentBinding4.FlutterError.IsEnabledMessageCompanion.setCurrentState(p0);
        NewServicesTabFragmentBinding newServicesTabFragmentBinding5 = this.FlutterError;
        if (newServicesTabFragmentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            newServicesTabFragmentBinding = newServicesTabFragmentBinding5;
        }
        newServicesTabFragmentBinding.FlutterError.ColorUtils.setCurrentState(p0);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion(String p0, String p1, final Function0<Unit> p2) {
        int i = 2 % 2;
        ColorUtilsCompanion(p0, p1, SomaXpFeedbackMessageView.State.WakelockPlusApiCompanion);
        NewServicesTabFragmentBinding newServicesTabFragmentBinding = this.FlutterError;
        NewServicesTabFragmentBinding newServicesTabFragmentBinding2 = null;
        if (newServicesTabFragmentBinding == null) {
            int i2 = WakelockPlusApiCompanion + 41;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesTabFragmentBinding = null;
        }
        newServicesTabFragmentBinding.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageIconAction(new Function0() { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 87;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    NewServicesTabFragment.IsEnabledMessageCompanion(p2);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = NewServicesTabFragment.IsEnabledMessageCompanion(p2);
                int i5 = IsEnabledMessage + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        NewServicesTabFragmentBinding newServicesTabFragmentBinding3 = this.FlutterError;
        if (newServicesTabFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesTabFragmentBinding3 = null;
        }
        newServicesTabFragmentBinding3.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setVisibility(8);
        NewServicesTabFragmentBinding newServicesTabFragmentBinding4 = this.FlutterError;
        if (newServicesTabFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesTabFragmentBinding4 = null;
        }
        newServicesTabFragmentBinding4.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.services.list.presentation.view.NewServicesTabFragment$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 121;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                NewServicesTabFragment.ColorUtils(p2, view);
                int i6 = ColorUtils + 95;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
            }
        });
        NewServicesTabFragmentBinding newServicesTabFragmentBinding5 = this.FlutterError;
        if (newServicesTabFragmentBinding5 == null) {
            int i3 = WakelockPlusApi + 7;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            newServicesTabFragmentBinding2 = newServicesTabFragmentBinding5;
        }
        SomaInfoView somaInfoView = newServicesTabFragmentBinding2.IsEnabledMessageCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaInfoView, "");
        KotlinExtensionsKt.IsEnabledMessageCompanion((View) somaInfoView);
    }

    private final void ColorUtilsCompanion(String p0, String p1, SomaXpFeedbackMessageView.State p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabFragmentBinding newServicesTabFragmentBinding = this.FlutterError;
        NewServicesTabFragmentBinding newServicesTabFragmentBinding2 = null;
        if (newServicesTabFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 75;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            newServicesTabFragmentBinding = null;
        }
        newServicesTabFragmentBinding.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageState(p2);
        NewServicesTabFragmentBinding newServicesTabFragmentBinding3 = this.FlutterError;
        if (newServicesTabFragmentBinding3 == null) {
            int i6 = WakelockPlusApiCompanion + 65;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                newServicesTabFragmentBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            newServicesTabFragmentBinding3 = null;
        }
        newServicesTabFragmentBinding3.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageTitle(p1);
        NewServicesTabFragmentBinding newServicesTabFragmentBinding4 = this.FlutterError;
        if (newServicesTabFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            newServicesTabFragmentBinding2 = newServicesTabFragmentBinding4;
        }
        newServicesTabFragmentBinding2.IsEnabledMessageCompanion.ColorUtils.setFeedbackMessageSubtitle(p0);
        int i7 = WakelockPlusApiCompanion + 23;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // br.com.xpinc.stock.services.list.presentation.view.NewServicesTabListener
    public final void IsEnabledMessage(int p0, String p1, String p2, NewServicesTabAnalyticsItem p3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            Services.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        if (p0 != Services.IsEnabledMessageCompanion.IsEnabledMessageCompanion()) {
            NewServicesTabLandingPageActivity.Companion companion = NewServicesTabLandingPageActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            startActivity(NewServicesTabLandingPageActivity.Companion.ColorUtils(contextRequireContext, p2, p0, p3));
            int i3 = WakelockPlusApi + 99;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        int i5 = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (Intrinsics.areEqual(p1, ServicesStatus.ColorUtilsCompanion.FlutterError())) {
            int i7 = WakelockPlusApi + 19;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            IsEnabledMessage().ColorUtils(true);
            Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://rotative-loan-home"));
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, fragmentActivityRequireActivity);
            return;
        }
        IsEnabledMessage().ColorUtils(false);
        Intent intentColorUtils2 = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://rotative-loan-landing-page"));
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils2, fragmentActivityRequireActivity2);
        int i9 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.services.list.presentation.view.NewServicesTabListener
    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        int i4 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.services.list.presentation.view.NewServicesTabListener
    public final void ColorUtils(NewServicesTabAnalyticsItem p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            IsEnabledMessage().FlutterError(p0, p1);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            IsEnabledMessage().FlutterError(p0, p1);
            int i3 = 66 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(function0);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 49;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final Unit ColorUtilsCompanion(NewServicesTabFragment newServicesTabFragment, NewServicesTabViewModelState newServicesTabViewModelState) {
        return (Unit) ColorUtilsCompanion(new Object[]{newServicesTabFragment, newServicesTabViewModelState}, -147806528, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 147806528, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    private static final Unit ColorUtils(Function0 function0) {
        return (Unit) ColorUtilsCompanion(new Object[]{function0}, 36075227, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -36075226, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    private static final NewServicesTabAdapter ColorUtilsCompanion(NewServicesTabFragment newServicesTabFragment) {
        return (NewServicesTabAdapter) ColorUtilsCompanion(new Object[]{newServicesTabFragment}, 1991950204, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1991950201, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    public static /* synthetic */ NewServicesTabAdapter IsEnabledMessageCompanion(NewServicesTabFragment newServicesTabFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        NewServicesTabAdapter newServicesTabAdapterIsEnabledMessage = IsEnabledMessage(newServicesTabFragment);
        int i4 = WakelockPlusApi + 95;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return newServicesTabAdapterIsEnabledMessage;
    }

    public static /* synthetic */ NewServicesTabAdapter FlutterError(NewServicesTabFragment newServicesTabFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        NewServicesTabAdapter newServicesTabAdapter = (NewServicesTabAdapter) ColorUtilsCompanion(new Object[]{newServicesTabFragment}, 1991950204, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1991950201, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
        int i3 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return newServicesTabAdapter;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) ColorUtilsCompanion(new Object[]{function0}, 36075227, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -36075226, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
        }
        int i3 = 30 / 0;
        return (Unit) ColorUtilsCompanion(new Object[]{function0}, 36075227, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -36075226, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
                int i = ColorUtilsCompanion + 103;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(NewServicesTabFragment newServicesTabFragment, NewServicesTabViewModelState newServicesTabViewModelState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(new Object[]{newServicesTabFragment, newServicesTabViewModelState}, -147806528, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 147806528, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
        int i4 = WakelockPlusApi + 37;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(new Object[]{function0, view}, -1557743332, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1557743334, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
        int i4 = WakelockPlusApi + 71;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
