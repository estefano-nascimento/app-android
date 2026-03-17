package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RenderEffect;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u0086\u00012\u00020\u0001:\u0002\u0086\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010e\u001a\u00020fH\u0016J\b\u0010g\u001a\u00020fH\u0002J\u0010\u0010h\u001a\u00020f2\u0006\u0010i\u001a\u00020jH\u0016J\b\u0010k\u001a\u00020lH\u0016J\u0010\u0010m\u001a\u00020f2\u0006\u0010n\u001a\u00020oH\u0016J\r\u0010p\u001a\u00020\fH\u0000¢\u0006\u0002\bqJ\u0010\u0010r\u001a\u00020f2\u0006\u0010n\u001a\u00020oH\u0016J\r\u0010s\u001a\u00020\u0018H\u0000¢\u0006\u0002\btJ\u0010\u0010u\u001a\u00020f2\u0006\u0010v\u001a\u00020\fH\u0016J\u0010\u0010w\u001a\u00020f2\u0006\u0010v\u001a\u00020\fH\u0016J.\u0010x\u001a\u00020f2\u0006\u0010y\u001a\u00020z2\b\u0010{\u001a\u0004\u0018\u00010|2\u0012\u0010}\u001a\u000e\u0012\u0004\u0012\u00020\u007f\u0012\u0004\u0012\u00020f0~H\u0016J\u0011\u0010\u0080\u0001\u001a\u00020\u00182\u0006\u0010s\u001a\u00020\u0018H\u0016J\u0015\u0010\u0081\u0001\u001a\u00020f2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u0001H\u0016J)\u0010\u0084\u0001\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\f2\u0006\u0010V\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0011\u0010\u0085\u0001\u001a\u00020f2\u0006\u0010?\u001a\u00020@H\u0002R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0018@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR*\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020!8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011R$\u0010%\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000bR\u0014\u0010(\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001bR\u0014\u0010*\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u000fR\u0016\u0010,\u001a\u00020!X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010-R\u001a\u0010.\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u000f\"\u0004\b0\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R$\u00103\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u0010\t\"\u0004\b5\u0010\u000bR$\u00106\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u0010\t\"\u0004\b8\u0010\u000bR\u001c\u00109\u001a\u0004\u0018\u00010:X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u000f\"\u0004\bC\u0010\u0011R$\u0010D\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bE\u0010\t\"\u0004\bF\u0010\u000bR$\u0010G\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u0010\t\"\u0004\bI\u0010\u000bR$\u0010J\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010\t\"\u0004\bL\u0010\u000bR$\u0010M\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bN\u0010\t\"\u0004\bO\u0010\u000bR$\u0010P\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bQ\u0010\t\"\u0004\bR\u0010\u000bR$\u0010S\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bT\u0010\u000f\"\u0004\bU\u0010\u0011R\u001a\u0010V\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u000f\"\u0004\bX\u0010\u0011R$\u0010Y\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bZ\u0010\t\"\u0004\b[\u0010\u000bR$\u0010\\\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b]\u0010\t\"\u0004\b^\u0010\u000bR\u0014\u0010_\u001a\u00020`8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010c\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0087\u0001"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeApi23;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "ownerView", "Landroidx/compose/ui/platform/AndroidComposeView;", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "value", "", "alpha", "getAlpha", "()F", "setAlpha", "(F)V", "", "ambientShadowColor", "getAmbientShadowColor", "()I", "setAmbientShadowColor", "(I)V", "bottom", "getBottom", "setBottom", "cameraDistance", "getCameraDistance", "setCameraDistance", "", "clipToBounds", "getClipToBounds", "()Z", "setClipToBounds", "(Z)V", "clipToOutline", "getClipToOutline", "setClipToOutline", "Landroidx/compose/ui/graphics/CompositingStrategy;", "compositingStrategy", "getCompositingStrategy--NrFUSI", "setCompositingStrategy-aDBOjCE", "elevation", "getElevation", "setElevation", "hasDisplayList", "getHasDisplayList", "height", "getHeight", "internalCompositingStrategy", "I", TtmlNode.LEFT, "getLeft", "setLeft", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "pivotX", "getPivotX", "setPivotX", "pivotY", "getPivotY", "setPivotY", "renderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderNode", "Landroid/view/RenderNode;", TtmlNode.RIGHT, "getRight", "setRight", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "spotShadowColor", "getSpotShadowColor", "setSpotShadowColor", "top", "getTop", "setTop", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "uniqueId", "", "getUniqueId", "()J", "width", "getWidth", "discardDisplayList", "", "discardDisplayListInternal", "drawInto", "canvas", "Landroid/graphics/Canvas;", "dumpRenderNodeData", "Landroidx/compose/ui/platform/DeviceRenderNodeData;", "getInverseMatrix", "matrix", "Landroid/graphics/Matrix;", "getLayerType", "getLayerType$ui_release", "getMatrix", "hasOverlappingRendering", "hasOverlappingRendering$ui_release", "offsetLeftAndRight", "offset", "offsetTopAndBottom", "record", "canvasHolder", "Landroidx/compose/ui/graphics/CanvasHolder;", "clipPath", "Landroidx/compose/ui/graphics/Path;", "drawBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "setHasOverlappingRendering", "setOutline", "outline", "Landroid/graphics/Outline;", "setPosition", "verifyShadowColorProperties", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RenderNodeApi23 implements DeviceRenderNode {
    public static boolean FlutterError;
    private int ColorUtilsCompanion;
    private final AndroidComposeView Messages_gKt;
    private boolean ToggleMessage;
    private int ToggleMessageCompanion;
    private int WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private RenderEffect WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final RenderNode WakelockPlusApiCompanioncodec2;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    public static final int IsEnabledMessage = 8;
    private static boolean ColorUtils = true;

    public RenderNodeApi23(AndroidComposeView androidComposeView) {
        this.Messages_gKt = androidComposeView;
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        this.WakelockPlusApiCompanioncodec2 = renderNodeCreate;
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        this.WakelockPlusApi = CompositingStrategy.Companion.ColorUtilsCompanion();
        if (ColorUtils) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            ColorUtils(renderNodeCreate);
            WakelockPlusApiCompanioncodec2();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            ColorUtils = false;
        }
        if (FlutterError) {
            throw new NoClassDefFoundError();
        }
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final int WakelockPlusApiCodec() {
        return getWakelockPlusApiCodec() - getToggleMessageCompanion();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final int Messages_gKt() {
        return getColorUtilsCompanion() - getWakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void Messages_gKt(float f) {
        this.WakelockPlusApiCompanioncodec2.setScaleX(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ToggleMessage(float f) {
        this.WakelockPlusApiCompanioncodec2.setScaleY(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void WakelockPlusApiCodec(float f) {
        this.WakelockPlusApiCompanioncodec2.setTranslationX(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0(float f) {
        this.WakelockPlusApiCompanioncodec2.setTranslationY(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final float WakelockPlusApi() {
        return this.WakelockPlusApiCompanioncodec2.getElevation();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(float f) {
        this.WakelockPlusApiCompanioncodec2.setElevation(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void FlutterError(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            RenderNodeVerificationHelper28 renderNodeVerificationHelper28 = RenderNodeVerificationHelper28.ColorUtils;
            RenderNodeVerificationHelper28.ColorUtils(this.WakelockPlusApiCompanioncodec2, i);
        }
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtilsCompanion(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            RenderNodeVerificationHelper28 renderNodeVerificationHelper28 = RenderNodeVerificationHelper28.ColorUtils;
            RenderNodeVerificationHelper28.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, i);
        }
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void WakelockPlusApiCompanion(float f) {
        this.WakelockPlusApiCompanioncodec2.setRotation(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ToggleMessageCompanion(float f) {
        this.WakelockPlusApiCompanioncodec2.setRotationX(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void WakelockPlusApi(float f) {
        this.WakelockPlusApiCompanioncodec2.setRotationY(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtilsCompanion(float f) {
        this.WakelockPlusApiCompanioncodec2.setCameraDistance(-f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessage(float f) {
        this.WakelockPlusApiCompanioncodec2.setPivotX(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void FlutterError(float f) {
        this.WakelockPlusApiCompanioncodec2.setPivotY(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final boolean FlutterError() {
        return this.WakelockPlusApiCompanioncodec2.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void FlutterError(boolean z) {
        this.WakelockPlusApiCompanioncodec2.setClipToOutline(z);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(boolean z) {
        this.ToggleMessage = z;
        this.WakelockPlusApiCompanioncodec2.setClipToBounds(z);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final float IsEnabledMessage() {
        return this.WakelockPlusApiCompanioncodec2.getAlpha();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessageCompanion(float f) {
        this.WakelockPlusApiCompanioncodec2.setAlpha(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessage(int i) {
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        if (CompositingStrategy.FlutterError(i, CompositingStrategy.Companion.FlutterError())) {
            this.WakelockPlusApiCompanioncodec2.setLayerType(2);
            this.WakelockPlusApiCompanioncodec2.setHasOverlappingRendering(true);
        } else {
            CompositingStrategy.Companion companion2 = CompositingStrategy.INSTANCE;
            if (CompositingStrategy.FlutterError(i, CompositingStrategy.Companion.ColorUtils())) {
                this.WakelockPlusApiCompanioncodec2.setLayerType(0);
                this.WakelockPlusApiCompanioncodec2.setHasOverlappingRendering(false);
            } else {
                this.WakelockPlusApiCompanioncodec2.setLayerType(0);
                this.WakelockPlusApiCompanioncodec2.setHasOverlappingRendering(true);
            }
        }
        this.WakelockPlusApi = i;
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final boolean ToggleMessageCompanion() {
        return this.WakelockPlusApiCompanioncodec2.isValid();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessageCompanion(Outline outline) {
        this.WakelockPlusApiCompanioncodec2.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final boolean ColorUtils(int i, int i2, int i3, int i4) {
        ToggleMessage(i);
        Messages_gKt(i2);
        ToggleMessageCompanion(i3);
        WakelockPlusApi(i4);
        return this.WakelockPlusApiCompanioncodec2.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(int i) {
        ToggleMessage(getToggleMessageCompanion() + i);
        ToggleMessageCompanion(getWakelockPlusApiCodec() + i);
        this.WakelockPlusApiCompanioncodec2.offsetLeftAndRight(i);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessageCompanion(int i) {
        Messages_gKt(getWakelockPlusApiCompanionExternalSyntheticLambda1() + i);
        WakelockPlusApi(getColorUtilsCompanion() + i);
        this.WakelockPlusApiCompanioncodec2.offsetTopAndBottom(i);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtilsCompanion(CanvasHolder canvasHolder, Path path, Function1<? super Canvas, Unit> function1) {
        android.graphics.Canvas canvasStart = this.WakelockPlusApiCompanioncodec2.start(WakelockPlusApiCodec(), Messages_gKt());
        android.graphics.Canvas canvas = canvasHolder.getColorUtilsCompanion().IsEnabledMessage;
        canvasHolder.getColorUtilsCompanion().IsEnabledMessage = canvasStart;
        AndroidCanvas colorUtilsCompanion = canvasHolder.getColorUtilsCompanion();
        if (path != null) {
            colorUtilsCompanion.IsEnabledMessage();
            Canvas.CC.ColorUtils(colorUtilsCompanion, path);
        }
        function1.invoke(colorUtilsCompanion);
        if (path != null) {
            colorUtilsCompanion.ColorUtilsCompanion();
        }
        canvasHolder.getColorUtilsCompanion().IsEnabledMessage = canvas;
        this.WakelockPlusApiCompanioncodec2.end(canvasStart);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(Matrix matrix) {
        this.WakelockPlusApiCompanioncodec2.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(android.graphics.Canvas canvas) {
        Intrinsics.checkNotNull(canvas, "");
        ((DisplayListCanvas) canvas).drawRenderNode(this.WakelockPlusApiCompanioncodec2);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final boolean IsEnabledMessage(boolean z) {
        return this.WakelockPlusApiCompanioncodec2.setHasOverlappingRendering(z);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtilsCompanion() {
        WakelockPlusApiCompanioncodec2();
    }

    private final void WakelockPlusApiCompanioncodec2() {
        if (Build.VERSION.SDK_INT >= 24) {
            RenderNodeVerificationHelper24.ColorUtilsCompanion.FlutterError(this.WakelockPlusApiCompanioncodec2);
        } else {
            RenderNodeVerificationHelper23.FlutterError.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2);
        }
    }

    private final void ColorUtils(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            RenderNodeVerificationHelper28 renderNodeVerificationHelper28 = RenderNodeVerificationHelper28.ColorUtils;
            RenderNodeVerificationHelper28 renderNodeVerificationHelper282 = RenderNodeVerificationHelper28.ColorUtils;
            RenderNodeVerificationHelper28.ColorUtils(renderNode, RenderNodeVerificationHelper28.IsEnabledMessage(renderNode));
            RenderNodeVerificationHelper28 renderNodeVerificationHelper283 = RenderNodeVerificationHelper28.ColorUtils;
            RenderNodeVerificationHelper28 renderNodeVerificationHelper284 = RenderNodeVerificationHelper28.ColorUtils;
            RenderNodeVerificationHelper28.ColorUtilsCompanion(renderNode, RenderNodeVerificationHelper28.FlutterError(renderNode));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00048\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeApi23$Companion;", "", "<init>", "()V", "", "ColorUtils", "Z", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void Messages_gKt(int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
    }

    public final void ToggleMessageCompanion(int i) {
        this.WakelockPlusApiCodec = i;
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessageCompanion(RenderEffect renderEffect) {
        this.WakelockPlusApiCompanion = renderEffect;
    }

    public final void ToggleMessage(int i) {
        this.ToggleMessageCompanion = i;
    }

    public final void WakelockPlusApi(int i) {
        this.ColorUtilsCompanion = i;
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final int getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final int getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getToggleMessage() {
        return this.ToggleMessage;
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
