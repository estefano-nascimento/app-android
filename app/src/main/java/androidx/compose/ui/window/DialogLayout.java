package androidx.compose.ui.window;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.platform.AbstractComposeView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u0018¢\u0006\u0004\b\u001a\u0010\u001bR<\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\t0\u0017¢\u0006\u0002\b\u00182\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\t0\u00178C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b\u0011\u0010\u001fR$\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f8\u0015@RX\u0095\u000e¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"\"\u0004\b%\u0010&R\u001a\u0010!\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b!\u0010'\u001a\u0004\b\n\u0010("}, d2 = {"Landroidx/compose/ui/window/DialogLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/window/DialogWindowProvider;", "Landroid/content/Context;", "p0", "Landroid/view/Window;", "p1", "<init>", "(Landroid/content/Context;Landroid/view/Window;)V", "", "FlutterError", "(Landroidx/compose/runtime/Composer;I)V", "", "", "p2", "p3", "p4", "ColorUtilsCompanion", "(ZIIII)V", "ColorUtils", "(II)V", "Landroidx/compose/runtime/CompositionContext;", "parent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "setContent", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableState;", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "Z", "IsEnabledMessage", "()Z", "usePlatformDefaultWidth", "getUsePlatformDefaultWidth", "setUsePlatformDefaultWidth", "(Z)V", "Landroid/view/Window;", "()Landroid/view/Window;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DialogLayout extends AbstractComposeView implements DialogWindowProvider {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtils;
    private final Window IsEnabledMessage;
    private final MutableState IsEnabledMessageCompanion;
    private boolean usePlatformDefaultWidth;

    public DialogLayout(Context context, Window window) {
        super(context, null, 0, 6, null);
        this.IsEnabledMessage = window;
        ComposableSingletons$AndroidDialog_androidKt composableSingletons$AndroidDialog_androidKt = ComposableSingletons$AndroidDialog_androidKt.ColorUtils;
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(ComposableSingletons$AndroidDialog_androidKt.ColorUtilsCompanion(), null, 2, null);
    }

    private final Function2<Composer, Integer, Unit> ColorUtils() {
        return (Function2) this.IsEnabledMessageCompanion.getIsEnabledMessage();
    }

    public final void setContent(CompositionContext parent, Function2<? super Composer, ? super Integer, Unit> content) {
        setParentCompositionContext(parent);
        ColorUtilsCompanion(content);
        this.ColorUtils = true;
        ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void ColorUtils(int p0, int p1) {
        if (this.usePlatformDefaultWidth) {
            super.ColorUtils(p0, p1);
            return;
        }
        super.ColorUtils(View.MeasureSpec.makeMeasureSpec(MathKt.roundToInt(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(MathKt.roundToInt(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void ColorUtilsCompanion(boolean p0, int p1, int p2, int p3, int p4) {
        View childAt;
        super.ColorUtilsCompanion(p0, p1, p2, p3, p4);
        if (this.usePlatformDefaultWidth || (childAt = getChildAt(0)) == null) {
            return;
        }
        getIsEnabledMessage().setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void FlutterError(Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(1735448596);
        ColorUtils().invoke(composerFlutterError, 0);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.DialogLayout$Content$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.FlutterError.FlutterError(composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    private final void ColorUtilsCompanion(Function2<? super Composer, ? super Integer, Unit> function2) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(function2);
    }

    public final void setUsePlatformDefaultWidth(boolean z) {
        this.usePlatformDefaultWidth = z;
    }

    @Override // androidx.compose.ui.window.DialogWindowProvider
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Window getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final boolean getUsePlatformDefaultWidth() {
        return this.usePlatformDefaultWidth;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getColorUtilsCompanion() {
        return this.ColorUtils;
    }
}
