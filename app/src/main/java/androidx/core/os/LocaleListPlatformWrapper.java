package androidx.core.os;

import android.os.LocaleList;
import androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class LocaleListPlatformWrapper implements LocaleListInterface {
    private final LocaleList FlutterError;

    LocaleListPlatformWrapper(Object obj) {
        this.FlutterError = HalfKt$$ExternalSyntheticApiModelOutline0.iZ_(obj);
    }

    @Override // androidx.core.os.LocaleListInterface
    public final Locale IsEnabledMessage(int i) {
        return this.FlutterError.get(i);
    }

    @Override // androidx.core.os.LocaleListInterface
    public final boolean IsEnabledMessage() {
        return this.FlutterError.isEmpty();
    }

    @Override // androidx.core.os.LocaleListInterface
    public final int ColorUtilsCompanion() {
        return this.FlutterError.size();
    }

    public final boolean equals(Object obj) {
        return this.FlutterError.equals(((LocaleListInterface) obj).FlutterError());
    }

    public final int hashCode() {
        return this.FlutterError.hashCode();
    }

    public final String toString() {
        return this.FlutterError.toString();
    }

    @Override // androidx.core.os.LocaleListInterface
    public final String ColorUtils() {
        return this.FlutterError.toLanguageTags();
    }

    @Override // androidx.core.os.LocaleListInterface
    public final Object FlutterError() {
        return this.FlutterError;
    }
}
