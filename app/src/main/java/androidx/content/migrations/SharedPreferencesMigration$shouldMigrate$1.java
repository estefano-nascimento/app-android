package androidx.content.migrations;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(ColorUtils = "shouldMigrate", ColorUtilsCompanion = "SharedPreferencesMigration.kt", FlutterError = "androidx.datastore.migrations.SharedPreferencesMigration", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {147}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class SharedPreferencesMigration$shouldMigrate$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    Object ColorUtilsCompanion;
    int IsEnabledMessage;
    final /* synthetic */ SharedPreferencesMigration<T> IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.ColorUtils(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedPreferencesMigration$shouldMigrate$1(SharedPreferencesMigration<T> sharedPreferencesMigration, Continuation<? super SharedPreferencesMigration$shouldMigrate$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = sharedPreferencesMigration;
    }
}
