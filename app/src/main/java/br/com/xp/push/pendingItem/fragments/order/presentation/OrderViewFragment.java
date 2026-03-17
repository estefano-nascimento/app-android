package br.com.xp.push.pendingItem.fragments.order.presentation;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import br.com.xp.components.SimpleAdditionalDataAdapter;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.push.R;
import br.com.xp.push.databinding.FragmentOrderViewBinding;
import br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment;
import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.domain.model.PendingOrderItem;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xpinc.viewbinding.FragmentInflaterViewBindingDelegate;
import br.com.xpinc.viewbinding.FragmentViewBindingDelegateKt;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0004J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0012\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001b\u0010\u0012\u001a\u00020\u001e8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/base/BasePendingItemFragment;", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IView;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lbr/com/xp/push/summary/domain/model/PendingOrderItem;", "FlutterError", "(Lbr/com/xp/push/summary/domain/model/PendingOrderItem;)V", "ColorUtilsCompanion", "", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IPresenter;", "presenter", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IPresenter;", "getPresenter", "()Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IPresenter;", "setPresenter", "(Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IPresenter;)V", "Lbr/com/xp/push/databinding/FragmentOrderViewBinding;", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xp/push/databinding/FragmentOrderViewBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderViewFragment extends BasePendingItemFragment implements OrderViewContract.IView {
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentInflaterViewBindingDelegate FlutterError = FragmentViewBindingDelegateKt.ColorUtilsCompanion(OrderViewFragment$binding$2.ColorUtils);

    @Inject
    public OrderViewContract.IPresenter presenter;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.property1(new PropertyReference1Impl(OrderViewFragment.class, "binding", "getBinding()Lbr/com/xp/push/databinding/FragmentOrderViewBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = (~(i7 | i4)) | i6;
        int i9 = ~i4;
        int i10 = ~i6;
        int i11 = (~(i9 | i10)) | i3;
        int i12 = (~(i6 | i9 | i3)) | (~(i7 | i9 | i10)) | (~(i10 | i4 | i3));
        int i13 = i4 + i3 + i + ((-104759182) * i5) + ((-453318476) * i2);
        int i14 = i13 * i13;
        int i15 = (i4 * 1504131295) + 1805123584 + (1504131295 * i3) + (179255518 * i8) + ((-358511036) * i11) + ((-179255518) * i12) + (1324875776 * i) + (711983104 * i5) + (1180696576 * i2) + (1022754816 * i14);
        int i16 = ((i4 * (-1431886989)) - 1507491630) + (i3 * (-1431886989)) + (i8 * (-122)) + (i11 * 244) + (i12 * 122) + (i * (-1431886867)) + (i5 * 722567050) + (i2 * (-1618605404)) + (i14 * 297664512);
        return i15 + ((i16 * i16) * (-277217280)) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "Landroidx/fragment/app/Fragment;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Fragment IsEnabledMessageCompanion(PendingItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            OrderViewFragment orderViewFragment = new OrderViewFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("pendingItem", p0);
            orderViewFragment.setArguments(bundle);
            OrderViewFragment orderViewFragment2 = orderViewFragment;
            int i2 = IsEnabledMessageCompanion + 121;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 29 / 0;
            }
            return orderViewFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final OrderViewContract.IPresenter getPresenter() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        OrderViewContract.IPresenter iPresenter = this.presenter;
        if (iPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iPresenter;
        }
        throw null;
    }

    static {
        int i = ToggleMessage + 63;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private final FragmentOrderViewBinding IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FragmentOrderViewBinding fragmentOrderViewBinding = (FragmentOrderViewBinding) this.FlutterError.IsEnabledMessageCompanion(this, IsEnabledMessageCompanion[0]);
        int i4 = ColorUtils + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentOrderViewBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return IsEnabledMessageCompanion().FlutterError();
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 36 / 0;
        return IsEnabledMessageCompanion().FlutterError();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        OrderViewFragment orderViewFragment = (OrderViewFragment) objArr[0];
        PendingItem pendingItem = (PendingItem) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(orderViewFragment, "");
        BasePendingItemFragment.ColorUtilsCompanion$default(orderViewFragment, pendingItem, null, 2, null);
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        final PendingItem pendingItem;
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Bundle arguments = getArguments();
        if (arguments != null) {
            pendingItem = (PendingItem) arguments.getParcelable("pendingItem");
        } else {
            int i4 = FlutterError + 121;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 3;
            }
            pendingItem = null;
        }
        if (pendingItem != null) {
            getPresenter().IsEnabledMessage(pendingItem);
            FragmentOrderViewBinding fragmentOrderViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            fragmentOrderViewBindingIsEnabledMessageCompanion.ToggleMessage.setText(pendingItem.getContent().getTitle());
            getPresenter().ColorUtilsCompanion(pendingItem.getContent().getUrl());
            fragmentOrderViewBindingIsEnabledMessageCompanion.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewFragment$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = 2 % 2;
                    int i7 = FlutterError + 35;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    OrderViewFragment.$r8$lambda$bTMoLNELYegmyVWceGdCfnmZLkY(this.ColorUtilsCompanion, pendingItem, view);
                    int i9 = ColorUtils + 103;
                    FlutterError = i9 % 128;
                    if (i9 % 2 == 0) {
                        int i10 = 81 / 0;
                    }
                }
            });
            fragmentOrderViewBindingIsEnabledMessageCompanion.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.order.presentation.OrderViewFragment$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = 2 % 2;
                    int i7 = ColorUtils + 89;
                    FlutterError = i7 % 128;
                    if (i7 % 2 == 0) {
                        OrderViewFragment.m364$r8$lambda$dXp8bNaGHYLG5q0K4gx0zjJhTo(this.ColorUtilsCompanion, pendingItem, view);
                        int i8 = 10 / 0;
                    } else {
                        OrderViewFragment.m364$r8$lambda$dXp8bNaGHYLG5q0K4gx0zjJhTo(this.ColorUtilsCompanion, pendingItem, view);
                    }
                    int i9 = ColorUtils + 15;
                    FlutterError = i9 % 128;
                    int i10 = i9 % 2;
                }
            });
        }
    }

    private static final void ColorUtils(OrderViewFragment orderViewFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(orderViewFragment, "");
            orderViewFragment.ColorUtilsCompanion(pendingItem);
            int i3 = 64 / 0;
        } else {
            Intrinsics.checkNotNullParameter(orderViewFragment, "");
            orderViewFragment.ColorUtilsCompanion(pendingItem);
        }
        int i4 = FlutterError + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        OrderViewFragment orderViewFragment = (OrderViewFragment) objArr[0];
        PendingOrderItem pendingOrderItem = (PendingOrderItem) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pendingOrderItem, "");
        orderViewFragment.ColorUtilsCompanion();
        FragmentOrderViewBinding fragmentOrderViewBindingIsEnabledMessageCompanion = orderViewFragment.IsEnabledMessageCompanion();
        fragmentOrderViewBindingIsEnabledMessageCompanion.WakelockPlusApiCompanion.setText(pendingOrderItem.getSummaryTitle());
        SimpleAdditionalDataAdapter simpleAdditionalDataAdapter = new SimpleAdditionalDataAdapter(pendingOrderItem.getAdditionalData(), 1);
        fragmentOrderViewBindingIsEnabledMessageCompanion.ColorUtilsCompanion.setLayoutManager(new LinearLayoutManager(orderViewFragment.getActivity()));
        fragmentOrderViewBindingIsEnabledMessageCompanion.ColorUtilsCompanion.setAdapter(simpleAdditionalDataAdapter);
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract.IView
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FragmentOrderViewBinding fragmentOrderViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        fragmentOrderViewBindingIsEnabledMessageCompanion.ColorUtils.FlutterError().setVisibility(0);
        fragmentOrderViewBindingIsEnabledMessageCompanion.FlutterError.setVisibility(8);
        fragmentOrderViewBindingIsEnabledMessageCompanion.IsEnabledMessage.setVisibility(8);
        fragmentOrderViewBindingIsEnabledMessageCompanion.IsEnabledMessageCompanion.setVisibility(8);
        int i4 = ColorUtils + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FragmentOrderViewBinding fragmentOrderViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            fragmentOrderViewBindingIsEnabledMessageCompanion.ColorUtils.FlutterError().setVisibility(52);
            fragmentOrderViewBindingIsEnabledMessageCompanion.FlutterError.setVisibility(0);
            fragmentOrderViewBindingIsEnabledMessageCompanion.IsEnabledMessage.setVisibility(1);
            fragmentOrderViewBindingIsEnabledMessageCompanion.IsEnabledMessageCompanion.setVisibility(1);
        } else {
            FragmentOrderViewBinding fragmentOrderViewBindingIsEnabledMessageCompanion2 = IsEnabledMessageCompanion();
            fragmentOrderViewBindingIsEnabledMessageCompanion2.ColorUtils.FlutterError().setVisibility(8);
            fragmentOrderViewBindingIsEnabledMessageCompanion2.FlutterError.setVisibility(0);
            fragmentOrderViewBindingIsEnabledMessageCompanion2.IsEnabledMessage.setVisibility(0);
            fragmentOrderViewBindingIsEnabledMessageCompanion2.IsEnabledMessageCompanion.setVisibility(0);
        }
        int i3 = FlutterError + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract.IView
    public final void FlutterError(String p0, String p1) {
        Drawable drawableIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FragmentOrderViewBinding fragmentOrderViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        fragmentOrderViewBindingIsEnabledMessageCompanion.IsEnabledMessage.setText(p1);
        fragmentOrderViewBindingIsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(p0);
        SomaButton somaButton = fragmentOrderViewBindingIsEnabledMessageCompanion.IsEnabledMessageCompanion;
        Context context = getContext();
        if (context != null) {
            int i4 = FlutterError + 117;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.ColorUtils);
        } else {
            drawableIsEnabledMessageCompanion = null;
        }
        somaButton.setBackground(drawableIsEnabledMessageCompanion);
    }

    @Override // br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract.IView
    public final void FlutterError(PendingOrderItem p0) {
        int iFlutterError = XPValueSelectorView.FlutterError();
        FlutterError(XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 358128356, -358128355, new Object[]{this, p0}, XPValueSelectorView.FlutterError(), iFlutterError);
    }

    public final void setPresenter(OrderViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(OrderViewFragment orderViewFragment, PendingItem pendingItem) {
        int iFlutterError = XPValueSelectorView.FlutterError();
        FlutterError(XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 337421681, -337421681, new Object[]{orderViewFragment, pendingItem}, XPValueSelectorView.FlutterError(), iFlutterError);
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(OrderViewFragment orderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(orderViewFragment, pendingItem);
                return;
            }
            ColorUtils(orderViewFragment, pendingItem);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ void IsEnabledMessage(OrderViewFragment orderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                int iFlutterError = XPValueSelectorView.FlutterError();
                FlutterError(XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 337421681, -337421681, new Object[]{orderViewFragment, pendingItem}, XPValueSelectorView.FlutterError(), iFlutterError);
                Callback.onClick_exit();
                int i4 = 96 / 0;
            } else {
                int iFlutterError2 = XPValueSelectorView.FlutterError();
                FlutterError(XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 337421681, -337421681, new Object[]{orderViewFragment, pendingItem}, XPValueSelectorView.FlutterError(), iFlutterError2);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$dXp8bNaGHYLG5q0K4gx0zj-JhTo, reason: not valid java name */
    public static /* synthetic */ void m364$r8$lambda$dXp8bNaGHYLG5q0K4gx0zjJhTo(OrderViewFragment orderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(orderViewFragment, pendingItem, view);
        int i4 = ColorUtils + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$bTMoLNELYegmyVWceGdCfnmZLkY(OrderViewFragment orderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(orderViewFragment, pendingItem, view);
        int i4 = ColorUtils + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
