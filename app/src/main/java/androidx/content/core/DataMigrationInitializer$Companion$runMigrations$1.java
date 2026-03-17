package androidx.content.core;

import androidx.content.core.DataMigrationInitializer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(ColorUtils = "runMigrations", ColorUtilsCompanion = "DataMigrationInitializer.kt", FlutterError = "androidx.datastore.core.DataMigrationInitializer$Companion", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {42, 57}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"cleanUps", "cleanUpFailure"})
final class DataMigrationInitializer$Companion$runMigrations$1<T> extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ DataMigrationInitializer.Companion FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.IsEnabledMessageCompanion(null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataMigrationInitializer$Companion$runMigrations$1(DataMigrationInitializer.Companion companion, Continuation<? super DataMigrationInitializer$Companion$runMigrations$1> continuation) {
        super(continuation);
        this.FlutterError = companion;
    }
}
