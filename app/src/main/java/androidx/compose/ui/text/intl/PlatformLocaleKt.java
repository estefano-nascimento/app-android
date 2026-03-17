package androidx.compose.ui.text.intl;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001a\u0010\u0003\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/intl/PlatformLocaleDelegate;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/intl/PlatformLocaleDelegate;", "ColorUtilsCompanion", "()Landroidx/compose/ui/text/intl/PlatformLocaleDelegate;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PlatformLocaleKt {
    private static final PlatformLocaleDelegate IsEnabledMessageCompanion = AndroidPlatformLocale_androidKt.ColorUtilsCompanion();

    public static final PlatformLocaleDelegate ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }
}
