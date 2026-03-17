package androidx.compose.ui.graphics.vector;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0013\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f B\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n\u0082\u0001\u0013!\"#$%&'()*+,-./0123"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode;", "", "", "p0", "p1", "<init>", "(ZZ)V", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "()Z", "FlutterError", "ColorUtils", "IsEnabledMessageCompanion", "ArcTo", "Close", "CurveTo", "HorizontalTo", "LineTo", "MoveTo", "QuadTo", "ReflectiveCurveTo", "ReflectiveQuadTo", "RelativeArcTo", "RelativeCurveTo", "RelativeHorizontalTo", "RelativeLineTo", "RelativeMoveTo", "RelativeQuadTo", "RelativeReflectiveCurveTo", "RelativeReflectiveQuadTo", "RelativeVerticalTo", "VerticalTo", "Landroidx/compose/ui/graphics/vector/PathNode$ArcTo;", "Landroidx/compose/ui/graphics/vector/PathNode$Close;", "Landroidx/compose/ui/graphics/vector/PathNode$CurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$HorizontalTo;", "Landroidx/compose/ui/graphics/vector/PathNode$LineTo;", "Landroidx/compose/ui/graphics/vector/PathNode$MoveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$QuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode$ReflectiveCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$ReflectiveQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeArcTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeHorizontalTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeLineTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeMoveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeReflectiveCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeReflectiveQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode$RelativeVerticalTo;", "Landroidx/compose/ui/graphics/vector/PathNode$VerticalTo;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class PathNode {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean FlutterError;

    private PathNode(boolean z, boolean z2) {
        this.FlutterError = z;
        this.IsEnabledMessageCompanion = z2;
    }

    public /* synthetic */ PathNode(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, null);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$Close;", "Landroidx/compose/ui/graphics/vector/PathNode;", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Close extends PathNode {
        public static final Close INSTANCE = new Close();

        /* JADX WARN: Illegal instructions before constructor call */
        private Close() {
            boolean z = false;
            super(z, z, 3, null);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeMoveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "<init>", "(FF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "ColorUtils", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RelativeMoveTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeMoveTo(float f, float f2) {
            boolean z = false;
            super(z, z, 3, null);
            this.ColorUtils = f;
            this.IsEnabledMessageCompanion = f2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RelativeMoveTo(ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (Float.floatToIntBits(this.ColorUtils) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion);
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof RelativeMoveTo)) {
                return false;
            }
            RelativeMoveTo relativeMoveTo = (RelativeMoveTo) p0;
            return Float.compare(this.ColorUtils, relativeMoveTo.ColorUtils) == 0 && Float.compare(this.IsEnabledMessageCompanion, relativeMoveTo.IsEnabledMessageCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$MoveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "<init>", "(FF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MoveTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;

        /* JADX WARN: Illegal instructions before constructor call */
        public MoveTo(float f, float f2) {
            boolean z = false;
            super(z, z, 3, null);
            this.FlutterError = f;
            this.ColorUtilsCompanion = f2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MoveTo(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (Float.floatToIntBits(this.FlutterError) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion);
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof MoveTo)) {
                return false;
            }
            MoveTo moveTo = (MoveTo) p0;
            return Float.compare(this.FlutterError, moveTo.FlutterError) == 0 && Float.compare(this.ColorUtilsCompanion, moveTo.ColorUtilsCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeLineTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "<init>", "(FF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RelativeLineTo extends PathNode {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float FlutterError;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeLineTo(float f, float f2) {
            boolean z = false;
            super(z, z, 3, null);
            this.FlutterError = f;
            this.ColorUtilsCompanion = f2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RelativeLineTo(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (Float.floatToIntBits(this.FlutterError) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion);
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof RelativeLineTo)) {
                return false;
            }
            RelativeLineTo relativeLineTo = (RelativeLineTo) p0;
            return Float.compare(this.FlutterError, relativeLineTo.FlutterError) == 0 && Float.compare(this.ColorUtilsCompanion, relativeLineTo.ColorUtilsCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$LineTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "<init>", "(FF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class LineTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float IsEnabledMessage;

        /* JADX WARN: Illegal instructions before constructor call */
        public LineTo(float f, float f2) {
            boolean z = false;
            super(z, z, 3, null);
            this.IsEnabledMessage = f;
            this.ColorUtilsCompanion = f2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("LineTo(IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (Float.floatToIntBits(this.IsEnabledMessage) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion);
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof LineTo)) {
                return false;
            }
            LineTo lineTo = (LineTo) p0;
            return Float.compare(this.IsEnabledMessage, lineTo.IsEnabledMessage) == 0 && Float.compare(this.ColorUtilsCompanion, lineTo.ColorUtilsCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeHorizontalTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "<init>", "(F)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RelativeHorizontalTo extends PathNode {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeHorizontalTo(float f) {
            boolean z = false;
            super(z, z, 3, null);
            this.ColorUtilsCompanion = f;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RelativeHorizontalTo(ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return Float.floatToIntBits(this.ColorUtilsCompanion);
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof RelativeHorizontalTo) && Float.compare(this.ColorUtilsCompanion, ((RelativeHorizontalTo) p0).ColorUtilsCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$HorizontalTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "<init>", "(F)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class HorizontalTo extends PathNode {
        private final float ColorUtils;

        /* JADX WARN: Illegal instructions before constructor call */
        public HorizontalTo(float f) {
            boolean z = false;
            super(z, z, 3, null);
            this.ColorUtils = f;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("HorizontalTo(ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return Float.floatToIntBits(this.ColorUtils);
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof HorizontalTo) && Float.compare(this.ColorUtils, ((HorizontalTo) p0).ColorUtils) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeVerticalTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "<init>", "(F)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RelativeVerticalTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeVerticalTo(float f) {
            boolean z = false;
            super(z, z, 3, null);
            this.IsEnabledMessageCompanion = f;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RelativeVerticalTo(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return Float.floatToIntBits(this.IsEnabledMessageCompanion);
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof RelativeVerticalTo) && Float.compare(this.IsEnabledMessageCompanion, ((RelativeVerticalTo) p0).IsEnabledMessageCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$VerticalTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "<init>", "(F)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class VerticalTo extends PathNode {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX WARN: Illegal instructions before constructor call */
        public VerticalTo(float f) {
            boolean z = false;
            super(z, z, 3, null);
            this.ColorUtils = f;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VerticalTo(ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return Float.floatToIntBits(this.ColorUtils);
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof VerticalTo) && Float.compare(this.ColorUtils, ((VerticalTo) p0).ColorUtils) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "p2", "p3", "p4", "p5", "<init>", "(FFFFFF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils", "Messages_gKt", "ToggleMessageCompanion", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RelativeCurveTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;
        private final float ToggleMessageCompanion;

        public RelativeCurveTo(float f, float f2, float f3, float f4, float f5, float f6) {
            super(true, false, 2, null);
            this.IsEnabledMessageCompanion = f;
            this.FlutterError = f2;
            this.IsEnabledMessage = f3;
            this.ColorUtilsCompanion = f4;
            this.ColorUtils = f5;
            this.ToggleMessageCompanion = f6;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RelativeCurveTo(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", ToggleMessageCompanion=");
            sb.append(this.ToggleMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((((((((Float.floatToIntBits(this.IsEnabledMessageCompanion) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion)) * 31) + Float.floatToIntBits(this.ColorUtils)) * 31) + Float.floatToIntBits(this.ToggleMessageCompanion);
        }

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
        public final float getToggleMessageCompanion() {
            return this.ToggleMessageCompanion;
        }

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof RelativeCurveTo)) {
                return false;
            }
            RelativeCurveTo relativeCurveTo = (RelativeCurveTo) p0;
            return Float.compare(this.IsEnabledMessageCompanion, relativeCurveTo.IsEnabledMessageCompanion) == 0 && Float.compare(this.FlutterError, relativeCurveTo.FlutterError) == 0 && Float.compare(this.IsEnabledMessage, relativeCurveTo.IsEnabledMessage) == 0 && Float.compare(this.ColorUtilsCompanion, relativeCurveTo.ColorUtilsCompanion) == 0 && Float.compare(this.ColorUtils, relativeCurveTo.ColorUtils) == 0 && Float.compare(this.ToggleMessageCompanion, relativeCurveTo.ToggleMessageCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$CurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "p2", "p3", "p4", "p5", "<init>", "(FFFFFF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "WakelockPlusApi", "ToggleMessageCompanion", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class CurveTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final float Messages_gKt;

        public CurveTo(float f, float f2, float f3, float f4, float f5, float f6) {
            super(true, false, 2, null);
            this.ColorUtils = f;
            this.FlutterError = f2;
            this.IsEnabledMessage = f3;
            this.IsEnabledMessageCompanion = f4;
            this.ColorUtilsCompanion = f5;
            this.Messages_gKt = f6;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CurveTo(ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", Messages_gKt=");
            sb.append(this.Messages_gKt);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((((((((Float.floatToIntBits(this.ColorUtils) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion)) * 31) + Float.floatToIntBits(this.Messages_gKt);
        }

        /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
        public final float getMessages_gKt() {
            return this.Messages_gKt;
        }

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof CurveTo)) {
                return false;
            }
            CurveTo curveTo = (CurveTo) p0;
            return Float.compare(this.ColorUtils, curveTo.ColorUtils) == 0 && Float.compare(this.FlutterError, curveTo.FlutterError) == 0 && Float.compare(this.IsEnabledMessage, curveTo.IsEnabledMessage) == 0 && Float.compare(this.IsEnabledMessageCompanion, curveTo.IsEnabledMessageCompanion) == 0 && Float.compare(this.ColorUtilsCompanion, curveTo.ColorUtilsCompanion) == 0 && Float.compare(this.Messages_gKt, curveTo.Messages_gKt) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0015"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeReflectiveCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "p2", "p3", "<init>", "(FFFF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessage", "ColorUtils", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RelativeReflectiveCurveTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float FlutterError;

        public RelativeReflectiveCurveTo(float f, float f2, float f3, float f4) {
            super(true, false, 2, null);
            this.FlutterError = f;
            this.ColorUtils = f2;
            this.IsEnabledMessage = f3;
            this.IsEnabledMessageCompanion = f4;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RelativeReflectiveCurveTo(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((((Float.floatToIntBits(this.FlutterError) * 31) + Float.floatToIntBits(this.ColorUtils)) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion);
        }

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof RelativeReflectiveCurveTo)) {
                return false;
            }
            RelativeReflectiveCurveTo relativeReflectiveCurveTo = (RelativeReflectiveCurveTo) p0;
            return Float.compare(this.FlutterError, relativeReflectiveCurveTo.FlutterError) == 0 && Float.compare(this.ColorUtils, relativeReflectiveCurveTo.ColorUtils) == 0 && Float.compare(this.IsEnabledMessage, relativeReflectiveCurveTo.IsEnabledMessage) == 0 && Float.compare(this.IsEnabledMessageCompanion, relativeReflectiveCurveTo.IsEnabledMessageCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$ReflectiveCurveTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "p2", "p3", "<init>", "(FFFF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ReflectiveCurveTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;
        private final float ColorUtilsCompanion;
        private final float IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float FlutterError;

        public ReflectiveCurveTo(float f, float f2, float f3, float f4) {
            super(true, false, 2, null);
            this.IsEnabledMessageCompanion = f;
            this.ColorUtilsCompanion = f2;
            this.FlutterError = f3;
            this.IsEnabledMessage = f4;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ReflectiveCurveTo(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((((Float.floatToIntBits(this.IsEnabledMessageCompanion) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion)) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
        }

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ReflectiveCurveTo)) {
                return false;
            }
            ReflectiveCurveTo reflectiveCurveTo = (ReflectiveCurveTo) p0;
            return Float.compare(this.IsEnabledMessageCompanion, reflectiveCurveTo.IsEnabledMessageCompanion) == 0 && Float.compare(this.ColorUtilsCompanion, reflectiveCurveTo.ColorUtilsCompanion) == 0 && Float.compare(this.FlutterError, reflectiveCurveTo.FlutterError) == 0 && Float.compare(this.IsEnabledMessage, reflectiveCurveTo.IsEnabledMessage) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0015"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "p2", "p3", "<init>", "(FFFF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "()F", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ToggleMessageCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RelativeQuadTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;

        public RelativeQuadTo(float f, float f2, float f3, float f4) {
            super(false, true, true ? 1 : 0, null);
            this.FlutterError = f;
            this.ColorUtilsCompanion = f2;
            this.IsEnabledMessageCompanion = f3;
            this.ColorUtils = f4;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RelativeQuadTo(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((((Float.floatToIntBits(this.FlutterError) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.ColorUtils);
        }

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof RelativeQuadTo)) {
                return false;
            }
            RelativeQuadTo relativeQuadTo = (RelativeQuadTo) p0;
            return Float.compare(this.FlutterError, relativeQuadTo.FlutterError) == 0 && Float.compare(this.ColorUtilsCompanion, relativeQuadTo.ColorUtilsCompanion) == 0 && Float.compare(this.IsEnabledMessageCompanion, relativeQuadTo.IsEnabledMessageCompanion) == 0 && Float.compare(this.ColorUtils, relativeQuadTo.ColorUtils) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$QuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "p2", "p3", "<init>", "(FFFF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class QuadTo extends PathNode {
        private final float ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;

        public QuadTo(float f, float f2, float f3, float f4) {
            super(false, true, true ? 1 : 0, null);
            this.ColorUtilsCompanion = f;
            this.IsEnabledMessageCompanion = f2;
            this.FlutterError = f3;
            this.ColorUtils = f4;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("QuadTo(ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((((Float.floatToIntBits(this.ColorUtilsCompanion) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.ColorUtils);
        }

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof QuadTo)) {
                return false;
            }
            QuadTo quadTo = (QuadTo) p0;
            return Float.compare(this.ColorUtilsCompanion, quadTo.ColorUtilsCompanion) == 0 && Float.compare(this.IsEnabledMessageCompanion, quadTo.IsEnabledMessageCompanion) == 0 && Float.compare(this.FlutterError, quadTo.FlutterError) == 0 && Float.compare(this.ColorUtils, quadTo.ColorUtils) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeReflectiveQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "<init>", "(FF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RelativeReflectiveQuadTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float FlutterError;

        public RelativeReflectiveQuadTo(float f, float f2) {
            super(false, true, true ? 1 : 0, null);
            this.IsEnabledMessageCompanion = f;
            this.FlutterError = f2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RelativeReflectiveQuadTo(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (Float.floatToIntBits(this.IsEnabledMessageCompanion) * 31) + Float.floatToIntBits(this.FlutterError);
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof RelativeReflectiveQuadTo)) {
                return false;
            }
            RelativeReflectiveQuadTo relativeReflectiveQuadTo = (RelativeReflectiveQuadTo) p0;
            return Float.compare(this.IsEnabledMessageCompanion, relativeReflectiveQuadTo.IsEnabledMessageCompanion) == 0 && Float.compare(this.FlutterError, relativeReflectiveQuadTo.FlutterError) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$ReflectiveQuadTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "<init>", "(FF)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ReflectiveQuadTo extends PathNode {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;
        private final float IsEnabledMessageCompanion;

        public ReflectiveQuadTo(float f, float f2) {
            super(false, true, true ? 1 : 0, null);
            this.IsEnabledMessageCompanion = f;
            this.ColorUtilsCompanion = f2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ReflectiveQuadTo(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (Float.floatToIntBits(this.IsEnabledMessageCompanion) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion);
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ReflectiveQuadTo)) {
                return false;
            }
            ReflectiveQuadTo reflectiveQuadTo = (ReflectiveQuadTo) p0;
            return Float.compare(this.IsEnabledMessageCompanion, reflectiveQuadTo.IsEnabledMessageCompanion) == 0 && Float.compare(this.ColorUtilsCompanion, reflectiveQuadTo.ColorUtilsCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u001c\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001a\u0010!\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u001a\u0010 \u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b#\u0010\u0019"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$RelativeArcTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "p2", "", "p3", "p4", "p5", "p6", "<init>", "(FFFZZFF)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage", "Z", "Messages_gKt", "()Z", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RelativeArcTo extends PathNode {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean IsEnabledMessageCompanion;
        private final boolean IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float ColorUtilsCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final float WakelockPlusApiCompanion;
        private final float ToggleMessageCompanion;

        /* JADX WARN: Illegal instructions before constructor call */
        public RelativeArcTo(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            boolean z3 = false;
            super(z3, z3, 3, null);
            this.FlutterError = f;
            this.WakelockPlusApiCompanion = f2;
            this.ToggleMessageCompanion = f3;
            this.IsEnabledMessageCompanion = z;
            this.IsEnabledMessage = z2;
            this.ColorUtils = f4;
            this.ColorUtilsCompanion = f5;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RelativeArcTo(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", WakelockPlusApiCompanion=");
            sb.append(this.WakelockPlusApiCompanion);
            sb.append(", ToggleMessageCompanion=");
            sb.append(this.ToggleMessageCompanion);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
        public final boolean getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
        public final boolean getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final int hashCode() {
            return (((((((((((Float.floatToIntBits(this.FlutterError) * 31) + Float.floatToIntBits(this.WakelockPlusApiCompanion)) * 31) + Float.floatToIntBits(this.ToggleMessageCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage)) * 31) + Float.floatToIntBits(this.ColorUtils)) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion);
        }

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
        public final float getWakelockPlusApiCompanion() {
            return this.WakelockPlusApiCompanion;
        }

        /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
        public final float getToggleMessageCompanion() {
            return this.ToggleMessageCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof RelativeArcTo)) {
                return false;
            }
            RelativeArcTo relativeArcTo = (RelativeArcTo) p0;
            return Float.compare(this.FlutterError, relativeArcTo.FlutterError) == 0 && Float.compare(this.WakelockPlusApiCompanion, relativeArcTo.WakelockPlusApiCompanion) == 0 && Float.compare(this.ToggleMessageCompanion, relativeArcTo.ToggleMessageCompanion) == 0 && this.IsEnabledMessageCompanion == relativeArcTo.IsEnabledMessageCompanion && this.IsEnabledMessage == relativeArcTo.IsEnabledMessage && Float.compare(this.ColorUtils, relativeArcTo.ColorUtils) == 0 && Float.compare(this.ColorUtilsCompanion, relativeArcTo.ColorUtilsCompanion) == 0;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0016\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001a\u0010 \u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u001a\u0010!\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b!\u0010\u0019"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathNode$ArcTo;", "Landroidx/compose/ui/graphics/vector/PathNode;", "", "p0", "p1", "p2", "", "p3", "p4", "p5", "p6", "<init>", "(FFFZZFF)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "IsEnabledMessageCompanion", "IsEnabledMessage", "Z", "ToggleMessage", "()Z", "ColorUtils", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ArcTo extends PathNode {
        private final boolean ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final boolean ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final float IsEnabledMessage;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final float WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final float ToggleMessageCompanion;

        /* JADX WARN: Illegal instructions before constructor call */
        public ArcTo(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            boolean z3 = false;
            super(z3, z3, 3, null);
            this.IsEnabledMessageCompanion = f;
            this.ToggleMessageCompanion = f2;
            this.WakelockPlusApiCompanion = f3;
            this.ColorUtilsCompanion = z;
            this.ColorUtils = z2;
            this.FlutterError = f4;
            this.IsEnabledMessage = f5;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ArcTo(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ToggleMessageCompanion=");
            sb.append(this.ToggleMessageCompanion);
            sb.append(", WakelockPlusApiCompanion=");
            sb.append(this.WakelockPlusApiCompanion);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(')');
            return sb.toString();
        }

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
        public final boolean getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
        public final boolean getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        public final int hashCode() {
            return (((((((((((Float.floatToIntBits(this.IsEnabledMessageCompanion) * 31) + Float.floatToIntBits(this.ToggleMessageCompanion)) * 31) + Float.floatToIntBits(this.WakelockPlusApiCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
        }

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
        public final float getToggleMessageCompanion() {
            return this.ToggleMessageCompanion;
        }

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
        public final float getWakelockPlusApiCompanion() {
            return this.WakelockPlusApiCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final float getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final float getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final float getFlutterError() {
            return this.FlutterError;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof ArcTo)) {
                return false;
            }
            ArcTo arcTo = (ArcTo) p0;
            return Float.compare(this.IsEnabledMessageCompanion, arcTo.IsEnabledMessageCompanion) == 0 && Float.compare(this.ToggleMessageCompanion, arcTo.ToggleMessageCompanion) == 0 && Float.compare(this.WakelockPlusApiCompanion, arcTo.WakelockPlusApiCompanion) == 0 && this.ColorUtilsCompanion == arcTo.ColorUtilsCompanion && this.ColorUtils == arcTo.ColorUtils && Float.compare(this.FlutterError, arcTo.FlutterError) == 0 && Float.compare(this.IsEnabledMessage, arcTo.IsEnabledMessage) == 0;
        }
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    public /* synthetic */ PathNode(boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2);
    }
}
