package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/ClearWidgetCacheUseCase;", "", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;)V", "", "", "ColorUtils", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClearWidgetCacheUseCase {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final WidgetsCache FlutterError;

    @Inject
    public ClearWidgetCacheUseCase(WidgetsCache widgetsCache) {
        Intrinsics.checkNotNullParameter(widgetsCache, "");
        this.FlutterError = widgetsCache;
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.ColorUtilsCompanion(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.ColorUtilsCompanion(p0);
            throw null;
        }
    }
}
