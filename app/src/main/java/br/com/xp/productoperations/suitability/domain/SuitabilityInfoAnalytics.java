package br.com.xp.productoperations.suitability.domain;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/suitability/domain/SuitabilityInfoAnalytics;", "Lbr/com/xp/productoperations/suitability/domain/ISuitabilityInfoAnalytics;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "", "IsEnabledMessage", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuitabilityInfoAnalytics implements ISuitabilityInfoAnalytics {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final IReporter ColorUtilsCompanion;

    @Inject
    public SuitabilityInfoAnalytics(IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = iReporter;
    }

    @Override // br.com.xp.productoperations.suitability.domain.ISuitabilityInfoAnalytics
    public final void IsEnabledMessage(Throwable p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.FlutterError(p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.FlutterError(p0);
            throw null;
        }
    }
}
