package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.PlatformStringDelegate;
import androidx.compose.ui.text.intl.AndroidLocale;
import androidx.compose.ui.text.intl.PlatformLocale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\t"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidStringDelegate;", "Landroidx/compose/ui/text/PlatformStringDelegate;", "<init>", "()V", "", "p0", "Landroidx/compose/ui/text/intl/PlatformLocale;", "p1", "IsEnabledMessage", "(Ljava/lang/String;Landroidx/compose/ui/text/intl/PlatformLocale;)Ljava/lang/String;", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidStringDelegate implements PlatformStringDelegate {
    @Override // androidx.compose.ui.text.PlatformStringDelegate
    public final String IsEnabledMessageCompanion(String p0, PlatformLocale p1) {
        Intrinsics.checkNotNull(p1, "");
        String upperCase = p0.toUpperCase(((AndroidLocale) p1).getColorUtils());
        Intrinsics.checkNotNullExpressionValue(upperCase, "");
        return upperCase;
    }

    @Override // androidx.compose.ui.text.PlatformStringDelegate
    public final String ColorUtilsCompanion(String p0, PlatformLocale p1) {
        Intrinsics.checkNotNull(p1, "");
        String lowerCase = p0.toLowerCase(((AndroidLocale) p1).getColorUtils());
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        return lowerCase;
    }

    @Override // androidx.compose.ui.text.PlatformStringDelegate
    public final String IsEnabledMessage(String p0, PlatformLocale p1) {
        String strValueOf;
        if (p0.length() <= 0) {
            return p0;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = p0.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Intrinsics.checkNotNull(p1, "");
            strValueOf = CharsKt.titlecase(cCharAt, ((AndroidLocale) p1).getColorUtils());
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        String strSubstring = p0.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        sb.append(strSubstring);
        return sb.toString();
    }

    @Override // androidx.compose.ui.text.PlatformStringDelegate
    public final String FlutterError(String p0, PlatformLocale p1) {
        if (p0.length() <= 0) {
            return p0;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = p0.charAt(0);
        Intrinsics.checkNotNull(p1, "");
        sb.append((Object) CharsKt.lowercase(cCharAt, ((AndroidLocale) p1).getColorUtils()));
        String strSubstring = p0.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        sb.append(strSubstring);
        return sb.toString();
    }
}
