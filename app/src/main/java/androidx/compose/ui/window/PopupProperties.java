package androidx.compose.ui.window;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001BE\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bBM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u001e\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016"}, d2 = {"Landroidx/compose/ui/window/PopupProperties;", "", "", "p0", "p1", "p2", "Landroidx/compose/ui/window/SecureFlagPolicy;", "p3", "p4", "p5", "<init>", "(ZZZLandroidx/compose/ui/window/SecureFlagPolicy;ZZ)V", "p6", "(ZZZLandroidx/compose/ui/window/SecureFlagPolicy;ZZZ)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "Z", "FlutterError", "()Z", "IsEnabledMessage", "ColorUtils", "ColorUtilsCompanion", "Messages_gKt", "Landroidx/compose/ui/window/SecureFlagPolicy;", "ToggleMessageCompanion", "()Landroidx/compose/ui/window/SecureFlagPolicy;", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PopupProperties {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean FlutterError;
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean ColorUtils;
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SecureFlagPolicy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final boolean Messages_gKt;

    private PopupProperties(boolean z, boolean z2, boolean z3, SecureFlagPolicy secureFlagPolicy, boolean z4, boolean z5, boolean z6) {
        this.ColorUtilsCompanion = z;
        this.ColorUtils = z2;
        this.FlutterError = z3;
        this.WakelockPlusApiCompanion = secureFlagPolicy;
        this.IsEnabledMessage = z4;
        this.IsEnabledMessageCompanion = z5;
        this.Messages_gKt = z6;
    }

    public /* synthetic */ PopupProperties(boolean z, boolean z2, boolean z3, SecureFlagPolicy secureFlagPolicy, boolean z4, boolean z5, boolean z6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? SecureFlagPolicy.Inherit : secureFlagPolicy, (i & 16) != 0 ? true : z4, (i & 32) == 0 ? z5 : true, (i & 64) != 0 ? false : z6);
    }

    public /* synthetic */ PopupProperties(boolean z, boolean z2, boolean z3, SecureFlagPolicy secureFlagPolicy, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? SecureFlagPolicy.Inherit : secureFlagPolicy, (i & 16) != 0 ? true : z4, (i & 32) == 0 ? z5 : true);
    }

    private PopupProperties(boolean z, boolean z2, boolean z3, SecureFlagPolicy secureFlagPolicy, boolean z4, boolean z5) {
        this(z, z2, z3, secureFlagPolicy, z4, z5, false);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof PopupProperties)) {
            return false;
        }
        PopupProperties popupProperties = (PopupProperties) p0;
        return this.ColorUtilsCompanion == popupProperties.ColorUtilsCompanion && this.ColorUtils == popupProperties.ColorUtils && this.FlutterError == popupProperties.FlutterError && this.WakelockPlusApiCompanion == popupProperties.WakelockPlusApiCompanion && this.IsEnabledMessage == popupProperties.IsEnabledMessage && this.IsEnabledMessageCompanion == popupProperties.IsEnabledMessageCompanion && this.Messages_gKt == popupProperties.Messages_gKt;
    }

    public final int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int iM4 = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
        int iHashCode = this.WakelockPlusApiCompanion.hashCode();
        int iM5 = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        return (((((((((((((iM * 31) + iM2) * 31) + iM3) * 31) + iM4) * 31) + iHashCode) * 31) + iM5) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.Messages_gKt);
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final boolean getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final SecureFlagPolicy getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public PopupProperties() {
        this(false, false, false, null, false, false, false, 127, null);
    }
}
