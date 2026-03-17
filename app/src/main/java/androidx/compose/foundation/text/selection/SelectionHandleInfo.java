package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00048\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0019\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionHandleInfo;", "", "Landroidx/compose/foundation/text/Handle;", "p0", "Landroidx/compose/ui/geometry/Offset;", "p1", "Landroidx/compose/foundation/text/selection/SelectionHandleAnchor;", "p2", "", "p3", "<init>", "(Landroidx/compose/foundation/text/Handle;JLandroidx/compose/foundation/text/selection/SelectionHandleAnchor;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/foundation/text/selection/SelectionHandleAnchor;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/text/Handle;", "ColorUtils", "J", "IsEnabledMessage", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SelectionHandleInfo {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SelectionHandleAnchor ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Handle FlutterError;

    private SelectionHandleInfo(Handle handle, long j, SelectionHandleAnchor selectionHandleAnchor, boolean z) {
        this.FlutterError = handle;
        this.IsEnabledMessage = j;
        this.ColorUtilsCompanion = selectionHandleAnchor;
        this.ColorUtils = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessage=");
        sb.append((Object) Offset.ArtificialStackFrames(this.IsEnabledMessage));
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((this.FlutterError.hashCode() * 31) + Offset.WakelockPlusApi(this.IsEnabledMessage)) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SelectionHandleInfo)) {
            return false;
        }
        SelectionHandleInfo selectionHandleInfo = (SelectionHandleInfo) p0;
        return this.FlutterError == selectionHandleInfo.FlutterError && Offset.FlutterError(this.IsEnabledMessage, selectionHandleInfo.IsEnabledMessage) && this.ColorUtilsCompanion == selectionHandleInfo.ColorUtilsCompanion && this.ColorUtils == selectionHandleInfo.ColorUtils;
    }

    public /* synthetic */ SelectionHandleInfo(Handle handle, long j, SelectionHandleAnchor selectionHandleAnchor, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(handle, j, selectionHandleAnchor, z);
    }
}
