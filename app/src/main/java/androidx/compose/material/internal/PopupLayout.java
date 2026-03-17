package androidx.compose.material.internal;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.R;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.ViewRootForInspector;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import androidx.view.C0311ViewTreeLifecycleOwner;
import androidx.view.C0315ViewTreeViewModelStoreOwner;
import androidx.view.C0326ViewTreeSavedStateRegistryOwner;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.material.badge.BadgeDrawable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BG\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010#\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020)¢\u0006\u0004\b,\u0010-J\r\u0010,\u001a\u00020\u0005¢\u0006\u0004\b,\u0010\u001bR\u001b\u00101\u001a\u00020\u000b8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b/\u00100R\u0014\u0010/\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u00102R<\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b!2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b\u0015\u00105\"\u0004\b1\u00106R\u0014\u0010,\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u0010*\u001a\u0002098\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b:\u0010;R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020>8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010?R/\u0010H\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\bC\u00104\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020)8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010+R2\u0010T\u001a\u0004\u0018\u00010N2\b\u0010B\u001a\u0004\u0018\u00010N8G@GX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\bO\u00104\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0014\u00103\u001a\u00020[8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010\\R$\u00107\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b8\u0015@RX\u0095\u000e¢\u0006\f\n\u0004\b]\u00108\u001a\u0004\b1\u00100R\"\u0010^\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0014\u0010:\u001a\u00020[8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bd\u0010\\R\u0014\u0010g\u001a\u00020e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u0010f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/internal/PopupLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/Function0;", "", "p0", "", "p1", "Landroid/view/View;", "p2", "", "p3", "Landroidx/compose/ui/unit/Density;", "p4", "Landroidx/compose/ui/window/PopupPositionProvider;", "p5", "Ljava/util/UUID;", "p6", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroid/view/View;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/window/PopupPositionProvider;Ljava/util/UUID;)V", "FlutterError", "(Landroidx/compose/runtime/Composer;I)V", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "onGlobalLayout", "()V", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/compose/runtime/CompositionContext;", "parent", "Landroidx/compose/runtime/Composable;", "content", "setContent", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "", "layoutDirection", "setLayoutDirection", "(I)V", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/runtime/State;", "ColorUtils", "()Z", "IsEnabledMessage", "Landroid/view/View;", "ToggleMessage", "Landroidx/compose/runtime/MutableState;", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "WakelockPlusApi", "Z", "Landroidx/compose/ui/unit/Dp;", "Messages_gKt", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function0;", "Landroid/view/WindowManager$LayoutParams;", "Landroid/view/WindowManager$LayoutParams;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/unit/IntRect;", "<set-?>", "parentBounds$delegate", "getParentBounds", "()Landroidx/compose/ui/unit/IntRect;", "setParentBounds", "(Landroidx/compose/ui/unit/IntRect;)V", "parentBounds", "parentLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getParentLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setParentLayoutDirection", "Landroidx/compose/ui/unit/IntSize;", "popupContentSize$delegate", "getPopupContentSize-bOM6tXw", "()Landroidx/compose/ui/unit/IntSize;", "setPopupContentSize-fhxjrPA", "(Landroidx/compose/ui/unit/IntSize;)V", "popupContentSize", "positionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "getPositionProvider", "()Landroidx/compose/ui/window/PopupPositionProvider;", "setPositionProvider", "(Landroidx/compose/ui/window/PopupPositionProvider;)V", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "ArtificialStackFrames", "testTag", "Ljava/lang/String;", "getTestTag", "()Ljava/lang/String;", "setTestTag", "(Ljava/lang/String;)V", "WakelockPlusApiCodec", "Landroid/view/WindowManager;", "Landroid/view/WindowManager;", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PopupLayout extends AbstractComposeView implements ViewRootForInspector, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final WindowManager.LayoutParams WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final State IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final WindowManager WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final View ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableState FlutterError;
    private Function0<Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Rect Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Rect ToggleMessage;

    /* JADX INFO: renamed from: parentBounds$delegate, reason: from kotlin metadata */
    private final MutableState parentBounds;
    private LayoutDirection parentLayoutDirection;

    /* JADX INFO: renamed from: popupContentSize$delegate, reason: from kotlin metadata */
    private final MutableState popupContentSize;
    private PopupPositionProvider positionProvider;
    private String testTag;

    @Override // android.view.View
    public final void setLayoutDirection(int layoutDirection) {
    }

    public PopupLayout(Function0<Unit> function0, String str, View view, boolean z, Density density, PopupPositionProvider popupPositionProvider, UUID uuid) {
        int i;
        super(view.getContext(), null, 0, 6, null);
        this.ToggleMessageCompanion = function0;
        this.testTag = str;
        this.ColorUtils = view;
        this.IsEnabledMessageCompanion = z;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "");
        this.WakelockPlusApiCompanioncodec2 = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.flags = 393216;
        if (z) {
            i = layoutParams.flags & (-9);
        } else {
            i = layoutParams.flags | 8;
        }
        layoutParams.flags = i;
        layoutParams.softInputMode = 1;
        layoutParams.type = 1000;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.FlutterError));
        this.WakelockPlusApiCompanion = layoutParams;
        this.positionProvider = popupPositionProvider;
        this.parentLayoutDirection = LayoutDirection.Ltr;
        this.parentBounds = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.popupContentSize = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.IsEnabledMessage = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Boolean>() { // from class: androidx.compose.material.internal.PopupLayout$canCalculatePosition$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf((this.IsEnabledMessage.getParentBounds() == null || this.IsEnabledMessage.m3getPopupContentSizebOM6tXw() == null) ? false : true);
            }

            {
                super(0);
            }
        });
        float fFlutterError = Dp.FlutterError(8.0f);
        this.ColorUtilsCompanion = fFlutterError;
        this.ToggleMessage = new Rect();
        this.Messages_gKt = new Rect();
        setId(android.R.id.content);
        PopupLayout popupLayout = this;
        C0311ViewTreeLifecycleOwner.set(popupLayout, C0311ViewTreeLifecycleOwner.get(view));
        C0315ViewTreeViewModelStoreOwner.set(popupLayout, C0315ViewTreeViewModelStoreOwner.get(view));
        C0326ViewTreeSavedStateRegistryOwner.FlutterError(popupLayout, C0326ViewTreeSavedStateRegistryOwner.ColorUtils(view));
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        int i2 = R.id.IPostMessageServiceDefault;
        StringBuilder sb = new StringBuilder("Popup:");
        sb.append(uuid);
        setTag(i2, sb.toString());
        setClipChildren(false);
        setElevation(density.IsEnabledMessageCompanion(fFlutterError));
        setOutlineProvider(new ViewOutlineProvider() { // from class: androidx.compose.material.internal.PopupLayout.2
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View p0, Outline p1) {
                p1.setRect(0, 0, p0.getWidth(), p0.getHeight());
                p1.setAlpha(0.0f);
            }
        });
        ComposableSingletons$ExposedDropdownMenuPopup_androidKt composableSingletons$ExposedDropdownMenuPopup_androidKt = ComposableSingletons$ExposedDropdownMenuPopup_androidKt.ColorUtilsCompanion;
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(ComposableSingletons$ExposedDropdownMenuPopup_androidKt.ColorUtilsCompanion(), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final IntRect getParentBounds() {
        return (IntRect) this.parentBounds.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final IntSize m3getPopupContentSizebOM6tXw() {
        return (IntSize) this.popupContentSize.getIsEnabledMessage();
    }

    private final Function2<Composer, Integer, Unit> FlutterError() {
        return (Function2) this.FlutterError.getIsEnabledMessage();
    }

    public final void setContent(CompositionContext parent, Function2<? super Composer, ? super Integer, Unit> content) {
        setParentCompositionContext(parent);
        IsEnabledMessage(content);
        this.WakelockPlusApi = true;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void FlutterError(Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-864350873);
        FlutterError().invoke(composerFlutterError, 0);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.internal.PopupLayout$Content$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.ColorUtils.FlutterError(composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent p0) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (p0.getKeyCode() == 4) {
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
                Function0<Unit> function0 = this.ToggleMessageCompanion;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(p0);
    }

    public final void IsEnabledMessageCompanion(Function0<Unit> p0, String p1, LayoutDirection p2) {
        this.ToggleMessageCompanion = p0;
        this.testTag = p1;
        ColorUtilsCompanion(p2);
    }

    public final void IsEnabledMessageCompanion() {
        IntSize intSizeM3getPopupContentSizebOM6tXw;
        IntRect parentBounds = getParentBounds();
        if (parentBounds == null || (intSizeM3getPopupContentSizebOM6tXw = m3getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long j = intSizeM3getPopupContentSizebOM6tXw.ColorUtils;
        Rect rect = this.ToggleMessage;
        this.ColorUtils.getWindowVisibleDisplayFrame(rect);
        IntRect intRectIsEnabledMessage = RectHelper_androidKt.IsEnabledMessage(rect);
        long jColorUtils = this.positionProvider.ColorUtils(parentBounds, IntSizeKt.FlutterError(intRectIsEnabledMessage.IsEnabledMessage - intRectIsEnabledMessage.ColorUtilsCompanion, intRectIsEnabledMessage.IsEnabledMessageCompanion - intRectIsEnabledMessage.ColorUtils), this.parentLayoutDirection, j);
        this.WakelockPlusApiCompanion.x = IntOffset.ColorUtilsCompanion(jColorUtils);
        this.WakelockPlusApiCompanion.y = IntOffset.ToggleMessageCompanion(jColorUtils);
        this.WakelockPlusApiCompanioncodec2.updateViewLayout(this, this.WakelockPlusApiCompanion);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent p0) {
        if (p0 == null) {
            return super.onTouchEvent(p0);
        }
        if ((p0.getAction() == 0 && (p0.getX() < 0.0f || p0.getX() >= getWidth() || p0.getY() < 0.0f || p0.getY() >= getHeight())) || p0.getAction() == 4) {
            boolean z = p0.getRawX() == 0.0f && p0.getRawY() == 0.0f;
            if (getParentBounds() == null || !z) {
                Function0<Unit> function0 = this.ToggleMessageCompanion;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.onTouchEvent(p0);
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

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.ColorUtils.getWindowVisibleDisplayFrame(this.Messages_gKt);
        if (Intrinsics.areEqual(this.Messages_gKt, this.ToggleMessage)) {
            return;
        }
        IsEnabledMessageCompanion();
    }

    public final void setParentBounds(IntRect intRect) {
        this.parentBounds.IsEnabledMessage(intRect);
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m4setPopupContentSizefhxjrPA(IntSize intSize) {
        this.popupContentSize.IsEnabledMessage(intSize);
    }

    public final boolean ColorUtils() {
        return ((Boolean) this.IsEnabledMessage.getIsEnabledMessage()).booleanValue();
    }

    private final void IsEnabledMessage(Function2<? super Composer, ? super Integer, Unit> function2) {
        this.FlutterError.IsEnabledMessage(function2);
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
    public final boolean getToggleMessageCompanion() {
        return this.WakelockPlusApi;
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
