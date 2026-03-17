package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\tJ\u001a\u0010\n\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/compose/ui/text/PlatformTextStyle;", "", "Landroidx/compose/ui/text/PlatformSpanStyle;", "p0", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "p1", "<init>", "(Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/text/PlatformParagraphStyle;)V", "", "()V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "()Landroidx/compose/ui/text/PlatformParagraphStyle;", "IsEnabledMessage", "FlutterError", "Landroidx/compose/ui/text/PlatformSpanStyle;", "ColorUtilsCompanion", "()Landroidx/compose/ui/text/PlatformSpanStyle;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlatformTextStyle {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PlatformParagraphStyle IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PlatformSpanStyle ColorUtilsCompanion;

    public PlatformTextStyle(PlatformSpanStyle platformSpanStyle, PlatformParagraphStyle platformParagraphStyle) {
        this.ColorUtilsCompanion = platformSpanStyle;
        this.IsEnabledMessage = platformParagraphStyle;
    }

    public PlatformTextStyle() {
        this(null, new PlatformParagraphStyle(false));
    }

    public final int hashCode() {
        PlatformSpanStyle platformSpanStyle = this.ColorUtilsCompanion;
        int iHashCode = platformSpanStyle != null ? platformSpanStyle.hashCode() : 0;
        PlatformParagraphStyle platformParagraphStyle = this.IsEnabledMessage;
        return (iHashCode * 31) + (platformParagraphStyle != null ? platformParagraphStyle.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof PlatformTextStyle)) {
            return false;
        }
        PlatformTextStyle platformTextStyle = (PlatformTextStyle) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, platformTextStyle.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, platformTextStyle.ColorUtilsCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlatformTextStyle(spanStyle=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", paragraphSyle=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final PlatformSpanStyle getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final PlatformParagraphStyle getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
