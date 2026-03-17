package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0019\u0010#\u001a\u00020 8\u0000@\u0001X\u0080\fø\u0001\u0000¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010!\u001a\u00020%8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u001c\u0010&R\u0017\u0010(\u001a\u00020\u00068\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010'R\u0017\u0010)\u001a\u00020\u00048\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b)\u0010'R\u0017\u0010*\u001a\u00020\u00068\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b*\u0010'\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/painter/BitmapPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "Landroidx/compose/ui/graphics/ImageBitmap;", "p0", "Landroidx/compose/ui/unit/IntOffset;", "p1", "Landroidx/compose/ui/unit/IntSize;", "p2", "<init>", "(Landroidx/compose/ui/graphics/ImageBitmap;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "ColorUtils", "(F)Z", "Landroidx/compose/ui/graphics/ColorFilter;", "FlutterError", "(Landroidx/compose/ui/graphics/ColorFilter;)Z", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/ui/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/FilterQuality;", "ColorUtilsCompanion", "I", "IsEnabledMessage", "Landroidx/compose/ui/graphics/ImageBitmap;", "Landroidx/compose/ui/geometry/Size;", "()J", "J", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BitmapPainter extends Painter {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ImageBitmap ColorUtils;
    private ColorFilter IsEnabledMessageCompanion;
    private final long ToggleMessageCompanion;
    private final long WakelockPlusApi;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BitmapPainter(ImageBitmap imageBitmap, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            IntOffset.Companion companion = IntOffset.INSTANCE;
            j = IntOffset.Companion.FlutterError();
        }
        this(imageBitmap, j, (i & 4) != 0 ? IntSizeKt.FlutterError(imageBitmap.IsEnabledMessageCompanion(), imageBitmap.IsEnabledMessage()) : j2, null);
    }

    private BitmapPainter(ImageBitmap imageBitmap, long j, long j2) {
        this.ColorUtils = imageBitmap;
        this.ToggleMessageCompanion = j;
        this.WakelockPlusApi = j2;
        FilterQuality.Companion companion = FilterQuality.INSTANCE;
        this.IsEnabledMessage = FilterQuality.Companion.FlutterError();
        if (IntOffset.ColorUtilsCompanion(j) >= 0 && IntOffset.ToggleMessageCompanion(j) >= 0 && IntSize.ColorUtilsCompanion(j2) >= 0 && IntSize.IsEnabledMessageCompanion(j2) >= 0 && IntSize.ColorUtilsCompanion(j2) <= imageBitmap.IsEnabledMessageCompanion() && IntSize.IsEnabledMessageCompanion(j2) <= imageBitmap.IsEnabledMessage()) {
            this.WakelockPlusApiCompanion = j2;
            this.FlutterError = 1.0f;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected final void IsEnabledMessageCompanion(DrawScope drawScope) {
        DrawScope.CC.ColorUtils(drawScope, this.ColorUtils, this.ToggleMessageCompanion, this.WakelockPlusApi, IntSizeKt.FlutterError(MathKt.roundToInt(Size.IsEnabledMessage(drawScope.ToggleMessageCompanion())), MathKt.roundToInt(Size.FlutterError(drawScope.ToggleMessageCompanion()))), this.FlutterError, null, this.IsEnabledMessageCompanion, 0, this.IsEnabledMessage, 328);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final long IsEnabledMessageCompanion() {
        return IntSizeKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BitmapPainter)) {
            return false;
        }
        BitmapPainter bitmapPainter = (BitmapPainter) p0;
        return Intrinsics.areEqual(this.ColorUtils, bitmapPainter.ColorUtils) && IntOffset.IsEnabledMessageCompanion(this.ToggleMessageCompanion, bitmapPainter.ToggleMessageCompanion) && IntSize.IsEnabledMessageCompanion(this.WakelockPlusApi, bitmapPainter.WakelockPlusApi) && FilterQuality.FlutterError(this.IsEnabledMessage, bitmapPainter.IsEnabledMessage);
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        int iMessages_gKt = IntOffset.Messages_gKt(this.ToggleMessageCompanion);
        return (((((iHashCode * 31) + iMessages_gKt) * 31) + IntSize.ColorUtils(this.WakelockPlusApi)) * 31) + FilterQuality.ColorUtilsCompanion(this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.ColorUtils);
        sb.append(", srcOffset=");
        sb.append((Object) IntOffset.ToggleMessage(this.ToggleMessageCompanion));
        sb.append(", srcSize=");
        sb.append((Object) IntSize.ToggleMessageCompanion(this.WakelockPlusApi));
        sb.append(", filterQuality=");
        sb.append((Object) FilterQuality.FlutterError(this.IsEnabledMessage));
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected final boolean FlutterError(ColorFilter p0) {
        this.IsEnabledMessageCompanion = p0;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected final boolean ColorUtils(float p0) {
        this.FlutterError = p0;
        return true;
    }

    public /* synthetic */ BitmapPainter(ImageBitmap imageBitmap, long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageBitmap, j, j2);
    }
}
