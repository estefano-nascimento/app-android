package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import br.com.xp.push.R;
import br.com.xp.push.databinding.FragmentRolloutOrderViewBinding;
import br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.adapter.PendingRolloutOrderItemAdapter;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.domain.model.PendingRolloutOrderItem;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0004J\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010\u0014\u001a\u00020 8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\u0017\u0010\""}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/base/BasePendingItemFragment;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IView;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lbr/com/xp/push/summary/domain/model/PendingRolloutOrderItem;", "ColorUtilsCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingRolloutOrderItem;)V", "IsEnabledMessage", "ColorUtils", "", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IPresenter;", "presenter", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IPresenter;", "getPresenter", "()Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IPresenter;", "setPresenter", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IPresenter;)V", "Lbr/com/xp/push/databinding/FragmentRolloutOrderViewBinding;", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "()Lbr/com/xp/push/databinding/FragmentRolloutOrderViewBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RolloutOrderViewFragment extends BasePendingItemFragment implements RolloutOrderViewContract.IView {
    private static int ColorUtils = 0;
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(RolloutOrderViewFragment.class, "binding", "getBinding()Lbr/com/xp/push/databinding/FragmentRolloutOrderViewBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentInflaterViewBindingDelegate IsEnabledMessage = FragmentViewBindingDelegateKt.ColorUtilsCompanion(RolloutOrderViewFragment$binding$2.ColorUtils);

    @Inject
    public RolloutOrderViewContract.IPresenter presenter;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = (~(i7 | i5)) | i6;
        int i9 = i5 | i6 | i7;
        int i10 = i6 + i + i3 + (1159740906 * i4) + ((-617157175) * i2);
        int i11 = i10 * i10;
        int i12 = ((i6 * 934236018) - 2089811968) + (934236018 * i) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i3) + (1488977920 * i4) + (2111832064 * i2) + (2070937600 * i11);
        int i13 = (i6 * (-824977050)) + 1921657099 + (i * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i3 * (-824977973)) + (i4 * (-135083378)) + (i2 * 1125239651) + (i11 * 298844160);
        return i12 + ((i13 * i13) * 2098200576) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "Landroidx/fragment/app/Fragment;", "ColorUtilsCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Fragment ColorUtilsCompanion(PendingItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            RolloutOrderViewFragment rolloutOrderViewFragment = new RolloutOrderViewFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("pending_item", p0);
            rolloutOrderViewFragment.setArguments(bundle);
            RolloutOrderViewFragment rolloutOrderViewFragment2 = rolloutOrderViewFragment;
            int i2 = FlutterError + 85;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return rolloutOrderViewFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final RolloutOrderViewContract.IPresenter getPresenter() {
        int i = 2 % 2;
        RolloutOrderViewContract.IPresenter iPresenter = this.presenter;
        Object obj = null;
        if (iPresenter != null) {
            int i2 = IsEnabledMessageCompanion + 101;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return iPresenter;
            }
            obj.hashCode();
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 50 / 0;
        }
        return null;
    }

    static {
        int i = ColorUtils + 73;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final FragmentRolloutOrderViewBinding FlutterError() {
        FragmentInflaterViewBindingDelegate fragmentInflaterViewBindingDelegate;
        RolloutOrderViewFragment rolloutOrderViewFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentInflaterViewBindingDelegate = this.IsEnabledMessage;
            rolloutOrderViewFragment = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            fragmentInflaterViewBindingDelegate = this.IsEnabledMessage;
            rolloutOrderViewFragment = this;
            kProperty = ColorUtilsCompanion[0];
        }
        return (FragmentRolloutOrderViewBinding) fragmentInflaterViewBindingDelegate.IsEnabledMessageCompanion(rolloutOrderViewFragment, kProperty);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return FlutterError().IsEnabledMessage();
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 15 / 0;
        return FlutterError().IsEnabledMessage();
    }

    private static final void ColorUtils(RolloutOrderViewFragment rolloutOrderViewFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rolloutOrderViewFragment, "");
        BasePendingItemFragment.ColorUtilsCompanion$default(rolloutOrderViewFragment, pendingItem, null, 2, null);
        int i4 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final PendingItem pendingItem;
        final RolloutOrderViewFragment rolloutOrderViewFragment = (RolloutOrderViewFragment) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        Bundle arguments = rolloutOrderViewFragment.getArguments();
        if (arguments != null) {
            pendingItem = (PendingItem) arguments.getParcelable("pending_item");
            int i4 = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            pendingItem = null;
        }
        if (pendingItem != null) {
            rolloutOrderViewFragment.getPresenter().ColorUtilsCompanion(pendingItem);
            rolloutOrderViewFragment.getPresenter().FlutterError(pendingItem.getContent().getUrl(), pendingItem);
            FragmentRolloutOrderViewBinding fragmentRolloutOrderViewBindingFlutterError = rolloutOrderViewFragment.FlutterError();
            fragmentRolloutOrderViewBindingFlutterError.ToggleMessage.setText(pendingItem.getContent().getTitle());
            fragmentRolloutOrderViewBindingFlutterError.WakelockPlusApi.setText(pendingItem.getContent().getHeader());
            fragmentRolloutOrderViewBindingFlutterError.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewFragment$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i6 = 2 % 2;
                    int i7 = IsEnabledMessageCompanion + 79;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    RolloutOrderViewFragment rolloutOrderViewFragment2 = this.IsEnabledMessage;
                    if (i8 == 0) {
                        RolloutOrderViewFragment.m372$r8$lambda$M2D1rBc17TXAWqiG30xP8k1l4o(rolloutOrderViewFragment2, pendingItem, view2);
                    } else {
                        RolloutOrderViewFragment.m372$r8$lambda$M2D1rBc17TXAWqiG30xP8k1l4o(rolloutOrderViewFragment2, pendingItem, view2);
                        throw null;
                    }
                }
            });
            fragmentRolloutOrderViewBindingFlutterError.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation.RolloutOrderViewFragment$$ExternalSyntheticLambda1
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i6 = 2 % 2;
                    int i7 = IsEnabledMessageCompanion + 89;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    RolloutOrderViewFragment.$r8$lambda$1R5M0XinadjYSs0ScCnr1PtzVrI(this.ColorUtilsCompanion, pendingItem, view2);
                    int i9 = IsEnabledMessageCompanion + 45;
                    FlutterError = i9 % 128;
                    int i10 = i9 % 2;
                }
            });
        }
        return null;
    }

    private static final void FlutterError(RolloutOrderViewFragment rolloutOrderViewFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rolloutOrderViewFragment, "");
            rolloutOrderViewFragment.ColorUtilsCompanion(pendingItem);
            int i3 = 19 / 0;
        } else {
            Intrinsics.checkNotNullParameter(rolloutOrderViewFragment, "");
            rolloutOrderViewFragment.ColorUtilsCompanion(pendingItem);
        }
        int i4 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract.IView
    public final void ColorUtilsCompanion(PendingRolloutOrderItem p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils();
        FragmentRolloutOrderViewBinding fragmentRolloutOrderViewBindingFlutterError = FlutterError();
        fragmentRolloutOrderViewBindingFlutterError.WakelockPlusApiCompanion.setLayoutManager(new LinearLayoutManager(getContext()));
        fragmentRolloutOrderViewBindingFlutterError.WakelockPlusApiCompanion.setAdapter(new PendingRolloutOrderItemAdapter(p0.getOperations()));
        fragmentRolloutOrderViewBindingFlutterError.Messages_gKt.setText(p0.getDisclaimer());
        fragmentRolloutOrderViewBindingFlutterError.ToggleMessageCompanion.setText(p0.getDescription());
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract.IView
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentRolloutOrderViewBinding fragmentRolloutOrderViewBindingFlutterError = FlutterError();
        fragmentRolloutOrderViewBindingFlutterError.IsEnabledMessage.FlutterError().setVisibility(0);
        fragmentRolloutOrderViewBindingFlutterError.FlutterError.setVisibility(8);
        fragmentRolloutOrderViewBindingFlutterError.ColorUtils.setVisibility(8);
        fragmentRolloutOrderViewBindingFlutterError.IsEnabledMessageCompanion.setVisibility(8);
        int i4 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentRolloutOrderViewBinding fragmentRolloutOrderViewBindingFlutterError = FlutterError();
        fragmentRolloutOrderViewBindingFlutterError.IsEnabledMessage.FlutterError().setVisibility(8);
        fragmentRolloutOrderViewBindingFlutterError.FlutterError.setVisibility(0);
        int i4 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract.IView
    public final void FlutterError(String p0, String p1) {
        Drawable drawableIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FragmentRolloutOrderViewBinding fragmentRolloutOrderViewBindingFlutterError = FlutterError();
        fragmentRolloutOrderViewBindingFlutterError.ColorUtils.setText(p1);
        fragmentRolloutOrderViewBindingFlutterError.IsEnabledMessageCompanion.setText(p0);
        SomaButton somaButton = fragmentRolloutOrderViewBindingFlutterError.IsEnabledMessageCompanion;
        Context context = getContext();
        if (context != null) {
            drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.ColorUtils);
        } else {
            int i4 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            drawableIsEnabledMessageCompanion = null;
        }
        somaButton.setBackground(drawableIsEnabledMessageCompanion);
        int i6 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RolloutOrderViewFragment rolloutOrderViewFragment = (RolloutOrderViewFragment) objArr[0];
        PendingItem pendingItem = (PendingItem) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(rolloutOrderViewFragment, pendingItem);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setPresenter(RolloutOrderViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        int i4 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        FlutterError(-1276237699, new Object[]{this, p0, p1}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1276237700);
    }

    private static /* synthetic */ void ColorUtils(RolloutOrderViewFragment rolloutOrderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(rolloutOrderViewFragment, pendingItem);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 73 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$M2-D1rBc17TXAWqiG30xP8k1l4o, reason: not valid java name */
    public static /* synthetic */ void m372$r8$lambda$M2D1rBc17TXAWqiG30xP8k1l4o(RolloutOrderViewFragment rolloutOrderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(-91813169, new Object[]{rolloutOrderViewFragment, pendingItem, view}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 91813169);
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$1R5M0XinadjYSs0ScCnr1PtzVrI(RolloutOrderViewFragment rolloutOrderViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(rolloutOrderViewFragment, pendingItem, view);
        int i4 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
