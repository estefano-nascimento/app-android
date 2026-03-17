package androidx.content.preferences;

import android.content.Context;
import androidx.content.core.DataMigration;
import androidx.content.preferences.core.Preferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class PreferenceDataStoreDelegateKt {
    public static /* synthetic */ ReadOnlyProperty ColorUtils(String str) {
        PreferenceDataStoreDelegateKt$preferencesDataStore$1 preferenceDataStoreDelegateKt$preferencesDataStore$1 = new Function1<Context, List<? extends DataMigration<Preferences>>>() { // from class: androidx.datastore.preferences.PreferenceDataStoreDelegateKt$preferencesDataStore$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final List<DataMigration<Preferences>> invoke(Context context) {
                Intrinsics.checkNotNullParameter(context, "");
                return CollectionsKt.emptyList();
            }
        };
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        CoroutineScope coroutineScopeIsEnabledMessage = CoroutineScopeKt.IsEnabledMessage(Dispatchers.IsEnabledMessageCompanion().plus(SupervisorKt.IsEnabledMessage()));
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(preferenceDataStoreDelegateKt$preferencesDataStore$1, "");
        Intrinsics.checkNotNullParameter(coroutineScopeIsEnabledMessage, "");
        return new PreferenceDataStoreSingletonDelegate(str, null, preferenceDataStoreDelegateKt$preferencesDataStore$1, coroutineScopeIsEnabledMessage);
    }
}
