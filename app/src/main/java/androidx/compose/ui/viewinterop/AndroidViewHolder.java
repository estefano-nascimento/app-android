package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.OwnerScope;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidViewsHandler;
import androidx.compose.ui.platform.NestedScrollInteropConnectionKt;
import androidx.compose.ui.platform.WindowRecomposer_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.view.C0311ViewTreeLifecycleOwner;
import androidx.view.C0326ViewTreeSavedStateRegistryOwner;
import androidx.view.LifecycleOwner;
import androidx.view.SavedStateRegistryOwner;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0010\u0018\u0000 \u0093\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0093\u0001B9\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0006\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001f2\b\u0010\b\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020$H\u0014¢\u0006\u0004\b)\u0010&J\u000f\u0010*\u001a\u00020$H\u0016¢\u0006\u0004\b*\u0010&J\u001f\u0010+\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020$H\u0014¢\u0006\u0004\b-\u0010&J7\u0010.\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0014¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0014¢\u0006\u0004\b0\u00101J/\u00103\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u0002022\u0006\u0010\n\u001a\u0002022\u0006\u0010\f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b3\u00104J'\u00105\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u0002022\u0006\u0010\n\u001a\u000202H\u0016¢\u0006\u0004\b5\u00106J7\u00107\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u00108J?\u00109\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010:JG\u00109\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u001fH\u0016¢\u0006\u0004\b9\u0010<J/\u0010=\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020$H\u0016¢\u0006\u0004\b?\u0010&J\u000f\u0010@\u001a\u00020$H\u0016¢\u0006\u0004\b@\u0010&J/\u0010A\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\tH\u0014¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\u0014H\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0014H\u0016¢\u0006\u0004\bI\u0010(R\u0014\u0010L\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR*\u0010O\u001a\u00020M2\u0006\u0010N\u001a\u00020M8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0014\u0010?\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010*\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Z\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bY\u0010XR\u0014\u0010\\\u001a\u00020\u00148WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010(R\u0016\u0010J\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bL\u0010KR\u0016\u0010U\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bZ\u0010KR\u001a\u0010a\u001a\u00020]8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\bZ\u0010`R.\u0010c\u001a\u0004\u0018\u00010b2\b\u0010N\u001a\u0004\u0018\u00010b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u0014\u0010W\u001a\u00020\u001f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b[\u0010iR*\u0010k\u001a\u00020j2\u0006\u0010N\u001a\u00020j8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0014\u0010%\u001a\u00020q8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\br\u0010sR0\u0010u\u001a\u0010\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020$\u0018\u00010t8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR0\u0010{\u001a\u0010\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020$\u0018\u00010t8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b{\u0010v\u001a\u0004\b|\u0010x\"\u0004\b}\u0010zR1\u0010~\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020$\u0018\u00010t8\u0001@\u0001X\u0081\u000e¢\u0006\u0013\n\u0004\b~\u0010v\u001a\u0004\b\u007f\u0010x\"\u0005\b\u0080\u0001\u0010zR\u0016\u0010Y\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001f\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020$0\u0083\u00018\u0006@EX\u0087\f¢\u0006\u0007\n\u0005\b?\u0010\u0084\u0001R\u001e\u0010[\u001a\t\u0012\u0004\u0012\u00020$0\u0083\u00018\u0006@EX\u0087\f¢\u0006\u0007\n\u0005\b*\u0010\u0084\u0001R\u001d\u0010r\u001a\t\u0012\u0004\u0012\u00020$0\u0083\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0084\u0001R\u001d\u0010^\u001a\t\u0012\u0004\u0012\u00020$0\u0083\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0084\u0001R7\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00012\t\u0010N\u001a\u0005\u0018\u00010\u0087\u00018\u0007@GX\u0087\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R5\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020$0\u0083\u00012\r\u0010\u0006\u001a\t\u0012\u0004\u0012\u00020$0\u0083\u00018\u0007@EX\u0087\u000e¢\u0006\u000e\n\u0005\b%\u0010\u0084\u0001\"\u0005\bZ\u0010\u008e\u0001R\u001e\u0010\u0085\u0001\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\ba\u0010\u0092\u0001"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroid/view/ViewGroup;", "Landroidx/core/view/NestedScrollingParent3;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "Landroidx/compose/ui/node/OwnerScope;", "Landroid/content/Context;", "p0", "Landroidx/compose/runtime/CompositionContext;", "p1", "", "p2", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "p3", "Landroid/view/View;", "p4", "Landroidx/compose/ui/node/Owner;", "p5", "<init>", "(Landroid/content/Context;Landroidx/compose/runtime/CompositionContext;ILandroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;Landroid/view/View;Landroidx/compose/ui/node/Owner;)V", "Landroid/graphics/Region;", "", "gatherTransparentRegion", "(Landroid/graphics/Region;)Z", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "getNestedScrollAxes", "()I", "", "Landroid/graphics/Rect;", "Landroid/view/ViewParent;", "invalidateChildInParent", "([ILandroid/graphics/Rect;)Landroid/view/ViewParent;", "", "Messages_gKt", "()V", "isNestedScrollingEnabled", "()Z", "onAttachedToWindow", "ColorUtilsCompanion", "onDescendantInvalidated", "(Landroid/view/View;Landroid/view/View;)V", "onDetachedFromWindow", "onLayout", "(ZIIII)V", "onMeasure", "(II)V", "", "onNestedFling", "(Landroid/view/View;FFZ)Z", "onNestedPreFling", "(Landroid/view/View;FF)Z", "onNestedPreScroll", "(Landroid/view/View;II[II)V", "onNestedScroll", "(Landroid/view/View;IIIII)V", "p6", "(Landroid/view/View;IIIII[I)V", "onNestedScrollAccepted", "(Landroid/view/View;Landroid/view/View;II)V", "FlutterError", "s_", "onStartNestedScroll", "(Landroid/view/View;Landroid/view/View;II)Z", "onStopNestedScroll", "(Landroid/view/View;I)V", "onWindowVisibilityChanged", "(I)V", "requestDisallowInterceptTouchEvent", "(Z)V", "shouldDelayChildPressedState", "ToggleMessageCompanion", "I", "ColorUtils", "Landroidx/compose/ui/unit/Density;", "value", "density", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "ToggleMessage", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "WakelockPlusApi", "Z", "ArtificialStackFrames", "IsEnabledMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "IsEnabledMessage", "Landroidx/compose/ui/node/LayoutNode;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "setLifecycleOwner", "(Landroidx/lifecycle/LifecycleOwner;)V", "[I", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "Landroidx/core/view/NestedScrollingParentHelper;", "WakelockPlusApiCodec", "Landroidx/core/view/NestedScrollingParentHelper;", "Lkotlin/Function1;", "onDensityChanged", "Lkotlin/jvm/functions/Function1;", "getOnDensityChanged$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnDensityChanged$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "onModifierChanged", "getOnModifierChanged$ui_release", "setOnModifierChanged$ui_release", "onRequestDisallowInterceptTouchEvent", "getOnRequestDisallowInterceptTouchEvent$ui_release", "setOnRequestDisallowInterceptTouchEvent$ui_release", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/node/Owner;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "ICustomTabsCallback", "ICustomTabsCallbackDefault", "Landroidx/savedstate/SavedStateRegistryOwner;", "savedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "getSavedStateRegistryOwner", "()Landroidx/savedstate/SavedStateRegistryOwner;", "setSavedStateRegistryOwner", "(Landroidx/savedstate/SavedStateRegistryOwner;)V", "(Lkotlin/jvm/functions/Function0;)V", "CoroutineDebuggingKt", "_CREATION", "Landroid/view/View;", "()Landroid/view/View;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AndroidViewHolder extends ViewGroup implements NestedScrollingParent3, ComposeNodeLifecycleCallback, OwnerScope {
    public static final int IsEnabledMessage = 8;
    private static final Function1<AndroidViewHolder, Unit> WakelockPlusApiCompanion = AndroidViewHolder$Companion$OnCommitAffectingUpdate$1.ColorUtils;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Function0<Unit> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public Function0<Unit> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Function0<Unit> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final Function0<Unit> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    Function0<Unit> CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final NestedScrollDispatcher FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final NestedScrollingParentHelper Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final int[] WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final LayoutNode WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Owner ArtificialStackFrames;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final View ICustomTabsCallback;
    private Density density;
    private LifecycleOwner lifecycleOwner;
    private Modifier modifier;
    private Function1<? super Density, Unit> onDensityChanged;
    private Function1<? super Modifier, Unit> onModifierChanged;
    private Function1<? super Boolean, Unit> onRequestDisallowInterceptTouchEvent;
    private SavedStateRegistryOwner savedStateRegistryOwner;

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(View p0, View p1, int p2, int p3) {
        return ((p2 & 2) == 0 && (p2 & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public AndroidViewHolder(Context context, CompositionContext compositionContext, int i, NestedScrollDispatcher nestedScrollDispatcher, View view, Owner owner) {
        super(context);
        this.ColorUtils = i;
        this.FlutterError = nestedScrollDispatcher;
        this.ICustomTabsCallback = view;
        this.ArtificialStackFrames = owner;
        if (compositionContext != null) {
            WindowRecomposer_androidKt.IsEnabledMessage(this, compositionContext);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.CoroutineDebuggingKt = new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$update$1
            public final void FlutterError() {
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                FlutterError();
                return Unit.INSTANCE;
            }
        };
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$reset$1
            public final void IsEnabledMessageCompanion() {
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }
        };
        this.WakelockPlusApiCompanioncodec2 = new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$release$1
            public final void IsEnabledMessage() {
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }
        };
        this.modifier = Modifier.INSTANCE;
        this.density = DensityKt.IsEnabledMessage();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$runUpdate$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtils();
                return Unit.INSTANCE;
            }

            public final void ColorUtils() {
                if (this.FlutterError.ColorUtilsCompanion && this.FlutterError.isAttachedToWindow()) {
                    OwnerSnapshotObserver ownerSnapshotObserverFlutterError = AndroidViewHolder.FlutterError(this.FlutterError);
                    ownerSnapshotObserverFlutterError.ColorUtilsCompanion.ColorUtilsCompanion(this.FlutterError, AndroidViewHolder.WakelockPlusApiCompanion, this.FlutterError.CoroutineDebuggingKt);
                }
            }

            {
                super(0);
            }
        };
        this.WakelockPlusApiCodec = new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$runInvalidate$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage() {
                this.ColorUtils.getWakelockPlusApiCompanion().ICustomTabsService();
            }

            {
                super(0);
            }
        };
        this.WakelockPlusApi = new int[2];
        this.ToggleMessage = Integer.MIN_VALUE;
        this.ToggleMessageCompanion = Integer.MIN_VALUE;
        this.Messages_gKt = new NestedScrollingParentHelper();
        final LayoutNode layoutNode = new LayoutNode(false, 0, 3, null);
        layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda1 = this;
        final Modifier modifierFlutterError = OnGloballyPositionedModifierKt.FlutterError(DrawModifierKt.IsEnabledMessageCompanion(PointerInteropFilter_androidKt.IsEnabledMessageCompanion(SemanticsModifierKt.IsEnabledMessage(NestedScrollModifierKt.IsEnabledMessage(Modifier.INSTANCE, AndroidViewHolder_androidKt.FlutterError, nestedScrollDispatcher), true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$1
            public final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                IsEnabledMessage(semanticsPropertyReceiver);
                return Unit.INSTANCE;
            }
        }), this), new Function1<DrawScope, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(DrawScope drawScope) {
                IsEnabledMessage(drawScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(DrawScope drawScope) {
                AndroidViewHolder androidViewHolder = this.$IsEnabledMessage;
                LayoutNode layoutNode2 = layoutNode;
                AndroidViewHolder androidViewHolder2 = this;
                Canvas canvasIsEnabledMessageCompanion = drawScope.getFlutterError().IsEnabledMessageCompanion();
                if (androidViewHolder.getICustomTabsCallback().getVisibility() != 8) {
                    androidViewHolder.IsEnabledMessageCompanion = true;
                    Owner owner2 = layoutNode2.IEngagementSignalsCallback;
                    AndroidComposeView androidComposeView = owner2 instanceof AndroidComposeView ? (AndroidComposeView) owner2 : null;
                    if (androidComposeView != null) {
                        android.graphics.Canvas canvasColorUtilsCompanion = AndroidCanvas_androidKt.ColorUtilsCompanion(canvasIsEnabledMessageCompanion);
                        androidComposeView.IEngagementSignalsCallback();
                        AndroidViewsHandler.ColorUtils(androidViewHolder2, canvasColorUtilsCompanion);
                    }
                    androidViewHolder.IsEnabledMessageCompanion = false;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }), new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$3
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                ColorUtilsCompanion(layoutCoordinates);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(LayoutCoordinates layoutCoordinates) {
                AndroidViewHolder_androidKt.ColorUtils(this.$ColorUtilsCompanion, layoutNode);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        layoutNode.Messages_gKt = i;
        layoutNode.ColorUtilsCompanion(this.modifier.FlutterError(modifierFlutterError));
        this.onModifierChanged = new Function1<Modifier, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$1
            public final void IsEnabledMessageCompanion(Modifier modifier) {
                layoutNode.ColorUtilsCompanion(modifier.FlutterError(modifierFlutterError));
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Modifier modifier) {
                IsEnabledMessageCompanion(modifier);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        };
        layoutNode.ColorUtilsCompanion(this.density);
        this.onDensityChanged = new Function1<Density, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$2
            public final void IsEnabledMessage(Density density) {
                layoutNode.ColorUtilsCompanion(density);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Density density) {
                IsEnabledMessage(density);
                return Unit.INSTANCE;
            }

            {
                super(1);
            }
        };
        layoutNode.ICustomTabsCallbackStub = new Function1<Owner, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$3
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Owner owner2) {
                IsEnabledMessage(owner2);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(Owner owner2) {
                final AndroidComposeView androidComposeView = owner2 instanceof AndroidComposeView ? (AndroidComposeView) owner2 : null;
                if (androidComposeView != null) {
                    AndroidViewHolder androidViewHolder = this.$IsEnabledMessageCompanion;
                    final LayoutNode layoutNode2 = layoutNode;
                    androidComposeView.IEngagementSignalsCallback().IsEnabledMessage().put(androidViewHolder, layoutNode2);
                    AndroidViewHolder androidViewHolder2 = androidViewHolder;
                    androidComposeView.IEngagementSignalsCallback().addView(androidViewHolder2);
                    androidComposeView.IEngagementSignalsCallback().ColorUtilsCompanion().put(layoutNode2, androidViewHolder);
                    ViewCompat.WakelockPlusApi(androidViewHolder2, 1);
                    ViewCompat.ColorUtils(androidViewHolder2, new AccessibilityDelegateCompat() { // from class: androidx.compose.ui.platform.AndroidComposeView$addAndroidView$1
                        /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final void onInitializeAccessibilityNodeInfo(android.view.View r6, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r7) {
                            /*
                                Method dump skipped, instruction units count: 224
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView$addAndroidView$1.onInitializeAccessibilityNodeInfo(android.view.View, androidx.core.view.accessibility.AccessibilityNodeInfoCompat):void");
                        }
                    });
                }
                ViewParent parent = this.$IsEnabledMessageCompanion.getICustomTabsCallback().getParent();
                AndroidViewHolder androidViewHolder3 = this.$IsEnabledMessageCompanion;
                if (parent != androidViewHolder3) {
                    androidViewHolder3.addView(androidViewHolder3.getICustomTabsCallback());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        };
        layoutNode.ICustomTabsCallbackStubProxy = new Function1<Owner, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$4
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Owner owner2) {
                IsEnabledMessage(owner2);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(Owner owner2) {
                final AndroidComposeView androidComposeView = owner2 instanceof AndroidComposeView ? (AndroidComposeView) owner2 : null;
                if (androidComposeView != null) {
                    final AndroidViewHolder androidViewHolder = this.$ColorUtilsCompanion;
                    Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$removeAndroidView$1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Unit invoke() {
                            IsEnabledMessageCompanion();
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessageCompanion() {
                            androidComposeView.IEngagementSignalsCallback().removeViewInLayout(androidViewHolder);
                            HashMap<LayoutNode, AndroidViewHolder> mapColorUtilsCompanion = androidComposeView.IEngagementSignalsCallback().ColorUtilsCompanion();
                            TypeIntrinsics.asMutableMap(mapColorUtilsCompanion).remove(androidComposeView.IEngagementSignalsCallback().IsEnabledMessage().remove(androidViewHolder));
                            ViewCompat.WakelockPlusApi(androidViewHolder, 0);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }
                    };
                    if (!androidComposeView.ICustomTabsCallback.ColorUtils(function0)) {
                        androidComposeView.ICustomTabsCallback.FlutterError(function0);
                    }
                }
                this.$ColorUtilsCompanion.removeAllViewsInLayout();
            }

            {
                super(1);
            }
        };
        layoutNode.IsEnabledMessageCompanion(new MeasurePolicy() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5
            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                if (this.IsEnabledMessageCompanion.getChildCount() == 0) {
                    return measureScope.IsEnabledMessage(Constraints.WakelockPlusApi(j), Constraints.ToggleMessage(j), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$1
                        public final void FlutterError(Placeable.PlacementScope placementScope) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                            FlutterError(placementScope);
                            return Unit.INSTANCE;
                        }
                    });
                }
                if (Constraints.WakelockPlusApi(j) != 0) {
                    this.IsEnabledMessageCompanion.getChildAt(0).setMinimumWidth(Constraints.WakelockPlusApi(j));
                }
                if (Constraints.ToggleMessage(j) != 0) {
                    this.IsEnabledMessageCompanion.getChildAt(0).setMinimumHeight(Constraints.ToggleMessage(j));
                }
                AndroidViewHolder androidViewHolder = this.IsEnabledMessageCompanion;
                int iWakelockPlusApi = Constraints.WakelockPlusApi(j);
                int iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j);
                ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams);
                int iIsEnabledMessage = AndroidViewHolder.IsEnabledMessage(iWakelockPlusApi, iWakelockPlusApiCompanion, layoutParams.width);
                int iToggleMessage = Constraints.ToggleMessage(j);
                int iMessages_gKt = Constraints.Messages_gKt(j);
                ViewGroup.LayoutParams layoutParams2 = this.IsEnabledMessageCompanion.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2);
                androidViewHolder.measure(iIsEnabledMessage, AndroidViewHolder.IsEnabledMessage(iToggleMessage, iMessages_gKt, layoutParams2.height));
                int measuredWidth = this.IsEnabledMessageCompanion.getMeasuredWidth();
                int measuredHeight = this.IsEnabledMessageCompanion.getMeasuredHeight();
                final AndroidViewHolder androidViewHolder2 = this.IsEnabledMessageCompanion;
                final LayoutNode layoutNode2 = layoutNode;
                return measureScope.IsEnabledMessage(measuredWidth, measuredHeight, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                        ColorUtils(placementScope);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtils(Placeable.PlacementScope placementScope) {
                        AndroidViewHolder_androidKt.ColorUtils(androidViewHolder2, layoutNode2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                });
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i2) {
                return ColorUtils(i2);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i2) {
                return ColorUtils(i2);
            }

            private final int ColorUtils(int p0) {
                AndroidViewHolder androidViewHolder = this.IsEnabledMessageCompanion;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams);
                androidViewHolder.measure(iMakeMeasureSpec, AndroidViewHolder.IsEnabledMessage(0, p0, layoutParams.height));
                return this.IsEnabledMessageCompanion.getMeasuredWidth();
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i2) {
                return ColorUtilsCompanion(i2);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i2) {
                return ColorUtilsCompanion(i2);
            }

            private final int ColorUtilsCompanion(int p0) {
                AndroidViewHolder androidViewHolder = this.IsEnabledMessageCompanion;
                ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams);
                androidViewHolder.measure(AndroidViewHolder.IsEnabledMessage(0, p0, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
                return this.IsEnabledMessageCompanion.getMeasuredHeight();
            }
        });
        this.WakelockPlusApiCompanion = layoutNode;
    }

    protected final void IsEnabledMessageCompanion(Function0<Unit> function0) {
        this.CoroutineDebuggingKt = function0;
        this.ColorUtilsCompanion = true;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.invoke();
    }

    public final void setModifier(Modifier modifier) {
        if (modifier != this.modifier) {
            this.modifier = modifier;
            Function1<? super Modifier, Unit> function1 = this.onModifierChanged;
            if (function1 != null) {
                function1.invoke(modifier);
            }
        }
    }

    public final void setDensity(Density density) {
        if (density != this.density) {
            this.density = density;
            Function1<? super Density, Unit> function1 = this.onDensityChanged;
            if (function1 != null) {
                function1.invoke(density);
            }
        }
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != this.lifecycleOwner) {
            this.lifecycleOwner = lifecycleOwner;
            C0311ViewTreeLifecycleOwner.set(this, lifecycleOwner);
        }
    }

    public final void setSavedStateRegistryOwner(SavedStateRegistryOwner savedStateRegistryOwner) {
        if (savedStateRegistryOwner != this.savedStateRegistryOwner) {
            this.savedStateRegistryOwner = savedStateRegistryOwner;
            C0326ViewTreeSavedStateRegistryOwner.FlutterError(this, savedStateRegistryOwner);
        }
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return isAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void s_() {
        if (this.ICustomTabsCallback.getParent() != this) {
            addView(this.ICustomTabsCallback);
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.invoke();
        }
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void ColorUtilsCompanion() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.invoke();
        removeAllViewsInLayout();
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void FlutterError() {
        this.WakelockPlusApiCompanioncodec2.invoke();
    }

    @Override // android.view.View
    protected void onMeasure(int p0, int p1) {
        if (this.ICustomTabsCallback.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(p0), View.MeasureSpec.getSize(p1));
            return;
        }
        if (this.ICustomTabsCallback.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        this.ICustomTabsCallback.measure(p0, p1);
        setMeasuredDimension(this.ICustomTabsCallback.getMeasuredWidth(), this.ICustomTabsCallback.getMeasuredHeight());
        this.ToggleMessage = p0;
        this.ToggleMessageCompanion = p1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        this.ICustomTabsCallback.layout(0, 0, p3 - p1, p4 - p2);
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.ICustomTabsCallback.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean p0) {
        Function1<? super Boolean, Unit> function1 = this.onRequestDisallowInterceptTouchEvent;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(p0));
        }
        super.requestDisallowInterceptTouchEvent(p0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.invoke();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!isAttachedToWindow()) {
            throw new IllegalStateException("Expected AndroidViewHolder to be attached when observing reads.".toString());
        }
        this.ArtificialStackFrames.getWrite().ColorUtilsCompanion.ColorUtilsCompanion(this);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] p0, Rect p1) {
        super.invalidateChildInParent(p0, p1);
        Messages_gKt();
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View p0, View p1) {
        super.onDescendantInvalidated(p0, p1);
        Messages_gKt();
    }

    private void Messages_gKt() {
        if (this.IsEnabledMessageCompanion) {
            View view = this.ICustomTabsCallback;
            final Function0<Unit> function0 = this.WakelockPlusApiCodec;
            view.postOnAnimation(new Runnable() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
            return;
        }
        this.WakelockPlusApiCompanion.ICustomTabsService();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int p0) {
        super.onWindowVisibilityChanged(p0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(Region p0) {
        if (p0 == null) {
            return true;
        }
        getLocationInWindow(this.WakelockPlusApi);
        int[] iArr = this.WakelockPlusApi;
        int i = iArr[0];
        int i2 = iArr[1];
        int width = getWidth();
        p0.op(i, i2, i + width, this.WakelockPlusApi[1] + getHeight(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(View p0, int p1, int p2, int p3, int p4, int p5, int[] p6) {
        if (isNestedScrollingEnabled()) {
            long jFlutterError = this.FlutterError.FlutterError(OffsetKt.ColorUtils(AndroidViewHolder_androidKt.IsEnabledMessage(p1), AndroidViewHolder_androidKt.IsEnabledMessage(p2)), OffsetKt.ColorUtils(AndroidViewHolder_androidKt.IsEnabledMessage(p3), AndroidViewHolder_androidKt.IsEnabledMessage(p4)), AndroidViewHolder_androidKt.FlutterError(p5));
            p6[0] = NestedScrollInteropConnectionKt.FlutterError(Offset.ToggleMessage(jFlutterError));
            p6[1] = NestedScrollInteropConnectionKt.FlutterError(Offset.Messages_gKt(jFlutterError));
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(View p0, int p1, int p2, int p3, int p4, int p5) {
        if (isNestedScrollingEnabled()) {
            this.FlutterError.FlutterError(OffsetKt.ColorUtils(AndroidViewHolder_androidKt.IsEnabledMessage(p1), AndroidViewHolder_androidKt.IsEnabledMessage(p2)), OffsetKt.ColorUtils(AndroidViewHolder_androidKt.IsEnabledMessage(p3), AndroidViewHolder_androidKt.IsEnabledMessage(p4)), AndroidViewHolder_androidKt.FlutterError(p5));
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View p0, int p1, int p2, int[] p3, int p4) {
        if (isNestedScrollingEnabled()) {
            long jColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(OffsetKt.ColorUtils(AndroidViewHolder_androidKt.IsEnabledMessage(p1), AndroidViewHolder_androidKt.IsEnabledMessage(p2)), AndroidViewHolder_androidKt.FlutterError(p4));
            p3[0] = NestedScrollInteropConnectionKt.FlutterError(Offset.ToggleMessage(jColorUtilsCompanion));
            p3[1] = NestedScrollInteropConnectionKt.FlutterError(Offset.Messages_gKt(jColorUtilsCompanion));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View p0, float p1, float p2, boolean p3) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        long jIsEnabledMessage = VelocityKt.IsEnabledMessage(AndroidViewHolder_androidKt.IsEnabledMessageCompanion(p1), AndroidViewHolder_androidKt.IsEnabledMessageCompanion(p2));
        CoroutineScope coroutineScopeInvoke = this.FlutterError.IsEnabledMessageCompanion.invoke();
        if (coroutineScopeInvoke != null) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScopeInvoke, null, null, new AnonymousClass1(p3, this, jIsEnabledMessage, null), 3, null);
            return false;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AndroidViewHolder.android.kt", FlutterError = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {560, 565}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long ColorUtils;
        final /* synthetic */ boolean ColorUtilsCompanion;
        final /* synthetic */ AndroidViewHolder FlutterError;
        int IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.IsEnabledMessageCompanion;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!this.ColorUtilsCompanion) {
                    NestedScrollDispatcher nestedScrollDispatcher = this.FlutterError.FlutterError;
                    Velocity.Companion companion = Velocity.INSTANCE;
                    this.IsEnabledMessageCompanion = 1;
                    if (nestedScrollDispatcher.FlutterError(Velocity.Companion.FlutterError(), this.ColorUtils, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    NestedScrollDispatcher nestedScrollDispatcher2 = this.FlutterError.FlutterError;
                    long j = this.ColorUtils;
                    Velocity.Companion companion2 = Velocity.INSTANCE;
                    this.IsEnabledMessageCompanion = 2;
                    if (nestedScrollDispatcher2.FlutterError(j, Velocity.Companion.FlutterError(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, AndroidViewHolder androidViewHolder, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtilsCompanion = z;
            this.FlutterError = androidViewHolder;
            this.ColorUtils = j;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View p0, float p1, float p2) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        long jIsEnabledMessage = VelocityKt.IsEnabledMessage(AndroidViewHolder_androidKt.IsEnabledMessageCompanion(p1), AndroidViewHolder_androidKt.IsEnabledMessageCompanion(p2));
        CoroutineScope coroutineScopeInvoke = this.FlutterError.IsEnabledMessageCompanion.invoke();
        if (coroutineScopeInvoke != null) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScopeInvoke, null, null, new C03001(jIsEnabledMessage, null), 3, null);
            return false;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AndroidViewHolder.android.kt", FlutterError = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {578}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C03001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        final /* synthetic */ long IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.ColorUtils = 1;
                if (AndroidViewHolder.this.FlutterError.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidViewHolder.this.new C03001(this.IsEnabledMessageCompanion, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03001(long j, Continuation<? super C03001> continuation) {
            super(2, continuation);
            this.IsEnabledMessageCompanion = j;
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.ICustomTabsCallback.isNestedScrollingEnabled();
    }

    public static final /* synthetic */ OwnerSnapshotObserver FlutterError(AndroidViewHolder androidViewHolder) {
        if (!androidViewHolder.isAttachedToWindow()) {
            throw new IllegalStateException("Expected AndroidViewHolder to be attached when observing reads.".toString());
        }
        return androidViewHolder.ArtificialStackFrames.getWrite();
    }

    public static final /* synthetic */ int IsEnabledMessage(int i, int i2, int i3) {
        if (i3 >= 0 || i == i2) {
            return View.MeasureSpec.makeMeasureSpec(RangesKt.coerceIn(i3, i, i2), 1073741824);
        }
        if (i3 == -2 && i2 != Integer.MAX_VALUE) {
            return View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
        }
        if (i3 == -1 && i2 != Integer.MAX_VALUE) {
            return View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(0, 0);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        NestedScrollingParentHelper nestedScrollingParentHelper = this.Messages_gKt;
        return nestedScrollingParentHelper.IsEnabledMessageCompanion | nestedScrollingParentHelper.ColorUtilsCompanion;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(View p0, View p1, int p2, int p3) {
        NestedScrollingParentHelper nestedScrollingParentHelper = this.Messages_gKt;
        if (p3 == 1) {
            nestedScrollingParentHelper.IsEnabledMessageCompanion = p2;
        } else {
            nestedScrollingParentHelper.ColorUtilsCompanion = p2;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View p0, int p1) {
        NestedScrollingParentHelper nestedScrollingParentHelper = this.Messages_gKt;
        if (p1 == 1) {
            nestedScrollingParentHelper.IsEnabledMessageCompanion = 0;
        } else {
            nestedScrollingParentHelper.ColorUtilsCompanion = 0;
        }
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(Function1<? super Boolean, Unit> function1) {
        this.onRequestDisallowInterceptTouchEvent = function1;
    }

    public final void setOnModifierChanged$ui_release(Function1<? super Modifier, Unit> function1) {
        this.onModifierChanged = function1;
    }

    public final void setOnDensityChanged$ui_release(Function1<? super Density, Unit> function1) {
        this.onDensityChanged = function1;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final View getICustomTabsCallback() {
        return this.ICustomTabsCallback;
    }

    public final SavedStateRegistryOwner getSavedStateRegistryOwner() {
        return this.savedStateRegistryOwner;
    }

    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.onRequestDisallowInterceptTouchEvent;
    }

    public final Function1<Modifier, Unit> getOnModifierChanged$ui_release() {
        return this.onModifierChanged;
    }

    public final Function1<Density, Unit> getOnDensityChanged$ui_release() {
        return this.onDensityChanged;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final LayoutNode getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    public final Density getDensity() {
        return this.density;
    }
}
