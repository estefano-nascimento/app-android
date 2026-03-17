package br.com.xpinc.mobile.soma.list.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderBinding;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterHeaderSkeletonBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u000e\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\"\u0010\u0019\u001a\u00020\u00188\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Header;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Header;)V", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterHeaderBinding;", "FlutterError", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterHeaderBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterHeaderSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterHeaderSkeletonBinding;", "IsEnabledMessage", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "value", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpListHeaderView extends ConstraintLayout implements StateComponent {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ListAdapterHeaderSkeletonBinding IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ListAdapterHeaderBinding ColorUtils;
    private StateComponent.State currentState;
    private View currentView;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpListHeaderView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i5 % 128;
            i = i5 % 2 != 0 ? 1 : 0;
            int i6 = 2 % 2;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpListHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ListAdapterHeaderBinding listAdapterHeaderBindingColorUtils = ListAdapterHeaderBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(listAdapterHeaderBindingColorUtils, "");
        this.ColorUtils = listAdapterHeaderBindingColorUtils;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = listAdapterHeaderBindingColorUtils.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessageCompanion, "");
        this.currentView = constraintLayoutIsEnabledMessageCompanion;
        this.currentState = StateComponent.State.Normal.INSTANCE;
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(SomaXpListItemVO.Header p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessage.setText(p0.getTitle());
            this.ColorUtils.ColorUtils.setText(p0.getValue());
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.IsEnabledMessage.setText(p0.getTitle());
            this.ColorUtils.ColorUtils.setText(p0.getValue());
            int i3 = 59 / 0;
        }
    }

    private void ColorUtilsCompanion() {
        ShimmerFrameLayout shimmerFrameLayout;
        int i = 2 % 2;
        StateComponent.State currentState = getCurrentState();
        if (Intrinsics.areEqual(currentState, StateComponent.State.Skeleton.INSTANCE)) {
            removeAllViews();
            ListAdapterHeaderSkeletonBinding listAdapterHeaderSkeletonBindingFlutterError = ListAdapterHeaderSkeletonBinding.FlutterError(LayoutInflater.from(getContext()), this);
            this.IsEnabledMessage = listAdapterHeaderSkeletonBindingFlutterError;
            if (listAdapterHeaderSkeletonBindingFlutterError != null && (shimmerFrameLayout = listAdapterHeaderSkeletonBindingFlutterError.FlutterError) != null) {
                int i2 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                shimmerFrameLayout.showShimmer(true);
            }
            ListAdapterHeaderSkeletonBinding listAdapterHeaderSkeletonBinding = this.IsEnabledMessage;
            Intrinsics.checkNotNull(listAdapterHeaderSkeletonBinding);
            setCurrentView(listAdapterHeaderSkeletonBinding.IsEnabledMessage());
            return;
        }
        if (!Intrinsics.areEqual(currentState, StateComponent.State.Normal.INSTANCE)) {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            int i4 = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 19 / 0;
                return;
            }
            return;
        }
        int i6 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        removeAllViews();
        ListAdapterHeaderBinding listAdapterHeaderBindingColorUtils = ListAdapterHeaderBinding.ColorUtils(LayoutInflater.from(getContext()), this);
        this.ColorUtils = listAdapterHeaderBindingColorUtils;
        setCurrentView(listAdapterHeaderBindingColorUtils.IsEnabledMessageCompanion());
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        View view = this.currentView;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return view;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        StateComponent.State state = this.currentState;
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return state;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpListHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpListHeaderView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
