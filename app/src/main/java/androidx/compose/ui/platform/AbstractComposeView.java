package androidx.compose.ui.platform;

import android.content.Context;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.Recomposer;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u000f\u0010\u0013J!\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0014J+\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u000f\u0010\u0016J)\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0017J+\u0010\u0019\u001a\u00020\u00182\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u0019\u001a\u00020\u00182\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u001eJ7\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u001f\u0010!J\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u001d\u0010\"J\u000f\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\nH\u0014¢\u0006\u0004\b%\u0010\u001eJ7\u0010&\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0004¢\u0006\u0004\b&\u0010!J\u001f\u0010'\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0004¢\u0006\u0004\b'\u0010\"J\u0017\u0010(\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\n2\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\n2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0018H\u0016¢\u0006\u0004\b4\u0010$R\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020*\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00109R\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010;R\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010=R\u0016\u0010\u000b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010*8\u0002@CX\u0082\f¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010A8\u0002@CX\u0082\f¢\u0006\u0006\n\u0004\b@\u0010BR\u0014\u0010D\u001a\u00020\u00188UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b:\u0010$R*\u0010F\u001a\u00020\u00182\u0006\u0010E\u001a\u00020\u00188G@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010;\u001a\u0004\bG\u0010$\"\u0004\bH\u0010/R\u0018\u0010>\u001a\u00020\u0018*\u00020*8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010I"}, d2 = {"Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "FlutterError", "(Landroidx/compose/runtime/Composer;I)V", "Landroid/view/View;", "p0", "addView", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "p1", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;I)V", "p2", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;II)V", "", "addViewInLayout", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)Z", "p3", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z", "ColorUtils", "()V", "ColorUtilsCompanion", "p4", "(ZIIII)V", "(II)V", "isTransitionGroup", "()Z", "onAttachedToWindow", "onLayout", "onMeasure", "onRtlPropertiesChanged", "(I)V", "Landroidx/compose/runtime/CompositionContext;", "parent", "setParentCompositionContext", "(Landroidx/compose/runtime/CompositionContext;)V", "setTransitionGroup", "(Z)V", "Landroidx/compose/ui/platform/ViewCompositionStrategy;", "strategy", "setViewCompositionStrategy", "(Landroidx/compose/ui/platform/ViewCompositionStrategy;)V", "shouldDelayChildPressedState", "Ljava/lang/ref/WeakReference;", "IsEnabledMessageCompanion", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/runtime/Composition;", "Landroidx/compose/runtime/Composition;", "IsEnabledMessage", "Z", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "ToggleMessageCompanion", "Landroidx/compose/runtime/CompositionContext;", "ToggleMessage", "Landroid/os/IBinder;", "Landroid/os/IBinder;", "WakelockPlusApi", "Messages_gKt", "value", "showLayoutBounds", "getShowLayoutBounds", "setShowLayoutBounds", "(Landroidx/compose/runtime/CompositionContext;)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractComposeView extends ViewGroup {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Composition IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;
    private boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function0<Unit> ColorUtilsCompanion;
    private WeakReference<CompositionContext> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private IBinder WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private CompositionContext ToggleMessage;
    private boolean showLayoutBounds;

    public abstract void FlutterError(Composer composer, int i);

    protected boolean IsEnabledMessage() {
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public /* synthetic */ AbstractComposeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        ViewCompositionStrategy.Companion companion = ViewCompositionStrategy.INSTANCE;
        this.ColorUtilsCompanion = ViewCompositionStrategy.Companion.IsEnabledMessageCompanion().FlutterError(this);
    }

    public final void setParentCompositionContext(CompositionContext parent) {
        if (this.ToggleMessage != parent) {
            this.ToggleMessage = parent;
            if (parent != null) {
                this.IsEnabledMessageCompanion = null;
            }
            Composition composition = this.IsEnabledMessage;
            if (composition != null) {
                composition.FlutterError();
                this.IsEnabledMessage = null;
                if (isAttachedToWindow()) {
                    FlutterError();
                }
            }
        }
    }

    public final void setViewCompositionStrategy(ViewCompositionStrategy strategy) {
        Function0<Unit> function0 = this.ColorUtilsCompanion;
        if (function0 != null) {
            function0.invoke();
        }
        this.ColorUtilsCompanion = strategy.FlutterError(this);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((Owner) childAt).setShowLayoutBounds(z);
        }
    }

    public final void ColorUtilsCompanion() {
        if (this.ToggleMessage == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
        }
        FlutterError();
    }

    private final void ColorUtils() {
        if (this.ColorUtils) {
            return;
        }
        StringBuilder sb = new StringBuilder("Cannot add views to ");
        sb.append(getClass().getSimpleName());
        sb.append("; only Compose content is supported");
        throw new UnsupportedOperationException(sb.toString());
    }

    private static boolean FlutterError(CompositionContext compositionContext) {
        return !(compositionContext instanceof Recomposer) || ((Recomposer) compositionContext).FlutterError.ColorUtilsCompanion().compareTo(Recomposer.State.ShuttingDown) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0059 A[PHI: r3
      0x0059: PHI (r3v4 androidx.compose.runtime.CompositionContext) = (r3v3 androidx.compose.runtime.CompositionContext), (r3v7 androidx.compose.runtime.CompositionContext) binds: [B:16:0x002a, B:25:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError() {
        /*
            r7 = this;
            androidx.compose.runtime.Composition r0 = r7.IsEnabledMessage
            if (r0 != 0) goto L75
            r0 = 0
            r1 = 1
            r7.ColorUtils = r1     // Catch: java.lang.Throwable -> L71
            androidx.compose.runtime.CompositionContext r2 = r7.ToggleMessage     // Catch: java.lang.Throwable -> L71
            if (r2 != 0) goto L5a
            r2 = r7
            android.view.View r2 = (android.view.View) r2     // Catch: java.lang.Throwable -> L71
            androidx.compose.runtime.CompositionContext r3 = androidx.compose.ui.platform.WindowRecomposer_androidKt.ColorUtils(r2)     // Catch: java.lang.Throwable -> L71
            r4 = 0
            if (r3 == 0) goto L29
            boolean r5 = FlutterError(r3)     // Catch: java.lang.Throwable -> L71
            if (r5 == 0) goto L1e
            r5 = r3
            goto L1f
        L1e:
            r5 = r4
        L1f:
            if (r5 == 0) goto L2a
            java.lang.ref.WeakReference r6 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L71
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L71
            r7.IsEnabledMessageCompanion = r6     // Catch: java.lang.Throwable -> L71
            goto L2a
        L29:
            r3 = r4
        L2a:
            if (r3 != 0) goto L59
            java.lang.ref.WeakReference<androidx.compose.runtime.CompositionContext> r3 = r7.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L71
            androidx.compose.runtime.CompositionContext r3 = (androidx.compose.runtime.CompositionContext) r3     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L3f
            boolean r5 = FlutterError(r3)     // Catch: java.lang.Throwable -> L71
            if (r5 == 0) goto L3f
            goto L40
        L3f:
            r3 = r4
        L40:
            if (r3 != 0) goto L59
            androidx.compose.runtime.Recomposer r2 = androidx.compose.ui.platform.WindowRecomposer_androidKt.ColorUtilsCompanion(r2)     // Catch: java.lang.Throwable -> L71
            androidx.compose.runtime.CompositionContext r2 = (androidx.compose.runtime.CompositionContext) r2     // Catch: java.lang.Throwable -> L71
            boolean r3 = FlutterError(r2)     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L4f
            r4 = r2
        L4f:
            if (r4 == 0) goto L5a
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L71
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L71
            r7.IsEnabledMessageCompanion = r3     // Catch: java.lang.Throwable -> L71
            goto L5a
        L59:
            r2 = r3
        L5a:
            androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1 r3 = new androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1     // Catch: java.lang.Throwable -> L71
            r3.<init>()     // Catch: java.lang.Throwable -> L71
            r4 = -656146368(0xffffffffd8e40040, float:-2.0055178E15)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.FlutterError(r4, r1, r3)     // Catch: java.lang.Throwable -> L71
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1     // Catch: java.lang.Throwable -> L71
            androidx.compose.runtime.Composition r1 = androidx.compose.ui.platform.Wrapper_androidKt.IsEnabledMessage(r7, r2, r1)     // Catch: java.lang.Throwable -> L71
            r7.IsEnabledMessage = r1     // Catch: java.lang.Throwable -> L71
            r7.ColorUtils = r0
            return
        L71:
            r1 = move-exception
            r7.ColorUtils = r0
            throw r1
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AbstractComposeView.FlutterError():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IBinder windowToken = getWindowToken();
        if (this.WakelockPlusApi != windowToken) {
            this.WakelockPlusApi = windowToken;
            this.IsEnabledMessageCompanion = null;
        }
        if (IsEnabledMessage()) {
            FlutterError();
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int p0, int p1) {
        FlutterError();
        ColorUtils(p0, p1);
    }

    public void ColorUtils(int p0, int p1) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(p0, p1);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(p0) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(p0)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(p1) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(p1)));
        int measuredWidth = childAt.getMeasuredWidth();
        int paddingLeft = getPaddingLeft();
        setMeasuredDimension(measuredWidth + paddingLeft + getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        ColorUtilsCompanion(p0, p1, p2, p3, p4);
    }

    public void ColorUtilsCompanion(boolean p0, int p1, int p2, int p3, int p4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (p3 - p1) - getPaddingRight(), (p4 - p2) - getPaddingBottom());
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int p0) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(p0);
        }
    }

    @Override // android.view.ViewGroup
    public boolean isTransitionGroup() {
        return !this.FlutterError || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean isTransitionGroup) {
        super.setTransitionGroup(isTransitionGroup);
        this.FlutterError = true;
    }

    @Override // android.view.ViewGroup
    public void addView(View p0) {
        ColorUtils();
        super.addView(p0);
    }

    @Override // android.view.ViewGroup
    public void addView(View p0, int p1) {
        ColorUtils();
        super.addView(p0, p1);
    }

    @Override // android.view.ViewGroup
    public void addView(View p0, int p1, int p2) {
        ColorUtils();
        super.addView(p0, p1, p2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View p0, ViewGroup.LayoutParams p1) {
        ColorUtils();
        super.addView(p0, p1);
    }

    @Override // android.view.ViewGroup
    public void addView(View p0, int p1, ViewGroup.LayoutParams p2) {
        ColorUtils();
        super.addView(p0, p1, p2);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View p0, int p1, ViewGroup.LayoutParams p2) {
        ColorUtils();
        return super.addViewInLayout(p0, p1, p2);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View p0, int p1, ViewGroup.LayoutParams p2, boolean p3) {
        ColorUtils();
        return super.addViewInLayout(p0, p1, p2, p3);
    }

    public final boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    public AbstractComposeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public AbstractComposeView(Context context) {
        this(context, null, 0, 6, null);
    }
}
