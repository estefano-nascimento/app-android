package kotlinx.coroutines.channels;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "E", "Lkotlinx/coroutines/channels/ChannelSegment;", "p0", "", "p1", "", "p2", "", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/channels/ChannelSegment;IJ)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class BufferedChannel$receiveImpl$1 extends Lambda implements Function3 {
    public static final BufferedChannel$receiveImpl$1 ColorUtilsCompanion = new BufferedChannel$receiveImpl$1();

    public final Void IsEnabledMessageCompanion(ChannelSegment<E> channelSegment, int i, long j) {
        throw new IllegalStateException("unexpected".toString());
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return IsEnabledMessageCompanion((ChannelSegment) obj, ((Number) obj2).intValue(), ((Number) obj3).longValue());
    }

    public BufferedChannel$receiveImpl$1() {
        super(3);
    }
}
