package androidx.compose.ui.text.font;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\r\u0010\b"}, d2 = {"Landroidx/compose/ui/text/font/GenericFontFamily;", "Landroidx/compose/ui/text/font/SystemFontFamily;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "FlutterError", "ColorUtilsCompanion", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GenericFontFamily extends SystemFontFamily {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public GenericFontFamily(String str, String str2) {
        super(null);
        this.ColorUtils = str;
        this.FlutterError = str2;
    }

    /* JADX INFO: renamed from: toString, reason: from getter */
    public final String getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final String getColorUtils() {
        return this.ColorUtils;
    }
}
