package androidx.compose.material3;

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.compose.material3.ModalBottomSheetWindow;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.ViewRootForInspector;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.view.C0311ViewTreeLifecycleOwner;
import androidx.view.C0315ViewTreeViewModelStoreOwner;
import androidx.view.C0326ViewTreeSavedStateRegistryOwner;
import com.google.android.material.badge.BadgeDrawable;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001;B-\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J,\u0010\u001d\u001a\u00020\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020#¢\u0006\u0004\b\u000f\u0010$R\u0018\u0010\u000f\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0014\u0010'\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R<\u0010.\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\u001b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b'\u0010-R\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010+\u001a\u0002028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u00103R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u00105R$\u0010/\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128\u0015@RX\u0095\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b.\u00108R\u0014\u00104\u001a\u0002098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010:"}, d2 = {"Landroidx/compose/material3/ModalBottomSheetWindow;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "Landroidx/compose/material3/ModalBottomSheetProperties;", "p0", "Lkotlin/Function0;", "", "p1", "Landroid/view/View;", "p2", "Ljava/util/UUID;", "p3", "<init>", "(Landroidx/compose/material3/ModalBottomSheetProperties;Lkotlin/jvm/functions/Function0;Landroid/view/View;Ljava/util/UUID;)V", "FlutterError", "(Landroidx/compose/runtime/Composer;I)V", "Landroid/view/KeyEvent;", "", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "onAttachedToWindow", "()V", "onDetachedFromWindow", "onGlobalLayout", "Landroidx/compose/runtime/CompositionContext;", "parent", "Landroidx/compose/runtime/Composable;", "content", "setCustomContent", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "", "layoutDirection", "setLayoutDirection", "(I)V", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "", "Ljava/lang/Object;", "ColorUtilsCompanion", "Landroid/view/View;", "WakelockPlusApi", "Landroidx/compose/runtime/MutableState;", "ColorUtils", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "IsEnabledMessage", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "Landroid/view/WindowManager$LayoutParams;", "Landroid/view/WindowManager$LayoutParams;", "WakelockPlusApiCompanion", "Landroidx/compose/material3/ModalBottomSheetProperties;", "Messages_gKt", "Z", "()Z", "Landroid/view/WindowManager;", "Landroid/view/WindowManager;", "Api33Impl"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ModalBottomSheetWindow extends AbstractComposeView implements ViewTreeObserver.OnGlobalLayoutListener, ViewRootForInspector {
    final View ColorUtilsCompanion;
    private Object FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final WindowManager WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final WindowManager.LayoutParams ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Function0<Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ModalBottomSheetProperties WakelockPlusApi;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
    }

    @Override // android.view.View
    public final void setLayoutDirection(int layoutDirection) {
    }

    public ModalBottomSheetWindow(ModalBottomSheetProperties modalBottomSheetProperties, Function0<Unit> function0, View view, UUID uuid) {
        super(view.getContext(), null, 0, 6, null);
        this.WakelockPlusApi = modalBottomSheetProperties;
        this.IsEnabledMessageCompanion = function0;
        this.ColorUtilsCompanion = view;
        setId(android.R.id.content);
        ModalBottomSheetWindow modalBottomSheetWindow = this;
        C0311ViewTreeLifecycleOwner.set(modalBottomSheetWindow, C0311ViewTreeLifecycleOwner.get(view));
        C0315ViewTreeViewModelStoreOwner.set(modalBottomSheetWindow, C0315ViewTreeViewModelStoreOwner.get(view));
        C0326ViewTreeSavedStateRegistryOwner.FlutterError(modalBottomSheetWindow, C0326ViewTreeSavedStateRegistryOwner.ColorUtils(view));
        int i = androidx.compose.ui.R.id.IPostMessageServiceDefault;
        StringBuilder sb = new StringBuilder("Popup:");
        sb.append(uuid);
        setTag(i, sb.toString());
        setClipChildren(false);
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "");
        this.WakelockPlusApiCompanion = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = BadgeDrawable.BOTTOM_START;
        layoutParams.type = 1000;
        layoutParams.width = getContext().getResources().getDisplayMetrics().widthPixels;
        layoutParams.height = -1;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(androidx.compose.ui.R.string.FlutterError));
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.flags &= -163841;
        layoutParams.flags |= 512;
        if (ModalBottomSheet_androidKt.IsEnabledMessage(modalBottomSheetProperties.getColorUtilsCompanion(), ModalBottomSheet_androidKt.ColorUtilsCompanion(view))) {
            layoutParams.flags |= 8192;
        } else {
            layoutParams.flags &= -8193;
        }
        if (!modalBottomSheetProperties.getIsEnabledMessageCompanion()) {
            layoutParams.flags |= 8;
        } else {
            layoutParams.flags &= -9;
        }
        this.ColorUtils = layoutParams;
        ComposableSingletons$ModalBottomSheet_androidKt composableSingletons$ModalBottomSheet_androidKt = ComposableSingletons$ModalBottomSheet_androidKt.FlutterError;
        this.IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(ComposableSingletons$ModalBottomSheet_androidKt.IsEnabledMessage(), null, 2, null);
    }

    private final Function2<Composer, Integer, Unit> ColorUtils() {
        return (Function2) this.IsEnabledMessage.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public final void FlutterError(Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-463309699);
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
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ModalBottomSheetWindow$Content$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.ColorUtilsCompanion.FlutterError(composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static /* synthetic */ void setCustomContent$default(ModalBottomSheetWindow modalBottomSheetWindow, CompositionContext compositionContext, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            compositionContext = null;
        }
        modalBottomSheetWindow.setCustomContent(compositionContext, function2);
    }

    public final void setCustomContent(CompositionContext parent, Function2<? super Composer, ? super Integer, Unit> content) {
        if (parent != null) {
            setParentCompositionContext(parent);
        }
        ColorUtilsCompanion(content);
        this.ToggleMessageCompanion = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent p0) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (p0.getKeyCode() == 4 && this.WakelockPlusApi.getFlutterError()) {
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
                this.IsEnabledMessageCompanion.invoke();
                return true;
            }
        }
        return super.dispatchKeyEvent(p0);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.WakelockPlusApi.getFlutterError() || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.FlutterError == null) {
            this.FlutterError = Api33Impl.cZ_(this.IsEnabledMessageCompanion);
        }
        Api33Impl.ColorUtilsCompanion(this, this.FlutterError);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 33) {
            Api33Impl.ColorUtils(this, this.FlutterError);
        }
        this.FlutterError = null;
    }

    public final void FlutterError(LayoutDirection p0) {
        int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i2);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\r"}, d2 = {"Landroidx/compose/material3/ModalBottomSheetWindow$Api33Impl;", "", "<init>", "()V", "Lkotlin/Function0;", "", "p0", "Landroid/window/OnBackInvokedCallback;", "cZ_", "(Lkotlin/jvm/functions/Function0;)Landroid/window/OnBackInvokedCallback;", "Landroid/view/View;", "p1", "ColorUtilsCompanion", "(Landroid/view/View;Ljava/lang/Object;)V", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Api33Impl {
        public static final Api33Impl INSTANCE = new Api33Impl();

        private Api33Impl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void ColorUtils(Function0 function0) {
            function0.invoke();
        }

        @JvmStatic
        public static final OnBackInvokedCallback cZ_(final Function0<Unit> p0) {
            return new OnBackInvokedCallback() { // from class: androidx.compose.material3.ModalBottomSheetWindow$Api33Impl$$ExternalSyntheticLambda0
                public final void onBackInvoked() {
                    ModalBottomSheetWindow.Api33Impl.ColorUtils(p0);
                }
            };
        }

        @JvmStatic
        public static final void ColorUtilsCompanion(View p0, Object p1) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (!(p1 instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = p0.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) p1);
        }

        @JvmStatic
        public static final void ColorUtils(View p0, Object p1) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (!(p1 instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = p0.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback((OnBackInvokedCallback) p1);
        }
    }

    private final void ColorUtilsCompanion(Function2<? super Composer, ? super Integer, Unit> function2) {
        this.IsEnabledMessage.IsEnabledMessage(function2);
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
}
