package androidx.compose.ui.platform;

import android.graphics.Outline;
import android.os.Build;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ=\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0016J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001e\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0019\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010\"\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0016\u0010)\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0018\u0010*\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0019\u0010%\u001a\u00020+8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b,\u0010-R\u0019\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u0010'\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0019\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b*\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010 R\u0018\u00105\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010 R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u00104\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010 R\u0016\u00103\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/OutlineResolver;", "", "Landroidx/compose/ui/unit/Density;", "p0", "<init>", "(Landroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/graphics/Canvas;", "", "ColorUtils", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroidx/compose/ui/geometry/Offset;", "", "IsEnabledMessage", "(J)Z", "Landroidx/compose/ui/graphics/Shape;", "", "p1", "p2", "p3", "Landroidx/compose/ui/unit/LayoutDirection;", "p4", "p5", "(Landroidx/compose/ui/graphics/Shape;FZFLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Z", "()V", "Landroidx/compose/ui/graphics/Path;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/Path;)V", "ColorUtilsCompanion", "Z", "Landroid/graphics/Outline;", "Landroid/graphics/Outline;", "ToggleMessageCompanion", "Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/graphics/Outline;", "Messages_gKt", "Landroidx/compose/ui/graphics/Outline;", "FlutterError", "WakelockPlusApiCompanion", "Landroidx/compose/ui/unit/Density;", "WakelockPlusApiCodec", "Landroidx/compose/ui/unit/LayoutDirection;", "WakelockPlusApi", "ToggleMessage", "Landroidx/compose/ui/geometry/Size;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "J", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/graphics/Shape;", "CoroutineDebuggingKt", "ICustomTabsCallbackDefault", "_CREATION", "Landroidx/compose/ui/geometry/RoundRect;", "_BOUNDARY", "Landroidx/compose/ui/geometry/RoundRect;", "ICustomTabsCallback"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OutlineResolver {
    private long ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean Messages_gKt = true;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean ColorUtils;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private Path WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Path ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private Path ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private Path _CREATION;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final Outline IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private androidx.compose.ui.graphics.Outline FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    long WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Path ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    boolean CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private LayoutDirection WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Density IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private float WakelockPlusApiCodec;
    private Shape WakelockPlusApiCompanioncodec2;
    private RoundRect _BOUNDARY;

    public OutlineResolver(Density density) {
        this.IsEnabledMessage = density;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.IsEnabledMessageCompanion = outline;
        Size.Companion companion = Size.INSTANCE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Size.Companion.IsEnabledMessageCompanion();
        this.WakelockPlusApiCompanioncodec2 = RectangleShapeKt.ColorUtilsCompanion();
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        this.ArtificialStackFrames = Offset.Companion.IsEnabledMessageCompanion();
        Size.Companion companion3 = Size.INSTANCE;
        this.WakelockPlusApiCompanion = Size.Companion.IsEnabledMessageCompanion();
        this.WakelockPlusApi = LayoutDirection.Ltr;
    }

    public final boolean ColorUtils(Shape p0, float p1, boolean p2, float p3, LayoutDirection p4, Density p5) {
        this.IsEnabledMessageCompanion.setAlpha(p1);
        boolean z = !Intrinsics.areEqual(this.WakelockPlusApiCompanioncodec2, p0);
        if (z) {
            this.WakelockPlusApiCompanioncodec2 = p0;
            this.ColorUtils = true;
        }
        boolean z2 = p2 || p3 > 0.0f;
        if (this.ToggleMessageCompanion != z2) {
            this.ToggleMessageCompanion = z2;
            this.ColorUtils = true;
        }
        if (this.WakelockPlusApi != p4) {
            this.WakelockPlusApi = p4;
            this.ColorUtils = true;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessage, p5)) {
            this.IsEnabledMessage = p5;
            this.ColorUtils = true;
        }
        return z;
    }

    public final boolean IsEnabledMessage(long p0) {
        androidx.compose.ui.graphics.Outline outline;
        if (this.ToggleMessageCompanion && (outline = this.FlutterError) != null) {
            return ShapeContainingUtilKt.IsEnabledMessage(outline, Offset.ToggleMessage(p0), Offset.Messages_gKt(p0), this.ICustomTabsCallbackDefault, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
        return true;
    }

    final void ColorUtils() {
        if (this.ColorUtils) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            this.ArtificialStackFrames = Offset.Companion.IsEnabledMessageCompanion();
            long j = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.WakelockPlusApiCompanion = j;
            this.WakelockPlusApiCodec = 0.0f;
            this.ToggleMessage = null;
            this.ColorUtils = false;
            this.CoroutineDebuggingKt = false;
            if (this.ToggleMessageCompanion && Size.IsEnabledMessage(j) > 0.0f && Size.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0) > 0.0f) {
                this.Messages_gKt = true;
                androidx.compose.ui.graphics.Outline outlineIsEnabledMessageCompanion = this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApi, this.IsEnabledMessage);
                this.FlutterError = outlineIsEnabledMessageCompanion;
                if (!(outlineIsEnabledMessageCompanion instanceof Outline.Rectangle)) {
                    if (!(outlineIsEnabledMessageCompanion instanceof Outline.Rounded)) {
                        if (outlineIsEnabledMessageCompanion instanceof Outline.Generic) {
                            IsEnabledMessageCompanion(((Outline.Generic) outlineIsEnabledMessageCompanion).getColorUtilsCompanion());
                            return;
                        }
                        return;
                    }
                    RoundRect flutterError = ((Outline.Rounded) outlineIsEnabledMessageCompanion).getFlutterError();
                    float fColorUtils = CornerRadius.ColorUtils(flutterError.getWakelockPlusApi());
                    this.ArtificialStackFrames = OffsetKt.ColorUtils(flutterError.getIsEnabledMessage(), flutterError.getToggleMessageCompanion());
                    this.WakelockPlusApiCompanion = SizeKt.ColorUtils(flutterError.IsEnabledMessageCompanion - flutterError.IsEnabledMessage, flutterError.ColorUtilsCompanion - flutterError.ToggleMessageCompanion);
                    if (RoundRectKt.ColorUtilsCompanion(flutterError)) {
                        this.IsEnabledMessageCompanion.setRoundRect(MathKt.roundToInt(flutterError.getIsEnabledMessage()), MathKt.roundToInt(flutterError.getToggleMessageCompanion()), MathKt.roundToInt(flutterError.getIsEnabledMessageCompanion()), MathKt.roundToInt(flutterError.getColorUtilsCompanion()), fColorUtils);
                        this.WakelockPlusApiCodec = fColorUtils;
                        return;
                    }
                    Path pathColorUtilsCompanion = this.ColorUtilsCompanion;
                    if (pathColorUtilsCompanion == null) {
                        pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
                        this.ColorUtilsCompanion = pathColorUtilsCompanion;
                    }
                    pathColorUtilsCompanion.WakelockPlusApi();
                    pathColorUtilsCompanion.IsEnabledMessageCompanion(flutterError);
                    IsEnabledMessageCompanion(pathColorUtilsCompanion);
                    return;
                }
                Rect colorUtils = ((Outline.Rectangle) outlineIsEnabledMessageCompanion).getColorUtils();
                this.ArtificialStackFrames = OffsetKt.ColorUtils(colorUtils.getColorUtils(), colorUtils.getFlutterError());
                this.WakelockPlusApiCompanion = SizeKt.ColorUtils(colorUtils.IsEnabledMessageCompanion - colorUtils.ColorUtils, colorUtils.IsEnabledMessage - colorUtils.FlutterError);
                this.IsEnabledMessageCompanion.setRect(MathKt.roundToInt(colorUtils.getColorUtils()), MathKt.roundToInt(colorUtils.getFlutterError()), MathKt.roundToInt(colorUtils.getIsEnabledMessageCompanion()), MathKt.roundToInt(colorUtils.getIsEnabledMessage()));
                return;
            }
            this.IsEnabledMessageCompanion.setEmpty();
        }
    }

    private final void IsEnabledMessageCompanion(Path p0) {
        if (Build.VERSION.SDK_INT <= 28 && !p0.ColorUtils()) {
            this.Messages_gKt = false;
            this.IsEnabledMessageCompanion.setEmpty();
            this.CoroutineDebuggingKt = true;
        } else {
            android.graphics.Outline outline = this.IsEnabledMessageCompanion;
            if (p0 instanceof AndroidPath) {
                outline.setConvexPath(((AndroidPath) p0).getIsEnabledMessageCompanion());
                this.CoroutineDebuggingKt = !this.IsEnabledMessageCompanion.canClip();
            } else {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
        }
        this.ToggleMessage = p0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(androidx.compose.ui.graphics.Canvas r11) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.OutlineResolver.ColorUtils(androidx.compose.ui.graphics.Canvas):void");
    }
}
