package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.FontScaling;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0096\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR'\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b8\u0017@WX\u0097\u000eø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\tR$\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00148\u0017@WX\u0097\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0015\"\u0004\b\f\u0010\u0016R'\u0010\f\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00178\u0017@WX\u0097\u000eø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0018\"\u0004\b\u0011\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0012R\u0014\u0010\u000e\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u001b8\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001c\u001a\u00020\u001e8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\b\u0010\u0018R(\u0010\b\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u001f8\u0017@WX\u0097\u000e¢\u0006\f\n\u0004\b\u000e\u0010 \"\u0004\b\f\u0010!R*\u0010\"\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u000e\u0010\tR*\u0010#\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\f\u0010\u0012\"\u0004\b\u001a\u0010\tR*\u0010$\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0007\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001c\u0010\tR*\u0010%\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0007\u001a\u0004\b\b\u0010\u0012\"\u0004\b&\u0010\tR*\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0007\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b#\u0010\tR$\u0010'\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\f\n\u0004\b\"\u0010\u0007\"\u0004\b$\u0010\tR$\u0010+\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020(8\u0017@WX\u0097\u000e¢\u0006\f\n\u0004\b&\u0010)\"\u0004\b\u0011\u0010*R\u001f\u0010-\u001a\u00020,8\u0017@\u0017X\u0097\fø\u0001\u0000¢\u0006\f\n\u0004\b-\u0010\r\u001a\u0004\b\u000e\u0010.R'\u0010/\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b8\u0017@WX\u0097\u000eø\u0001\u0000¢\u0006\f\n\u0004\b/\u0010\r\"\u0004\b\b\u0010\u000fR-\u00101\u001a\u0002002\u0006\u0010\u0005\u001a\u0002008\u0017@WX\u0097\u000eø\u0001\u0000¢\u0006\u0012\n\u0004\b1\u0010\r\u001a\u0004\b\u001a\u0010.\"\u0004\b\u001c\u0010\u000fR*\u00102\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0007\u001a\u0004\b#\u0010\u0012\"\u0004\b%\u0010\tR*\u00103\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0007\u001a\u0004\b&\u0010\u0012\"\u0004\b\"\u0010\t\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "<init>", "()V", "", "p0", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanion", "(F)V", "ColorUtils", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessage", "J", "ToggleMessage", "(J)V", "FlutterError", "IsEnabledMessageCompanion", "()F", "Messages_gKt", "", "Z", "(Z)V", "Landroidx/compose/ui/graphics/CompositingStrategy;", "I", "(I)V", "WakelockPlusApi", "Landroidx/compose/ui/unit/Density;", "ToggleMessageCompanion", "Landroidx/compose/ui/unit/Density;", "", "Landroidx/compose/ui/graphics/RenderEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "WakelockPlusApiCodec", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsCallback", "Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/ui/graphics/Shape;)V", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/geometry/Size;", "CoroutineDebuggingKt", "()J", "_CREATION", "Landroidx/compose/ui/graphics/TransformOrigin;", "_BOUNDARY", "ICustomTabsCallbackStub", "ICustomTabsServiceDefault"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ReusableGraphicsLayerScope implements GraphicsLayerScope {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int IsEnabledMessage;
    public long CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallback */
    public float ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault */
    public float ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean FlutterError;

    /* JADX INFO: renamed from: Messages_gKt */
    public float ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public RenderEffect WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public Density Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi */
    public float WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCodec */
    public float ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public int ToggleMessageCompanion;
    public float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    public Shape ICustomTabsCallbackDefault;
    public long _BOUNDARY;
    public float WakelockPlusApiCompanioncodec2 = 1.0f;

    /* JADX INFO: renamed from: ArtificialStackFrames */
    public float WakelockPlusApiCompanionExternalSyntheticLambda1 = 1.0f;

    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public float ColorUtils = 1.0f;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public long ColorUtilsCompanion = GraphicsLayerScopeKt.FlutterError();
    public long _CREATION = GraphicsLayerScopeKt.FlutterError();

    /* JADX INFO: renamed from: FlutterError */
    public float IsEnabledMessageCompanion = 8.0f;

    public ReusableGraphicsLayerScope() {
        TransformOrigin.Companion companion = TransformOrigin.INSTANCE;
        this._BOUNDARY = TransformOrigin.Companion.ColorUtils();
        this.ICustomTabsCallbackDefault = RectangleShapeKt.ColorUtilsCompanion();
        CompositingStrategy.Companion companion2 = CompositingStrategy.INSTANCE;
        this.IsEnabledMessage = CompositingStrategy.Companion.ColorUtilsCompanion();
        Size.Companion companion3 = Size.INSTANCE;
        this.CoroutineDebuggingKt = Size.Companion.IsEnabledMessage();
        this.Messages_gKt = DensityKt.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void ToggleMessage(long j) {
        if (Color.ColorUtils(this.ColorUtilsCompanion, j)) {
            return;
        }
        this.ToggleMessageCompanion |= 64;
        this.ColorUtilsCompanion = j;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void WakelockPlusApiCompanion(long j) {
        if (Color.ColorUtils(this._CREATION, j)) {
            return;
        }
        this.ToggleMessageCompanion |= 128;
        this._CREATION = j;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void ToggleMessageCompanion(long j) {
        if (TransformOrigin.IsEnabledMessageCompanion(this._BOUNDARY, j)) {
            return;
        }
        this.ToggleMessageCompanion |= 4096;
        this._BOUNDARY = j;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void IsEnabledMessageCompanion(Shape shape) {
        if (Intrinsics.areEqual(this.ICustomTabsCallbackDefault, shape)) {
            return;
        }
        this.ToggleMessageCompanion |= 8192;
        this.ICustomTabsCallbackDefault = shape;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void IsEnabledMessageCompanion(int i) {
        if (CompositingStrategy.FlutterError(this.IsEnabledMessage, i)) {
            return;
        }
        this.ToggleMessageCompanion |= 32768;
        this.IsEnabledMessage = i;
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils */
    public final float getIsEnabledMessageCompanion() {
        return this.Messages_gKt.getIsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final float getFlutterError() {
        return this.Messages_gKt.getFlutterError();
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void IsEnabledMessage(RenderEffect renderEffect) {
        if (Intrinsics.areEqual(this.WakelockPlusApiCompanion, renderEffect)) {
            return;
        }
        this.ToggleMessageCompanion |= 131072;
        this.WakelockPlusApiCompanion = renderEffect;
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long IsEnabledMessage(float f) {
        return Density.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ long FlutterError(float f) {
        return FontScaling.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long d_(long j) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float IsEnabledMessageCompanion(float f) {
        return Density.CC.IsEnabledMessageCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtils(long j) {
        return Density.CC.IsEnabledMessage((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long c_(long j) {
        return Density.CC.ColorUtils((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float a_(int i) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtilsCompanion(float f) {
        return Density.CC.ColorUtils(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ float b_(long j) {
        return FontScaling.CC.IsEnabledMessageCompanion(this, j);
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void WakelockPlusApiCodec(float f) {
        if (this.ICustomTabsServiceDefault != f) {
            this.ToggleMessageCompanion |= 16;
            this.ICustomTabsServiceDefault = f;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void WakelockPlusApiCompanioncodec2(float f) {
        if (this.ICustomTabsCallbackStub != f) {
            this.ToggleMessageCompanion |= 8;
            this.ICustomTabsCallbackStub = f;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0(float f) {
        if (this.ICustomTabsCallback != f) {
            this.ToggleMessageCompanion |= 32;
            this.ICustomTabsCallback = f;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void ArtificialStackFrames(float f) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != f) {
            this.ToggleMessageCompanion |= 2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1(float f) {
        if (this.WakelockPlusApiCompanioncodec2 != f) {
            this.ToggleMessageCompanion |= 1;
            this.WakelockPlusApiCompanioncodec2 = f;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void ToggleMessageCompanion(float f) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != f) {
            this.ToggleMessageCompanion |= 1024;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void WakelockPlusApi(float f) {
        if (this.ArtificialStackFrames != f) {
            this.ToggleMessageCompanion |= 512;
            this.ArtificialStackFrames = f;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void ToggleMessage(float f) {
        if (this.WakelockPlusApiCodec != f) {
            this.ToggleMessageCompanion |= 256;
            this.WakelockPlusApiCodec = f;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void IsEnabledMessage(boolean z) {
        if (this.FlutterError != z) {
            this.ToggleMessageCompanion |= 16384;
            this.FlutterError = z;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void Messages_gKt(float f) {
        if (this.IsEnabledMessageCompanion != f) {
            this.ToggleMessageCompanion |= 2048;
            this.IsEnabledMessageCompanion = f;
        }
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    public final void WakelockPlusApiCompanion(float f) {
        if (this.ColorUtils != f) {
            this.ToggleMessageCompanion |= 4;
            this.ColorUtils = f;
        }
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int ColorUtils(float f) {
        return Density.CC.IsEnabledMessage(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int a_(long j) {
        return Density.CC.FlutterError(this, j);
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final float getICustomTabsServiceDefault() {
        return this.ICustomTabsServiceDefault;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final float getICustomTabsCallbackStub() {
        return this.ICustomTabsCallbackStub;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final long get_BOUNDARY() {
        return this._BOUNDARY;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final long getCoroutineDebuggingKt() {
        return this.CoroutineDebuggingKt;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final float getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final float getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final float getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final float getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final float getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    @Override // androidx.compose.ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
