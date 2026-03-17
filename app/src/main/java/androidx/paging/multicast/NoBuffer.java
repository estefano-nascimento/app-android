package androidx.paging.multicast;

import androidx.paging.multicast.Buffer;
import androidx.paging.multicast.ChannelManager;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\n8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/paging/multicast/NoBuffer;", "T", "Landroidx/paging/multicast/Buffer;", "<init>", "()V", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;)V", "", "IsEnabledMessage", "()Ljava/util/Collection;", "ColorUtilsCompanion"}, k = 1, mv = {1, 4, 2})
final class NoBuffer<T> implements Buffer<T> {
    @Override // androidx.paging.multicast.Buffer
    public final boolean IsEnabledMessageCompanion() {
        return Buffer.DefaultImpls.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.paging.multicast.Buffer
    public final Collection<ChannelManager.Message.Dispatch.Value<T>> IsEnabledMessage() {
        List listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "");
        return listEmptyList;
    }

    @Override // androidx.paging.multicast.Buffer
    public final void IsEnabledMessageCompanion(ChannelManager.Message.Dispatch.Value<T> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
