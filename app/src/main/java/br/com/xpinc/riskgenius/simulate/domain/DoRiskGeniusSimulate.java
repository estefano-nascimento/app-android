package br.com.xpinc.riskgenius.simulate.domain;

import br.com.xpinc.riskgenius.simulate.domain.mapper.GenioSimulateMapperKt;
import br.com.xpinc.riskgenius.simulate.domain.model.RequestSimulate;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJD\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/DoRiskGeniusSimulate;", "", "Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "p0", "", "p1", "<init>", "(Lio/reactivex/subjects/PublishSubject;Ljava/lang/String;)V", "p2", "", "p3", "", "p4", "p5", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZZ)V", "IsEnabledMessageCompanion", "Lio/reactivex/subjects/PublishSubject;", "ColorUtils", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DoRiskGeniusSimulate {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PublishSubject<RequestSimulate> ColorUtils;

    public DoRiskGeniusSimulate(PublishSubject<RequestSimulate> publishSubject, String str) {
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = publishSubject;
        this.FlutterError = str;
    }

    public final void ColorUtilsCompanion(String p0, String p1, String p2, double p3, boolean p4, boolean p5) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.onNext(GenioSimulateMapperKt.FlutterError(p0, p1, p2, this.FlutterError, p3, p4, p5));
        int i4 = ColorUtils + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
