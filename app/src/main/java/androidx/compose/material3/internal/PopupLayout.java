package androidx.compose.material3.internal;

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
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B?\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020'H\u0002¢\u0006\u0004\b\u0013\u0010(J%\u0010)\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020'¢\u0006\u0004\b)\u0010*J\r\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0019R\u001b\u0010+\u001a\u00020\u000b8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u0010\u0013\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010/R<\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u001f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b)\u00102\"\u0004\b-\u00103R\u0014\u0010)\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0017\u00109\u001a\u0002068\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b7\u00108R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020<8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b9\u0010=R/\u0010F\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010?8G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\bA\u00101\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020'8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010(R2\u0010R\u001a\u0004\u0018\u00010L2\b\u0010@\u001a\u0004\u0018\u00010L8G@GX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\bM\u00101\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u00104\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b>\u0010SR\u0014\u00107\u001a\u00020T8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010:\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b8\u0015@RX\u0095\u000e¢\u0006\f\n\u0004\bW\u00105\u001a\u0004\b9\u0010.R\u0014\u0010Y\u001a\u00020T8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bX\u0010VR\u0014\u0010U\u001a\u00020Z8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010[\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/internal/PopupLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/Function0;", "", "p0", "Landroid/view/View;", "p1", "Landroidx/compose/ui/window/PopupPositionProvider;", "p2", "", "p3", "Landroidx/compose/ui/unit/Density;", "p4", "Ljava/util/UUID;", "p5", "<init>", "(Lkotlin/jvm/functions/Function0;Landroid/view/View;Landroidx/compose/ui/window/PopupPositionProvider;ZLandroidx/compose/ui/unit/Density;Ljava/util/UUID;)V", "FlutterError", "(Landroidx/compose/runtime/Composer;I)V", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "onGlobalLayout", "()V", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroidx/compose/runtime/CompositionContext;", "parent", "Landroidx/compose/runtime/Composable;", "content", "setContent", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "", "layoutDirection", "setLayoutDirection", "(I)V", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "ColorUtils", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/unit/LayoutDirection;)V", "ColorUtilsCompanion", "Landroidx/compose/runtime/State;", "IsEnabledMessageCompanion", "()Z", "Landroid/view/View;", "WakelockPlusApi", "Landroidx/compose/runtime/MutableState;", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "Messages_gKt", "Z", "Landroidx/compose/ui/unit/Dp;", "ToggleMessage", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function0;", "Landroid/view/WindowManager$LayoutParams;", "Landroid/view/WindowManager$LayoutParams;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/unit/IntRect;", "<set-?>", "parentBounds$delegate", "getParentBounds", "()Landroidx/compose/ui/unit/IntRect;", "setParentBounds", "(Landroidx/compose/ui/unit/IntRect;)V", "parentBounds", "parentLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getParentLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setParentLayoutDirection", "Landroidx/compose/ui/unit/IntSize;", "popupContentSize$delegate", "getPopupContentSize-bOM6tXw", "()Landroidx/compose/ui/unit/IntSize;", "setPopupContentSize-fhxjrPA", "(Landroidx/compose/ui/unit/IntSize;)V", "popupContentSize", "Landroidx/compose/ui/window/PopupPositionProvider;", "Landroid/graphics/Rect;", "WakelockPlusApiCodec", "Landroid/graphics/Rect;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "WakelockPlusApiCompanioncodec2", "Landroid/view/WindowManager;", "Landroid/view/WindowManager;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PopupLayout extends AbstractComposeView implements ViewRootForInspector, ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Rect WakelockPlusApiCompanioncodec2;
    private final State ColorUtilsCompanion;
    final View FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final WindowManager.LayoutParams WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final WindowManager WakelockPlusApiCodec;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Function0<Unit> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Rect ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final PopupPositionProvider Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: parentBounds$delegate, reason: from kotlin metadata */
    private final MutableState parentBounds;
    private LayoutDirection parentLayoutDirection;

    /* JADX INFO: renamed from: popupContentSize$delegate, reason: from kotlin metadata */
    private final MutableState popupContentSize;

    @Override // android.view.View
    public final void setLayoutDirection(int layoutDirection) {
    }

    public PopupLayout(Function0<Unit> function0, View view, PopupPositionProvider popupPositionProvider, boolean z, Density density, UUID uuid) {
        int i;
        super(view.getContext(), null, 0, 6, null);
        this.WakelockPlusApi = function0;
        this.FlutterError = view;
        this.Messages_gKt = popupPositionProvider;
        this.ColorUtils = z;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "");
        this.WakelockPlusApiCodec = (WindowManager) systemService;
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
        this.parentLayoutDirection = LayoutDirection.Ltr;
        this.parentBounds = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.popupContentSize = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.ColorUtilsCompanion = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Boolean>() { // from class: androidx.compose.material3.internal.PopupLayout$canCalculatePosition$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf((this.ColorUtils.getParentBounds() == null || this.ColorUtils.m5getPopupContentSizebOM6tXw() == null) ? false : true);
            }

            {
                super(0);
            }
        });
        float fFlutterError = Dp.FlutterError(8.0f);
        this.IsEnabledMessage = fFlutterError;
        this.ToggleMessage = new Rect();
        this.WakelockPlusApiCompanioncodec2 = new Rect();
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
        setOutlineProvider(new ViewOutlineProvider() { // from class: androidx.compose.material3.internal.PopupLayout.2
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View p0, Outline p1) {
                p1.setRect(0, 0, p0.getWidth(), p0.getHeight());
                p1.setAlpha(0.0f);
            }
        });
        ComposableSingletons$ExposedDropdownMenuPopup_androidKt composableSingletons$ExposedDropdownMenuPopup_androidKt = ComposableSingletons$ExposedDropdownMenuPopup_androidKt.ColorUtils;
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(ComposableSingletons$ExposedDropdownMenuPopup_androidKt.IsEnabledMessageCompanion(), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final IntRect getParentBounds() {
        return (IntRect) this.parentBounds.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final IntSize m5getPopupContentSizebOM6tXw() {
        return (IntSize) this.popupContentSize.getIsEnabledMessage();
    }

    private final Function2<Composer, Integer, Unit> ColorUtils() {
        return (Function2) this.IsEnabledMessageCompanion.getIsEnabledMessage();
    }

    public final void setContent(CompositionContext parent, Function2<? super Composer, ? super Integer, Unit> content) {
        setParentCompositionContext(parent);
        IsEnabledMessageCompanion(content);
        this.ToggleMessageCompanion = true;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void FlutterError(Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-1284481754);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessage(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            ColorUtils().invoke(composerFlutterError, 0);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.PopupLayout$Content$4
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
                Function0<Unit> function0 = this.WakelockPlusApi;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(p0);
    }

    public final void ColorUtils(Function0<Unit> p0, LayoutDirection p1) {
        this.WakelockPlusApi = p0;
        FlutterError(p1);
    }

    public final void FlutterError() {
        IntSize intSizeM5getPopupContentSizebOM6tXw;
        IntRect parentBounds = getParentBounds();
        if (parentBounds == null || (intSizeM5getPopupContentSizebOM6tXw = m5getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long j = intSizeM5getPopupContentSizebOM6tXw.ColorUtils;
        Rect rect = this.ToggleMessage;
        this.FlutterError.getWindowVisibleDisplayFrame(rect);
        IntRect intRectIsEnabledMessage = RectHelper_androidKt.IsEnabledMessage(rect);
        long jColorUtils = this.Messages_gKt.ColorUtils(parentBounds, IntSizeKt.FlutterError(intRectIsEnabledMessage.IsEnabledMessage - intRectIsEnabledMessage.ColorUtilsCompanion, intRectIsEnabledMessage.IsEnabledMessageCompanion - intRectIsEnabledMessage.ColorUtils), this.parentLayoutDirection, j);
        this.WakelockPlusApiCompanion.x = IntOffset.ColorUtilsCompanion(jColorUtils);
        this.WakelockPlusApiCompanion.y = IntOffset.ToggleMessageCompanion(jColorUtils);
        this.WakelockPlusApiCodec.updateViewLayout(this, this.WakelockPlusApiCompanion);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent p0) {
        if (p0 == null) {
            return super.onTouchEvent(p0);
        }
        if (p0.getAction() == 4 || (p0.getAction() == 0 && (p0.getX() < 0.0f || p0.getX() >= getWidth() || p0.getY() < 0.0f || p0.getY() >= getHeight()))) {
            boolean z = p0.getRawX() == 0.0f && p0.getRawY() == 0.0f;
            if (getParentBounds() == null || !z) {
                Function0<Unit> function0 = this.WakelockPlusApi;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.onTouchEvent(p0);
    }

    private final void FlutterError(LayoutDirection p0) {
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
        this.FlutterError.getWindowVisibleDisplayFrame(this.WakelockPlusApiCompanioncodec2);
        if (Intrinsics.areEqual(this.WakelockPlusApiCompanioncodec2, this.ToggleMessage)) {
            return;
        }
        FlutterError();
    }

    public final void setParentBounds(IntRect intRect) {
        this.parentBounds.IsEnabledMessage(intRect);
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m6setPopupContentSizefhxjrPA(IntSize intSize) {
        this.popupContentSize.IsEnabledMessage(intSize);
    }

    public final boolean IsEnabledMessageCompanion() {
        return ((Boolean) this.ColorUtilsCompanion.getIsEnabledMessage()).booleanValue();
    }

    private final void IsEnabledMessageCompanion(Function2<? super Composer, ? super Integer, Unit> function2) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(function2);
    }

    public final void setParentLayoutDirection(LayoutDirection layoutDirection) {
        this.parentLayoutDirection = layoutDirection;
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

    @Override // androidx.compose.ui.platform.AbstractComposeView
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    public final LayoutDirection getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }
}
