package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Landroidx/compose/ui/graphics/Outline;", "", "<init>", "()V", "Generic", "Rectangle", "Rounded", "Landroidx/compose/ui/graphics/Outline$Generic;", "Landroidx/compose/ui/graphics/Outline$Rectangle;", "Landroidx/compose/ui/graphics/Outline$Rounded;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Outline {
    private Outline() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/ui/graphics/Outline$Rectangle;", "Landroidx/compose/ui/graphics/Outline;", "Landroidx/compose/ui/geometry/Rect;", "p0", "<init>", "(Landroidx/compose/ui/geometry/Rect;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtilsCompanion", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/geometry/Rect;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Rectangle extends Outline {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Rect ColorUtils;

        public Rectangle(Rect rect) {
            super(null);
            this.ColorUtils = rect;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof Rectangle) && Intrinsics.areEqual(this.ColorUtils, ((Rectangle) p0).ColorUtils);
        }

        public final int hashCode() {
            return this.ColorUtils.hashCode();
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final Rect getColorUtils() {
            return this.ColorUtils;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/compose/ui/graphics/Outline$Rounded;", "Landroidx/compose/ui/graphics/Outline;", "Landroidx/compose/ui/geometry/RoundRect;", "p0", "<init>", "(Landroidx/compose/ui/geometry/RoundRect;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessage", "Landroidx/compose/ui/geometry/RoundRect;", "()Landroidx/compose/ui/geometry/RoundRect;", "FlutterError", "Landroidx/compose/ui/graphics/Path;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/Path;", "ColorUtilsCompanion", "()Landroidx/compose/ui/graphics/Path;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Rounded extends Outline {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final RoundRect FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Path ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rounded(RoundRect roundRect) {
            super(null);
            Path pathColorUtilsCompanion = null;
            this.FlutterError = roundRect;
            if (!OutlineKt.IsEnabledMessage(roundRect)) {
                pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
                pathColorUtilsCompanion.IsEnabledMessageCompanion(roundRect);
            }
            this.ColorUtils = pathColorUtilsCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof Rounded) && Intrinsics.areEqual(this.FlutterError, ((Rounded) p0).FlutterError);
        }

        public final int hashCode() {
            return this.FlutterError.hashCode();
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final Path getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final RoundRect getFlutterError() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/ui/graphics/Outline$Generic;", "Landroidx/compose/ui/graphics/Outline;", "Landroidx/compose/ui/graphics/Path;", "p0", "<init>", "(Landroidx/compose/ui/graphics/Path;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "FlutterError", "Landroidx/compose/ui/graphics/Path;", "ColorUtilsCompanion", "()Landroidx/compose/ui/graphics/Path;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Generic extends Outline {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Path ColorUtilsCompanion;

        public Generic(Path path) {
            super(null);
            this.ColorUtilsCompanion = path;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            return (p0 instanceof Generic) && Intrinsics.areEqual(this.ColorUtilsCompanion, ((Generic) p0).ColorUtilsCompanion);
        }

        public final int hashCode() {
            return this.ColorUtilsCompanion.hashCode();
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final Path getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    public /* synthetic */ Outline(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
