package androidx.paging.multicast;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 4, 2})
public final class ChannelManagerKt {
    public static final /* synthetic */ Buffer ColorUtils(int i) {
        if (i > 0) {
            return new BufferImpl(i);
        }
        return new NoBuffer();
    }
}
