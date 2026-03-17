package androidx.paging;

import androidx.paging.AccessorState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [Value, Key] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Landroidx/paging/AccessorState$PendingRequest;", "p0", "", "IsEnabledMessage", "(Landroidx/paging/AccessorState$PendingRequest;)Z"}, k = 3, mv = {1, 4, 2})
final class AccessorState$clearPendingRequest$1<Key, Value> extends Lambda implements Function1<AccessorState.PendingRequest<Key, Value>, Boolean> {
    final /* synthetic */ LoadType $ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(Object obj) {
        return Boolean.valueOf(IsEnabledMessage((AccessorState.PendingRequest) obj));
    }

    public final boolean IsEnabledMessage(AccessorState.PendingRequest<Key, Value> pendingRequest) {
        Intrinsics.checkNotNullParameter(pendingRequest, "");
        return pendingRequest.getIsEnabledMessage() == this.$ColorUtilsCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AccessorState$clearPendingRequest$1(LoadType loadType) {
        super(1);
        this.$ColorUtilsCompanion = loadType;
    }
}
