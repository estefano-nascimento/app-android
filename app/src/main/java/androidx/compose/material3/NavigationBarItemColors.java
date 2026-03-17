package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/NavigationBarItemColors;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "<init>", "(JJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "FlutterError", "J", "ColorUtils", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NavigationBarItemColors {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final long ColorUtils;
    final long FlutterError;
    final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final long WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final long ToggleMessageCompanion;

    private NavigationBarItemColors(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.ColorUtils = j;
        this.IsEnabledMessage = j2;
        this.ColorUtilsCompanion = j3;
        this.ToggleMessageCompanion = j4;
        this.WakelockPlusApi = j5;
        this.FlutterError = j6;
        this.IsEnabledMessageCompanion = j7;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof NavigationBarItemColors)) {
            return false;
        }
        NavigationBarItemColors navigationBarItemColors = (NavigationBarItemColors) p0;
        return Color.ColorUtils(this.ColorUtils, navigationBarItemColors.ColorUtils) && Color.ColorUtils(this.ToggleMessageCompanion, navigationBarItemColors.ToggleMessageCompanion) && Color.ColorUtils(this.IsEnabledMessage, navigationBarItemColors.IsEnabledMessage) && Color.ColorUtils(this.WakelockPlusApi, navigationBarItemColors.WakelockPlusApi) && Color.ColorUtils(this.ColorUtilsCompanion, navigationBarItemColors.ColorUtilsCompanion) && Color.ColorUtils(this.FlutterError, navigationBarItemColors.FlutterError) && Color.ColorUtils(this.IsEnabledMessageCompanion, navigationBarItemColors.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        return (((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
    }

    public /* synthetic */ NavigationBarItemColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7);
    }
}
