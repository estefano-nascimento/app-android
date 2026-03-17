package androidx.content;

import android.content.Context;
import androidx.content.core.DataMigration;
import androidx.content.core.DataStore;
import androidx.content.core.DataStoreFactory;
import androidx.content.core.Serializer;
import androidx.content.core.handlers.ReplaceFileCorruptionHandler;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0002J*\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0005\u001a\u00020\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R,\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Landroidx/datastore/DataStoreSingletonDelegate;", "T", "Lkotlin/properties/ReadOnlyProperty;", "Landroid/content/Context;", "Landroidx/datastore/core/DataStore;", "p0", "Lkotlin/reflect/KProperty;", "p1", "IsEnabledMessageCompanion", "(Landroid/content/Context;Lkotlin/reflect/KProperty;)Landroidx/datastore/core/DataStore;", "IsEnabledMessage", "Landroidx/datastore/core/DataStore;", "ColorUtilsCompanion", "Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;", "Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;", "FlutterError", "", "Ljava/lang/String;", "", "ColorUtils", "Ljava/lang/Object;", "Lkotlin/Function1;", "", "Landroidx/datastore/core/DataMigration;", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/CoroutineScope;", "WakelockPlusApi", "Lkotlinx/coroutines/CoroutineScope;", "WakelockPlusApiCompanion", "Landroidx/datastore/core/Serializer;", "Messages_gKt", "Landroidx/datastore/core/Serializer;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DataStoreSingletonDelegate<T> implements ReadOnlyProperty<Context, DataStore<T>> {
    private final Object ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ReplaceFileCorruptionHandler<T> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<Context, List<DataMigration<T>>> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private volatile DataStore<T> ColorUtilsCompanion;
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Serializer<T> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final CoroutineScope WakelockPlusApiCompanion;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public DataStore<T> getValue(Context p0, KProperty<?> p1) {
        DataStore<T> dataStore;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        DataStore<T> dataStore2 = this.ColorUtilsCompanion;
        if (dataStore2 != null) {
            return dataStore2;
        }
        synchronized (this.ColorUtils) {
            if (this.ColorUtilsCompanion == null) {
                final Context applicationContext = p0.getApplicationContext();
                Serializer<T> serializer = this.WakelockPlusApi;
                ReplaceFileCorruptionHandler<T> replaceFileCorruptionHandler = this.FlutterError;
                Function1<Context, List<DataMigration<T>>> function1 = this.IsEnabledMessage;
                Intrinsics.checkNotNullExpressionValue(applicationContext, "");
                List<DataMigration<T>> listInvoke = function1.invoke(applicationContext);
                CoroutineScope coroutineScope = this.WakelockPlusApiCompanion;
                DataStoreFactory dataStoreFactory = DataStoreFactory.INSTANCE;
                this.ColorUtilsCompanion = DataStoreFactory.ColorUtilsCompanion(serializer, replaceFileCorruptionHandler, listInvoke, coroutineScope, new Function0<File>() { // from class: androidx.datastore.DataStoreSingletonDelegate$getValue$1$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                    public final File invoke() {
                        Context context = applicationContext;
                        Intrinsics.checkNotNullExpressionValue(context, "");
                        return Context.FlutterError(context, ((DataStoreSingletonDelegate) this).IsEnabledMessageCompanion);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
            }
            dataStore = this.ColorUtilsCompanion;
            Intrinsics.checkNotNull(dataStore);
        }
        return dataStore;
    }
}
