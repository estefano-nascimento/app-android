package androidx.paging;

import androidx.paging.DataSource;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005H\u0080@"}, d2 = {"", "Key", "Value", "Landroidx/paging/DataSource$Params;", "params", "Lkotlin/coroutines/Continuation;", "Landroidx/paging/DataSource$BaseResult;", "continuation", "load"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "load$paging_common", ColorUtilsCompanion = "PageKeyedDataSource.kt", FlutterError = "androidx.paging.PageKeyedDataSource", IsEnabledMessage = {}, IsEnabledMessageCompanion = {190, 196, 197}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PageKeyedDataSource$load$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    final /* synthetic */ PageKeyedDataSource ColorUtilsCompanion;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion((DataSource.Params) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PageKeyedDataSource$load$1(PageKeyedDataSource pageKeyedDataSource, Continuation continuation) {
        super(continuation);
        this.ColorUtilsCompanion = pageKeyedDataSource;
    }
}
