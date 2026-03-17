package androidx.paging;

import androidx.paging.DataSource;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: Add missing generic type declarations: [Value, Key] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0001*\u00020\u0000\"\b\b\u0003\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "Landroidx/paging/PagingSource;", "ColorUtilsCompanion", "()Landroidx/paging/PagingSource;"}, k = 3, mv = {1, 4, 2})
final class DataSource$Factory$asPagingSourceFactory$1<Key, Value> extends Lambda implements Function0<PagingSource<Key, Value>> {
    final /* synthetic */ CoroutineDispatcher $IsEnabledMessageCompanion;
    final /* synthetic */ DataSource.Factory ColorUtils;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final PagingSource<Key, Value> invoke() {
        return new LegacyPagingSource(this.$IsEnabledMessageCompanion, this.ColorUtils.IsEnabledMessageCompanion());
    }
}
