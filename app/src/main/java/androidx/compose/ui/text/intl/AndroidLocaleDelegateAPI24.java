package androidx.compose.ui.text.intl;

import androidx.compose.ui.text.platform.Synchronization_jvmKt;
import androidx.compose.ui.text.platform.SynchronizedObject;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013"}, d2 = {"Landroidx/compose/ui/text/intl/AndroidLocaleDelegateAPI24;", "Landroidx/compose/ui/text/intl/PlatformLocaleDelegate;", "<init>", "()V", "", "p0", "Landroidx/compose/ui/text/intl/PlatformLocale;", "ColorUtilsCompanion", "(Ljava/lang/String;)Landroidx/compose/ui/text/intl/PlatformLocale;", "Landroidx/compose/ui/text/intl/LocaleList;", "IsEnabledMessage", "()Landroidx/compose/ui/text/intl/LocaleList;", "ColorUtils", "Landroidx/compose/ui/text/intl/LocaleList;", "FlutterError", "Landroid/os/LocaleList;", "Landroid/os/LocaleList;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "Landroidx/compose/ui/text/platform/SynchronizedObject;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidLocaleDelegateAPI24 implements PlatformLocaleDelegate {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private LocaleList FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private android.os.LocaleList IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SynchronizedObject ColorUtils = Synchronization_jvmKt.IsEnabledMessage();

    @Override // androidx.compose.ui.text.intl.PlatformLocaleDelegate
    public final LocaleList IsEnabledMessage() {
        android.os.LocaleList localeList = android.os.LocaleList.getDefault();
        synchronized (this.ColorUtils) {
            LocaleList localeList2 = this.FlutterError;
            if (localeList2 != null && localeList == this.IsEnabledMessageCompanion) {
                return localeList2;
            }
            int size = localeList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(new Locale(new AndroidLocale(localeList.get(i))));
            }
            LocaleList localeList3 = new LocaleList(arrayList);
            this.IsEnabledMessageCompanion = localeList;
            this.FlutterError = localeList3;
            return localeList3;
        }
    }

    @Override // androidx.compose.ui.text.intl.PlatformLocaleDelegate
    public final PlatformLocale ColorUtilsCompanion(String p0) {
        return new AndroidLocale(java.util.Locale.forLanguageTag(p0));
    }
}
