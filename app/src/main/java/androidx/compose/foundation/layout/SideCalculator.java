package androidx.compose.foundation.layout;

import android.graphics.Insets;
import androidx.compose.foundation.layout.SideCalculator;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\bc\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH&J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0003H&ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/SideCalculator;", "", "adjustInsets", "Landroid/graphics/Insets;", "oldInsets", "newValue", "", "consumedOffsets", "Landroidx/compose/ui/geometry/Offset;", "available", "consumedOffsets-MK-Hz9U", "(J)J", "consumedVelocity", "Landroidx/compose/ui/unit/Velocity;", "remaining", "", "consumedVelocity-QWom1Mo", "(JF)J", "hideMotion", "x", "y", "motionOf", "showMotion", "valueOf", "insets", "Companion", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
interface SideCalculator {
    public static final Companion IsEnabledMessage = Companion.ColorUtils;

    float ColorUtilsCompanion(float f, float f2);

    long ColorUtilsCompanion(long j);

    float FlutterError(float f, float f2);

    long FlutterError(long j, float f);

    float IsEnabledMessageCompanion(float f, float f2);

    Insets cV_(Insets insets, int i);

    int cW_(Insets insets);

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.SideCalculator$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static float IsEnabledMessage(SideCalculator sideCalculator, float f, float f2) {
            return RangesKt.coerceAtLeast(sideCalculator.FlutterError(f, f2), 0.0f);
        }

        public static float IsEnabledMessageCompanion(SideCalculator sideCalculator, float f, float f2) {
            return RangesKt.coerceAtMost(sideCalculator.FlutterError(f, f2), 0.0f);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\f\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/SideCalculator$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/foundation/layout/SideCalculator;", "ColorUtils", "(ILandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/foundation/layout/SideCalculator;", "Landroidx/compose/foundation/layout/SideCalculator$Companion$BottomSideCalculator$1;", "IsEnabledMessage", "Landroidx/compose/foundation/layout/SideCalculator$Companion$BottomSideCalculator$1;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/layout/SideCalculator$Companion$LeftSideCalculator$1;", "FlutterError", "Landroidx/compose/foundation/layout/SideCalculator$Companion$LeftSideCalculator$1;", "ColorUtilsCompanion", "Landroidx/compose/foundation/layout/SideCalculator$Companion$RightSideCalculator$1;", "Landroidx/compose/foundation/layout/SideCalculator$Companion$RightSideCalculator$1;", "Landroidx/compose/foundation/layout/SideCalculator$Companion$TopSideCalculator$1;", "Landroidx/compose/foundation/layout/SideCalculator$Companion$TopSideCalculator$1;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtils = new Companion();

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private static final SideCalculator$Companion$LeftSideCalculator$1 ColorUtilsCompanion = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$LeftSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            public final float FlutterError(float p0, float p1) {
                return p0;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final int cW_(Insets p0) {
                return p0.left;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final Insets cV_(Insets p0, int p1) {
                return Insets.of(p1, p0.top, p0.right, p0.bottom);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final long ColorUtilsCompanion(long p0) {
                return androidx.compose.ui.geometry.OffsetKt.ColorUtils(Offset.ToggleMessage(p0), 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final long FlutterError(long p0, float p1) {
                return VelocityKt.IsEnabledMessage(Velocity.IsEnabledMessageCompanion(p0) - p1, 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final /* synthetic */ float IsEnabledMessageCompanion(float f, float f2) {
                return SideCalculator.CC.IsEnabledMessage(this, f, f2);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final /* synthetic */ float ColorUtilsCompanion(float f, float f2) {
                return SideCalculator.CC.IsEnabledMessageCompanion(this, f, f2);
            }
        };

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private static final SideCalculator$Companion$TopSideCalculator$1 IsEnabledMessage = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$TopSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            public final float FlutterError(float p0, float p1) {
                return p1;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final int cW_(Insets p0) {
                return p0.top;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final Insets cV_(Insets p0, int p1) {
                return Insets.of(p0.left, p1, p0.right, p0.bottom);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final long ColorUtilsCompanion(long p0) {
                return androidx.compose.ui.geometry.OffsetKt.ColorUtils(0.0f, Offset.Messages_gKt(p0));
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final long FlutterError(long p0, float p1) {
                return VelocityKt.IsEnabledMessage(0.0f, Velocity.IsEnabledMessage(p0) - p1);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final /* synthetic */ float IsEnabledMessageCompanion(float f, float f2) {
                return SideCalculator.CC.IsEnabledMessage(this, f, f2);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final /* synthetic */ float ColorUtilsCompanion(float f, float f2) {
                return SideCalculator.CC.IsEnabledMessageCompanion(this, f, f2);
            }
        };

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private static final SideCalculator$Companion$RightSideCalculator$1 FlutterError = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$RightSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            public final float FlutterError(float p0, float p1) {
                return -p0;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final int cW_(Insets p0) {
                return p0.right;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final Insets cV_(Insets p0, int p1) {
                return Insets.of(p0.left, p0.top, p1, p0.bottom);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final long ColorUtilsCompanion(long p0) {
                return androidx.compose.ui.geometry.OffsetKt.ColorUtils(Offset.ToggleMessage(p0), 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final long FlutterError(long p0, float p1) {
                return VelocityKt.IsEnabledMessage(Velocity.IsEnabledMessageCompanion(p0) + p1, 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final /* synthetic */ float IsEnabledMessageCompanion(float f, float f2) {
                return SideCalculator.CC.IsEnabledMessage(this, f, f2);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final /* synthetic */ float ColorUtilsCompanion(float f, float f2) {
                return SideCalculator.CC.IsEnabledMessageCompanion(this, f, f2);
            }
        };

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private static final SideCalculator$Companion$BottomSideCalculator$1 IsEnabledMessageCompanion = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$BottomSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            public final float FlutterError(float p0, float p1) {
                return -p1;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final int cW_(Insets p0) {
                return p0.bottom;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final Insets cV_(Insets p0, int p1) {
                return Insets.of(p0.left, p0.top, p0.right, p1);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final long ColorUtilsCompanion(long p0) {
                return androidx.compose.ui.geometry.OffsetKt.ColorUtils(0.0f, Offset.Messages_gKt(p0));
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final long FlutterError(long p0, float p1) {
                return VelocityKt.IsEnabledMessage(0.0f, Velocity.IsEnabledMessage(p0) + p1);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final /* synthetic */ float IsEnabledMessageCompanion(float f, float f2) {
                return SideCalculator.CC.IsEnabledMessage(this, f, f2);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            public final /* synthetic */ float ColorUtilsCompanion(float f, float f2) {
                return SideCalculator.CC.IsEnabledMessageCompanion(this, f, f2);
            }
        };

        private Companion() {
        }

        public static SideCalculator ColorUtils(int p0, LayoutDirection p1) {
            WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
            if (!WindowInsetsSides.IsEnabledMessageCompanion(p0, WindowInsetsSides.Companion.Messages_gKt())) {
                WindowInsetsSides.Companion companion2 = WindowInsetsSides.INSTANCE;
                if (WindowInsetsSides.IsEnabledMessageCompanion(p0, WindowInsetsSides.Companion.ArtificialStackFrames())) {
                    return IsEnabledMessage;
                }
                WindowInsetsSides.Companion companion3 = WindowInsetsSides.INSTANCE;
                if (WindowInsetsSides.IsEnabledMessageCompanion(p0, WindowInsetsSides.Companion.WakelockPlusApiCompanion())) {
                    return FlutterError;
                }
                WindowInsetsSides.Companion companion4 = WindowInsetsSides.INSTANCE;
                if (WindowInsetsSides.IsEnabledMessageCompanion(p0, WindowInsetsSides.Companion.ColorUtilsCompanion())) {
                    return IsEnabledMessageCompanion;
                }
                WindowInsetsSides.Companion companion5 = WindowInsetsSides.INSTANCE;
                if (!WindowInsetsSides.IsEnabledMessageCompanion(p0, WindowInsetsSides.Companion.ToggleMessageCompanion())) {
                    WindowInsetsSides.Companion companion6 = WindowInsetsSides.INSTANCE;
                    if (!WindowInsetsSides.IsEnabledMessageCompanion(p0, WindowInsetsSides.Companion.ToggleMessage())) {
                        throw new IllegalStateException("Only Left, Top, Right, Bottom, Start and End are allowed".toString());
                    }
                    if (p1 == LayoutDirection.Ltr) {
                        return FlutterError;
                    }
                } else if (p1 != LayoutDirection.Ltr) {
                    return FlutterError;
                }
            }
            return ColorUtilsCompanion;
        }
    }
}
