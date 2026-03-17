package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormAnalyticsImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsform/QuestionsFormAnalytics;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "", "IsEnabledMessage", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsFormAnalyticsImpl implements QuestionsFormAnalytics {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IReporter FlutterError;

    @Inject
    public QuestionsFormAnalyticsImpl(IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.FlutterError = iReporter;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsform.QuestionsFormAnalytics
    public final void IsEnabledMessage(Throwable p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.FlutterError(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.FlutterError(p0);
        int i3 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }
}
