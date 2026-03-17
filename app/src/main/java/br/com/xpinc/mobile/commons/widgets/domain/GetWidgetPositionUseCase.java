package br.com.xpinc.mobile.commons.widgets.domain;

import br.com.xpinc.mobile.commons.widgets.data.WidgetsCache;
import br.com.xpinc.mobile.commons.widgets.presentation.builder.WidgetContent;
import io.reactivex.MaybeEmitter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/GetWidgetPositionUseCase;", "", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/widgets/data/WidgetsCache;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetWidgetPositionUseCase {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final WidgetsCache FlutterError;

    @Inject
    public GetWidgetPositionUseCase(WidgetsCache widgetsCache) {
        Intrinsics.checkNotNullParameter(widgetsCache, "");
        this.FlutterError = widgetsCache;
    }

    private static final void FlutterError(GetWidgetPositionUseCase getWidgetPositionUseCase, String str, MaybeEmitter maybeEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(getWidgetPositionUseCase, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(maybeEmitter, "");
        WidgetContent widgetContentFlutterError = getWidgetPositionUseCase.FlutterError.FlutterError(str);
        if (widgetContentFlutterError == null) {
            maybeEmitter.onComplete();
            return;
        }
        maybeEmitter.onSuccess(Integer.valueOf(widgetContentFlutterError.getPosition()));
        int i4 = FlutterError + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(GetWidgetPositionUseCase getWidgetPositionUseCase, String str, MaybeEmitter maybeEmitter) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(getWidgetPositionUseCase, str, maybeEmitter);
        if (i3 == 0) {
            int i4 = 67 / 0;
        }
        int i5 = FlutterError + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 45 / 0;
        }
    }
}
