package androidx.compose.foundation.layout;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00048\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0012\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnParentData;", "", "", "p0", "", "p1", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "p2", "<init>", "(FZLandroidx/compose/foundation/layout/CrossAxisAlignment;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "ColorUtils", "Z", "IsEnabledMessage", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RowColumnParentData {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    CrossAxisAlignment ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    float FlutterError;

    private RowColumnParentData(float f, boolean z, CrossAxisAlignment crossAxisAlignment) {
        this.FlutterError = f;
        this.IsEnabledMessage = z;
        this.ColorUtils = crossAxisAlignment;
    }

    public /* synthetic */ RowColumnParentData(float f, boolean z, CrossAxisAlignment crossAxisAlignment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : crossAxisAlignment);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RowColumnParentData(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.FlutterError);
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        CrossAxisAlignment crossAxisAlignment = this.ColorUtils;
        return (((iFloatToIntBits * 31) + iM) * 31) + (crossAxisAlignment == null ? 0 : crossAxisAlignment.hashCode());
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof RowColumnParentData)) {
            return false;
        }
        RowColumnParentData rowColumnParentData = (RowColumnParentData) p0;
        return Float.compare(this.FlutterError, rowColumnParentData.FlutterError) == 0 && this.IsEnabledMessage == rowColumnParentData.IsEnabledMessage && Intrinsics.areEqual(this.ColorUtils, rowColumnParentData.ColorUtils);
    }

    public RowColumnParentData() {
        this(0.0f, false, null, 7, null);
    }
}
