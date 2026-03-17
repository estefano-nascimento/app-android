package androidx.content.core;

import androidx.content.core.DataMigrationInitializer;
import androidx.content.core.handlers.NoOpCorruptionHandler;
import androidx.content.core.handlers.ReplaceFileCorruptionHandler;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/datastore/core/DataStoreFactory;", "", "<init>", "()V", "T", "Landroidx/datastore/core/Serializer;", "p0", "Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;", "p1", "", "Landroidx/datastore/core/DataMigration;", "p2", "Lkotlinx/coroutines/CoroutineScope;", "p3", "Lkotlin/Function0;", "Ljava/io/File;", "p4", "Landroidx/datastore/core/DataStore;", "ColorUtilsCompanion", "(Landroidx/datastore/core/Serializer;Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;Ljava/util/List;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;)Landroidx/datastore/core/DataStore;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DataStoreFactory {
    public static final DataStoreFactory INSTANCE = new DataStoreFactory();

    private DataStoreFactory() {
    }

    public static <T> DataStore<T> ColorUtilsCompanion(Serializer<T> p0, ReplaceFileCorruptionHandler<T> p1, List<? extends DataMigration<T>> p2, CoroutineScope p3, Function0<? extends File> p4) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p4, "");
        if (p1 == null) {
            p1 = (ReplaceFileCorruptionHandler<T>) new NoOpCorruptionHandler();
        }
        ReplaceFileCorruptionHandler<T> replaceFileCorruptionHandler = p1;
        DataMigrationInitializer.Companion companion = DataMigrationInitializer.INSTANCE;
        return new SingleProcessDataStore(p4, p0, CollectionsKt.listOf(DataMigrationInitializer.Companion.IsEnabledMessage(p2)), replaceFileCorruptionHandler, p3);
    }
}
