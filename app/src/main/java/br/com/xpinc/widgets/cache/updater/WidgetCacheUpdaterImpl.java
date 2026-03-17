package br.com.xpinc.widgets.cache.updater;

import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001e\u0010\u0007\u001a\f\u0012\b\u0012\u0006*\u00020\u00060\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/widgets/cache/updater/WidgetCacheUpdaterImpl;", "Lbr/com/xpinc/widgets/cache/updater/WidgetCacheUpdater;", "<init>", "()V", "", "Lbr/com/xpinc/widgets/cache/updater/WidgetCache;", "", "ColorUtils", "Ljava/util/Map;", "ColorUtilsCompanion", "Lio/reactivex/subjects/BehaviorSubject;", "FlutterError", "Lio/reactivex/subjects/BehaviorSubject;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetCacheUpdaterImpl implements WidgetCacheUpdater {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Map<WidgetCache, Boolean> ColorUtilsCompanion = new LinkedHashMap();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final BehaviorSubject<Boolean> ColorUtils;

    @Inject
    public WidgetCacheUpdaterImpl() {
        BehaviorSubject<Boolean> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        this.ColorUtils = behaviorSubjectFlutterError;
    }
}
