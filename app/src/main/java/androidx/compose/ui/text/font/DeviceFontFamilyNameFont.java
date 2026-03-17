package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\r8\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0013\u001a\u00020\u00118\u0017X\u0097\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0010\u0010\tR\u001a\u0010\u000e\u001a\u00020\u00148\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/font/DeviceFontFamilyNameFont;", "Landroidx/compose/ui/text/font/AndroidFont;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/font/DeviceFontFamilyName;", "FlutterError", "Ljava/lang/String;", "ColorUtils", "Landroidx/compose/ui/text/font/FontStyle;", "I", "IsEnabledMessage", "Landroidx/compose/ui/text/font/FontWeight;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/font/FontWeight;", "()Landroidx/compose/ui/text/font/FontWeight;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DeviceFontFamilyNameFont extends AndroidFont {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FontWeight FlutterError;

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof DeviceFontFamilyNameFont)) {
            return false;
        }
        DeviceFontFamilyNameFont deviceFontFamilyNameFont = (DeviceFontFamilyNameFont) p0;
        return DeviceFontFamilyName.ColorUtils(this.ColorUtils, deviceFontFamilyNameFont.ColorUtils) && Intrinsics.areEqual(getFlutterError(), deviceFontFamilyNameFont.getFlutterError()) && FontStyle.IsEnabledMessageCompanion(getIsEnabledMessage(), deviceFontFamilyNameFont.getIsEnabledMessage()) && Intrinsics.areEqual(getIsEnabledMessageCompanion(), deviceFontFamilyNameFont.getIsEnabledMessageCompanion());
    }

    public final int hashCode() {
        int iIsEnabledMessageCompanion = DeviceFontFamilyName.IsEnabledMessageCompanion(this.ColorUtils);
        return (((((iIsEnabledMessageCompanion * 31) + getFlutterError().hashCode()) * 31) + FontStyle.FlutterError(getIsEnabledMessage())) * 31) + getIsEnabledMessageCompanion().hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Font(familyName=\"");
        sb.append((Object) DeviceFontFamilyName.IsEnabledMessage(this.ColorUtils));
        sb.append("\", weight=");
        sb.append(getFlutterError());
        sb.append(", style=");
        sb.append((Object) FontStyle.IsEnabledMessage(getIsEnabledMessage()));
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final FontWeight getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
