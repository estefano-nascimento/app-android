package androidx.compose.foundation;

import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Landroidx/compose/foundation/BorderCache;", "", "Landroidx/compose/ui/graphics/ImageBitmap;", "p0", "Landroidx/compose/ui/graphics/Canvas;", "p1", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "p2", "Landroidx/compose/ui/graphics/Path;", "p3", "<init>", "(Landroidx/compose/ui/graphics/ImageBitmap;Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;Landroidx/compose/ui/graphics/Path;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/ui/graphics/Path;", "IsEnabledMessage", "Landroidx/compose/ui/graphics/Canvas;", "FlutterError", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/ImageBitmap;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class BorderCache {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Path IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ImageBitmap IsEnabledMessageCompanion;
    private CanvasDrawScope FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Canvas ColorUtils;

    private BorderCache(ImageBitmap imageBitmap, Canvas canvas, CanvasDrawScope canvasDrawScope, Path path) {
        this.IsEnabledMessageCompanion = imageBitmap;
        this.ColorUtils = canvas;
        this.FlutterError = canvasDrawScope;
        this.IsEnabledMessage = path;
    }

    public /* synthetic */ BorderCache(ImageBitmap imageBitmap, Canvas canvas, CanvasDrawScope canvasDrawScope, Path path, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : imageBitmap, (i & 2) != 0 ? null : canvas, (i & 4) != 0 ? null : canvasDrawScope, (i & 8) != 0 ? null : path);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BorderCache(IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        ImageBitmap imageBitmap = this.IsEnabledMessageCompanion;
        int iHashCode = imageBitmap == null ? 0 : imageBitmap.hashCode();
        Canvas canvas = this.ColorUtils;
        int iHashCode2 = canvas == null ? 0 : canvas.hashCode();
        CanvasDrawScope canvasDrawScope = this.FlutterError;
        int iHashCode3 = canvasDrawScope == null ? 0 : canvasDrawScope.hashCode();
        Path path = this.IsEnabledMessage;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (path != null ? path.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BorderCache)) {
            return false;
        }
        BorderCache borderCache = (BorderCache) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, borderCache.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, borderCache.ColorUtils) && Intrinsics.areEqual(this.FlutterError, borderCache.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, borderCache.IsEnabledMessage);
    }

    public BorderCache() {
        this(null, null, null, null, 15, null);
    }
}
