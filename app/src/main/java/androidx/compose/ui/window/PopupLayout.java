package androidx.compose.ui.window;

import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.ObserverHandle;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.R;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.ViewRootForInspector;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.view.C0311ViewTreeLifecycleOwner;
import androidx.view.C0315ViewTreeViewModelStoreOwner;
import androidx.view.C0326ViewTreeSavedStateRegistryOwner;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.material.badge.BadgeDrawable;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 y2\u00020\u00012\u00020\u0002:\u0001yBQ\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u0019\u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0004H\u0014¢\u0006\u0004\b$\u0010#J\u0019\u0010&\u001a\u00020\u001c2\b\u0010\u0005\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b(\u0010)J(\u0010.\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*2\u0011\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b,¢\u0006\u0004\b.\u0010/J\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010)J\u0017\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0018H\u0016¢\u0006\u0004\b1\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u000202H\u0002¢\u0006\u0004\b\u001f\u00103J\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u000204H\u0002¢\u0006\u0004\b\u001f\u00105J5\u0010\u0016\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u000204¢\u0006\u0004\b\u0016\u00106J\u000f\u0010\u0016\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0016\u0010#J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010#R\u001b\u0010\u0016\u001a\u00020\u001c8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b\u0019\u00109R\u0014\u0010:\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b:\u0010;R<\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b,2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b(\u0010@R\u0014\u0010\u001f\u001a\u00020A8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010BR\u0017\u0010(\u001a\u00020C8\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b>\u0010DR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010>\u001a\u00020H8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b(\u0010IR\u0018\u00107\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bK\u0010LR/\u0010<\u001a\u0004\u0018\u00010M2\b\u0010\u0005\u001a\u0004\u0018\u00010M8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010=\u001a\u0004\bG\u0010O\"\u0004\b(\u0010PR\"\u0010Q\u001a\u0002048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u00105R2\u0010]\u001a\u0004\u0018\u00010V2\b\u0010W\u001a\u0004\u0018\u00010V8G@GX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\bX\u0010=\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010a\u001a\u00020\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u0014\u0010h\u001a\u00020g8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010N\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bj\u0010kR$\u0010E\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001c8\u0015@RX\u0095\u000e¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\b:\u00109R\u0014\u0010^\u001a\u00020n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\"\u0010q\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0014\u0010K\u001a\u00020w8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b`\u0010x\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/window/PopupLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "Lkotlin/Function0;", "", "p0", "Landroidx/compose/ui/window/PopupProperties;", "p1", "", "p2", "Landroid/view/View;", "p3", "Landroidx/compose/ui/unit/Density;", "p4", "Landroidx/compose/ui/window/PopupPositionProvider;", "p5", "Ljava/util/UUID;", "p6", "Landroidx/compose/ui/window/PopupLayoutHelper;", "p7", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupProperties;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/window/PopupPositionProvider;Ljava/util/UUID;Landroidx/compose/ui/window/PopupLayoutHelper;)V", "FlutterError", "(Landroidx/compose/runtime/Composer;I)V", "", "ColorUtils", "(I)V", "Landroid/view/KeyEvent;", "", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "ColorUtilsCompanion", "(ZIIII)V", "(II)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "IsEnabledMessageCompanion", "(Z)V", "Landroidx/compose/runtime/CompositionContext;", "parent", "Landroidx/compose/runtime/Composable;", "content", "setContent", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "layoutDirection", "setLayoutDirection", "Landroidx/compose/ui/window/SecureFlagPolicy;", "(Landroidx/compose/ui/window/SecureFlagPolicy;)V", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupProperties;Ljava/lang/String;Landroidx/compose/ui/unit/LayoutDirection;)V", "ToggleMessageCompanion", "Landroidx/compose/runtime/State;", "()Z", "IsEnabledMessage", "Landroid/view/View;", "WakelockPlusApi", "Landroidx/compose/runtime/MutableState;", "ToggleMessage", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "", "[I", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lkotlin/jvm/functions/Function0;", "Messages_gKt", "Landroid/view/WindowManager$LayoutParams;", "Landroid/view/WindowManager$LayoutParams;", "Landroidx/compose/ui/unit/IntRect;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "parentLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getParentLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setParentLayoutDirection", "Landroidx/compose/ui/unit/IntSize;", "<set-?>", "popupContentSize$delegate", "getPopupContentSize-bOM6tXw", "()Landroidx/compose/ui/unit/IntSize;", "setPopupContentSize-fhxjrPA", "(Landroidx/compose/ui/unit/IntSize;)V", "popupContentSize", "ArtificialStackFrames", "Landroidx/compose/ui/window/PopupLayoutHelper;", "WakelockPlusApiCompanion", "positionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "getPositionProvider", "()Landroidx/compose/ui/window/PopupPositionProvider;", "setPositionProvider", "(Landroidx/compose/ui/window/PopupPositionProvider;)V", "Landroid/graphics/Rect;", "WakelockPlusApiCodec", "Landroid/graphics/Rect;", "ICustomTabsCallback", "Landroidx/compose/ui/window/PopupProperties;", "_CREATION", "Z", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "ICustomTabsCallbackDefault", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "testTag", "Ljava/lang/String;", "getTestTag", "()Ljava/lang/String;", "setTestTag", "(Ljava/lang/String;)V", "Landroid/view/WindowManager;", "Landroid/view/WindowManager;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PopupLayout extends AbstractComposeView implements ViewRootForInspector {
    private static final Companion Companion = new Companion(null);
    public static final int FlutterError = 8;
    private static final Function1<PopupLayout, Unit> Messages_gKt = new Function1<PopupLayout, Unit>() { // from class: androidx.compose.ui.window.PopupLayout$Companion$onCommitAffectingPopupPosition$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(PopupLayout popupLayout) {
            IsEnabledMessage(popupLayout);
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessage(PopupLayout popupLayout) {
            if (popupLayout.isAttachedToWindow()) {
                popupLayout.IsEnabledMessageCompanion();
            }
        }
    };

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final PopupLayoutHelper WakelockPlusApiCompanion;
    final int[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private PopupProperties WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final SnapshotStateObserver ArtificialStackFrames;
    final View IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final WindowManager.LayoutParams ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final State FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableState ColorUtils;
    private final Rect WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final WindowManager WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private Function0<Unit> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableState WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private IntRect ToggleMessageCompanion;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private LayoutDirection parentLayoutDirection;

    /* JADX INFO: renamed from: popupContentSize$delegate, reason: from kotlin metadata */
    private final MutableState popupContentSize;
    private PopupPositionProvider positionProvider;
    private String testTag;

    @Override // android.view.View
    public final void setLayoutDirection(int layoutDirection) {
    }

    public /* synthetic */ PopupLayout(Function0 function0, PopupProperties popupProperties, String str, View view, Density density, PopupPositionProvider popupPositionProvider, UUID uuid, PopupLayoutHelper popupLayoutHelper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        PopupLayoutHelper popupLayoutHelper2;
        PopupLayoutHelperImpl popupLayoutHelperImpl;
        if ((i & 128) != 0) {
            if (Build.VERSION.SDK_INT >= 29) {
                popupLayoutHelperImpl = new PopupLayoutHelperImpl29();
            } else {
                popupLayoutHelperImpl = new PopupLayoutHelperImpl();
            }
            popupLayoutHelper2 = popupLayoutHelperImpl;
        } else {
            popupLayoutHelper2 = popupLayoutHelper;
        }
        this(function0, popupProperties, str, view, density, popupPositionProvider, uuid, popupLayoutHelper2);
    }

    private PopupLayout(Function0<Unit> function0, PopupProperties popupProperties, String str, View view, Density density, PopupPositionProvider popupPositionProvider, UUID uuid, PopupLayoutHelper popupLayoutHelper) {
        super(view.getContext(), null, 0, 6, null);
        this.Messages_gKt = function0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = popupProperties;
        this.testTag = str;
        this.IsEnabledMessage = view;
        this.WakelockPlusApiCompanion = popupLayoutHelper;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "");
        this.WakelockPlusApiCompanioncodec2 = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.flags &= -8552473;
        layoutParams.flags |= 262144;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.FlutterError));
        this.ToggleMessage = layoutParams;
        this.positionProvider = popupPositionProvider;
        this.parentLayoutDirection = LayoutDirection.Ltr;
        this.popupContentSize = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.WakelockPlusApi = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.FlutterError = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Boolean>() { // from class: androidx.compose.ui.window.PopupLayout$canCalculatePosition$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf((this.ColorUtilsCompanion.Messages_gKt() == null || this.ColorUtilsCompanion.m7getPopupContentSizebOM6tXw() == null) ? false : true);
            }

            {
                super(0);
            }
        });
        float fFlutterError = Dp.FlutterError(8.0f);
        this.IsEnabledMessageCompanion = fFlutterError;
        this.WakelockPlusApiCodec = new Rect();
        this.ArtificialStackFrames = new SnapshotStateObserver(new PopupLayout$snapshotStateObserver$1(this));
        setId(android.R.id.content);
        PopupLayout popupLayout = this;
        C0311ViewTreeLifecycleOwner.set(popupLayout, C0311ViewTreeLifecycleOwner.get(view));
        C0315ViewTreeViewModelStoreOwner.set(popupLayout, C0315ViewTreeViewModelStoreOwner.get(view));
        C0326ViewTreeSavedStateRegistryOwner.FlutterError(popupLayout, C0326ViewTreeSavedStateRegistryOwner.ColorUtils(view));
        int i = R.id.IPostMessageServiceDefault;
        StringBuilder sb = new StringBuilder("Popup:");
        sb.append(uuid);
        setTag(i, sb.toString());
        setClipChildren(false);
        setElevation(density.IsEnabledMessageCompanion(fFlutterError));
        setOutlineProvider(new ViewOutlineProvider() { // from class: androidx.compose.ui.window.PopupLayout.2
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View p0, Outline p1) {
                p1.setRect(0, 0, p0.getWidth(), p0.getHeight());
                p1.setAlpha(0.0f);
            }
        });
        ComposableSingletons$AndroidPopup_androidKt composableSingletons$AndroidPopup_androidKt = ComposableSingletons$AndroidPopup_androidKt.ColorUtilsCompanion;
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(ComposableSingletons$AndroidPopup_androidKt.IsEnabledMessage(), null, 2, null);
        this.ColorUtilsCompanion = new int[2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final IntSize m7getPopupContentSizebOM6tXw() {
        return (IntSize) this.popupContentSize.getIsEnabledMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LayoutCoordinates Messages_gKt() {
        return (LayoutCoordinates) this.WakelockPlusApi.getIsEnabledMessage();
    }

    private final Function2<Composer, Integer, Unit> ToggleMessage() {
        return (Function2) this.ColorUtils.getIsEnabledMessage();
    }

    public final void setContent(CompositionContext parent, Function2<? super Composer, ? super Integer, Unit> content) {
        setParentCompositionContext(parent);
        IsEnabledMessageCompanion(content);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void FlutterError(Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-857613600);
        ToggleMessage().invoke(composerFlutterError, 0);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.PopupLayout$Content$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.IsEnabledMessageCompanion.FlutterError(composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        SnapshotStateObserver snapshotStateObserver = this.ArtificialStackFrames;
        Snapshot.Companion companion = Snapshot.INSTANCE;
        snapshotStateObserver.IsEnabledMessage = Snapshot.Companion.ColorUtils(snapshotStateObserver.IsEnabledMessageCompanion);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObserverHandle observerHandle = this.ArtificialStackFrames.IsEnabledMessage;
        if (observerHandle != null) {
            observerHandle.IsEnabledMessageCompanion();
        }
        this.ArtificialStackFrames.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void ColorUtils(int p0, int p1) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.getMessages_gKt()) {
            super.ColorUtils(p0, p1);
            return;
        }
        super.ColorUtils(View.MeasureSpec.makeMeasureSpec(MathKt.roundToInt(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(MathKt.roundToInt(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void ColorUtilsCompanion(boolean p0, int p1, int p2, int p3, int p4) {
        View childAt;
        super.ColorUtilsCompanion(p0, p1, p2, p3, p4);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.getMessages_gKt() || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.ToggleMessage.width = childAt.getMeasuredWidth();
        this.ToggleMessage.height = childAt.getMeasuredHeight();
        this.WakelockPlusApiCompanion.ColorUtils(this.WakelockPlusApiCompanioncodec2, this, this.ToggleMessage);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent p0) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (p0.getKeyCode() == 4 && this.WakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtils()) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(p0);
            }
            if (p0.getAction() == 0 && p0.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(p0, this);
                }
                return true;
            }
            if (p0.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(p0) && !p0.isCanceled()) {
                Function0<Unit> function0 = this.Messages_gKt;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(p0);
    }

    private final void ColorUtilsCompanion(boolean p0) {
        int i;
        if (!p0) {
            i = this.ToggleMessage.flags | 8;
        } else {
            i = this.ToggleMessage.flags & (-9);
        }
        ColorUtils(i);
    }

    private final void ColorUtilsCompanion(SecureFlagPolicy p0) {
        int i;
        if (SecureFlagPolicy_androidKt.IsEnabledMessageCompanion(p0, AndroidPopup_androidKt.IsEnabledMessageCompanion(this.IsEnabledMessage))) {
            i = this.ToggleMessage.flags | 8192;
        } else {
            i = this.ToggleMessage.flags & (-8193);
        }
        ColorUtils(i);
    }

    private final void IsEnabledMessageCompanion(boolean p0) {
        int i;
        if (p0) {
            i = this.ToggleMessage.flags & AppToAppConstants.ERROR_SESSION_INITATE_TIMED_OUT;
        } else {
            i = this.ToggleMessage.flags | 512;
        }
        ColorUtils(i);
    }

    public final void FlutterError(Function0<Unit> p0, PopupProperties p1, String p2, LayoutDirection p3) {
        this.Messages_gKt = p0;
        if (p1.getMessages_gKt() && !this.WakelockPlusApiCompanionExternalSyntheticLambda1.getMessages_gKt()) {
            this.ToggleMessage.width = -2;
            this.ToggleMessage.height = -2;
            this.WakelockPlusApiCompanion.ColorUtils(this.WakelockPlusApiCompanioncodec2, this, this.ToggleMessage);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p1;
        this.testTag = p2;
        ColorUtilsCompanion(p1.getColorUtilsCompanion());
        ColorUtilsCompanion(p1.getWakelockPlusApiCompanion());
        IsEnabledMessageCompanion(p1.getIsEnabledMessageCompanion());
        ColorUtilsCompanion(p3);
    }

    private final void ColorUtils(int p0) {
        this.ToggleMessage.flags = p0;
        this.WakelockPlusApiCompanion.ColorUtils(this.WakelockPlusApiCompanioncodec2, this, this.ToggleMessage);
    }

    public final void FlutterError() {
        LayoutCoordinates layoutCoordinatesMessages_gKt = Messages_gKt();
        if (layoutCoordinatesMessages_gKt == null) {
            return;
        }
        long jToggleMessageCompanion = layoutCoordinatesMessages_gKt.ToggleMessageCompanion();
        long jToggleMessage = LayoutCoordinatesKt.ToggleMessage(layoutCoordinatesMessages_gKt);
        IntRect intRectIsEnabledMessageCompanion = IntRectKt.IsEnabledMessageCompanion(IntOffsetKt.ColorUtilsCompanion(MathKt.roundToInt(Offset.ToggleMessage(jToggleMessage)), MathKt.roundToInt(Offset.Messages_gKt(jToggleMessage))), jToggleMessageCompanion);
        if (Intrinsics.areEqual(intRectIsEnabledMessageCompanion, this.ToggleMessageCompanion)) {
            return;
        }
        this.ToggleMessageCompanion = intRectIsEnabledMessageCompanion;
        IsEnabledMessageCompanion();
    }

    public final void IsEnabledMessageCompanion() {
        IntSize intSizeM7getPopupContentSizebOM6tXw;
        final IntRect intRect = this.ToggleMessageCompanion;
        if (intRect == null || (intSizeM7getPopupContentSizebOM6tXw = m7getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        final long j = intSizeM7getPopupContentSizebOM6tXw.ColorUtils;
        Rect rect = this.WakelockPlusApiCodec;
        this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.IsEnabledMessage, rect);
        IntRect intRectColorUtils = AndroidPopup_androidKt.ColorUtils(rect);
        final long jFlutterError = IntSizeKt.FlutterError(intRectColorUtils.IsEnabledMessage - intRectColorUtils.ColorUtilsCompanion, intRectColorUtils.IsEnabledMessageCompanion - intRectColorUtils.ColorUtils);
        final Ref.LongRef longRef = new Ref.LongRef();
        IntOffset.Companion companion = IntOffset.INSTANCE;
        longRef.element = IntOffset.Companion.FlutterError();
        this.ArtificialStackFrames.ColorUtilsCompanion(this, Messages_gKt, new Function0<Unit>() { // from class: androidx.compose.ui.window.PopupLayout$updatePosition$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtils();
                return Unit.INSTANCE;
            }

            public final void ColorUtils() {
                longRef.element = this.getPositionProvider().ColorUtils(intRect, jFlutterError, this.getParentLayoutDirection(), j);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        this.ToggleMessage.x = IntOffset.ColorUtilsCompanion(longRef.element);
        this.ToggleMessage.y = IntOffset.ToggleMessageCompanion(longRef.element);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessage()) {
            this.WakelockPlusApiCompanion.FlutterError(this, IntSize.ColorUtilsCompanion(jFlutterError), IntSize.IsEnabledMessageCompanion(jFlutterError));
        }
        this.WakelockPlusApiCompanion.ColorUtils(this.WakelockPlusApiCompanioncodec2, this, this.ToggleMessage);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent p0) {
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.getFlutterError()) {
            return super.onTouchEvent(p0);
        }
        if (p0 != null && p0.getAction() == 0 && (p0.getX() < 0.0f || p0.getX() >= getWidth() || p0.getY() < 0.0f || p0.getY() >= getHeight())) {
            Function0<Unit> function0 = this.Messages_gKt;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (p0 == null || p0.getAction() != 4) {
            return super.onTouchEvent(p0);
        }
        Function0<Unit> function02 = this.Messages_gKt;
        if (function02 != null) {
            function02.invoke();
        }
        return true;
    }

    private final void ColorUtilsCompanion(LayoutDirection p0) {
        int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i2);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/window/PopupLayout$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/window/PopupLayout;", "", "Messages_gKt", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m8setPopupContentSizefhxjrPA(IntSize intSize) {
        this.popupContentSize.IsEnabledMessage(intSize);
    }

    final void IsEnabledMessageCompanion(LayoutCoordinates layoutCoordinates) {
        this.WakelockPlusApi.IsEnabledMessage(layoutCoordinates);
    }

    public final boolean ColorUtils() {
        return ((Boolean) this.FlutterError.getIsEnabledMessage()).booleanValue();
    }

    private final void IsEnabledMessageCompanion(Function2<? super Composer, ? super Integer, Unit> function2) {
        this.ColorUtils.IsEnabledMessage(function2);
    }

    public final void setTestTag(String str) {
        this.testTag = str;
    }

    public final void setPositionProvider(PopupPositionProvider popupPositionProvider) {
        this.positionProvider = popupPositionProvider;
    }

    public final void setParentLayoutDirection(LayoutDirection layoutDirection) {
        this.parentLayoutDirection = layoutDirection;
    }

    public final String getTestTag() {
        return this.testTag;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final PopupPositionProvider getPositionProvider() {
        return this.positionProvider;
    }

    public final LayoutDirection getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }
}
