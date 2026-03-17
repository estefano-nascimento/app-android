package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"S", "", "p0", "IsEnabledMessage", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AnimatedContentTransitionScope$slideOutOfContainer$1 extends Lambda implements Function1<Integer, Integer> {
    public static final AnimatedContentTransitionScope$slideOutOfContainer$1 ColorUtils = new AnimatedContentTransitionScope$slideOutOfContainer$1();

    public final Integer IsEnabledMessage(int i) {
        return Integer.valueOf(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Integer invoke(Integer num) {
        return IsEnabledMessage(num.intValue());
    }

    AnimatedContentTransitionScope$slideOutOfContainer$1() {
        super(1);
    }
}
