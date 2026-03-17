package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000f\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/IconButtonColors;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessage", "J", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils", "()J", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IconButtonColors {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final long IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final long ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final long ColorUtilsCompanion;

    private IconButtonColors(long j, long j2, long j3, long j4) {
        this.IsEnabledMessageCompanion = j;
        this.IsEnabledMessage = j2;
        this.ColorUtils = j3;
        this.ColorUtilsCompanion = j4;
    }

    public static /* synthetic */ IconButtonColors IsEnabledMessage(IconButtonColors iconButtonColors, long j, long j2) {
        long j3 = iconButtonColors.IsEnabledMessageCompanion;
        long j4 = iconButtonColors.ColorUtils;
        Color.Companion companion = Color.INSTANCE;
        if (j3 == Color.Companion.FlutterError()) {
            j3 = iconButtonColors.IsEnabledMessageCompanion;
        }
        long j5 = j3;
        Color.Companion companion2 = Color.INSTANCE;
        long j6 = j == Color.Companion.FlutterError() ? iconButtonColors.IsEnabledMessage : j;
        Color.Companion companion3 = Color.INSTANCE;
        if (j4 == Color.Companion.FlutterError()) {
            j4 = iconButtonColors.ColorUtils;
        }
        long j7 = j4;
        Color.Companion companion4 = Color.INSTANCE;
        return new IconButtonColors(j5, j6, j7, j2 == Color.Companion.FlutterError() ? iconButtonColors.ColorUtilsCompanion : j2, null);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof IconButtonColors)) {
            return false;
        }
        IconButtonColors iconButtonColors = (IconButtonColors) p0;
        return Color.ColorUtils(this.IsEnabledMessageCompanion, iconButtonColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.IsEnabledMessage, iconButtonColors.IsEnabledMessage) && Color.ColorUtils(this.ColorUtils, iconButtonColors.ColorUtils) && Color.ColorUtils(this.ColorUtilsCompanion, iconButtonColors.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        return (((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public /* synthetic */ IconButtonColors(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4);
    }
}
