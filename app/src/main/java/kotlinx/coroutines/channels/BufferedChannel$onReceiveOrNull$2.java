package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class BufferedChannel$onReceiveOrNull$2 extends FunctionReferenceImpl implements Function3<BufferedChannel<?>, Object, Object, Object> {
    public static final BufferedChannel$onReceiveOrNull$2 IsEnabledMessage = new BufferedChannel$onReceiveOrNull$2();

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final Object invoke(BufferedChannel<?> bufferedChannel, Object obj, Object obj2) {
        return BufferedChannel.IsEnabledMessage(bufferedChannel, obj, obj2);
    }

    BufferedChannel$onReceiveOrNull$2() {
        super(3, BufferedChannel.class, "processResultSelectReceiveOrNull", "processResultSelectReceiveOrNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
