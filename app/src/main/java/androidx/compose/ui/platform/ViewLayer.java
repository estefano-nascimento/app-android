package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.layout.GraphicLayerInfo;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 ]2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002]^B9\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0010\u0010\"J\"\u0010\u0015\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010#J\u001a\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020$H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010%J7\u0010(\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020&2\u0006\u0010\r\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\u0011J\u001a\u0010,\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020+H\u0016ø\u0001\u0000¢\u0006\u0004\b,\u0010%J1\u0010\u001f\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016¢\u0006\u0004\b\u001f\u0010-J\u001a\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u001dJ\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020.2\u0006\u0010\u0007\u001a\u00020/2\u0006\u0010\u000b\u001a\u000200H\u0016¢\u0006\u0004\b\u001f\u00101R$\u00108\u001a\u0002022\u0006\u00103\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010,\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\u0015\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u001f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bF\u0010AR\u001e\u0010:\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u00188\u0007@CX\u0087\f¢\u0006\u0006\n\u0004\b\u0010\u0010AR\u0014\u0010*\u001a\u00020K8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010>\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010AR\u0019\u0010B\u001a\u00020O8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\bP\u0010MR\u0016\u0010@\u001a\u0004\u0018\u00010Q8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010RR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00010S8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010H\u001a\u00020&8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010D\u001a\u00020X8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010V\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\\\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer;", "Landroid/view/View;", "Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/layout/GraphicLayerInfo;", "Landroidx/compose/ui/platform/AndroidComposeView;", "p0", "Landroidx/compose/ui/platform/DrawChildContainer;", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "", "p2", "Lkotlin/Function0;", "p3", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/ui/platform/DrawChildContainer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "ColorUtils", "()V", "Landroid/graphics/Canvas;", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/Canvas;)V", "forceLayout", "", "hasOverlappingRendering", "()Z", "invalidate", "Landroidx/compose/ui/graphics/Matrix;", "([F)V", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessage", "(J)Z", "Landroidx/compose/ui/geometry/MutableRect;", "(Landroidx/compose/ui/geometry/MutableRect;Z)V", "(JZ)J", "Landroidx/compose/ui/unit/IntOffset;", "(J)V", "", "p4", "onLayout", "(ZIIII)V", "Messages_gKt", "Landroidx/compose/ui/unit/IntSize;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)V", "", "value", "getCameraDistancePx", "()F", "setCameraDistancePx", "(F)V", "cameraDistancePx", "Landroidx/compose/ui/graphics/CanvasHolder;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/graphics/CanvasHolder;", "FlutterError", "Landroid/graphics/Rect;", "WakelockPlusApi", "Landroid/graphics/Rect;", "WakelockPlusApiCompanioncodec2", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/platform/DrawChildContainer;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lkotlin/jvm/functions/Function1;", "ArtificialStackFrames", "ToggleMessage", "WakelockPlusApiCodec", "Lkotlin/jvm/functions/Function0;", "ToggleMessageCompanion", "", "_CREATION", "J", "CoroutineDebuggingKt", "Landroidx/compose/ui/graphics/TransformOrigin;", "_BOUNDARY", "Landroidx/compose/ui/graphics/Path;", "()Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/platform/LayerMatrixCache;", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/platform/LayerMatrixCache;", "ICustomTabsCallback", "I", "Landroidx/compose/ui/platform/OutlineResolver;", "ICustomTabsServiceDefault", "Landroidx/compose/ui/platform/OutlineResolver;", "ICustomTabsCallback_Parcel", "Landroidx/compose/ui/platform/AndroidComposeView;", "Companion", "UniqueDrawingIdApi29"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewLayer extends View implements OwnedLayer, GraphicLayerInfo {
    private static boolean FlutterError;
    private static Method Messages_gKt;
    private static boolean ToggleMessage;
    private static Field ToggleMessageCompanion;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final LayerMatrixCache<View> ArtificialStackFrames;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final AndroidComposeView ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final OutlineResolver WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Rect ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private Function0<Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final CanvasHolder FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private Function1<? super Canvas, Unit> ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final DrawChildContainer IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final long Messages_gKt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessage = 8;
    private static final Function2<View, Matrix, Unit> ColorUtilsCompanion = new Function2<View, Matrix, Unit>() { // from class: androidx.compose.ui.platform.ViewLayer$Companion$getMatrix$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(View view, Matrix matrix) {
            ColorUtilsCompanion(view, matrix);
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
        }
    };
    private static final ViewOutlineProvider IsEnabledMessageCompanion = new ViewOutlineProvider() { // from class: androidx.compose.ui.platform.ViewLayer$Companion$OutlineProvider$1
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View p0, Outline p1) {
            Intrinsics.checkNotNull(p0, "");
            OutlineResolver outlineResolver = ((ViewLayer) p0).WakelockPlusApiCompanionExternalSyntheticLambda0;
            outlineResolver.ColorUtils();
            Outline outline = (outlineResolver.ToggleMessageCompanion && outlineResolver.Messages_gKt) ? outlineResolver.IsEnabledMessageCompanion : null;
            Intrinsics.checkNotNull(outline);
            p1.set(outline);
        }
    };

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    protected final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
    }

    public ViewLayer(AndroidComposeView androidComposeView, DrawChildContainer drawChildContainer, Function1<? super Canvas, Unit> function1, Function0<Unit> function0) {
        super(androidComposeView.getContext());
        this.ICustomTabsCallback = androidComposeView;
        this.IsEnabledMessage = drawChildContainer;
        this.ColorUtils = function1;
        this.WakelockPlusApiCompanion = function0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new OutlineResolver(androidComposeView.WakelockPlusApiCompanioncodec2);
        this.FlutterError = new CanvasHolder();
        this.ArtificialStackFrames = new LayerMatrixCache<>(ColorUtilsCompanion);
        TransformOrigin.Companion companion = TransformOrigin.INSTANCE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = TransformOrigin.Companion.ColorUtils();
        this.WakelockPlusApi = true;
        setWillNotDraw(false);
        drawChildContainer.addView(this);
        this.Messages_gKt = View.generateViewId();
    }

    private final Path WakelockPlusApi() {
        if (!getClipToOutline() || (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.CoroutineDebuggingKt)) {
            return null;
        }
        OutlineResolver outlineResolver = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        outlineResolver.ColorUtils();
        return outlineResolver.ToggleMessage;
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer$UniqueDrawingIdApi29;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class UniqueDrawingIdApi29 {
        public static final UniqueDrawingIdApi29 INSTANCE = new UniqueDrawingIdApi29();

        private UniqueDrawingIdApi29() {
        }
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final boolean IsEnabledMessage(long p0) {
        float fToggleMessage = Offset.ToggleMessage(p0);
        float fMessages_gKt = Offset.Messages_gKt(p0);
        if (this.IsEnabledMessageCompanion) {
            return 0.0f <= fToggleMessage && fToggleMessage < ((float) getWidth()) && 0.0f <= fMessages_gKt && fMessages_gKt < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(p0);
        }
        return true;
    }

    private final void Messages_gKt() {
        Rect rect;
        if (this.IsEnabledMessageCompanion) {
            Rect rect2 = this.ColorUtilsCompanion;
            if (rect2 == null) {
                this.ColorUtilsCompanion = new Rect(0, 0, getWidth(), getHeight());
            } else {
                Intrinsics.checkNotNull(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.ColorUtilsCompanion;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void ColorUtilsCompanion(long p0) {
        int iColorUtilsCompanion = IntSize.ColorUtilsCompanion(p0);
        int iIsEnabledMessageCompanion = IntSize.IsEnabledMessageCompanion(p0);
        if (iColorUtilsCompanion == getWidth() && iIsEnabledMessageCompanion == getHeight()) {
            return;
        }
        float f = iColorUtilsCompanion;
        setPivotX(TransformOrigin.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1) * f);
        float f2 = iIsEnabledMessageCompanion;
        setPivotY(TransformOrigin.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1) * f2);
        OutlineResolver outlineResolver = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        long jColorUtils = SizeKt.ColorUtils(f, f2);
        if (!Size.IsEnabledMessageCompanion(outlineResolver.WakelockPlusApiCompanionExternalSyntheticLambda0, jColorUtils)) {
            outlineResolver.WakelockPlusApiCompanionExternalSyntheticLambda0 = jColorUtils;
            outlineResolver.ColorUtils = true;
        }
        OutlineResolver outlineResolver2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        outlineResolver2.ColorUtils();
        setOutlineProvider(((!outlineResolver2.ToggleMessageCompanion || !outlineResolver2.Messages_gKt) ? null : outlineResolver2.IsEnabledMessageCompanion) != null ? IsEnabledMessageCompanion : null);
        layout(getLeft(), getTop(), getLeft() + iColorUtilsCompanion, getTop() + iIsEnabledMessageCompanion);
        Messages_gKt();
        LayerMatrixCache<View> layerMatrixCache = this.ArtificialStackFrames;
        layerMatrixCache.ColorUtilsCompanion = true;
        layerMatrixCache.ColorUtils = true;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessageCompanion(long p0) {
        int iColorUtilsCompanion = IntOffset.ColorUtilsCompanion(p0);
        if (iColorUtilsCompanion != getLeft()) {
            offsetLeftAndRight(iColorUtilsCompanion - getLeft());
            LayerMatrixCache<View> layerMatrixCache = this.ArtificialStackFrames;
            layerMatrixCache.ColorUtilsCompanion = true;
            layerMatrixCache.ColorUtils = true;
        }
        int iToggleMessageCompanion = IntOffset.ToggleMessageCompanion(p0);
        if (iToggleMessageCompanion != getTop()) {
            offsetTopAndBottom(iToggleMessageCompanion - getTop());
            LayerMatrixCache<View> layerMatrixCache2 = this.ArtificialStackFrames;
            layerMatrixCache2.ColorUtilsCompanion = true;
            layerMatrixCache2.ColorUtils = true;
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessageCompanion(Canvas p0) {
        boolean z = getElevation() > 0.0f;
        this.ToggleMessage = z;
        if (z) {
            p0.IsEnabledMessageCompanion();
        }
        this.IsEnabledMessage.FlutterError(p0, this, getDrawingTime());
        if (this.ToggleMessage) {
            p0.FlutterError();
        }
    }

    @Override // android.view.View, androidx.compose.ui.node.OwnedLayer
    public final void invalidate() {
        boolean z = this.ToggleMessageCompanion;
        if (z) {
            return;
        }
        if (true != z) {
            this.ToggleMessageCompanion = true;
            this.ICustomTabsCallback.ColorUtils((OwnedLayer) this, true);
        }
        super.invalidate();
        this.ICustomTabsCallback.invalidate();
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void ColorUtils() {
        if (this.ToggleMessageCompanion) {
            this.ToggleMessageCompanion = false;
            this.ICustomTabsCallback.ColorUtils((OwnedLayer) this, false);
        }
        this.ICustomTabsCallback.ITrustedWebActivityServiceDefault = true;
        this.ColorUtils = null;
        this.WakelockPlusApiCompanion = null;
        this.ICustomTabsCallback.ColorUtils(this);
        this.IsEnabledMessage.removeViewInLayout(this);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessageCompanion() {
        if (!this.ToggleMessageCompanion || ToggleMessage) {
            return;
        }
        Companion.ColorUtilsCompanion(this);
        if (this.ToggleMessageCompanion) {
            this.ToggleMessageCompanion = false;
            this.ICustomTabsCallback.ColorUtils((OwnedLayer) this, false);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final long IsEnabledMessageCompanion(long p0, boolean p1) {
        if (p1) {
            float[] fArrIsEnabledMessageCompanion = this.ArtificialStackFrames.IsEnabledMessageCompanion(this);
            if (fArrIsEnabledMessageCompanion != null) {
                return androidx.compose.ui.graphics.Matrix.IsEnabledMessageCompanion(fArrIsEnabledMessageCompanion, p0);
            }
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessage();
        }
        return androidx.compose.ui.graphics.Matrix.IsEnabledMessageCompanion(this.ArtificialStackFrames.ColorUtilsCompanion(this), p0);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void ColorUtils(MutableRect p0, boolean p1) {
        if (p1) {
            float[] fArrIsEnabledMessageCompanion = this.ArtificialStackFrames.IsEnabledMessageCompanion(this);
            if (fArrIsEnabledMessageCompanion != null) {
                androidx.compose.ui.graphics.Matrix.FlutterError(fArrIsEnabledMessageCompanion, p0);
                return;
            }
            p0.FlutterError = 0.0f;
            p0.IsEnabledMessage = 0.0f;
            p0.IsEnabledMessageCompanion = 0.0f;
            p0.ColorUtilsCompanion = 0.0f;
            return;
        }
        androidx.compose.ui.graphics.Matrix.FlutterError(this.ArtificialStackFrames.ColorUtilsCompanion(this), p0);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessage(Function1<? super Canvas, Unit> p0, Function0<Unit> p1) {
        this.IsEnabledMessage.addView(this);
        this.IsEnabledMessageCompanion = false;
        this.ToggleMessage = false;
        TransformOrigin.Companion companion = TransformOrigin.INSTANCE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = TransformOrigin.Companion.ColorUtils();
        this.ColorUtils = p0;
        this.WakelockPlusApiCompanion = p1;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void ColorUtils(float[] p0) {
        androidx.compose.ui.graphics.Matrix.FlutterError(p0, this.ArtificialStackFrames.ColorUtilsCompanion(this));
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessageCompanion(float[] p0) {
        float[] fArrIsEnabledMessageCompanion = this.ArtificialStackFrames.IsEnabledMessageCompanion(this);
        if (fArrIsEnabledMessageCompanion != null) {
            androidx.compose.ui.graphics.Matrix.FlutterError(p0, fArrIsEnabledMessageCompanion);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\f\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000bR&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR$\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00108\u0007@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0011\u001a\u00020\u00108\u0007@AX\u0087\f¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\f\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/compose/ui/platform/ViewLayer$Companion;", "", "<init>", "()V", "Landroid/view/View;", "p0", "", "ColorUtilsCompanion", "(Landroid/view/View;)V", "Landroid/view/ViewOutlineProvider;", "IsEnabledMessageCompanion", "Landroid/view/ViewOutlineProvider;", "ColorUtils", "Lkotlin/Function2;", "Landroid/graphics/Matrix;", "Lkotlin/jvm/functions/Function2;", "", "FlutterError", "Z", "()Z", "IsEnabledMessage", "Ljava/lang/reflect/Field;", "ToggleMessageCompanion", "Ljava/lang/reflect/Field;", "ToggleMessage", "Ljava/lang/reflect/Method;", "Messages_gKt", "Ljava/lang/reflect/Method;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static boolean FlutterError() {
            return ViewLayer.FlutterError;
        }

        public static boolean ColorUtils() {
            return ViewLayer.ToggleMessage;
        }

        public static void ColorUtilsCompanion(View p0) {
            try {
                if (!ViewLayer.FlutterError) {
                    ViewLayer.FlutterError = true;
                    if (Build.VERSION.SDK_INT < 28) {
                        ViewLayer.Messages_gKt = View.class.getDeclaredMethod("updateDisplayListIfDirty", new Class[0]);
                        ViewLayer.ToggleMessageCompanion = View.class.getDeclaredField("mRecreateDisplayList");
                    } else {
                        ViewLayer.Messages_gKt = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                        ViewLayer.ToggleMessageCompanion = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                    }
                    Method method = ViewLayer.Messages_gKt;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    Field field = ViewLayer.ToggleMessageCompanion;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                }
                Field field2 = ViewLayer.ToggleMessageCompanion;
                if (field2 != null) {
                    field2.setBoolean(p0, true);
                }
                Method method2 = ViewLayer.Messages_gKt;
                if (method2 != null) {
                    method2.invoke(p0, new Object[0]);
                }
            } catch (Throwable unused) {
                ViewLayer.ToggleMessage = true;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.view.View
    protected final void dispatchDraw(android.graphics.Canvas p0) {
        boolean z;
        CanvasHolder canvasHolder = this.FlutterError;
        android.graphics.Canvas canvas = canvasHolder.getColorUtilsCompanion().IsEnabledMessage;
        canvasHolder.getColorUtilsCompanion().IsEnabledMessage = p0;
        AndroidCanvas colorUtilsCompanion = canvasHolder.getColorUtilsCompanion();
        if (WakelockPlusApi() == null && p0.isHardwareAccelerated()) {
            z = false;
        } else {
            colorUtilsCompanion.IsEnabledMessage();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(colorUtilsCompanion);
            z = true;
        }
        Function1<? super Canvas, Unit> function1 = this.ColorUtils;
        if (function1 != null) {
            function1.invoke(colorUtilsCompanion);
        }
        if (z) {
            colorUtilsCompanion.ColorUtilsCompanion();
        }
        canvasHolder.getColorUtilsCompanion().IsEnabledMessage = canvas;
        if (this.ToggleMessageCompanion) {
            this.ToggleMessageCompanion = false;
            this.ICustomTabsCallback.ColorUtils((OwnedLayer) this, false);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessage(ReusableGraphicsLayerScope p0, LayoutDirection p1, Density p2) {
        Function0<Unit> function0;
        int i = p0.ToggleMessageCompanion | this.WakelockPlusApiCodec;
        if ((i & 4096) != 0) {
            long j = p0._BOUNDARY;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
            setPivotX(TransformOrigin.IsEnabledMessageCompanion(j) * getWidth());
            setPivotY(TransformOrigin.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1) * getHeight());
        }
        if ((i & 1) != 0) {
            setScaleX(p0.WakelockPlusApiCompanioncodec2);
        }
        if ((i & 2) != 0) {
            setScaleY(p0.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        if ((i & 4) != 0) {
            setAlpha(p0.ColorUtils);
        }
        if ((i & 8) != 0) {
            setTranslationX(p0.ICustomTabsCallbackStub);
        }
        if ((i & 16) != 0) {
            setTranslationY(p0.ICustomTabsServiceDefault);
        }
        if ((i & 32) != 0) {
            setElevation(p0.ICustomTabsCallback);
        }
        if ((i & 1024) != 0) {
            setRotation(p0.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        if ((i & 256) != 0) {
            setRotationX(p0.WakelockPlusApiCodec);
        }
        if ((i & 512) != 0) {
            setRotationY(p0.ArtificialStackFrames);
        }
        if ((i & 2048) != 0) {
            setCameraDistancePx(p0.IsEnabledMessageCompanion);
        }
        boolean z = false;
        boolean z2 = WakelockPlusApi() != null;
        boolean z3 = p0.FlutterError && p0.ICustomTabsCallbackDefault != RectangleShapeKt.ColorUtilsCompanion();
        if ((i & 24576) != 0) {
            this.IsEnabledMessageCompanion = p0.FlutterError && p0.ICustomTabsCallbackDefault == RectangleShapeKt.ColorUtilsCompanion();
            Messages_gKt();
            setClipToOutline(z3);
        }
        boolean zColorUtils = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(p0.ICustomTabsCallbackDefault, p0.ColorUtils, z3, p0.ICustomTabsCallback, p1, p2);
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            OutlineResolver outlineResolver = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            outlineResolver.ColorUtils();
            setOutlineProvider(((!outlineResolver.ToggleMessageCompanion || !outlineResolver.Messages_gKt) ? null : outlineResolver.IsEnabledMessageCompanion) != null ? IsEnabledMessageCompanion : null);
        }
        boolean z4 = WakelockPlusApi() != null;
        if (z2 != z4 || (z4 && zColorUtils)) {
            invalidate();
        }
        if (!this.ToggleMessage && getElevation() > 0.0f && (function0 = this.WakelockPlusApiCompanion) != null) {
            function0.invoke();
        }
        if ((i & 7963) != 0) {
            LayerMatrixCache<View> layerMatrixCache = this.ArtificialStackFrames;
            layerMatrixCache.ColorUtilsCompanion = true;
            layerMatrixCache.ColorUtils = true;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            if ((i & 64) != 0) {
                ViewLayerVerificationHelper28 viewLayerVerificationHelper28 = ViewLayerVerificationHelper28.INSTANCE;
                ViewLayerVerificationHelper28.ColorUtilsCompanion(this, ColorKt.FlutterError(p0.ColorUtilsCompanion));
            }
            if ((i & 128) != 0) {
                ViewLayerVerificationHelper28 viewLayerVerificationHelper282 = ViewLayerVerificationHelper28.INSTANCE;
                ViewLayerVerificationHelper28.IsEnabledMessage(this, ColorKt.FlutterError(p0._CREATION));
            }
        }
        if (Build.VERSION.SDK_INT >= 31 && (131072 & i) != 0) {
            ViewLayerVerificationHelper31 viewLayerVerificationHelper31 = ViewLayerVerificationHelper31.INSTANCE;
            ViewLayerVerificationHelper31.IsEnabledMessage(this, p0.WakelockPlusApiCompanion);
        }
        if ((i & 32768) != 0) {
            int i2 = p0.IsEnabledMessage;
            CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
            if (CompositingStrategy.FlutterError(i2, CompositingStrategy.Companion.FlutterError())) {
                setLayerType(2, null);
            } else {
                CompositingStrategy.Companion companion2 = CompositingStrategy.INSTANCE;
                if (CompositingStrategy.FlutterError(i2, CompositingStrategy.Companion.ColorUtils())) {
                    setLayerType(0, null);
                    this.WakelockPlusApi = z;
                } else {
                    setLayerType(0, null);
                }
            }
            z = true;
            this.WakelockPlusApi = z;
        }
        this.WakelockPlusApiCodec = p0.ToggleMessageCompanion;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: hasOverlappingRendering, reason: from getter */
    public final boolean getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }
}
