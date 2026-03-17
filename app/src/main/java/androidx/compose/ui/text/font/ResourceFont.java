package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.FontVariation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0011\u001a\u00020\r8WX\u0096\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0012\u0010\tR\u001d\u0010\u0010\u001a\u00020\u00138\u0017X\u0097\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0011\u0010\tR\u001a\u0010\u0016\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0012\u001a\u00020\u00188\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u000e\u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/font/ResourceFont;", "Landroidx/compose/ui/text/font/Font;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/font/FontLoadingStrategy;", "FlutterError", "I", "IsEnabledMessageCompanion", "ColorUtils", "ColorUtilsCompanion", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "IsEnabledMessage", "()Landroidx/compose/ui/text/font/FontVariation$Settings;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontWeight;", "()Landroidx/compose/ui/text/font/FontWeight;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResourceFont implements Font {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FontVariation.Settings IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FontWeight ColorUtilsCompanion;
    private final int IsEnabledMessageCompanion;

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ResourceFont)) {
            return false;
        }
        ResourceFont resourceFont = (ResourceFont) p0;
        return this.FlutterError == resourceFont.FlutterError && Intrinsics.areEqual(getColorUtilsCompanion(), resourceFont.getColorUtilsCompanion()) && FontStyle.IsEnabledMessageCompanion(getIsEnabledMessageCompanion(), resourceFont.getIsEnabledMessageCompanion()) && Intrinsics.areEqual(this.IsEnabledMessage, resourceFont.IsEnabledMessage) && FontLoadingStrategy.ColorUtilsCompanion(getColorUtils(), resourceFont.getColorUtils());
    }

    public final int hashCode() {
        int i = this.FlutterError;
        int iHashCode = getColorUtilsCompanion().hashCode();
        int iFlutterError = FontStyle.FlutterError(getIsEnabledMessageCompanion());
        return (((((((i * 31) + iHashCode) * 31) + iFlutterError) * 31) + FontLoadingStrategy.ColorUtilsCompanion(getColorUtils())) * 31) + this.IsEnabledMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResourceFont(resId=");
        sb.append(this.FlutterError);
        sb.append(", weight=");
        sb.append(getColorUtilsCompanion());
        sb.append(", style=");
        sb.append((Object) FontStyle.IsEnabledMessage(getIsEnabledMessageCompanion()));
        sb.append(", loadingStrategy=");
        sb.append((Object) FontLoadingStrategy.FlutterError(getColorUtils()));
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final FontWeight getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final FontVariation.Settings getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }
}
