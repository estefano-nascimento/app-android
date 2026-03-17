package androidx.compose.ui.text.platform.extensions;

import androidx.compose.ui.text.intl.AndroidLocale;
import androidx.compose.ui.text.intl.PlatformLocale;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/text/intl/Locale;", "Ljava/util/Locale;", "IsEnabledMessage", "(Landroidx/compose/ui/text/intl/Locale;)Ljava/util/Locale;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LocaleExtensions_androidKt {
    public static final Locale IsEnabledMessage(androidx.compose.ui.text.intl.Locale locale) {
        PlatformLocale isEnabledMessageCompanion = locale.getIsEnabledMessageCompanion();
        Intrinsics.checkNotNull(isEnabledMessageCompanion, "");
        return ((AndroidLocale) isEnabledMessageCompanion).getColorUtils();
    }
}
