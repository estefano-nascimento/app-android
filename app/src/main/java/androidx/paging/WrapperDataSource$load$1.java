package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00070\u0006H\u0090@"}, d2 = {"", "Key", "ValueFrom", "ValueTo", "Landroidx/paging/DataSource$Params;", "params", "Lkotlin/coroutines/Continuation;", "Landroidx/paging/DataSource$BaseResult;", "continuation", "load"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "load$paging_common$suspendImpl", ColorUtilsCompanion = "WrapperDataSource.kt", FlutterError = "androidx.paging.WrapperDataSource", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {68}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class WrapperDataSource$load$1 extends ContinuationImpl {
    Object ColorUtils;
    int FlutterError;
    final /* synthetic */ WrapperDataSource IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return WrapperDataSource.ColorUtils(this.IsEnabledMessage, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WrapperDataSource$load$1(WrapperDataSource wrapperDataSource, Continuation continuation) {
        super(continuation);
        this.IsEnabledMessage = wrapperDataSource;
    }
}
