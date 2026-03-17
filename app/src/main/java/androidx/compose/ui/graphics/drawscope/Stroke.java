package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 #2\u00020\u0001:\u0001#B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u00058\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013R\u001d\u0010\u001b\u001a\u00020\u00078\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010\u001e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/Stroke;", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "", "p0", "p1", "Landroidx/compose/ui/graphics/StrokeCap;", "p2", "Landroidx/compose/ui/graphics/StrokeJoin;", "p3", "Landroidx/compose/ui/graphics/PathEffect;", "p4", "<init>", "(FFIILandroidx/compose/ui/graphics/PathEffect;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "ColorUtils", "FlutterError", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ToggleMessageCompanion", "Landroidx/compose/ui/graphics/PathEffect;", "()Landroidx/compose/ui/graphics/PathEffect;", "Messages_gKt", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Stroke extends DrawStyle {
    private static final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtils;
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PathEffect IsEnabledMessage;

    public /* synthetic */ Stroke(float f, float f2, int i, int i2, PathEffect pathEffect, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0.0f : f, (i3 & 2) != 0 ? 4.0f : f2, (i3 & 4) != 0 ? ColorUtilsCompanion : i, (i3 & 8) != 0 ? FlutterError : i2, (i3 & 16) != 0 ? null : pathEffect, null);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\n\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/Stroke$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/StrokeCap;", "ColorUtilsCompanion", "I", "()I", "ColorUtils", "Landroidx/compose/ui/graphics/StrokeJoin;", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ColorUtilsCompanion() {
            return Stroke.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private Stroke(float f, float f2, int i, int i2, PathEffect pathEffect) {
        super(null);
        this.ColorUtilsCompanion = f;
        this.ColorUtils = f2;
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = i2;
        this.IsEnabledMessage = pathEffect;
    }

    static {
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        ColorUtilsCompanion = StrokeCap.Companion.IsEnabledMessageCompanion();
        StrokeJoin.Companion companion2 = StrokeJoin.INSTANCE;
        FlutterError = StrokeJoin.Companion.IsEnabledMessage();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Stroke)) {
            return false;
        }
        Stroke stroke = (Stroke) p0;
        return this.ColorUtilsCompanion == stroke.ColorUtilsCompanion && this.ColorUtils == stroke.ColorUtils && StrokeCap.FlutterError(this.IsEnabledMessageCompanion, stroke.IsEnabledMessageCompanion) && StrokeJoin.ColorUtils(this.FlutterError, stroke.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, stroke.IsEnabledMessage);
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.ColorUtilsCompanion);
        int iFloatToIntBits2 = Float.floatToIntBits(this.ColorUtils);
        int iColorUtilsCompanion = StrokeCap.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        int iFlutterError = StrokeJoin.FlutterError(this.FlutterError);
        PathEffect pathEffect = this.IsEnabledMessage;
        return (((((((iFloatToIntBits * 31) + iFloatToIntBits2) * 31) + iColorUtilsCompanion) * 31) + iFlutterError) * 31) + (pathEffect != null ? pathEffect.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", miter=");
        sb.append(this.ColorUtils);
        sb.append(", cap=");
        sb.append((Object) StrokeCap.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion));
        sb.append(", join=");
        sb.append((Object) StrokeJoin.ColorUtils(this.FlutterError));
        sb.append(", pathEffect=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final float getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final PathEffect getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ Stroke(float f, float f2, int i, int i2, PathEffect pathEffect, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, i, i2, pathEffect);
    }
}
