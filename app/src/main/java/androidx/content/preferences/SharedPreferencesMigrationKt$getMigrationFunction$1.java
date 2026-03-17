package androidx.content.preferences;

import androidx.content.migrations.SharedPreferencesView;
import androidx.content.preferences.core.MutablePreferences;
import androidx.content.preferences.core.Preferences;
import androidx.content.preferences.core.PreferencesKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@"}, d2 = {"Landroidx/datastore/migrations/SharedPreferencesView;", "sharedPrefs", "Landroidx/datastore/preferences/core/Preferences;", "currentData", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SharedPreferencesMigration.kt", FlutterError = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SharedPreferencesMigrationKt$getMigrationFunction$1 extends SuspendLambda implements Function3<SharedPreferencesView, Preferences, Continuation<? super Preferences>, Object> {
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.FlutterError == 0) {
            ResultKt.throwOnFailure(obj);
            SharedPreferencesView sharedPreferencesView = (SharedPreferencesView) this.IsEnabledMessageCompanion;
            Preferences preferences = (Preferences) this.ColorUtilsCompanion;
            Set<Preferences.Key<?>> setKeySet = preferences.IsEnabledMessageCompanion().keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((Preferences.Key) it.next()).getFlutterError());
            }
            ArrayList arrayList2 = arrayList;
            Map<String, ?> all = sharedPreferencesView.IsEnabledMessageCompanion.getAll();
            Intrinsics.checkNotNullExpressionValue(all, "");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Set<String> set = sharedPreferencesView.FlutterError;
                if (set == null || set.contains(key)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key2 = entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Set) {
                    value = CollectionsKt.toSet((Iterable) value);
                }
                linkedHashMap2.put(key2, value);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                if (Boxing.boxBoolean(true ^ arrayList2.contains((String) entry3.getKey())).booleanValue()) {
                    linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                }
            }
            MutablePreferences mutablePreferences = new MutablePreferences(MapsKt.toMutableMap(preferences.IsEnabledMessageCompanion()), false);
            for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
                String str = (String) entry4.getKey();
                Object value2 = entry4.getValue();
                if (value2 instanceof Boolean) {
                    Preferences.Key<Boolean> keyColorUtils = PreferencesKeys.ColorUtils(str);
                    Intrinsics.checkNotNullParameter(keyColorUtils, "");
                    mutablePreferences.IsEnabledMessage(keyColorUtils, value2);
                } else if (value2 instanceof Float) {
                    Preferences.Key<Float> keyColorUtilsCompanion = PreferencesKeys.ColorUtilsCompanion(str);
                    Intrinsics.checkNotNullParameter(keyColorUtilsCompanion, "");
                    mutablePreferences.IsEnabledMessage(keyColorUtilsCompanion, value2);
                } else if (value2 instanceof Integer) {
                    Preferences.Key<Integer> keyIsEnabledMessageCompanion = PreferencesKeys.IsEnabledMessageCompanion(str);
                    Intrinsics.checkNotNullParameter(keyIsEnabledMessageCompanion, "");
                    mutablePreferences.IsEnabledMessage(keyIsEnabledMessageCompanion, value2);
                } else if (value2 instanceof Long) {
                    Preferences.Key<Long> keyIsEnabledMessage = PreferencesKeys.IsEnabledMessage(str);
                    Intrinsics.checkNotNullParameter(keyIsEnabledMessage, "");
                    mutablePreferences.IsEnabledMessage(keyIsEnabledMessage, value2);
                } else if (value2 instanceof String) {
                    Preferences.Key<String> keyMessages_gKt = PreferencesKeys.Messages_gKt(str);
                    Intrinsics.checkNotNullParameter(keyMessages_gKt, "");
                    mutablePreferences.IsEnabledMessage(keyMessages_gKt, value2);
                } else if (value2 instanceof Set) {
                    Preferences.Key<Set<String>> keyToggleMessageCompanion = PreferencesKeys.ToggleMessageCompanion(str);
                    if (value2 != null) {
                        Intrinsics.checkNotNullParameter(keyToggleMessageCompanion, "");
                        mutablePreferences.IsEnabledMessage(keyToggleMessageCompanion, (Set) value2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    }
                } else {
                    continue;
                }
            }
            return new MutablePreferences(MapsKt.toMutableMap(mutablePreferences.IsEnabledMessageCompanion()), true);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(SharedPreferencesView sharedPreferencesView, Preferences preferences, Continuation<? super Preferences> continuation) {
        SharedPreferencesMigrationKt$getMigrationFunction$1 sharedPreferencesMigrationKt$getMigrationFunction$1 = new SharedPreferencesMigrationKt$getMigrationFunction$1(continuation);
        sharedPreferencesMigrationKt$getMigrationFunction$1.IsEnabledMessageCompanion = sharedPreferencesView;
        sharedPreferencesMigrationKt$getMigrationFunction$1.ColorUtilsCompanion = preferences;
        return sharedPreferencesMigrationKt$getMigrationFunction$1.invokeSuspend(Unit.INSTANCE);
    }

    private SharedPreferencesMigrationKt$getMigrationFunction$1(Continuation<? super SharedPreferencesMigrationKt$getMigrationFunction$1> continuation) {
        super(3, continuation);
    }
}
