package androidx.content.preferences.core;

import androidx.content.preferences.core.Preferences;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a)\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0005\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/datastore/preferences/core/Preferences;", "FlutterError", "()Landroidx/datastore/preferences/core/Preferences;", "", "Landroidx/datastore/preferences/core/Preferences$Pair;", "p0", "Landroidx/datastore/preferences/core/MutablePreferences;", "ColorUtilsCompanion", "([Landroidx/datastore/preferences/core/Preferences$Pair;)Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class PreferencesFactory {
    public static final Preferences FlutterError() {
        return new MutablePreferences(null, true, 1, null);
    }

    public static final MutablePreferences ColorUtilsCompanion(Preferences.Pair<?>... pairArr) {
        Intrinsics.checkNotNullParameter(pairArr, "");
        MutablePreferences mutablePreferences = new MutablePreferences(null, false, 1, null);
        Preferences.Pair[] pairArr2 = (Preferences.Pair[]) Arrays.copyOf(pairArr, pairArr.length);
        Intrinsics.checkNotNullParameter(pairArr2, "");
        if (!mutablePreferences.IsEnabledMessageCompanion.get()) {
            for (Preferences.Pair pair : pairArr2) {
                mutablePreferences.IsEnabledMessage(pair.FlutterError(), pair.ColorUtilsCompanion());
            }
            return mutablePreferences;
        }
        throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
    }
}
