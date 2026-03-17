package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\u0007\u001a\u00020\u0010*\u00020\f2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\tø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u0010*\u00020\fH$¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R%\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u0017¢\u0006\u0002\b\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\r8'X¦\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001aR\u0018\u0010\n\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/painter/Painter;", "", "<init>", "()V", "", "p0", "", "ColorUtils", "(F)Z", "Landroidx/compose/ui/graphics/ColorFilter;", "FlutterError", "(Landroidx/compose/ui/graphics/ColorFilter;)Z", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/geometry/Size;", "p1", "p2", "", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFLandroidx/compose/ui/graphics/ColorFilter;)V", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/ColorFilter;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function1;", "()J", "IsEnabledMessage", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/graphics/Paint;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/LayoutDirection;", "ToggleMessageCompanion", "Messages_gKt", "Z", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Painter {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ColorFilter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Paint FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float ColorUtilsCompanion = 1.0f;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private LayoutDirection ToggleMessageCompanion = LayoutDirection.Ltr;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<DrawScope, Unit> IsEnabledMessageCompanion = new Function1<DrawScope, Unit>() { // from class: androidx.compose.ui.graphics.painter.Painter$drawLambda$1
        public final void IsEnabledMessage(DrawScope drawScope) {
            this.ColorUtils.IsEnabledMessageCompanion(drawScope);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(DrawScope drawScope) {
            IsEnabledMessage(drawScope);
            return Unit.INSTANCE;
        }

        {
            super(1);
        }
    };

    protected boolean ColorUtils(float p0) {
        return false;
    }

    protected boolean FlutterError(ColorFilter p0) {
        return false;
    }

    public abstract long IsEnabledMessageCompanion();

    protected abstract void IsEnabledMessageCompanion(DrawScope drawScope);

    public final void ColorUtils(DrawScope drawScope, long j, float f, ColorFilter colorFilter) {
        if (this.ColorUtilsCompanion != f) {
            if (!ColorUtils(f)) {
                if (f == 1.0f) {
                    Paint paint = this.FlutterError;
                    if (paint != null) {
                        paint.ColorUtils(f);
                    }
                    this.WakelockPlusApi = false;
                } else {
                    Paint paintColorUtilsCompanion = this.FlutterError;
                    if (paintColorUtilsCompanion == null) {
                        paintColorUtilsCompanion = AndroidPaint_androidKt.ColorUtilsCompanion();
                        this.FlutterError = paintColorUtilsCompanion;
                    }
                    paintColorUtilsCompanion.ColorUtils(f);
                    this.WakelockPlusApi = true;
                }
            }
            this.ColorUtilsCompanion = f;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, colorFilter)) {
            if (!FlutterError(colorFilter)) {
                if (colorFilter == null) {
                    Paint paint2 = this.FlutterError;
                    if (paint2 != null) {
                        paint2.IsEnabledMessage((ColorFilter) null);
                    }
                    this.WakelockPlusApi = false;
                } else {
                    Paint paintColorUtilsCompanion2 = this.FlutterError;
                    if (paintColorUtilsCompanion2 == null) {
                        paintColorUtilsCompanion2 = AndroidPaint_androidKt.ColorUtilsCompanion();
                        this.FlutterError = paintColorUtilsCompanion2;
                    }
                    paintColorUtilsCompanion2.IsEnabledMessage(colorFilter);
                    this.WakelockPlusApi = true;
                }
            }
            this.ColorUtils = colorFilter;
        }
        LayoutDirection layoutDirectionToggleMessage = drawScope.ToggleMessage();
        if (this.ToggleMessageCompanion != layoutDirectionToggleMessage) {
            this.ToggleMessageCompanion = layoutDirectionToggleMessage;
        }
        float fIsEnabledMessage = Size.IsEnabledMessage(drawScope.ToggleMessageCompanion()) - Size.IsEnabledMessage(j);
        float fFlutterError = Size.FlutterError(drawScope.ToggleMessageCompanion()) - Size.FlutterError(j);
        drawScope.getFlutterError().getColorUtils().FlutterError(fIsEnabledMessage, fFlutterError);
        if (f > 0.0f && Size.IsEnabledMessage(j) > 0.0f && Size.FlutterError(j) > 0.0f) {
            if (this.WakelockPlusApi) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                Rect rectColorUtilsCompanion = RectKt.ColorUtilsCompanion(Offset.Companion.IsEnabledMessageCompanion(), SizeKt.ColorUtils(Size.IsEnabledMessage(j), Size.FlutterError(j)));
                Canvas canvasIsEnabledMessageCompanion = drawScope.getFlutterError().IsEnabledMessageCompanion();
                Paint paintColorUtilsCompanion3 = this.FlutterError;
                if (paintColorUtilsCompanion3 == null) {
                    paintColorUtilsCompanion3 = AndroidPaint_androidKt.ColorUtilsCompanion();
                    this.FlutterError = paintColorUtilsCompanion3;
                }
                try {
                    canvasIsEnabledMessageCompanion.ColorUtils(rectColorUtilsCompanion, paintColorUtilsCompanion3);
                    IsEnabledMessageCompanion(drawScope);
                } finally {
                    canvasIsEnabledMessageCompanion.ColorUtilsCompanion();
                }
            } else {
                IsEnabledMessageCompanion(drawScope);
            }
        }
        drawScope.getFlutterError().getColorUtils().FlutterError(-fIsEnabledMessage, -fFlutterError);
    }
}
