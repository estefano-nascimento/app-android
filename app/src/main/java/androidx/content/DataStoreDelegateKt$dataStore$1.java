package androidx.content;

import android.content.Context;
import androidx.content.core.DataMigration;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroid/content/Context;", "p0", "", "Landroidx/datastore/core/DataMigration;", "ColorUtils", "(Landroid/content/Context;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
final class DataStoreDelegateKt$dataStore$1<T> extends Lambda implements Function1<Context, List<? extends DataMigration<T>>> {
    public static final DataStoreDelegateKt$dataStore$1 ColorUtilsCompanion = new DataStoreDelegateKt$dataStore$1();

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final List<DataMigration<T>> invoke(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        return CollectionsKt.emptyList();
    }

    DataStoreDelegateKt$dataStore$1() {
        super(1);
    }
}
