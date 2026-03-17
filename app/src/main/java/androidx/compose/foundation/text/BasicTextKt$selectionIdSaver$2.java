package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "p0", "IsEnabledMessage", "(J)Ljava/lang/Long;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class BasicTextKt$selectionIdSaver$2 extends Lambda implements Function1<Long, Long> {
    public static final BasicTextKt$selectionIdSaver$2 IsEnabledMessage = new BasicTextKt$selectionIdSaver$2();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Long invoke(Long l) {
        return IsEnabledMessage(l.longValue());
    }

    public final Long IsEnabledMessage(long j) {
        return Long.valueOf(j);
    }

    BasicTextKt$selectionIdSaver$2() {
        super(1);
    }
}
