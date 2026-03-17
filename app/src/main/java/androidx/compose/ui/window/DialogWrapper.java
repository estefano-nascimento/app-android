package androidx.compose.ui.window;

import android.content.Context;
import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.ui.R;
import androidx.compose.ui.platform.ViewRootForInspector;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.WindowCompat;
import androidx.view.C0311ViewTreeLifecycleOwner;
import androidx.view.C0315ViewTreeViewModelStoreOwner;
import androidx.view.C0326ViewTreeSavedStateRegistryOwner;
import androidx.view.ComponentDialog;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcherKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001d\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0018\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u0014\u0010\u001d\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010%R\u0017\u0010\u001b\u001a\u00020&8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001d\u0010'R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010(R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/window/DialogWrapper;", "Landroidx/activity/ComponentDialog;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "Lkotlin/Function0;", "", "p0", "Landroidx/compose/ui/window/DialogProperties;", "p1", "Landroid/view/View;", "p2", "Landroidx/compose/ui/unit/LayoutDirection;", "p3", "Landroidx/compose/ui/unit/Density;", "p4", "Ljava/util/UUID;", "p5", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/DialogProperties;Landroid/view/View;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;Ljava/util/UUID;)V", "cancel", "()V", "Landroid/view/MotionEvent;", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "IsEnabledMessage", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/window/SecureFlagPolicy;", "ColorUtils", "(Landroidx/compose/ui/window/SecureFlagPolicy;)V", "FlutterError", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/DialogProperties;Landroidx/compose/ui/unit/LayoutDirection;)V", "ColorUtilsCompanion", "Landroid/view/View;", "IsEnabledMessageCompanion", "", "I", "Landroidx/compose/ui/window/DialogLayout;", "Landroidx/compose/ui/window/DialogLayout;", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "Lkotlin/jvm/functions/Function0;", "ToggleMessage", "Landroidx/compose/ui/window/DialogProperties;", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DialogWrapper extends ComponentDialog implements ViewRootForInspector {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final View IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final DialogLayout FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private DialogProperties WakelockPlusApi;

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogWrapper(Function0<Unit> function0, DialogProperties dialogProperties, View view, LayoutDirection layoutDirection, Density density, UUID uuid) {
        int i;
        Context context = view.getContext();
        if (Build.VERSION.SDK_INT >= 31 || dialogProperties.getColorUtilsCompanion()) {
            i = R.style.ColorUtils;
        } else {
            i = R.style.FlutterError;
        }
        super(new ContextThemeWrapper(context, i), 0, 2, null);
        this.ColorUtilsCompanion = function0;
        this.WakelockPlusApi = dialogProperties;
        this.IsEnabledMessageCompanion = view;
        float fFlutterError = Dp.FlutterError(8.0f);
        this.ColorUtils = fFlutterError;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window".toString());
        }
        this.IsEnabledMessage = window.getAttributes().softInputMode & PsExtractor.VIDEO_STREAM_MASK;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        WindowCompat.IsEnabledMessageCompanion(window, this.WakelockPlusApi.getColorUtilsCompanion());
        DialogLayout dialogLayout = new DialogLayout(getContext(), window);
        int i2 = R.id.IPostMessageServiceDefault;
        StringBuilder sb = new StringBuilder("Dialog:");
        sb.append(uuid);
        dialogLayout.setTag(i2, sb.toString());
        dialogLayout.setClipChildren(false);
        dialogLayout.setElevation(density.IsEnabledMessageCompanion(fFlutterError));
        dialogLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: androidx.compose.ui.window.DialogWrapper$1$2
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View p0, Outline p1) {
                p1.setRect(0, 0, p0.getWidth(), p0.getHeight());
                p1.setAlpha(0.0f);
            }
        });
        this.FlutterError = dialogLayout;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            ColorUtilsCompanion(viewGroup);
        }
        DialogLayout dialogLayout2 = dialogLayout;
        setContentView(dialogLayout2);
        C0311ViewTreeLifecycleOwner.set(dialogLayout2, C0311ViewTreeLifecycleOwner.get(view));
        C0315ViewTreeViewModelStoreOwner.set(dialogLayout2, C0315ViewTreeViewModelStoreOwner.get(view));
        C0326ViewTreeSavedStateRegistryOwner.FlutterError(dialogLayout2, C0326ViewTreeSavedStateRegistryOwner.ColorUtils(view));
        FlutterError(this.ColorUtilsCompanion, this.WakelockPlusApi, layoutDirection);
        OnBackPressedDispatcherKt.FlutterError(getDispatcher(), this, new Function1<OnBackPressedCallback, Unit>() { // from class: androidx.compose.ui.window.DialogWrapper.2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(OnBackPressedCallback onBackPressedCallback) {
                IsEnabledMessage(onBackPressedCallback);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(OnBackPressedCallback onBackPressedCallback) {
                if (DialogWrapper.this.WakelockPlusApi.getColorUtils()) {
                    DialogWrapper.this.ColorUtilsCompanion.invoke();
                }
            }

            {
                super(1);
            }
        });
    }

    private static final void ColorUtilsCompanion(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof DialogLayout) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                ColorUtilsCompanion(viewGroup2);
            }
        }
    }

    private final void IsEnabledMessage(LayoutDirection p0) {
        DialogLayout dialogLayout = this.FlutterError;
        int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        dialogLayout.setLayoutDirection(i2);
    }

    private final void ColorUtils(SecureFlagPolicy p0) {
        boolean zIsEnabledMessageCompanion = SecureFlagPolicy_androidKt.IsEnabledMessageCompanion(p0, AndroidPopup_androidKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setFlags(zIsEnabledMessageCompanion ? 8192 : -8193, 8192);
    }

    public final void FlutterError(Function0<Unit> p0, DialogProperties p1, LayoutDirection p2) {
        Window window;
        this.ColorUtilsCompanion = p0;
        this.WakelockPlusApi = p1;
        ColorUtils(p1.getIsEnabledMessageCompanion());
        IsEnabledMessage(p2);
        if (p1.getIsEnabledMessage() && !this.FlutterError.getUsePlatformDefaultWidth() && (window = getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        this.FlutterError.setUsePlatformDefaultWidth(p1.getIsEnabledMessage());
        if (Build.VERSION.SDK_INT < 31) {
            if (p1.getColorUtilsCompanion()) {
                Window window2 = getWindow();
                if (window2 != null) {
                    window2.setSoftInputMode(this.IsEnabledMessage);
                    return;
                }
                return;
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setSoftInputMode(16);
            }
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent p0) {
        boolean zOnTouchEvent = super.onTouchEvent(p0);
        if (zOnTouchEvent && this.WakelockPlusApi.getFlutterError()) {
            this.ColorUtilsCompanion.invoke();
        }
        return zOnTouchEvent;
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
}
