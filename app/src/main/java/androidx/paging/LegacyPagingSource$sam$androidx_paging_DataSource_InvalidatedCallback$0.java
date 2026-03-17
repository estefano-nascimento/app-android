package androidx.paging;

import androidx.paging.DataSource;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
final class LegacyPagingSource$sam$androidx_paging_DataSource_InvalidatedCallback$0 implements DataSource.InvalidatedCallback, FunctionAdapter {
    private final /* synthetic */ Function0 IsEnabledMessageCompanion;

    @Override // androidx.paging.DataSource.InvalidatedCallback
    public final /* synthetic */ void IsEnabledMessage() {
        Intrinsics.checkNotNullExpressionValue(this.IsEnabledMessageCompanion.invoke(), "");
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof DataSource.InvalidatedCallback) && (obj instanceof FunctionAdapter) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((FunctionAdapter) obj).getFunctionDelegate());
    }

    LegacyPagingSource$sam$androidx_paging_DataSource_InvalidatedCallback$0(Function0 function0) {
        this.IsEnabledMessageCompanion = function0;
    }
}
