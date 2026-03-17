package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "p0", "ColorUtils", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class EnterExitTransitionKt$slideOutVertically$1 extends Lambda implements Function1<Integer, Integer> {
    public static final EnterExitTransitionKt$slideOutVertically$1 ColorUtilsCompanion = new EnterExitTransitionKt$slideOutVertically$1();

    public final Integer ColorUtils(int i) {
        return Integer.valueOf((-i) / 2);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Integer invoke(Integer num) {
        return ColorUtils(num.intValue());
    }

    EnterExitTransitionKt$slideOutVertically$1() {
        super(1);
    }
}
