package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u001aB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/text/selection/Selection;", "", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "p0", "p1", "", "p2", "<init>", "(Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "FlutterError", "()Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "ColorUtilsCompanion", "Z", "IsEnabledMessageCompanion", "()Z", "ColorUtils", "AnchorInfo"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Selection {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final AnchorInfo FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final AnchorInfo ColorUtilsCompanion;

    public Selection(AnchorInfo anchorInfo, AnchorInfo anchorInfo2, boolean z) {
        this.FlutterError = anchorInfo;
        this.ColorUtilsCompanion = anchorInfo2;
        this.IsEnabledMessageCompanion = z;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a"}, d2 = {"Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "p0", "", "p1", "", "p2", "<init>", "(Landroidx/compose/ui/text/style/ResolvedTextDirection;IJ)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "ColorUtilsCompanion", "()Landroidx/compose/ui/text/style/ResolvedTextDirection;", "FlutterError", "I", "IsEnabledMessageCompanion", "J", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class AnchorInfo {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final ResolvedTextDirection FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final long IsEnabledMessage;

        public AnchorInfo(ResolvedTextDirection resolvedTextDirection, int i, long j) {
            this.FlutterError = resolvedTextDirection;
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessage = j;
        }

        public static /* synthetic */ AnchorInfo IsEnabledMessage(AnchorInfo anchorInfo, ResolvedTextDirection resolvedTextDirection, int i) {
            return new AnchorInfo(resolvedTextDirection, i, anchorInfo.IsEnabledMessage);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AnchorInfo(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((this.FlutterError.hashCode() * 31) + this.ColorUtilsCompanion) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final long getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final ResolvedTextDirection getFlutterError() {
            return this.FlutterError;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof AnchorInfo)) {
                return false;
            }
            AnchorInfo anchorInfo = (AnchorInfo) p0;
            return this.FlutterError == anchorInfo.FlutterError && this.ColorUtilsCompanion == anchorInfo.ColorUtilsCompanion && this.IsEnabledMessage == anchorInfo.IsEnabledMessage;
        }
    }

    public static /* synthetic */ Selection FlutterError(Selection selection, AnchorInfo anchorInfo, AnchorInfo anchorInfo2, boolean z, int i) {
        if ((i & 1) != 0) {
            anchorInfo = selection.FlutterError;
        }
        if ((i & 2) != 0) {
            anchorInfo2 = selection.ColorUtilsCompanion;
        }
        if ((i & 4) != 0) {
            z = selection.IsEnabledMessageCompanion;
        }
        return new Selection(anchorInfo, anchorInfo2, z);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((this.FlutterError.hashCode() * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final AnchorInfo getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final AnchorInfo getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Selection)) {
            return false;
        }
        Selection selection = (Selection) p0;
        return Intrinsics.areEqual(this.FlutterError, selection.FlutterError) && Intrinsics.areEqual(this.ColorUtilsCompanion, selection.ColorUtilsCompanion) && this.IsEnabledMessageCompanion == selection.IsEnabledMessageCompanion;
    }
}
