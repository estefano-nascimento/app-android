package androidx.compose.ui.draw;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.FontScaling;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0014\u0010\u0005\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\t"}, d2 = {"Landroidx/compose/ui/draw/CacheDrawScope;", "Landroidx/compose/ui/unit/Density;", "<init>", "()V", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "ColorUtils", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "IsEnabledMessage", "", "()F", "IsEnabledMessageCompanion", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/DrawResult;", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CacheDrawScope implements Density {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public BuildDrawCacheParams IsEnabledMessage = EmptyBuildDrawCacheParams.INSTANCE;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public DrawResult FlutterError;

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils */
    public final float getColorUtils() {
        return this.IsEnabledMessage.ColorUtils().getColorUtils();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessage.ColorUtils().getIsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long IsEnabledMessage(float f) {
        return Density.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ long FlutterError(float f) {
        return FontScaling.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long d_(long j) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float IsEnabledMessageCompanion(float f) {
        return Density.CC.IsEnabledMessageCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtils(long j) {
        return Density.CC.IsEnabledMessage((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long c_(long j) {
        return Density.CC.ColorUtils((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float a_(int i) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtilsCompanion(float f) {
        return Density.CC.ColorUtils(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ float b_(long j) {
        return FontScaling.CC.IsEnabledMessageCompanion(this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int ColorUtils(float f) {
        return Density.CC.IsEnabledMessage(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int a_(long j) {
        return Density.CC.FlutterError(this, j);
    }
}
