package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.os.Build;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Paint;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0002ABB1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\r\u0010\u0019J\"\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u001aJ\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001cJ1\u0010\u0016\u001a\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0016¢\u0006\u0004\b\u0016\u0010\u001fJ\u001a\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0013J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020 2\u0006\u0010\b\u001a\u00020!2\u0006\u0010\n\u001a\u00020\"H\u0016¢\u0006\u0004\b\u0016\u0010#R\u0014\u0010\r\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R$\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0016\u0010'\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u001e\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010(R\u0016\u0010-\u001a\u00020\u00158\u0002@CX\u0082\f¢\u0006\u0006\n\u0004\b,\u0010(R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010,\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0011\u0010+\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u00109\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010=R\u0019\u00107\u001a\u00020>8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b?\u0010@\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer;", "Landroidx/compose/ui/node/OwnedLayer;", "Landroidx/compose/ui/layout/GraphicLayerInfo;", "Landroidx/compose/ui/platform/AndroidComposeView;", "p0", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "", "p1", "Lkotlin/Function0;", "p2", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "ColorUtils", "()V", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/Canvas;)V", "invalidate", "Landroidx/compose/ui/graphics/Matrix;", "([F)V", "Landroidx/compose/ui/geometry/Offset;", "", "IsEnabledMessage", "(J)Z", "Landroidx/compose/ui/geometry/MutableRect;", "(Landroidx/compose/ui/geometry/MutableRect;Z)V", "(JZ)J", "Landroidx/compose/ui/unit/IntOffset;", "(J)V", "Landroidx/compose/ui/unit/IntSize;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/graphics/CanvasHolder;", "Landroidx/compose/ui/graphics/CanvasHolder;", "Lkotlin/jvm/functions/Function1;", "FlutterError", "Z", "WakelockPlusApiCompanion", "Lkotlin/jvm/functions/Function0;", "WakelockPlusApi", "ToggleMessage", "ToggleMessageCompanion", "Landroidx/compose/ui/platform/LayerMatrixCache;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "Landroidx/compose/ui/platform/LayerMatrixCache;", "", "Messages_gKt", "I", "Landroidx/compose/ui/platform/OutlineResolver;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/platform/OutlineResolver;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/platform/AndroidComposeView;", "WakelockPlusApiCodec", "Landroidx/compose/ui/platform/DeviceRenderNode;", "ArtificialStackFrames", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/TransformOrigin;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "J", "Companion", "UniqueDrawingIdApi29"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RenderNodeLayer implements OwnedLayer, GraphicLayerInfo {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private Paint WakelockPlusApiCodec;
    private boolean FlutterError;
    private Function1<? super Canvas, Unit> IsEnabledMessage;
    private int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final DeviceRenderNode ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Function0<Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private long WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final OutlineResolver ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final AndroidComposeView WakelockPlusApi;
    public static final int ColorUtilsCompanion = 8;
    private static final Function2<DeviceRenderNode, Matrix, Unit> ColorUtils = new Function2<DeviceRenderNode, Matrix, Unit>() { // from class: androidx.compose.ui.platform.RenderNodeLayer$Companion$getMatrix$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(DeviceRenderNode deviceRenderNode, Matrix matrix) {
            ColorUtils(deviceRenderNode, matrix);
            return Unit.INSTANCE;
        }

        public final void ColorUtils(DeviceRenderNode deviceRenderNode, Matrix matrix) {
            deviceRenderNode.ColorUtils(matrix);
        }
    };

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final LayerMatrixCache<DeviceRenderNode> WakelockPlusApiCompanion = new LayerMatrixCache<>(ColorUtils);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CanvasHolder ColorUtils = new CanvasHolder();

    public RenderNodeLayer(AndroidComposeView androidComposeView, Function1<? super Canvas, Unit> function1, Function0<Unit> function0) {
        RenderNodeApi23 renderNodeApi23;
        this.WakelockPlusApi = androidComposeView;
        this.IsEnabledMessage = function1;
        this.IsEnabledMessageCompanion = function0;
        this.ToggleMessage = new OutlineResolver(androidComposeView.WakelockPlusApiCompanioncodec2);
        TransformOrigin.Companion companion = TransformOrigin.INSTANCE;
        this.WakelockPlusApiCompanioncodec2 = TransformOrigin.Companion.ColorUtils();
        if (Build.VERSION.SDK_INT >= 29) {
            renderNodeApi23 = new RenderNodeApi29(androidComposeView);
        } else {
            renderNodeApi23 = new RenderNodeApi23(androidComposeView);
        }
        renderNodeApi23.IsEnabledMessage(true);
        renderNodeApi23.ColorUtils(false);
        this.ArtificialStackFrames = renderNodeApi23;
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeLayer$UniqueDrawingIdApi29;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class UniqueDrawingIdApi29 {
        public static final UniqueDrawingIdApi29 INSTANCE = new UniqueDrawingIdApi29();

        private UniqueDrawingIdApi29() {
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final boolean IsEnabledMessage(long p0) {
        float fToggleMessage = Offset.ToggleMessage(p0);
        float fMessages_gKt = Offset.Messages_gKt(p0);
        if (this.ArtificialStackFrames.getToggleMessage()) {
            return 0.0f <= fToggleMessage && fToggleMessage < ((float) this.ArtificialStackFrames.WakelockPlusApiCodec()) && 0.0f <= fMessages_gKt && fMessages_gKt < ((float) this.ArtificialStackFrames.Messages_gKt());
        }
        if (this.ArtificialStackFrames.FlutterError()) {
            return this.ToggleMessage.IsEnabledMessage(p0);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void ColorUtilsCompanion(long p0) {
        int iColorUtilsCompanion = IntSize.ColorUtilsCompanion(p0);
        int iIsEnabledMessageCompanion = IntSize.IsEnabledMessageCompanion(p0);
        float f = iColorUtilsCompanion;
        this.ArtificialStackFrames.IsEnabledMessage(TransformOrigin.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2) * f);
        float f2 = iIsEnabledMessageCompanion;
        this.ArtificialStackFrames.FlutterError(TransformOrigin.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2) * f2);
        DeviceRenderNode deviceRenderNode = this.ArtificialStackFrames;
        if (deviceRenderNode.ColorUtils(deviceRenderNode.getToggleMessageCompanion(), this.ArtificialStackFrames.getWakelockPlusApiCompanionExternalSyntheticLambda1(), this.ArtificialStackFrames.getToggleMessageCompanion() + iColorUtilsCompanion, this.ArtificialStackFrames.getWakelockPlusApiCompanionExternalSyntheticLambda1() + iIsEnabledMessageCompanion)) {
            OutlineResolver outlineResolver = this.ToggleMessage;
            long jColorUtils = SizeKt.ColorUtils(f, f2);
            if (!Size.IsEnabledMessageCompanion(outlineResolver.WakelockPlusApiCompanionExternalSyntheticLambda0, jColorUtils)) {
                outlineResolver.WakelockPlusApiCompanionExternalSyntheticLambda0 = jColorUtils;
                outlineResolver.ColorUtils = true;
            }
            DeviceRenderNode deviceRenderNode2 = this.ArtificialStackFrames;
            OutlineResolver outlineResolver2 = this.ToggleMessage;
            outlineResolver2.ColorUtils();
            deviceRenderNode2.IsEnabledMessageCompanion((outlineResolver2.ToggleMessageCompanion && outlineResolver2.Messages_gKt) ? outlineResolver2.IsEnabledMessageCompanion : null);
            invalidate();
            LayerMatrixCache<DeviceRenderNode> layerMatrixCache = this.WakelockPlusApiCompanion;
            layerMatrixCache.ColorUtilsCompanion = true;
            layerMatrixCache.ColorUtils = true;
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessageCompanion(long p0) {
        int toggleMessageCompanion = this.ArtificialStackFrames.getToggleMessageCompanion();
        int wakelockPlusApiCompanionExternalSyntheticLambda1 = this.ArtificialStackFrames.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        int iColorUtilsCompanion = IntOffset.ColorUtilsCompanion(p0);
        int iToggleMessageCompanion = IntOffset.ToggleMessageCompanion(p0);
        if (toggleMessageCompanion == iColorUtilsCompanion && wakelockPlusApiCompanionExternalSyntheticLambda1 == iToggleMessageCompanion) {
            return;
        }
        if (toggleMessageCompanion != iColorUtilsCompanion) {
            this.ArtificialStackFrames.ColorUtils(iColorUtilsCompanion - toggleMessageCompanion);
        }
        if (wakelockPlusApiCompanionExternalSyntheticLambda1 != iToggleMessageCompanion) {
            this.ArtificialStackFrames.IsEnabledMessageCompanion(iToggleMessageCompanion - wakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            WrapperRenderNodeLayerHelperMethods wrapperRenderNodeLayerHelperMethods = WrapperRenderNodeLayerHelperMethods.INSTANCE;
            WrapperRenderNodeLayerHelperMethods.IsEnabledMessageCompanion(this.WakelockPlusApi);
        } else {
            this.WakelockPlusApi.invalidate();
        }
        LayerMatrixCache<DeviceRenderNode> layerMatrixCache = this.WakelockPlusApiCompanion;
        layerMatrixCache.ColorUtilsCompanion = true;
        layerMatrixCache.ColorUtils = true;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void invalidate() {
        if (this.ToggleMessageCompanion || this.ColorUtilsCompanion) {
            return;
        }
        this.WakelockPlusApi.invalidate();
        if (true != this.ToggleMessageCompanion) {
            this.ToggleMessageCompanion = true;
            this.WakelockPlusApi.ColorUtils((OwnedLayer) this, true);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessageCompanion(Canvas p0) {
        android.graphics.Canvas canvasColorUtilsCompanion = AndroidCanvas_androidKt.ColorUtilsCompanion(p0);
        if (canvasColorUtilsCompanion.isHardwareAccelerated()) {
            IsEnabledMessageCompanion();
            boolean z = this.ArtificialStackFrames.WakelockPlusApi() > 0.0f;
            this.FlutterError = z;
            if (z) {
                p0.IsEnabledMessageCompanion();
            }
            this.ArtificialStackFrames.ColorUtils(canvasColorUtilsCompanion);
            if (this.FlutterError) {
                p0.FlutterError();
                return;
            }
            return;
        }
        float toggleMessageCompanion = this.ArtificialStackFrames.getToggleMessageCompanion();
        float wakelockPlusApiCompanionExternalSyntheticLambda1 = this.ArtificialStackFrames.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        float wakelockPlusApiCodec = this.ArtificialStackFrames.getWakelockPlusApiCodec();
        float colorUtilsCompanion = this.ArtificialStackFrames.getColorUtilsCompanion();
        if (this.ArtificialStackFrames.IsEnabledMessage() < 1.0f) {
            Paint paintColorUtilsCompanion = this.WakelockPlusApiCodec;
            if (paintColorUtilsCompanion == null) {
                paintColorUtilsCompanion = AndroidPaint_androidKt.ColorUtilsCompanion();
                this.WakelockPlusApiCodec = paintColorUtilsCompanion;
            }
            paintColorUtilsCompanion.ColorUtils(this.ArtificialStackFrames.IsEnabledMessage());
            canvasColorUtilsCompanion.saveLayer(toggleMessageCompanion, wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCodec, colorUtilsCompanion, paintColorUtilsCompanion.getToggleMessageCompanion());
        } else {
            p0.IsEnabledMessage();
        }
        p0.FlutterError(toggleMessageCompanion, wakelockPlusApiCompanionExternalSyntheticLambda1);
        p0.FlutterError(this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.ArtificialStackFrames));
        if (this.ArtificialStackFrames.FlutterError() || this.ArtificialStackFrames.getToggleMessage()) {
            this.ToggleMessage.ColorUtils(p0);
        }
        Function1<? super Canvas, Unit> function1 = this.IsEnabledMessage;
        if (function1 != null) {
            function1.invoke(p0);
        }
        p0.ColorUtilsCompanion();
        if (this.ToggleMessageCompanion) {
            this.ToggleMessageCompanion = false;
            this.WakelockPlusApi.ColorUtils((OwnedLayer) this, false);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessageCompanion() {
        Path path;
        if (this.ToggleMessageCompanion || !this.ArtificialStackFrames.ToggleMessageCompanion()) {
            if (!this.ArtificialStackFrames.FlutterError() || (!this.ToggleMessage.CoroutineDebuggingKt)) {
                path = null;
            } else {
                OutlineResolver outlineResolver = this.ToggleMessage;
                outlineResolver.ColorUtils();
                path = outlineResolver.ToggleMessage;
            }
            Function1<? super Canvas, Unit> function1 = this.IsEnabledMessage;
            if (function1 != null) {
                this.ArtificialStackFrames.ColorUtilsCompanion(this.ColorUtils, path, function1);
            }
            if (this.ToggleMessageCompanion) {
                this.ToggleMessageCompanion = false;
                this.WakelockPlusApi.ColorUtils((OwnedLayer) this, false);
            }
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void ColorUtils() {
        if (this.ArtificialStackFrames.ToggleMessageCompanion()) {
            this.ArtificialStackFrames.ColorUtilsCompanion();
        }
        this.IsEnabledMessage = null;
        this.IsEnabledMessageCompanion = null;
        this.ColorUtilsCompanion = true;
        if (this.ToggleMessageCompanion) {
            this.ToggleMessageCompanion = false;
            this.WakelockPlusApi.ColorUtils((OwnedLayer) this, false);
        }
        this.WakelockPlusApi.ITrustedWebActivityServiceDefault = true;
        this.WakelockPlusApi.ColorUtils(this);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final long IsEnabledMessageCompanion(long p0, boolean p1) {
        if (p1) {
            float[] fArrIsEnabledMessageCompanion = this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(this.ArtificialStackFrames);
            if (fArrIsEnabledMessageCompanion != null) {
                return androidx.compose.ui.graphics.Matrix.IsEnabledMessageCompanion(fArrIsEnabledMessageCompanion, p0);
            }
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.IsEnabledMessage();
        }
        return androidx.compose.ui.graphics.Matrix.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.ArtificialStackFrames), p0);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void ColorUtils(MutableRect p0, boolean p1) {
        if (p1) {
            float[] fArrIsEnabledMessageCompanion = this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(this.ArtificialStackFrames);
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
        androidx.compose.ui.graphics.Matrix.FlutterError(this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.ArtificialStackFrames), p0);
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessage(Function1<? super Canvas, Unit> p0, Function0<Unit> p1) {
        if (this.ToggleMessageCompanion) {
            this.ToggleMessageCompanion = false;
            this.WakelockPlusApi.ColorUtils((OwnedLayer) this, false);
        }
        this.ColorUtilsCompanion = false;
        this.FlutterError = false;
        TransformOrigin.Companion companion = TransformOrigin.INSTANCE;
        this.WakelockPlusApiCompanioncodec2 = TransformOrigin.Companion.ColorUtils();
        this.IsEnabledMessage = p0;
        this.IsEnabledMessageCompanion = p1;
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void ColorUtils(float[] p0) {
        androidx.compose.ui.graphics.Matrix.FlutterError(p0, this.WakelockPlusApiCompanion.ColorUtilsCompanion(this.ArtificialStackFrames));
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessageCompanion(float[] p0) {
        float[] fArrIsEnabledMessageCompanion = this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(this.ArtificialStackFrames);
        if (fArrIsEnabledMessageCompanion != null) {
            androidx.compose.ui.graphics.Matrix.FlutterError(p0, fArrIsEnabledMessageCompanion);
        }
    }

    @Override // androidx.compose.ui.node.OwnedLayer
    public final void IsEnabledMessage(ReusableGraphicsLayerScope p0, LayoutDirection p1, Density p2) {
        Function0<Unit> function0;
        int i = p0.ToggleMessageCompanion | this.Messages_gKt;
        int i2 = i & 4096;
        if (i2 != 0) {
            this.WakelockPlusApiCompanioncodec2 = p0._BOUNDARY;
        }
        boolean z = false;
        boolean z2 = this.ArtificialStackFrames.FlutterError() && !(this.ToggleMessage.CoroutineDebuggingKt ^ true);
        if ((i & 1) != 0) {
            this.ArtificialStackFrames.Messages_gKt(p0.WakelockPlusApiCompanioncodec2);
        }
        if ((i & 2) != 0) {
            this.ArtificialStackFrames.ToggleMessage(p0.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        if ((i & 4) != 0) {
            this.ArtificialStackFrames.IsEnabledMessageCompanion(p0.ColorUtils);
        }
        if ((i & 8) != 0) {
            this.ArtificialStackFrames.WakelockPlusApiCodec(p0.ICustomTabsCallbackStub);
        }
        if ((i & 16) != 0) {
            this.ArtificialStackFrames.WakelockPlusApiCompanionExternalSyntheticLambda0(p0.ICustomTabsServiceDefault);
        }
        if ((i & 32) != 0) {
            this.ArtificialStackFrames.ColorUtils(p0.ICustomTabsCallback);
        }
        if ((i & 64) != 0) {
            this.ArtificialStackFrames.FlutterError(ColorKt.FlutterError(p0.ColorUtilsCompanion));
        }
        if ((i & 128) != 0) {
            this.ArtificialStackFrames.ColorUtilsCompanion(ColorKt.FlutterError(p0._CREATION));
        }
        if ((i & 1024) != 0) {
            this.ArtificialStackFrames.WakelockPlusApiCompanion(p0.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        if ((i & 256) != 0) {
            this.ArtificialStackFrames.ToggleMessageCompanion(p0.WakelockPlusApiCodec);
        }
        if ((i & 512) != 0) {
            this.ArtificialStackFrames.WakelockPlusApi(p0.ArtificialStackFrames);
        }
        if ((i & 2048) != 0) {
            this.ArtificialStackFrames.ColorUtilsCompanion(p0.IsEnabledMessageCompanion);
        }
        if (i2 != 0) {
            this.ArtificialStackFrames.IsEnabledMessage(TransformOrigin.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2) * this.ArtificialStackFrames.WakelockPlusApiCodec());
            this.ArtificialStackFrames.FlutterError(TransformOrigin.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2) * this.ArtificialStackFrames.Messages_gKt());
        }
        boolean z3 = p0.FlutterError && p0.ICustomTabsCallbackDefault != RectangleShapeKt.ColorUtilsCompanion();
        if ((i & 24576) != 0) {
            this.ArtificialStackFrames.FlutterError(z3);
            this.ArtificialStackFrames.ColorUtils(p0.FlutterError && p0.ICustomTabsCallbackDefault == RectangleShapeKt.ColorUtilsCompanion());
        }
        if ((131072 & i) != 0) {
            this.ArtificialStackFrames.IsEnabledMessageCompanion(p0.WakelockPlusApiCompanion);
        }
        if ((32768 & i) != 0) {
            this.ArtificialStackFrames.IsEnabledMessage(p0.IsEnabledMessage);
        }
        boolean zColorUtils = this.ToggleMessage.ColorUtils(p0.ICustomTabsCallbackDefault, p0.ColorUtils, z3, p0.ICustomTabsCallback, p1, p2);
        if (this.ToggleMessage.ColorUtils) {
            DeviceRenderNode deviceRenderNode = this.ArtificialStackFrames;
            OutlineResolver outlineResolver = this.ToggleMessage;
            outlineResolver.ColorUtils();
            deviceRenderNode.IsEnabledMessageCompanion((outlineResolver.ToggleMessageCompanion && outlineResolver.Messages_gKt) ? outlineResolver.IsEnabledMessageCompanion : null);
        }
        if (z3 && !(!this.ToggleMessage.CoroutineDebuggingKt)) {
            z = true;
        }
        if (z2 != z || (z && zColorUtils)) {
            invalidate();
        } else if (Build.VERSION.SDK_INT >= 26) {
            WrapperRenderNodeLayerHelperMethods wrapperRenderNodeLayerHelperMethods = WrapperRenderNodeLayerHelperMethods.INSTANCE;
            WrapperRenderNodeLayerHelperMethods.IsEnabledMessageCompanion(this.WakelockPlusApi);
        } else {
            this.WakelockPlusApi.invalidate();
        }
        if (!this.FlutterError && this.ArtificialStackFrames.WakelockPlusApi() > 0.0f && (function0 = this.IsEnabledMessageCompanion) != null) {
            function0.invoke();
        }
        if ((i & 7963) != 0) {
            LayerMatrixCache<DeviceRenderNode> layerMatrixCache = this.WakelockPlusApiCompanion;
            layerMatrixCache.ColorUtilsCompanion = true;
            layerMatrixCache.ColorUtils = true;
        }
        this.Messages_gKt = p0.ToggleMessageCompanion;
    }
}
