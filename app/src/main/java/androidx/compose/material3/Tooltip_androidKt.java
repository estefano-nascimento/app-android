package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aq\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a@\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, d2 = {"PlainTooltip", "", "Landroidx/compose/material3/CaretScope;", "modifier", "Landroidx/compose/ui/Modifier;", "caretProperties", "Landroidx/compose/material3/CaretProperties;", "shape", "Landroidx/compose/ui/graphics/Shape;", "contentColor", "Landroidx/compose/ui/graphics/Color;", "containerColor", "tonalElevation", "Landroidx/compose/ui/unit/Dp;", "shadowElevation", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "PlainTooltip-Fg7CxbU", "(Landroidx/compose/material3/CaretScope;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/CaretProperties;Landroidx/compose/ui/graphics/Shape;JJFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "drawCaretWithPath", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "density", "Landroidx/compose/ui/unit/Density;", "configuration", "Landroid/content/res/Configuration;", "anchorLayoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "drawCaretWithPath-Bx497Mc", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/unit/Density;Landroid/content/res/Configuration;JLandroidx/compose/material3/CaretProperties;Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/draw/DrawResult;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Tooltip_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessageCompanion(final androidx.compose.material3.CaretScope r30, androidx.compose.ui.Modifier r31, androidx.compose.material3.CaretProperties r32, androidx.compose.ui.graphics.Shape r33, long r34, long r36, float r38, float r39, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, androidx.compose.runtime.Composer r41, final int r42, final int r43) {
        /*
            Method dump skipped, instruction units count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.Tooltip_androidKt.IsEnabledMessageCompanion(androidx.compose.material3.CaretScope, androidx.compose.ui.Modifier, androidx.compose.material3.CaretProperties, androidx.compose.ui.graphics.Shape, long, long, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final /* synthetic */ DrawResult IsEnabledMessage(CacheDrawScope cacheDrawScope, Density density, Configuration configuration, final long j, CaretProperties caretProperties, final LayoutCoordinates layoutCoordinates) {
        long jColorUtils;
        final Path pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
        if (layoutCoordinates != null) {
            int iColorUtils = density.ColorUtils(caretProperties.getFlutterError());
            int iColorUtils2 = density.ColorUtils(caretProperties.getIsEnabledMessageCompanion());
            int iColorUtils3 = density.ColorUtils(Dp.FlutterError(configuration.screenWidthDp));
            int iColorUtils4 = density.ColorUtils(TooltipKt.ToggleMessageCompanion());
            Rect rectFlutterError = LayoutCoordinatesKt.FlutterError(layoutCoordinates);
            float colorUtils = rectFlutterError.getColorUtils();
            float isEnabledMessageCompanion = rectFlutterError.getIsEnabledMessageCompanion();
            float flutterError = rectFlutterError.getFlutterError();
            float f = (isEnabledMessageCompanion + colorUtils) / 2.0f;
            float fIsEnabledMessage = Size.IsEnabledMessage(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2());
            float fFlutterError = Size.FlutterError(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2());
            boolean z = (flutterError - fFlutterError) - ((float) iColorUtils4) < 0.0f;
            if (z) {
                fFlutterError = 0.0f;
            }
            float f2 = iColorUtils3;
            if ((fIsEnabledMessage / 2.0f) + f > f2) {
                jColorUtils = OffsetKt.ColorUtils(fIsEnabledMessage - (f2 - f), fFlutterError);
            } else {
                jColorUtils = OffsetKt.ColorUtils(f - Math.max(colorUtils - ((Size.IsEnabledMessage(cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2()) / 2.0f) - ((isEnabledMessageCompanion - colorUtils) / 2.0f)), 0.0f), fFlutterError);
            }
            if (z) {
                pathColorUtilsCompanion.IsEnabledMessage(Offset.ToggleMessage(jColorUtils), Offset.Messages_gKt(jColorUtils));
                float f3 = iColorUtils2 / 2;
                pathColorUtilsCompanion.ColorUtilsCompanion(Offset.ToggleMessage(jColorUtils) + f3, Offset.Messages_gKt(jColorUtils));
                pathColorUtilsCompanion.ColorUtilsCompanion(Offset.ToggleMessage(jColorUtils), Offset.Messages_gKt(jColorUtils) - iColorUtils);
                pathColorUtilsCompanion.ColorUtilsCompanion(Offset.ToggleMessage(jColorUtils) - f3, Offset.Messages_gKt(jColorUtils));
                pathColorUtilsCompanion.ColorUtilsCompanion();
            } else {
                pathColorUtilsCompanion.IsEnabledMessage(Offset.ToggleMessage(jColorUtils), Offset.Messages_gKt(jColorUtils));
                float f4 = iColorUtils2 / 2;
                pathColorUtilsCompanion.ColorUtilsCompanion(Offset.ToggleMessage(jColorUtils) + f4, Offset.Messages_gKt(jColorUtils));
                pathColorUtilsCompanion.ColorUtilsCompanion(Offset.ToggleMessage(jColorUtils), Offset.Messages_gKt(jColorUtils) + iColorUtils);
                pathColorUtilsCompanion.ColorUtilsCompanion(Offset.ToggleMessage(jColorUtils) - f4, Offset.Messages_gKt(jColorUtils));
                pathColorUtilsCompanion.ColorUtilsCompanion();
            }
        }
        DrawResult drawResult = new DrawResult(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.Tooltip_androidKt$drawCaretWithPath$4
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                ColorUtilsCompanion(contentDrawScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(ContentDrawScope contentDrawScope) {
                if (layoutCoordinates != null) {
                    contentDrawScope.FlutterError();
                    DrawScope.CC.ColorUtils(contentDrawScope, pathColorUtilsCompanion, j, 0.0f, null, 0, 60);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        cacheDrawScope.FlutterError = drawResult;
        return drawResult;
    }
}
