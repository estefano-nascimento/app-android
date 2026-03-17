package androidx.compose.foundation.draganddrop;

import android.graphics.Picture;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\n"}, d2 = {"Landroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback;", "", "<init>", "()V", "Landroidx/compose/ui/draw/CacheDrawScope;", "p0", "Landroidx/compose/ui/draw/DrawResult;", "FlutterError", "(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", "Landroid/graphics/Picture;", "Landroid/graphics/Picture;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CacheDrawScopeDragShadowCallback {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Picture IsEnabledMessageCompanion;

    public final DrawResult FlutterError(CacheDrawScope p0) {
        final Picture picture = new Picture();
        this.IsEnabledMessageCompanion = picture;
        final int iIsEnabledMessage = (int) Size.IsEnabledMessage(p0.IsEnabledMessage.WakelockPlusApiCompanioncodec2());
        final int iFlutterError = (int) Size.FlutterError(p0.IsEnabledMessage.WakelockPlusApiCompanioncodec2());
        DrawResult drawResult = new DrawResult(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback$cachePicture$1$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                FlutterError(contentDrawScope);
                return Unit.INSTANCE;
            }

            public final void FlutterError(ContentDrawScope contentDrawScope) {
                Canvas canvasFlutterError = AndroidCanvas_androidKt.FlutterError(picture.beginRecording(iIsEnabledMessage, iFlutterError));
                ContentDrawScope contentDrawScope2 = contentDrawScope;
                LayoutDirection layoutDirectionToggleMessage = contentDrawScope.ToggleMessage();
                long jToggleMessageCompanion = contentDrawScope.ToggleMessageCompanion();
                Density densityFlutterError = contentDrawScope2.getFlutterError().FlutterError();
                LayoutDirection layoutDirectionColorUtilsCompanion = contentDrawScope2.getFlutterError().ColorUtilsCompanion();
                Canvas canvasIsEnabledMessageCompanion = contentDrawScope2.getFlutterError().IsEnabledMessageCompanion();
                long jColorUtils = contentDrawScope2.getFlutterError().ColorUtils();
                DrawContext flutterError = contentDrawScope2.getFlutterError();
                flutterError.ColorUtilsCompanion(contentDrawScope);
                flutterError.ColorUtilsCompanion(layoutDirectionToggleMessage);
                flutterError.FlutterError(canvasFlutterError);
                flutterError.FlutterError(jToggleMessageCompanion);
                canvasFlutterError.IsEnabledMessage();
                contentDrawScope.FlutterError();
                canvasFlutterError.ColorUtilsCompanion();
                DrawContext flutterError2 = contentDrawScope2.getFlutterError();
                flutterError2.ColorUtilsCompanion(densityFlutterError);
                flutterError2.ColorUtilsCompanion(layoutDirectionColorUtilsCompanion);
                flutterError2.FlutterError(canvasIsEnabledMessageCompanion);
                flutterError2.FlutterError(jColorUtils);
                picture.endRecording();
                AndroidCanvas_androidKt.ColorUtilsCompanion(contentDrawScope2.getFlutterError().IsEnabledMessageCompanion()).drawPicture(picture);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        p0.FlutterError = drawResult;
        return drawResult;
    }
}
