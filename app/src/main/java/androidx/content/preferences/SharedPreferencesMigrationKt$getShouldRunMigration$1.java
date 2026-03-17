package androidx.content.preferences;

import androidx.content.preferences.core.Preferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Landroidx/datastore/preferences/core/Preferences;", "prefs", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SharedPreferencesMigration.kt", FlutterError = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class SharedPreferencesMigrationKt$getShouldRunMigration$1 extends SuspendLambda implements Function2<Preferences, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessage;
    final /* synthetic */ Set<String> IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.IsEnabledMessage == 0) {
            ResultKt.throwOnFailure(obj);
            Set<Preferences.Key<?>> setKeySet = ((Preferences) this.ColorUtilsCompanion).IsEnabledMessageCompanion().keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((Preferences.Key) it.next()).getFlutterError());
            }
            ArrayList arrayList2 = arrayList;
            boolean z = true;
            if (this.IsEnabledMessageCompanion != SharedPreferencesMigrationKt.FlutterError()) {
                Set<String> set = this.IsEnabledMessageCompanion;
                if ((set instanceof Collection) && set.isEmpty()) {
                    z = false;
                } else {
                    Iterator<T> it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (Boxing.boxBoolean(!arrayList2.contains((String) it2.next())).booleanValue()) {
                            break;
                        }
                    }
                    z = false;
                }
            }
            return Boxing.boxBoolean(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Preferences preferences, Continuation<? super Boolean> continuation) {
        return ((SharedPreferencesMigrationKt$getShouldRunMigration$1) create(preferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SharedPreferencesMigrationKt$getShouldRunMigration$1 sharedPreferencesMigrationKt$getShouldRunMigration$1 = new SharedPreferencesMigrationKt$getShouldRunMigration$1(this.IsEnabledMessageCompanion, continuation);
        sharedPreferencesMigrationKt$getShouldRunMigration$1.ColorUtilsCompanion = obj;
        return sharedPreferencesMigrationKt$getShouldRunMigration$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SharedPreferencesMigrationKt$getShouldRunMigration$1(Set<String> set, Continuation<? super SharedPreferencesMigrationKt$getShouldRunMigration$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = set;
    }
}
