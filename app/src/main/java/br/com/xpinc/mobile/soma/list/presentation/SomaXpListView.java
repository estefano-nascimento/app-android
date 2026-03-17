package br.com.xpinc.mobile.soma.list.presentation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO;
import br.com.xpinc.mobile.soma.list.presentation.adapters.SomaXpListAdapter;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 92\u00020\u00012\u00020\u0002:\u00019B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u00078\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000b0\"8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00103\u001a\u0002012\u0006\u00102\u001a\u0002018\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "FlutterError", "()V", "Lbr/com/xpinc/mobile/soma/list/presentation/adapters/SomaXpListAdapter;", "p0", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/soma/list/presentation/adapters/SomaXpListAdapter;)V", "iconRes", "I", "getIconRes", "()I", "setIconRes", "(I)V", "iconTint", "getIconTint", "setIconTint", "", "emptyTitle", "Ljava/lang/String;", "getEmptyTitle", "()Ljava/lang/String;", "setEmptyTitle", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Item;", "onClickListener", "Lkotlin/jvm/functions/Function1;", "getOnClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "value", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpListView extends RecyclerView implements StateComponent {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private StateComponent.State currentState;
    private View currentView;
    private String emptyTitle;
    private int iconRes;
    private int iconTint;
    private Function1<? super SomaXpListItemVO.Item, Unit> onClickListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtilsCompanion + 77;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 125;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.iconRes = -1;
        this.iconTint = -1;
        this.emptyTitle = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.onClickListener = new Function1() { // from class: br.com.xpinc.mobile.soma.list.presentation.SomaXpListView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = SomaXpListView.ColorUtilsCompanion((SomaXpListItemVO.Item) obj);
                int i5 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        this.currentView = this;
        this.currentState = StateComponent.State.Normal.INSTANCE;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ComponentActivityonBackPressedDispatcher2, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        context.setTheme(ExtentionsKt.ColorUtilsCompanion(context, R.attr.WakelockPlusApiCompanionExternalSyntheticLambda1).resourceId);
        setLayoutManager(new LinearLayoutManager(context));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.onBackPressedDispatcherlambda1);
        if (string != null) {
            this.emptyTitle = string;
            int i2 = ColorUtilsCompanion + 17;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        this.iconTint = typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentDialog, -1);
        this.iconRes = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ComponentActivityonBackPressedDispatcher2ExternalSyntheticLambda1, -1);
        typedArrayObtainStyledAttributes.recycle();
        int i5 = ColorUtilsCompanion + 13;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final Unit FlutterError(SomaXpListItemVO.Item item) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            FlutterError();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(SomaXpListView somaXpListView, SomaXpListItemVO.Item item) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpListView, "");
            Intrinsics.checkNotNullParameter(item, "");
            somaXpListView.onClickListener.invoke(item);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(somaXpListView, "");
        Intrinsics.checkNotNullParameter(item, "");
        somaXpListView.onClickListener.invoke(item);
        int i3 = 89 / 0;
        return Unit.INSTANCE;
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StateComponent.State currentState = getCurrentState();
        if (Intrinsics.areEqual(currentState, StateComponent.State.Empty.INSTANCE)) {
            IsEnabledMessage(new SomaXpListAdapter(CollectionsKt.listOf(new SomaXpListItemVO.Empty(this.emptyTitle, this.iconRes, this.iconTint))));
            return;
        }
        if (Intrinsics.areEqual(currentState, StateComponent.State.Skeleton.INSTANCE)) {
            IsEnabledMessage(new SomaXpListAdapter(CollectionsKt.listOf((Object[]) new SomaXpListItemVO[]{SomaXpListItemVO.HeaderSkeleton.INSTANCE, SomaXpListItemVO.ItemSkeleton.INSTANCE, SomaXpListItemVO.ItemSkeleton.INSTANCE, SomaXpListItemVO.ItemSkeleton.INSTANCE})));
            return;
        }
        Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        int i4 = FlutterError + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(SomaXpListAdapter p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        setAdapter(p0);
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setOnClickListener(Function1<? super SomaXpListItemVO.Item, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.onClickListener = function1;
        int i4 = ColorUtilsCompanion + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
    }

    public final void setIconTint(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.iconTint = i;
        int i6 = i3 + 85;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIconRes(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 73;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        this.iconRes = i;
        int i6 = i4 + 1;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setEmptyTitle(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.emptyTitle = str;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final Function1<SomaXpListItemVO.Item, Unit> getOnClickListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onClickListener;
        int i5 = i3 + 21;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final int getIconTint() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconTint;
        }
        throw null;
    }

    public final int getIconRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getEmptyTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.emptyTitle;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        View view = this.currentView;
        int i4 = i3 + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.currentState;
        }
        int i3 = 2 / 0;
        return this.currentState;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpListView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessage + 51;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SomaXpListView somaXpListView, SomaXpListItemVO.Item item) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(somaXpListView, item);
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        int i5 = FlutterError + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaXpListItemVO.Item item) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(item);
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        int i5 = FlutterError + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
