package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetContent;
import br.com.xpinc.mobile.commons.widgets.presentation.model.WidgetBounds;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/GetWidgetBoundsUseCase;", "", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;)V", "", "Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/widgets/presentation/model/WidgetBounds;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetWidgetBoundsUseCase {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final WidgetsCache FlutterError;

    @Inject
    public GetWidgetBoundsUseCase(WidgetsCache widgetsCache) {
        Intrinsics.checkNotNullParameter(widgetsCache, "");
        this.FlutterError = widgetsCache;
    }

    public final WidgetBounds ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WidgetContent widgetContentFlutterError = this.FlutterError.FlutterError(p0);
        if (widgetContentFlutterError == null) {
            int i4 = IsEnabledMessageCompanion + 21;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }
        WidgetBounds boundaries = widgetContentFlutterError.getBoundaries();
        int i6 = ColorUtils + 91;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return boundaries;
    }
}
