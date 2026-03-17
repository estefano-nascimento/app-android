package androidx.compose.ui.text;

import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.AndroidStringDelegate_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\u0003\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0004\"\u0014\u0010\t\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b"}, d2 = {"", "Landroidx/compose/ui/text/intl/LocaleList;", "p0", "IsEnabledMessage", "(Ljava/lang/String;Landroidx/compose/ui/text/intl/LocaleList;)Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/intl/Locale;", "(Ljava/lang/String;Landroidx/compose/ui/text/intl/Locale;)Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/PlatformStringDelegate;", "Landroidx/compose/ui/text/PlatformStringDelegate;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StringKt {
    private static final PlatformStringDelegate FlutterError = AndroidStringDelegate_androidKt.ColorUtils();

    public static final String IsEnabledMessage(String str, Locale locale) {
        return FlutterError.IsEnabledMessageCompanion(str, locale.getIsEnabledMessageCompanion());
    }

    public static final String ColorUtilsCompanion(String str, LocaleList localeList) {
        Locale localeIsEnabledMessageCompanion;
        if (localeList.isEmpty()) {
            Locale.Companion companion = Locale.INSTANCE;
            localeIsEnabledMessageCompanion = Locale.Companion.IsEnabledMessageCompanion();
        } else {
            localeIsEnabledMessageCompanion = localeList.IsEnabledMessage.get(0);
        }
        return FlutterError.IsEnabledMessageCompanion(str, localeIsEnabledMessageCompanion.getIsEnabledMessageCompanion());
    }

    public static final String IsEnabledMessageCompanion(String str, LocaleList localeList) {
        Locale localeIsEnabledMessageCompanion;
        if (localeList.isEmpty()) {
            Locale.Companion companion = Locale.INSTANCE;
            localeIsEnabledMessageCompanion = Locale.Companion.IsEnabledMessageCompanion();
        } else {
            localeIsEnabledMessageCompanion = localeList.IsEnabledMessage.get(0);
        }
        return FlutterError.ColorUtilsCompanion(str, localeIsEnabledMessageCompanion.getIsEnabledMessageCompanion());
    }

    public static final String IsEnabledMessage(String str, LocaleList localeList) {
        Locale localeIsEnabledMessageCompanion;
        if (localeList.isEmpty()) {
            Locale.Companion companion = Locale.INSTANCE;
            localeIsEnabledMessageCompanion = Locale.Companion.IsEnabledMessageCompanion();
        } else {
            localeIsEnabledMessageCompanion = localeList.IsEnabledMessage.get(0);
        }
        return FlutterError.IsEnabledMessage(str, localeIsEnabledMessageCompanion.getIsEnabledMessageCompanion());
    }

    public static final String FlutterError(String str, LocaleList localeList) {
        Locale localeIsEnabledMessageCompanion;
        if (localeList.isEmpty()) {
            Locale.Companion companion = Locale.INSTANCE;
            localeIsEnabledMessageCompanion = Locale.Companion.IsEnabledMessageCompanion();
        } else {
            localeIsEnabledMessageCompanion = localeList.IsEnabledMessage.get(0);
        }
        return FlutterError.FlutterError(str, localeIsEnabledMessageCompanion.getIsEnabledMessageCompanion());
    }
}
