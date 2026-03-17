package br.com.xpinc.riskgenius.simulate.domain;

import br.com.xpinc.riskgenius.simulate.domain.model.RequestSimulate;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/SimulateDispatcher;", "", "<init>", "()V", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "FlutterError", "Lio/reactivex/subjects/PublishSubject;", "ColorUtils", "()Lio/reactivex/subjects/PublishSubject;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimulateDispatcher {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final PublishSubject<RequestSimulate> IsEnabledMessageCompanion;
    public static final SimulateDispatcher INSTANCE = new SimulateDispatcher();
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;

    private SimulateDispatcher() {
    }

    static {
        PublishSubject<RequestSimulate> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        IsEnabledMessageCompanion = publishSubjectIsEnabledMessage;
        int i = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static PublishSubject<RequestSimulate> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<RequestSimulate> publishSubject = IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return publishSubject;
    }
}
