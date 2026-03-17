package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005&'()*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\u000eJ/\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\rJ/\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0010\u0010\rJ/\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0011\u0010\rJ/\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0012\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0013ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0015J \u0010\u0012\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0018J \u0010\u0011\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u001bR\u0017\u0010\f\u001a\u00020\u001a8\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u0012\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\f\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b\u0010\u0010!R\u0014\u0010\u0012\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u001a\u0010\u0011\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b\u000f\u0010\u001fR\u001a\u0010#\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\u0011\u0010\u001fR\u001a\u0010$\u001a\u00020\u00178\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b$\u0010!R\u001a\u0010\"\u001a\u00020\u001a8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b\"\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement;", "", "<init>", "()V", "", "p0", "", "p1", "p2", "", "p3", "", "IsEnabledMessage", "(I[I[IZ)V", "([I[IZ)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils", "FlutterError", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "(F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/ui/Alignment$Horizontal;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "(FLandroidx/compose/ui/Alignment$Horizontal;)Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/ui/Alignment$Vertical;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "(FLandroidx/compose/ui/Alignment$Vertical;)Landroidx/compose/foundation/layout/Arrangement$Vertical;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessage", "ToggleMessageCompanion", "Absolute", "Horizontal", "HorizontalOrVertical", "SpacedAligned", "Vertical"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Arrangement {
    public static final Arrangement INSTANCE = new Arrangement();
    private static final Horizontal ToggleMessage = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Start$1
        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.IsEnabledMessage(iArr, iArr2, false);
            } else {
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.ColorUtilsCompanion(i, iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#Start";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: ColorUtils */
        public final /* synthetic */ float getColorUtils() {
            return Arrangement.Horizontal.CC.ColorUtilsCompanion();
        }
    };

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final Horizontal ColorUtilsCompanion = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$End$1
        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.ColorUtilsCompanion(i, iArr, iArr2, false);
            } else {
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.IsEnabledMessage(iArr, iArr2, true);
            }
        }

        public final String toString() {
            return "Arrangement#End";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: ColorUtils */
        public final /* synthetic */ float getColorUtils() {
            return Arrangement.Horizontal.CC.ColorUtilsCompanion();
        }
    };

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final Vertical WakelockPlusApi = new Vertical() { // from class: androidx.compose.foundation.layout.Arrangement$Top$1
        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public final void IsEnabledMessageCompanion(Density density, int i, int[] iArr, int[] iArr2) {
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.IsEnabledMessage(iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#Top";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: ColorUtils */
        public final /* synthetic */ float getColorUtils() {
            return Arrangement.Vertical.CC.ColorUtilsCompanion();
        }
    };

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final Vertical IsEnabledMessage = new Vertical() { // from class: androidx.compose.foundation.layout.Arrangement$Bottom$1
        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public final void IsEnabledMessageCompanion(Density density, int i, int[] iArr, int[] iArr2) {
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.ColorUtilsCompanion(i, iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#Bottom";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: ColorUtils */
        public final /* synthetic */ float getColorUtils() {
            return Arrangement.Vertical.CC.ColorUtilsCompanion();
        }
    };

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final HorizontalOrVertical IsEnabledMessageCompanion = new HorizontalOrVertical() { // from class: androidx.compose.foundation.layout.Arrangement$Center$1

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float ColorUtilsCompanion = Dp.FlutterError(0.0f);

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.IsEnabledMessage(i, iArr, iArr2, false);
            } else {
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.IsEnabledMessage(i, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public final void IsEnabledMessageCompanion(Density density, int i, int[] iArr, int[] iArr2) {
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.IsEnabledMessage(i, iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#Center";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtilsCompanion;
        }
    };
    private static final HorizontalOrVertical WakelockPlusApiCompanion = new HorizontalOrVertical() { // from class: androidx.compose.foundation.layout.Arrangement$SpaceEvenly$1

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final float ColorUtils = Dp.FlutterError(0.0f);

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.FlutterError(i, iArr, iArr2, false);
            } else {
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.FlutterError(i, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public final void IsEnabledMessageCompanion(Density density, int i, int[] iArr, int[] iArr2) {
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.FlutterError(i, iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#SpaceEvenly";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final float getColorUtils() {
            return this.ColorUtils;
        }
    };

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final HorizontalOrVertical ColorUtils = new HorizontalOrVertical() { // from class: androidx.compose.foundation.layout.Arrangement$SpaceBetween$1

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion = Dp.FlutterError(0.0f);

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.ColorUtils(i, iArr, iArr2, false);
            } else {
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.ColorUtils(i, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public final void IsEnabledMessageCompanion(Density density, int i, int[] iArr, int[] iArr2) {
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.ColorUtils(i, iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#SpaceBetween";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final float getColorUtils() {
            return this.IsEnabledMessageCompanion;
        }
    };

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final HorizontalOrVertical FlutterError = new HorizontalOrVertical() { // from class: androidx.compose.foundation.layout.Arrangement$SpaceAround$1

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final float FlutterError = Dp.FlutterError(0.0f);

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            if (layoutDirection == LayoutDirection.Ltr) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.IsEnabledMessageCompanion(i, iArr, iArr2, false);
            } else {
                Arrangement arrangement2 = Arrangement.INSTANCE;
                Arrangement.IsEnabledMessageCompanion(i, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public final void IsEnabledMessageCompanion(Density density, int i, int[] iArr, int[] iArr2) {
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.IsEnabledMessageCompanion(i, iArr, iArr2, false);
        }

        public final String toString() {
            return "Arrangement#SpaceAround";
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final float getColorUtils() {
            return this.FlutterError;
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u00012\u00020\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface HorizontalOrVertical extends Horizontal, Vertical {

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class DefaultImpls {
        }
    }

    private Arrangement() {
    }

    public static HorizontalOrVertical ColorUtilsCompanion(float p0) {
        return new SpacedAligned(p0, true, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$spacedBy$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                return ColorUtilsCompanion(num.intValue(), layoutDirection);
            }

            public final Integer ColorUtilsCompanion(int i, LayoutDirection layoutDirection) {
                Alignment.Companion companion = Alignment.INSTANCE;
                return Integer.valueOf(Alignment.Companion.ArtificialStackFrames().IsEnabledMessage(0, i, layoutDirection));
            }
        }, null);
    }

    public static Horizontal FlutterError(float p0, final Alignment.Horizontal p1) {
        return new SpacedAligned(p0, true, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$spacedBy$2
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                return ColorUtilsCompanion(num.intValue(), layoutDirection);
            }

            public final Integer ColorUtilsCompanion(int i, LayoutDirection layoutDirection) {
                return Integer.valueOf(p1.IsEnabledMessage(0, i, layoutDirection));
            }

            {
                super(2);
            }
        }, null);
    }

    public static Vertical ColorUtils(float p0, final Alignment.Vertical p1) {
        return new SpacedAligned(p0, false, new Function2<Integer, LayoutDirection, Integer>() { // from class: androidx.compose.foundation.layout.Arrangement$spacedBy$3
            public final Integer ColorUtils(int i, LayoutDirection layoutDirection) {
                return Integer.valueOf(p1.FlutterError(0, i));
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(Integer num, LayoutDirection layoutDirection) {
                return ColorUtils(num.intValue(), layoutDirection);
            }

            {
                super(2);
            }
        }, null);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0007\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0011\u0010\f\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0011\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0011\u0010\r\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0011\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$Absolute;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "p0", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "IsEnabledMessageCompanion", "(F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "IsEnabledMessage", "ColorUtils", "ColorUtilsCompanion", "FlutterError", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Absolute {
        public static final Absolute INSTANCE = new Absolute();

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private static final Horizontal ColorUtils = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$Left$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.IsEnabledMessage(iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#Left";
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: ColorUtils */
            public final /* synthetic */ float getColorUtils() {
                return Arrangement.Horizontal.CC.ColorUtilsCompanion();
            }
        };
        private static final Horizontal IsEnabledMessageCompanion = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$Center$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.IsEnabledMessage(i, iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#Center";
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: ColorUtils */
            public final /* synthetic */ float getColorUtils() {
                return Arrangement.Horizontal.CC.ColorUtilsCompanion();
            }
        };

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private static final Horizontal FlutterError = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$Right$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.ColorUtilsCompanion(i, iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#Right";
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: ColorUtils */
            public final /* synthetic */ float getColorUtils() {
                return Arrangement.Horizontal.CC.ColorUtilsCompanion();
            }
        };

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private static final Horizontal IsEnabledMessage = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$SpaceBetween$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.ColorUtils(i, iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#SpaceBetween";
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: ColorUtils */
            public final /* synthetic */ float getColorUtils() {
                return Arrangement.Horizontal.CC.ColorUtilsCompanion();
            }
        };

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private static final Horizontal ToggleMessageCompanion = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$SpaceEvenly$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.FlutterError(i, iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#SpaceEvenly";
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: ColorUtils */
            public final /* synthetic */ float getColorUtils() {
                return Arrangement.Horizontal.CC.ColorUtilsCompanion();
            }
        };

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private static final Horizontal ColorUtilsCompanion = new Horizontal() { // from class: androidx.compose.foundation.layout.Arrangement$Absolute$SpaceAround$1
            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
            public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
                Arrangement arrangement = Arrangement.INSTANCE;
                Arrangement.IsEnabledMessageCompanion(i, iArr, iArr2, false);
            }

            public final String toString() {
                return "AbsoluteArrangement#SpaceAround";
            }

            @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
            /* JADX INFO: renamed from: ColorUtils */
            public final /* synthetic */ float getColorUtils() {
                return Arrangement.Horizontal.CC.ColorUtilsCompanion();
            }
        };

        private Absolute() {
        }

        public static HorizontalOrVertical IsEnabledMessageCompanion(float p0) {
            return new SpacedAligned(p0, false, null, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0018\u001a\u00020\u0017*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u00020\u0017*\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR%\u0010\u001d\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0014\u0010\u0018\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u001d\u0010\u001a\u001a\u00020\u00028\u0017X\u0096\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0018\u0010!\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$SpacedAligned;", "Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;", "Landroidx/compose/ui/unit/Dp;", "p0", "", "p1", "Lkotlin/Function2;", "", "Landroidx/compose/ui/unit/LayoutDirection;", "p2", "<init>", "(FZLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Density;", "", "p3", "", "ColorUtils", "(Landroidx/compose/ui/unit/Density;I[ILandroidx/compose/ui/unit/LayoutDirection;[I)V", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;I[I[I)V", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessage", "Z", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "()F"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class SpacedAligned implements HorizontalOrVertical {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final boolean FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final float IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final float ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Function2<Integer, LayoutDirection, Integer> IsEnabledMessage;

        /* JADX WARN: Multi-variable type inference failed */
        private SpacedAligned(float f, boolean z, Function2<? super Integer, ? super LayoutDirection, Integer> function2) {
            this.ColorUtils = f;
            this.FlutterError = z;
            this.IsEnabledMessage = function2;
            this.IsEnabledMessageCompanion = f;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public final void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
            int i2;
            int iMin;
            if (iArr.length == 0) {
                return;
            }
            int iColorUtils = density.ColorUtils(this.ColorUtils);
            boolean z = this.FlutterError && layoutDirection == LayoutDirection.Rtl;
            Arrangement arrangement = Arrangement.INSTANCE;
            if (!z) {
                int length = iArr.length;
                i2 = 0;
                int i3 = 0;
                iMin = 0;
                int i4 = 0;
                while (i3 < length) {
                    int i5 = iArr[i3];
                    int iMin2 = Math.min(i2, i - i5);
                    iArr2[i4] = iMin2;
                    int iMin3 = Math.min(iColorUtils, (i - iMin2) - i5);
                    int i6 = iArr2[i4];
                    i3++;
                    i4++;
                    int i7 = i6 + i5 + iMin3;
                    iMin = iMin3;
                    i2 = i7;
                }
            } else {
                i2 = 0;
                iMin = 0;
                for (int length2 = iArr.length - 1; length2 >= 0; length2--) {
                    int i8 = iArr[length2];
                    int iMin4 = Math.min(i2, i - i8);
                    iArr2[length2] = iMin4;
                    iMin = Math.min(iColorUtils, (i - iMin4) - i8);
                    i2 = iArr2[length2] + i8 + iMin;
                }
            }
            int i9 = i2 - iMin;
            Function2<Integer, LayoutDirection, Integer> function2 = this.IsEnabledMessage;
            if (function2 == null || i9 >= i) {
                return;
            }
            int iIntValue = function2.invoke(Integer.valueOf(i - i9), layoutDirection).intValue();
            int length3 = iArr2.length;
            for (int i10 = 0; i10 < length3; i10++) {
                iArr2[i10] = iArr2[i10] + iIntValue;
            }
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public final void IsEnabledMessageCompanion(Density density, int i, int[] iArr, int[] iArr2) {
            ColorUtils(density, i, iArr, LayoutDirection.Ltr, iArr2);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.FlutterError ? "" : "Absolute");
            sb.append("Arrangement#spacedAligned(");
            sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtils));
            sb.append(", ");
            sb.append(this.IsEnabledMessage);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            int iIsEnabledMessage = Dp.IsEnabledMessage(this.ColorUtils);
            int iM = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
            Function2<Integer, LayoutDirection, Integer> function2 = this.IsEnabledMessage;
            return (((iIsEnabledMessage * 31) + iM) * 31) + (function2 == null ? 0 : function2.hashCode());
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final float getColorUtils() {
            return this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof SpacedAligned)) {
                return false;
            }
            SpacedAligned spacedAligned = (SpacedAligned) p0;
            return Dp.ColorUtils(this.ColorUtils, spacedAligned.ColorUtils) && this.FlutterError == spacedAligned.FlutterError && Intrinsics.areEqual(this.IsEnabledMessage, spacedAligned.IsEnabledMessage);
        }

        public /* synthetic */ SpacedAligned(float f, boolean z, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, z, function2);
        }
    }

    public static void ColorUtils(int p0, int[] p1, int[] p2, boolean p3) {
        if (p1.length == 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 : p1) {
            i2 += i3;
        }
        float fMax = (p0 - i2) / Math.max(ArraysKt.getLastIndex(p1), 1);
        float f = (p3 && p1.length == 1) ? fMax : 0.0f;
        if (!p3) {
            int length = p1.length;
            int i4 = 0;
            while (i < length) {
                int i5 = p1[i];
                p2[i4] = MathKt.roundToInt(f);
                f += i5 + fMax;
                i++;
                i4++;
            }
            return;
        }
        for (int length2 = p1.length - 1; length2 >= 0; length2--) {
            int i6 = p1[length2];
            p2[length2] = MathKt.roundToInt(f);
            f += i6 + fMax;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\r8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u000eø\u0001\u0001\u0082\u0002\n\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "", "Landroidx/compose/ui/unit/Density;", "", "p0", "", "p1", "Landroidx/compose/ui/unit/LayoutDirection;", "p2", "p3", "", "ColorUtils", "(Landroidx/compose/ui/unit/Density;I[ILandroidx/compose/ui/unit/LayoutDirection;[I)V", "Landroidx/compose/ui/unit/Dp;", "()F", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Horizontal {

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        /* JADX INFO: renamed from: ColorUtils */
        float getColorUtils();

        void ColorUtils(Density density, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2);

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.Arrangement$Horizontal$-CC, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        public final /* synthetic */ class CC {
            public static float ColorUtilsCompanion() {
                return Dp.FlutterError(0.0f);
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\t\u001a\u00020\u000b8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0001\u0082\u0002\n\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/Arrangement$Vertical;", "", "Landroidx/compose/ui/unit/Density;", "", "p0", "", "p1", "p2", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/unit/Density;I[I[I)V", "Landroidx/compose/ui/unit/Dp;", "ColorUtils", "()F"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Vertical {

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class DefaultImpls {
        }

        /* JADX INFO: renamed from: ColorUtils */
        float getColorUtils();

        void IsEnabledMessageCompanion(Density density, int i, int[] iArr, int[] iArr2);

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.Arrangement$Vertical$-CC, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        public final /* synthetic */ class CC {
            public static float ColorUtilsCompanion() {
                return Dp.FlutterError(0.0f);
            }
        }
    }

    public static void ColorUtilsCompanion(int p0, int[] p1, int[] p2, boolean p3) {
        int i = 0;
        int i2 = 0;
        for (int i3 : p1) {
            i2 += i3;
        }
        int i4 = p0 - i2;
        if (!p3) {
            int length = p1.length;
            int i5 = 0;
            while (i < length) {
                int i6 = p1[i];
                p2[i5] = i4;
                i4 += i6;
                i++;
                i5++;
            }
            return;
        }
        for (int length2 = p1.length - 1; length2 >= 0; length2--) {
            int i7 = p1[length2];
            p2[length2] = i4;
            i4 += i7;
        }
    }

    public static void IsEnabledMessage(int[] p0, int[] p1, boolean p2) {
        int i = 0;
        if (!p2) {
            int length = p0.length;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                int i4 = p0[i];
                p1[i2] = i3;
                i3 += i4;
                i++;
                i2++;
            }
            return;
        }
        for (int length2 = p0.length - 1; length2 >= 0; length2--) {
            int i5 = p0[length2];
            p1[length2] = i;
            i += i5;
        }
    }

    public static void IsEnabledMessage(int p0, int[] p1, int[] p2, boolean p3) {
        int i = 0;
        int i2 = 0;
        for (int i3 : p1) {
            i2 += i3;
        }
        float f = (p0 - i2) / 2.0f;
        if (!p3) {
            int length = p1.length;
            int i4 = 0;
            while (i < length) {
                int i5 = p1[i];
                p2[i4] = MathKt.roundToInt(f);
                f += i5;
                i++;
                i4++;
            }
            return;
        }
        for (int length2 = p1.length - 1; length2 >= 0; length2--) {
            int i6 = p1[length2];
            p2[length2] = MathKt.roundToInt(f);
            f += i6;
        }
    }

    public static void FlutterError(int p0, int[] p1, int[] p2, boolean p3) {
        int i = 0;
        int i2 = 0;
        for (int i3 : p1) {
            i2 += i3;
        }
        float length = (p0 - i2) / (p1.length + 1);
        if (!p3) {
            int length2 = p1.length;
            float f = length;
            int i4 = 0;
            while (i < length2) {
                int i5 = p1[i];
                p2[i4] = MathKt.roundToInt(f);
                f += i5 + length;
                i++;
                i4++;
            }
            return;
        }
        float f2 = length;
        for (int length3 = p1.length - 1; length3 >= 0; length3--) {
            int i6 = p1[length3];
            p2[length3] = MathKt.roundToInt(f2);
            f2 += i6 + length;
        }
    }

    public static void IsEnabledMessageCompanion(int p0, int[] p1, int[] p2, boolean p3) {
        int i = 0;
        int i2 = 0;
        for (int i3 : p1) {
            i2 += i3;
        }
        float length = (p1.length == 0) ^ true ? (p0 - i2) / p1.length : 0.0f;
        float f = length / 2.0f;
        if (!p3) {
            int length2 = p1.length;
            int i4 = 0;
            while (i < length2) {
                int i5 = p1[i];
                p2[i4] = MathKt.roundToInt(f);
                f += i5 + length;
                i++;
                i4++;
            }
            return;
        }
        for (int length3 = p1.length - 1; length3 >= 0; length3--) {
            int i6 = p1[length3];
            p2[length3] = MathKt.roundToInt(f);
            f += i6 + length;
        }
    }

    public static Vertical WakelockPlusApi() {
        return WakelockPlusApi;
    }

    public static Horizontal ToggleMessage() {
        return ToggleMessage;
    }

    public static HorizontalOrVertical ColorUtils() {
        return WakelockPlusApiCompanion;
    }

    public static HorizontalOrVertical ColorUtilsCompanion() {
        return ColorUtils;
    }

    public static Horizontal IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }

    public static HorizontalOrVertical IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static Vertical FlutterError() {
        return IsEnabledMessage;
    }
}
