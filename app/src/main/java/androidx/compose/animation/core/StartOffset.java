package androidx.compose.animation.core;

import androidx.compose.animation.core.StartOffsetType;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\u0088\u0001\b\u0092\u0001\u00020\u0005"}, d2 = {"Landroidx/compose/animation/core/StartOffset;", "", "", "IsEnabledMessage", "(J)I", "", "J", "ColorUtils", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class StartOffset {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtils;

    public static final boolean ColorUtilsCompanion(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ long FlutterError(int i) {
        StartOffsetType.Companion companion = StartOffsetType.INSTANCE;
        return i * StartOffsetType.Companion.IsEnabledMessage();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof StartOffset) && this.ColorUtils == ((StartOffset) obj).ColorUtils;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }

    public final String toString() {
        long j = this.ColorUtils;
        StringBuilder sb = new StringBuilder("StartOffset(value=");
        sb.append(j);
        sb.append(')');
        return sb.toString();
    }

    public static int IsEnabledMessage(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }
}
