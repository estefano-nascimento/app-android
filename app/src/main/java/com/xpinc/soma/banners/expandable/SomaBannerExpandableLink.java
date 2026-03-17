package com.xpinc.soma.banners.expandable;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.banners.expandable.SomaBannerExpandable;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR*\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\u0015\u0010$\u001a\u00020!8CX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\"\u0010#R\u0015\u0010\"\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b&\u0010#R\u0015\u0010(\u001a\u00020'8CX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b$\u0010#R\"\u0010*\u001a\u00020)8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00101\u001a\u0002002\u0006\u0010\r\u001a\u0002008\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106"}, d2 = {"Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLink;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkVO;", "value", "somaBannerExpandableLinkVO", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkVO;", "getSomaBannerExpandableLinkVO", "()Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkVO;", "setSomaBannerExpandableLinkVO", "(Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkVO;)V", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkErrorVO;", "somaBannerExpandableLinkErrorVO", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkErrorVO;", "getSomaBannerExpandableLinkErrorVO", "()Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkErrorVO;", "setSomaBannerExpandableLinkErrorVO", "(Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkErrorVO;)V", "", "isExpanded", "Z", "()Z", "setExpanded", "(Z)V", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkNormal;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "IsEnabledMessage", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkSkeleton;", "FlutterError", "Lcom/xpinc/soma/banners/expandable/SomaBannerExpandableLinkError;", "ColorUtilsCompanion", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerExpandableLink extends LinearLayout implements StateComponent {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;
    private StateComponent.State currentState;
    private View currentView;
    private boolean isExpanded;
    private SomaBannerExpandableLinkErrorVO somaBannerExpandableLinkErrorVO;
    private SomaBannerExpandableLinkVO somaBannerExpandableLinkVO;

    public /* synthetic */ SomaBannerExpandableLink(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaBannerExpandableLink(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.somaBannerExpandableLinkVO = new SomaBannerExpandableLinkVO(null, null, null, null, null, null, null, 127, null);
        this.somaBannerExpandableLinkErrorVO = new SomaBannerExpandableLinkErrorVO(null, null, 3, null);
        this.isExpanded = true;
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.banners.expandable.SomaBannerExpandableLink$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaBannerExpandableLink.IsEnabledMessageCompanion(context, attributeSet, i, i2);
            }
        });
        this.IsEnabledMessage = lazy;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.banners.expandable.SomaBannerExpandableLink$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaBannerExpandableLink.IsEnabledMessage(context, attributeSet, i, i2);
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: com.xpinc.soma.banners.expandable.SomaBannerExpandableLink$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SomaBannerExpandableLink.ColorUtilsCompanion(context, attributeSet, i, i2);
            }
        });
        this.currentView = (SomaBannerExpandableLinkNormal) lazy.getValue();
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setCurrentState(StateComponent.State.ColorUtilsCompanion);
    }

    public final void setSomaBannerExpandableLinkVO(SomaBannerExpandableLinkVO somaBannerExpandableLinkVO) {
        Intrinsics.checkNotNullParameter(somaBannerExpandableLinkVO, "");
        this.somaBannerExpandableLinkVO = somaBannerExpandableLinkVO;
        ((SomaBannerExpandableLinkNormal) this.IsEnabledMessage.getValue()).setSomaBannerExpandableLinkVO(somaBannerExpandableLinkVO);
    }

    public final void setSomaBannerExpandableLinkErrorVO(SomaBannerExpandableLinkErrorVO somaBannerExpandableLinkErrorVO) {
        Intrinsics.checkNotNullParameter(somaBannerExpandableLinkErrorVO, "");
        this.somaBannerExpandableLinkErrorVO = somaBannerExpandableLinkErrorVO;
        ((SomaBannerExpandableLinkError) this.ColorUtilsCompanion.getValue()).setSomaBannerExpandableLinkErrorVO(somaBannerExpandableLinkErrorVO);
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
        SomaBannerExpandable.DefaultImpls.IsEnabledMessage((SomaBannerExpandableLinkNormal) this.IsEnabledMessage.getValue(), z);
        SomaBannerExpandable.DefaultImpls.IsEnabledMessage((SomaBannerExpandableLinkSkeleton) this.IsEnabledMessageCompanion.getValue(), z);
        SomaBannerExpandable.DefaultImpls.IsEnabledMessage((SomaBannerExpandableLinkError) this.ColorUtilsCompanion.getValue(), z);
    }

    public static /* synthetic */ SomaBannerExpandableLinkError ColorUtilsCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaBannerExpandableLinkError(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaBannerExpandableLinkSkeleton IsEnabledMessage(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaBannerExpandableLinkSkeleton(context, attributeSet, i, i2);
    }

    public static /* synthetic */ SomaBannerExpandableLinkNormal IsEnabledMessageCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "");
        return new SomaBannerExpandableLinkNormal(context, attributeSet, i, i2);
    }

    public final void setCurrentState(StateComponent.State state) {
        View view;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            view = (SomaBannerExpandableLinkNormal) this.IsEnabledMessage.getValue();
        } else if (i != 2) {
            view = (SomaBannerExpandableLinkError) this.ColorUtilsCompanion.getValue();
        } else {
            view = (SomaBannerExpandableLinkSkeleton) this.IsEnabledMessageCompanion.getValue();
        }
        setCurrentView(view);
        addView(getCurrentView());
        setSomaBannerExpandableLinkVO(this.somaBannerExpandableLinkVO);
        setSomaBannerExpandableLinkErrorVO(this.somaBannerExpandableLinkErrorVO);
        setExpanded(this.isExpanded);
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final SomaBannerExpandableLinkVO getSomaBannerExpandableLinkVO() {
        return this.somaBannerExpandableLinkVO;
    }

    public final SomaBannerExpandableLinkErrorVO getSomaBannerExpandableLinkErrorVO() {
        return this.somaBannerExpandableLinkErrorVO;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLink(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLink(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerExpandableLink(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
