package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RenderEffect;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\n\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ5\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u0014H\u0016¢\u0006\u0004\b\u0007\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u0010\u0010\u001cJ/\u0010\n\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\n\u0010\u001eR$\u0010\u0007\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010 \"\u0004\b\u0010\u0010!R\u001e\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b\"\u0010\u000fR\u0014\u0010\"\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010#R\u001e\u0010\u0019\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b\u0007\u0010!R$\u0010\u0010\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00188W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010$\"\u0004\b\n\u0010%R$\u0010&\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00188W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\"\u0010$\"\u0004\b\"\u0010%R!\u0010(\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020'8V@WX\u0096\u000eø\u0001\u0000¢\u0006\u0006\"\u0004\b\u0019\u0010\u000fR$\u0010)\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010 \"\u0004\b\n\u0010!R\u0014\u0010+\u001a\u00020\u00188WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010$R\u0014\u0010*\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010#R\u0019\u0010-\u001a\u00020'8\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010/R\u0014\u00101\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010#R\u0014\u00103\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u00102R\u001e\u00104\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b\u0019\u0010!R\u001e\u00105\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b\"\u0010!R\"\u00107\u001a\u0004\u0018\u00010.2\b\u0010\u0003\u001a\u0004\u0018\u00010.8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b\u0010\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u00109R\u0014\u0010;\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010#R\u001e\u0010<\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b*\u0010!R\u001e\u0010=\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b&\u0010!R\u001e\u0010>\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b+\u0010!R\u001e\u0010?\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b)\u0010!R\u001e\u0010@\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b(\u0010!R\u001e\u0010A\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b\u0007\u0010\u000fR\u0014\u0010B\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010#R\u001e\u0010C\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b0\u0010!R\u001e\u0010D\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f8V@WX\u0096\u000e¢\u0006\u0006\"\u0004\b-\u0010!R\u0014\u0010E\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010#\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/RenderNodeApi29;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "Landroidx/compose/ui/platform/AndroidComposeView;", "p0", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "", "ColorUtilsCompanion", "()V", "Landroid/graphics/Canvas;", "ColorUtils", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Matrix;", "(Landroid/graphics/Matrix;)V", "", "(I)V", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/CanvasHolder;", "Landroidx/compose/ui/graphics/Path;", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "p2", "(Landroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/Path;Lkotlin/jvm/functions/Function1;)V", "", "IsEnabledMessage", "(Z)Z", "Landroid/graphics/Outline;", "(Landroid/graphics/Outline;)V", "p3", "(IIII)Z", "", "()F", "(F)V", "FlutterError", "()I", "()Z", "(Z)V", "WakelockPlusApi", "Landroidx/compose/ui/graphics/CompositingStrategy;", "ToggleMessage", "Messages_gKt", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "I", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/graphics/RenderEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/platform/AndroidComposeView;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "_BOUNDARY", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "ICustomTabsCallback", "Landroid/graphics/RenderNode;", "Landroid/graphics/RenderNode;", "ICustomTabsCallbackDefault", "_CREATION", "CoroutineDebuggingKt", "ICustomTabsCallbackStubProxy", "ICustomTabsCallbackStub", "ICustomTabsServiceDefault", "ICustomTabsService", "ICustomTabsCallback_Parcel", "ICustomTabsServiceStubProxy", "IEngagementSignalsCallbackDefault", "IEngagementSignalsCallback", "ICustomTabsService_Parcel"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RenderNodeApi29 implements DeviceRenderNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RenderNode ICustomTabsCallbackDefault = NotificationCompat$$ExternalSyntheticApiModelOutline0.gK_("Compose");

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AndroidComposeView WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private RenderEffect WakelockPlusApiCodec;

    public RenderNodeApi29(AndroidComposeView androidComposeView) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = androidComposeView;
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = CompositingStrategy.Companion.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final int WakelockPlusApiCompanion() {
        return this.ICustomTabsCallbackDefault.getLeft();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.ICustomTabsCallbackDefault.getTop();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final int ToggleMessage() {
        return this.ICustomTabsCallbackDefault.getRight();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final int ColorUtils() {
        return this.ICustomTabsCallbackDefault.getBottom();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final int WakelockPlusApiCodec() {
        return this.ICustomTabsCallbackDefault.getWidth();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final int Messages_gKt() {
        return this.ICustomTabsCallbackDefault.getHeight();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void Messages_gKt(float f) {
        this.ICustomTabsCallbackDefault.setScaleX(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ToggleMessage(float f) {
        this.ICustomTabsCallbackDefault.setScaleY(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void WakelockPlusApiCodec(float f) {
        this.ICustomTabsCallbackDefault.setTranslationX(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0(float f) {
        this.ICustomTabsCallbackDefault.setTranslationY(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final float WakelockPlusApi() {
        return this.ICustomTabsCallbackDefault.getElevation();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(float f) {
        this.ICustomTabsCallbackDefault.setElevation(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void FlutterError(int i) {
        this.ICustomTabsCallbackDefault.setAmbientShadowColor(i);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtilsCompanion(int i) {
        this.ICustomTabsCallbackDefault.setSpotShadowColor(i);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void WakelockPlusApiCompanion(float f) {
        this.ICustomTabsCallbackDefault.setRotationZ(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ToggleMessageCompanion(float f) {
        this.ICustomTabsCallbackDefault.setRotationX(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void WakelockPlusApi(float f) {
        this.ICustomTabsCallbackDefault.setRotationY(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtilsCompanion(float f) {
        this.ICustomTabsCallbackDefault.setCameraDistance(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessage(float f) {
        this.ICustomTabsCallbackDefault.setPivotX(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void FlutterError(float f) {
        this.ICustomTabsCallbackDefault.setPivotY(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final boolean FlutterError() {
        return this.ICustomTabsCallbackDefault.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void FlutterError(boolean z) {
        this.ICustomTabsCallbackDefault.setClipToOutline(z);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final boolean IsEnabledMessageCompanion() {
        return this.ICustomTabsCallbackDefault.getClipToBounds();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(boolean z) {
        this.ICustomTabsCallbackDefault.setClipToBounds(z);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final float IsEnabledMessage() {
        return this.ICustomTabsCallbackDefault.getAlpha();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessageCompanion(float f) {
        this.ICustomTabsCallbackDefault.setAlpha(f);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessageCompanion(RenderEffect renderEffect) {
        this.WakelockPlusApiCodec = renderEffect;
        if (Build.VERSION.SDK_INT >= 31) {
            RenderNodeApi29VerificationHelper.INSTANCE.gj_(this.ICustomTabsCallbackDefault, renderEffect);
        }
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessage(int i) {
        RenderNode renderNode = this.ICustomTabsCallbackDefault;
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        if (!CompositingStrategy.FlutterError(i, CompositingStrategy.Companion.FlutterError())) {
            CompositingStrategy.Companion companion2 = CompositingStrategy.INSTANCE;
            if (CompositingStrategy.FlutterError(i, CompositingStrategy.Companion.ColorUtils())) {
                renderNode.setUseCompositingLayer(false, null);
                renderNode.setHasOverlappingRendering(false);
            } else {
                renderNode.setUseCompositingLayer(false, null);
                renderNode.setHasOverlappingRendering(true);
            }
        } else {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final boolean ToggleMessageCompanion() {
        return this.ICustomTabsCallbackDefault.hasDisplayList();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessageCompanion(Outline p0) {
        this.ICustomTabsCallbackDefault.setOutline(p0);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final boolean ColorUtils(int p0, int p1, int p2, int p3) {
        return this.ICustomTabsCallbackDefault.setPosition(p0, p1, p2, p3);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(int p0) {
        this.ICustomTabsCallbackDefault.offsetLeftAndRight(p0);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void IsEnabledMessageCompanion(int p0) {
        this.ICustomTabsCallbackDefault.offsetTopAndBottom(p0);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtilsCompanion(CanvasHolder p0, Path p1, Function1<? super Canvas, Unit> p2) {
        RecordingCanvas recordingCanvasBeginRecording = this.ICustomTabsCallbackDefault.beginRecording();
        android.graphics.Canvas canvas = p0.getColorUtilsCompanion().IsEnabledMessage;
        p0.getColorUtilsCompanion().IsEnabledMessage = recordingCanvasBeginRecording;
        AndroidCanvas colorUtilsCompanion = p0.getColorUtilsCompanion();
        if (p1 != null) {
            colorUtilsCompanion.IsEnabledMessage();
            Canvas.CC.ColorUtils(colorUtilsCompanion, p1);
        }
        p2.invoke(colorUtilsCompanion);
        if (p1 != null) {
            colorUtilsCompanion.ColorUtilsCompanion();
        }
        p0.getColorUtilsCompanion().IsEnabledMessage = canvas;
        this.ICustomTabsCallbackDefault.endRecording();
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(Matrix p0) {
        this.ICustomTabsCallbackDefault.getMatrix(p0);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtils(android.graphics.Canvas p0) {
        p0.drawRenderNode(this.ICustomTabsCallbackDefault);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final boolean IsEnabledMessage(boolean p0) {
        return this.ICustomTabsCallbackDefault.setHasOverlappingRendering(p0);
    }

    @Override // androidx.compose.ui.platform.DeviceRenderNode
    public final void ColorUtilsCompanion() {
        this.ICustomTabsCallbackDefault.discardDisplayList();
    }
}
