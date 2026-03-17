package androidx.compose.ui.draw;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\n\u001a\u00020\u000f8\u0017X\u0097\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/draw/EmptyBuildDrawCacheParams;", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "<init>", "()V", "Landroidx/compose/ui/unit/Density;", "ColorUtils", "Landroidx/compose/ui/unit/Density;", "()Landroidx/compose/ui/unit/Density;", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/LayoutDirection;", "IsEnabledMessage", "Landroidx/compose/ui/unit/LayoutDirection;", "ArtificialStackFrames", "()Landroidx/compose/ui/unit/LayoutDirection;", "FlutterError", "Landroidx/compose/ui/geometry/Size;", "IsEnabledMessageCompanion", "J", "WakelockPlusApiCompanioncodec2", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class EmptyBuildDrawCacheParams implements BuildDrawCacheParams {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final Density ColorUtilsCompanion;
    public static final EmptyBuildDrawCacheParams INSTANCE = new EmptyBuildDrawCacheParams();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final LayoutDirection FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final long IsEnabledMessage;

    private EmptyBuildDrawCacheParams() {
    }

    static {
        Size.Companion companion = Size.INSTANCE;
        IsEnabledMessage = Size.Companion.IsEnabledMessage();
        FlutterError = LayoutDirection.Ltr;
        ColorUtilsCompanion = DensityKt.ColorUtilsCompanion(1.0f, 1.0f);
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final long WakelockPlusApiCompanioncodec2() {
        return IsEnabledMessage;
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final LayoutDirection ArtificialStackFrames() {
        return FlutterError;
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final Density ColorUtils() {
        return ColorUtilsCompanion;
    }
}
