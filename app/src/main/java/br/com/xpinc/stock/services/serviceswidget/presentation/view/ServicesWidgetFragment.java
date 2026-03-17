package br.com.xpinc.stock.services.serviceswidget.presentation.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelProvider;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.home.serviceswidget.R;
import br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetErrorBinding;
import br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetFragmentBinding;
import br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding;
import br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ScreenState;
import br.com.xpinc.stock.services.serviceswidget.presentation.viewmodel.ServicesWidgetViewModel;
import com.dynatrace.android.callback.Callback;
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
import kotlinx.serialization.json.internal.JsonToStringWriter;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0001&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0014\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0004R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u001b\u0010\u0015\u001a\u00020\u001e8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010\u001b\u001a\u00020\"8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010#\u001a\u0004\b$\u0010%"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/OnServicesWidgetItemClicked;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "ColorUtils", "FlutterError", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;", "(Lbr/com/xpinc/stock/services/serviceswidget/data/model/ServicesWidget;)V", "", "(Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/serviceswidget/databinding/ServicesWidgetFragmentBinding;", "Lbr/com/xpinc/stock/home/serviceswidget/databinding/ServicesWidgetFragmentBinding;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ServicesWidgetViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "Messages_gKt", "()Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ServicesWidgetViewModel;", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetAdapter;", "Lkotlin/Lazy;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetAdapter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServicesWidgetFragment extends BaseMvvmFragment implements OnServicesWidgetItemClicked {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(ServicesWidgetFragment.class, "viewModel", "getViewModel()Lbr/com/xpinc/stock/services/serviceswidget/presentation/viewmodel/ServicesWidgetViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment$$ExternalSyntheticLambda2
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ServicesWidgetAdapter servicesWidgetAdapterColorUtilsCompanion = ServicesWidgetFragment.ColorUtilsCompanion(this.IsEnabledMessage);
            int i4 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return servicesWidgetAdapterColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ServicesWidgetFragmentBinding FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i7 | i3);
        int i9 = ~(i7 | i2);
        int i10 = i8 | i9;
        int i11 = ~i3;
        int i12 = (~((~i2) | i7 | i3)) | (~(i7 | i11 | i2));
        int i13 = i9 | (~(i11 | i4));
        int i14 = i4 + i3 + i5 + ((-1696018712) * i) + (2108813197 * i6);
        int i15 = i14 * i14;
        int i16 = ((212195308 * i4) - 2121662464) + (1221732374 * i3) + (1009537066 * i10) + (i12 * (-504768533)) + ((-504768533) * i13) + (716963840 * i5) + (39845888 * i) + (227278848 * i6) + ((-1705377792) * i15);
        int i17 = ((i4 * 362004572) - 1408384217) + (i3 * 362004174) + (i10 * (-398)) + (i12 * 199) + (i13 * 199) + (i5 * 362004373) + (i * (-1290304248)) + (i6 * 155295761) + (i15 * (-60686336));
        int i18 = i16 + (i17 * i17 * (-1680474112));
        if (i18 != 1) {
            return i18 != 2 ? i18 != 3 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
        }
        ServicesWidgetFragment servicesWidgetFragment = (ServicesWidgetFragment) objArr[0];
        int i19 = 2 % 2;
        int i20 = Messages_gKt + 79;
        IsEnabledMessage = i20 % 128;
        if (i20 % 2 != 0) {
            super.onResume();
            servicesWidgetFragment.Messages_gKt().FlutterError(true);
        } else {
            super.onResume();
            servicesWidgetFragment.Messages_gKt().FlutterError(false);
        }
        return null;
    }

    public ServicesWidgetFragment() {
        final ServicesWidgetFragment servicesWidgetFragment = this;
        this.ColorUtilsCompanion = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(ServicesWidgetViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment$special$$inlined$appActivityViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 113;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryFlutterError = FlutterError();
                int i4 = FlutterError + 47;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return factoryFlutterError;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 13;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = servicesWidgetFragment.requireBaseActivity().getVmFactory();
                int i4 = IsEnabledMessage + 101;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }
        });
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessageCompanion + 85;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private ServicesWidgetViewModel Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetViewModel servicesWidgetViewModel = (ServicesWidgetViewModel) this.ColorUtilsCompanion.IsEnabledMessage(this, ColorUtils[0]);
        int i4 = IsEnabledMessage + 47;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return servicesWidgetViewModel;
    }

    private final ServicesWidgetAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (ServicesWidgetAdapter) this.IsEnabledMessageCompanion.getValue();
        }
        int i3 = 88 / 0;
        return (ServicesWidgetAdapter) this.IsEnabledMessageCompanion.getValue();
    }

    private static final ServicesWidgetAdapter ColorUtils(ServicesWidgetFragment servicesWidgetFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(servicesWidgetFragment, "");
        ServicesWidgetAdapter servicesWidgetAdapter = new ServicesWidgetAdapter(servicesWidgetFragment);
        int i2 = IsEnabledMessage + 9;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return servicesWidgetAdapter;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ServicesWidgetFragment servicesWidgetFragment = (ServicesWidgetFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        ServicesWidgetFragmentBinding servicesWidgetFragmentBindingColorUtils = ServicesWidgetFragmentBinding.ColorUtils(layoutInflater, viewGroup);
        servicesWidgetFragment.FlutterError = servicesWidgetFragmentBindingColorUtils;
        ConstraintLayout constraintLayoutColorUtils = servicesWidgetFragmentBindingColorUtils.ColorUtils();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
        ConstraintLayout constraintLayout = constraintLayoutColorUtils;
        int i4 = IsEnabledMessage + 77;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ColorUtils();
            FlutterError();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtils();
        FlutterError();
        ServicesWidgetFragmentBinding servicesWidgetFragmentBinding = this.FlutterError;
        if (servicesWidgetFragmentBinding != null && (somaTextView = servicesWidgetFragmentBinding.IsEnabledMessageCompanion) != null) {
            somaTextView.setText(getString(R.string.IsEnabledMessage));
        }
        ServicesWidgetFragmentBinding servicesWidgetFragmentBinding2 = this.FlutterError;
        if (servicesWidgetFragmentBinding2 != null) {
            int i3 = Messages_gKt + 125;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                RecyclerView recyclerView = servicesWidgetFragmentBinding2.FlutterError;
                throw null;
            }
            RecyclerView recyclerView2 = servicesWidgetFragmentBinding2.FlutterError;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(IsEnabledMessage());
                int i4 = Messages_gKt + 69;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onDestroyView();
        this.FlutterError = null;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetFragmentBinding) = 
      (r1v4 br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetFragmentBinding)
      (r1v11 br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetFragmentBinding)
     binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.Messages_gKt
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetFragmentBinding r1 = r3.FlutterError
            r2 = 72
            int r2 = r2 / 0
            if (r1 == 0) goto L2b
            goto L1b
        L17:
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetFragmentBinding r1 = r3.FlutterError
            if (r1 == 0) goto L2b
        L1b:
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetErrorBinding r1 = r1.IsEnabledMessage
            if (r1 == 0) goto L2b
            androidx.cardview.widget.CardView r1 = r1.IsEnabledMessageCompanion
            if (r1 == 0) goto L2b
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment$$ExternalSyntheticLambda1 r2 = new br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment$$ExternalSyntheticLambda1
            r2.<init>()
            r1.setOnClickListener(r2)
        L2b:
            int r1 = br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.IsEnabledMessage
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L37
            return
        L37:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.ColorUtils():void");
    }

    private static final void IsEnabledMessage(ServicesWidgetFragment servicesWidgetFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(servicesWidgetFragment, "");
        servicesWidgetFragment.Messages_gKt().FlutterError(true);
        int i4 = IsEnabledMessage + 19;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        Messages_gKt().IsEnabledMessage().observe(getViewLifecycleOwner(), new ServicesWidgetFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 31;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    ServicesWidgetFragment.ColorUtilsCompanion(this.IsEnabledMessage, (ScreenState) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = ServicesWidgetFragment.ColorUtilsCompanion(this.IsEnabledMessage, (ScreenState) obj);
                int i4 = FlutterError + 39;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }));
        int i2 = IsEnabledMessage + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(ServicesWidgetFragment servicesWidgetFragment, ScreenState screenState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(servicesWidgetFragment, "");
        if (Intrinsics.areEqual(screenState, ScreenState.Error.INSTANCE)) {
            servicesWidgetFragment.ColorUtilsCompanion();
        } else if (screenState instanceof ScreenState.Loading) {
            ColorUtils(JsonToStringWriter.IsEnabledMessage(), new Object[]{servicesWidgetFragment}, JsonToStringWriter.IsEnabledMessage(), 565264082, -565264079, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
        } else {
            if (!(screenState instanceof ScreenState.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            servicesWidgetFragment.ColorUtilsCompanion(((ScreenState.Success) screenState).IsEnabledMessage());
            int i4 = IsEnabledMessage + 115;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private final void ColorUtilsCompanion() {
        ServicesWidgetLoadingBinding servicesWidgetLoadingBinding;
        ConstraintLayout constraintLayout;
        SomaTextView somaTextView;
        ServicesWidgetErrorBinding servicesWidgetErrorBinding;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        ServicesWidgetFragmentBinding servicesWidgetFragmentBinding = this.FlutterError;
        if (servicesWidgetFragmentBinding != null && (servicesWidgetErrorBinding = servicesWidgetFragmentBinding.IsEnabledMessage) != null) {
            int i3 = IsEnabledMessage + 5;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                CardView cardView = servicesWidgetErrorBinding.IsEnabledMessageCompanion;
                throw null;
            }
            CardView cardView2 = servicesWidgetErrorBinding.IsEnabledMessageCompanion;
            if (cardView2 != null) {
                KotlinExtensionsKt.ColorUtilsCompanion(cardView2);
            }
        }
        if (servicesWidgetFragmentBinding != null && (somaTextView = servicesWidgetFragmentBinding.IsEnabledMessageCompanion) != null) {
            KotlinExtensionsKt.ColorUtilsCompanion(somaTextView);
        }
        if (servicesWidgetFragmentBinding != null) {
            int i4 = Messages_gKt + 39;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                RecyclerView recyclerView = servicesWidgetFragmentBinding.FlutterError;
                obj.hashCode();
                throw null;
            }
            RecyclerView recyclerView2 = servicesWidgetFragmentBinding.FlutterError;
            if (recyclerView2 != null) {
                KotlinExtensionsKt.IsEnabledMessageCompanion((View) recyclerView2);
                int i5 = Messages_gKt + 27;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        if (servicesWidgetFragmentBinding != null && (servicesWidgetLoadingBinding = servicesWidgetFragmentBinding.ColorUtils) != null && (constraintLayout = servicesWidgetLoadingBinding.ColorUtilsCompanion) != null) {
            int i7 = IsEnabledMessage + 55;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            KotlinExtensionsKt.IsEnabledMessageCompanion((View) constraintLayout);
        }
        int i9 = Messages_gKt + 113;
        IsEnabledMessage = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ServicesWidgetErrorBinding servicesWidgetErrorBinding;
        RecyclerView recyclerView;
        SomaTextView somaTextView;
        ServicesWidgetFragment servicesWidgetFragment = (ServicesWidgetFragment) objArr[0];
        int i = 2 % 2;
        ServicesWidgetFragmentBinding servicesWidgetFragmentBinding = servicesWidgetFragment.FlutterError;
        if (servicesWidgetFragmentBinding != null) {
            int i2 = IsEnabledMessage + 113;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            ServicesWidgetLoadingBinding servicesWidgetLoadingBinding = servicesWidgetFragmentBinding.ColorUtils;
            if (servicesWidgetLoadingBinding != null) {
                int i4 = IsEnabledMessage + 5;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                ConstraintLayout constraintLayout = servicesWidgetLoadingBinding.ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
                KotlinExtensionsKt.ColorUtilsCompanion(constraintLayout);
                servicesWidgetLoadingBinding.FlutterError.setCurrentState(StateComponent.State.WakelockPlusApi);
                servicesWidgetLoadingBinding.ColorUtils.setCurrentState(StateComponent.State.WakelockPlusApi);
                servicesWidgetLoadingBinding.IsEnabledMessage.setCurrentState(StateComponent.State.WakelockPlusApi);
                servicesWidgetLoadingBinding.IsEnabledMessageCompanion.setCurrentState(StateComponent.State.WakelockPlusApi);
                ServicesWidgetFragmentBinding servicesWidgetFragmentBinding2 = servicesWidgetFragment.FlutterError;
                if (servicesWidgetFragmentBinding2 != null && (somaTextView = servicesWidgetFragmentBinding2.IsEnabledMessageCompanion) != null) {
                    KotlinExtensionsKt.IsEnabledMessageCompanion((View) somaTextView);
                }
                if (servicesWidgetFragmentBinding2 != null && (recyclerView = servicesWidgetFragmentBinding2.FlutterError) != null) {
                    int i6 = Messages_gKt + 3;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    KotlinExtensionsKt.IsEnabledMessageCompanion((View) recyclerView);
                }
                if (servicesWidgetFragmentBinding2 != null && (servicesWidgetErrorBinding = servicesWidgetFragmentBinding2.IsEnabledMessage) != null) {
                    int i8 = IsEnabledMessage + 15;
                    Messages_gKt = i8 % 128;
                    int i9 = i8 % 2;
                    CardView cardView = servicesWidgetErrorBinding.IsEnabledMessageCompanion;
                    if (i9 == 0) {
                        throw null;
                    }
                    if (cardView != null) {
                        int i10 = Messages_gKt + 29;
                        IsEnabledMessage = i10 % 128;
                        int i11 = i10 % 2;
                        KotlinExtensionsKt.IsEnabledMessageCompanion((View) cardView);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[PHI: r3
      0x0061: PHI (r3v11 br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetErrorBinding) = 
      (r3v10 br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetErrorBinding)
      (r3v14 br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetErrorBinding)
     binds: [B:25:0x005f, B:22:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa A[PHI: r0
      0x00aa: PHI (r0v3 com.xpinc.soma.typography.SomaTextView) = (r0v2 com.xpinc.soma.typography.SomaTextView), (r0v4 com.xpinc.soma.typography.SomaTextView) binds: [B:44:0x00a8, B:41:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(br.com.xpinc.stock.services.serviceswidget.data.model.ServicesWidget r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetFragmentBinding r1 = r6.FlutterError
            if (r1 == 0) goto L19
            androidx.recyclerview.widget.RecyclerView r2 = r1.FlutterError
            if (r2 == 0) goto L19
            int r3 = br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.IsEnabledMessage
            int r3 = r3 + 101
            int r4 = r3 % 128
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.Messages_gKt = r4
            int r3 = r3 % r0
            android.view.View r2 = (android.view.View) r2
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r2)
        L19:
            r2 = 0
            if (r1 == 0) goto L47
            int r3 = br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.IsEnabledMessage
            int r3 = r3 + 43
            int r4 = r3 % 128
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.Messages_gKt = r4
            int r3 = r3 % r0
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding r3 = r1.ColorUtils
            if (r3 == 0) goto L47
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.ColorUtilsCompanion
            if (r3 == 0) goto L47
            int r4 = br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.Messages_gKt
            int r4 = r4 + 3
            int r5 = r4 % 128
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.IsEnabledMessage = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L3e
            android.view.View r3 = (android.view.View) r3
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r3)
            goto L47
        L3e:
            android.view.View r3 = (android.view.View) r3
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r3)
            r2.hashCode()
            throw r2
        L47:
            if (r1 == 0) goto L6a
            int r3 = br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.IsEnabledMessage
            int r3 = r3 + 9
            int r4 = r3 % 128
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.Messages_gKt = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L5d
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetErrorBinding r3 = r1.IsEnabledMessage
            r4 = 38
            int r4 = r4 / 0
            if (r3 == 0) goto L6a
            goto L61
        L5d:
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetErrorBinding r3 = r1.IsEnabledMessage
            if (r3 == 0) goto L6a
        L61:
            androidx.cardview.widget.CardView r3 = r3.IsEnabledMessageCompanion
            if (r3 == 0) goto L6a
            android.view.View r3 = (android.view.View) r3
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(r3)
        L6a:
            if (r1 == 0) goto L90
            int r3 = br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.Messages_gKt
            int r3 = r3 + 79
            int r4 = r3 % 128
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.IsEnabledMessage = r4
            int r3 = r3 % r0
            com.xpinc.soma.typography.SomaTextView r3 = r1.IsEnabledMessageCompanion
            if (r3 == 0) goto L90
            int r4 = br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.Messages_gKt
            int r4 = r4 + 119
            int r5 = r4 % 128
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.IsEnabledMessage = r5
            int r4 = r4 % r0
            if (r4 != 0) goto L8a
            android.view.View r3 = (android.view.View) r3
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r3)
            goto L90
        L8a:
            android.view.View r3 = (android.view.View) r3
            br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r3)
            throw r2
        L90:
            if (r1 == 0) goto Lb3
            int r2 = br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.IsEnabledMessage
            int r2 = r2 + 57
            int r3 = r2 % 128
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.Messages_gKt = r3
            int r2 = r2 % r0
            if (r2 != 0) goto La6
            com.xpinc.soma.typography.SomaTextView r0 = r1.IsEnabledMessageCompanion
            r1 = 86
            int r1 = r1 / 0
            if (r0 == 0) goto Lb3
            goto Laa
        La6:
            com.xpinc.soma.typography.SomaTextView r0 = r1.IsEnabledMessageCompanion
            if (r0 == 0) goto Lb3
        Laa:
            java.lang.String r1 = r7.getTitle()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.setText(r1)
        Lb3:
            br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetAdapter r0 = r6.IsEnabledMessage()
            java.util.List r7 = r7.getItems()
            r0.ColorUtilsCompanion(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.serviceswidget.presentation.view.ServicesWidgetFragment.ColorUtilsCompanion(br.com.xpinc.stock.services.serviceswidget.data.model.ServicesWidget):void");
    }

    @Override // br.com.xpinc.stock.services.serviceswidget.presentation.view.OnServicesWidgetItemClicked
    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        int i4 = IsEnabledMessage + 97;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.stock.services.serviceswidget.presentation.view.OnServicesWidgetItemClicked
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt().FlutterError(true);
        int i4 = Messages_gKt + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetFragment;", "ColorUtils", "()Lbr/com/xpinc/stock/services/serviceswidget/presentation/view/ServicesWidgetFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static ServicesWidgetFragment ColorUtils() {
            int i = 2 % 2;
            ServicesWidgetFragment servicesWidgetFragment = new ServicesWidgetFragment();
            int i2 = ColorUtils + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return servicesWidgetFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ServicesWidgetFragment servicesWidgetFragment = (ServicesWidgetFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(servicesWidgetFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 119;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), new Object[]{this}, JsonToStringWriter.IsEnabledMessage(), 488416296, -488416295, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) ColorUtils(JsonToStringWriter.IsEnabledMessage(), new Object[]{this, p0, p1, p2}, JsonToStringWriter.IsEnabledMessage(), 848538520, -848538520, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
    }

    private final void WakelockPlusApiCompanion() {
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), new Object[]{this}, JsonToStringWriter.IsEnabledMessage(), 565264082, -565264079, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ServicesWidgetFragment servicesWidgetFragment, ScreenState screenState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(servicesWidgetFragment, screenState);
        }
        FlutterError(servicesWidgetFragment, screenState);
        throw null;
    }

    public static /* synthetic */ void FlutterError(ServicesWidgetFragment servicesWidgetFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(JsonToStringWriter.IsEnabledMessage(), new Object[]{servicesWidgetFragment, view}, JsonToStringWriter.IsEnabledMessage(), 1214510475, -1214510473, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage());
        int i4 = IsEnabledMessage + 63;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ ServicesWidgetAdapter ColorUtilsCompanion(ServicesWidgetFragment servicesWidgetFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetAdapter servicesWidgetAdapterColorUtils = ColorUtils(servicesWidgetFragment);
        int i4 = IsEnabledMessage + 123;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetAdapterColorUtils;
    }
}
