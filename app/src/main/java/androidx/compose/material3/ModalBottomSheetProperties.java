package androidx.compose.material3;

import androidx.compose.ui.window.SecureFlagPolicy;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011"}, d2 = {"Landroidx/compose/material3/ModalBottomSheetProperties;", "", "Landroidx/compose/ui/window/SecureFlagPolicy;", "p0", "", "p1", "p2", "<init>", "(Landroidx/compose/ui/window/SecureFlagPolicy;ZZ)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtilsCompanion", "Z", "IsEnabledMessage", "()Z", "IsEnabledMessageCompanion", "FlutterError", "Landroidx/compose/ui/window/SecureFlagPolicy;", "ColorUtils", "()Landroidx/compose/ui/window/SecureFlagPolicy;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ModalBottomSheetProperties {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SecureFlagPolicy ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion = true;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean FlutterError = true;

    public ModalBottomSheetProperties(SecureFlagPolicy secureFlagPolicy, boolean z, boolean z2) {
        this.ColorUtilsCompanion = secureFlagPolicy;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ModalBottomSheetProperties)) {
            return false;
        }
        ModalBottomSheetProperties modalBottomSheetProperties = (ModalBottomSheetProperties) p0;
        return this.ColorUtilsCompanion == modalBottomSheetProperties.ColorUtilsCompanion && this.IsEnabledMessageCompanion == modalBottomSheetProperties.IsEnabledMessageCompanion && this.FlutterError == modalBottomSheetProperties.FlutterError;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        return (((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final SecureFlagPolicy getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
