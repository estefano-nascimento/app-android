package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/geometry/Offset;", "p0", "", "ColorUtils", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class TransformableKt$transformable$1 extends Lambda implements Function1<Offset, Boolean> {
    public static final TransformableKt$transformable$1 IsEnabledMessage = new TransformableKt$transformable$1();

    public final Boolean ColorUtils(long j) {
        return Boolean.TRUE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(Offset offset) {
        return ColorUtils(offset.ColorUtils);
    }

    TransformableKt$transformable$1() {
        super(1);
    }
}
