package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.AndroidParagraph_androidKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000e\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u000e\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0014\u0010\u001cR\u0016\u0010\u0016\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u001a\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "", "Landroidx/compose/ui/unit/LayoutDirection;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "Landroidx/compose/ui/unit/Density;", "p2", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p3", "<init>", "(Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "Landroidx/compose/ui/unit/Constraints;", "", "ColorUtilsCompanion", "(JI)J", "IsEnabledMessageCompanion", "Landroidx/compose/ui/unit/Density;", "ColorUtils", "()Landroidx/compose/ui/unit/Density;", "IsEnabledMessage", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "FlutterError", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Landroidx/compose/ui/text/TextStyle;", "()Landroidx/compose/ui/text/TextStyle;", "ToggleMessage", "Landroidx/compose/ui/unit/LayoutDirection;", "()Landroidx/compose/ui/unit/LayoutDirection;", "", "ToggleMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanion", "Messages_gKt", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MinLinesConstrainer {
    private static MinLinesConstrainer ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int FlutterError = 8;
    private final FontFamily.Resolver ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TextStyle ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Density IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final TextStyle ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final LayoutDirection IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private float FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private float ToggleMessage;

    private MinLinesConstrainer(LayoutDirection layoutDirection, TextStyle textStyle, Density density, FontFamily.Resolver resolver) {
        this.IsEnabledMessageCompanion = layoutDirection;
        this.ColorUtils = textStyle;
        this.IsEnabledMessage = density;
        this.ColorUtilsCompanion = resolver;
        this.ToggleMessageCompanion = TextStyleKt.ColorUtils(textStyle, layoutDirection);
        this.FlutterError = Float.NaN;
        this.ToggleMessage = Float.NaN;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "p0", "Landroidx/compose/ui/unit/LayoutDirection;", "p1", "Landroidx/compose/ui/text/TextStyle;", "p2", "Landroidx/compose/ui/unit/Density;", "p3", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p4", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "ColorUtils", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static MinLinesConstrainer IsEnabledMessageCompanion(MinLinesConstrainer p0, LayoutDirection p1, TextStyle p2, Density p3, FontFamily.Resolver p4) {
            if (p0 != null && p1 == p0.getIsEnabledMessageCompanion() && Intrinsics.areEqual(p2, p0.getColorUtils()) && p3.getColorUtilsCompanion() == p0.getIsEnabledMessage().getColorUtilsCompanion() && p4 == p0.getColorUtilsCompanion()) {
                return p0;
            }
            MinLinesConstrainer minLinesConstrainer = MinLinesConstrainer.ColorUtils;
            if (minLinesConstrainer != null && p1 == minLinesConstrainer.getIsEnabledMessageCompanion() && Intrinsics.areEqual(p2, minLinesConstrainer.getColorUtils()) && p3.getColorUtilsCompanion() == minLinesConstrainer.getIsEnabledMessage().getColorUtilsCompanion() && p4 == minLinesConstrainer.getColorUtilsCompanion()) {
                return minLinesConstrainer;
            }
            MinLinesConstrainer minLinesConstrainer2 = new MinLinesConstrainer(p1, TextStyleKt.ColorUtils(p2, p1), p3, p4, null);
            Companion companion = MinLinesConstrainer.INSTANCE;
            MinLinesConstrainer.ColorUtils = minLinesConstrainer2;
            return minLinesConstrainer2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final long ColorUtilsCompanion(long p0, int p1) {
        int iToggleMessage;
        float f = this.ToggleMessage;
        float f2 = this.FlutterError;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            float fFlutterError = AndroidParagraph_androidKt.FlutterError(MinLinesConstrainerKt.ColorUtils, this.ToggleMessageCompanion, (64 & 32) != 0 ? CollectionsKt.emptyList() : null, (64 & 64) != 0 ? CollectionsKt.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 1, false, ConstraintsKt.IsEnabledMessage(0, 0, 15), this.IsEnabledMessage, this.ColorUtilsCompanion).FlutterError();
            float fFlutterError2 = AndroidParagraph_androidKt.FlutterError(MinLinesConstrainerKt.ColorUtilsCompanion, this.ToggleMessageCompanion, (64 & 32) != 0 ? CollectionsKt.emptyList() : null, (64 & 64) != 0 ? CollectionsKt.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 2, false, ConstraintsKt.IsEnabledMessage(0, 0, 15), this.IsEnabledMessage, this.ColorUtilsCompanion).FlutterError() - fFlutterError;
            this.ToggleMessage = fFlutterError;
            this.FlutterError = fFlutterError2;
            f2 = fFlutterError2;
            f = fFlutterError;
        }
        if (p1 != 1) {
            iToggleMessage = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(MathKt.roundToInt(f + (f2 * (p1 - 1))), 0), Constraints.Messages_gKt(p0));
        } else {
            iToggleMessage = Constraints.ToggleMessage(p0);
        }
        return ConstraintsKt.IsEnabledMessage(Constraints.WakelockPlusApi(p0), Constraints.WakelockPlusApiCompanion(p0), iToggleMessage, Constraints.Messages_gKt(p0));
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final LayoutDirection getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final TextStyle getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final FontFamily.Resolver getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Density getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public /* synthetic */ MinLinesConstrainer(LayoutDirection layoutDirection, TextStyle textStyle, Density density, FontFamily.Resolver resolver, DefaultConstructorMarker defaultConstructorMarker) {
        this(layoutDirection, textStyle, density, resolver);
    }
}
