package br.com.xpinc.global.quickaccess.data;

import android.os.Bundle;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013"}, d2 = {"Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalyticsImpl;", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/Throwable;)V", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;Ljava/lang/String;)V", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessAnalyticsImpl implements QuickAccessAnalytics {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    @Inject
    public QuickAccessAnalyticsImpl(IAnalytics iAnalytics, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = iAnalytics;
        this.ColorUtils = iReporter;
    }

    @Override // br.com.xpinc.global.quickaccess.data.QuickAccessAnalytics
    public final void ColorUtilsCompanion(Throwable p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError(p0);
        int i4 = IsEnabledMessageCompanion + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
    }

    @Override // br.com.xpinc.global.quickaccess.data.QuickAccessAnalytics
    public final void ColorUtils(AnalyticsUserInteraction p0, String p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(p0);
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(final AnalyticsUserInteraction p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        this.ColorUtilsCompanion.FlutterError(p0 != null ? p0.getEventName() : null, new Function1() { // from class: br.com.xpinc.global.quickaccess.data.QuickAccessAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    QuickAccessAnalyticsImpl.FlutterError(p0, (Bundle) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = QuickAccessAnalyticsImpl.FlutterError(p0, (Bundle) obj);
                int i5 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 49 / 0;
                }
                return unitFlutterError;
            }
        });
        int i3 = FlutterError + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(AnalyticsUserInteraction analyticsUserInteraction, Bundle bundle) {
        Map<String, Object> parameters;
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        if (analyticsUserInteraction != null && (parameters = analyticsUserInteraction.getParameters()) != null) {
            Iterator<Map.Entry<String, Object>> it = parameters.entrySet().iterator();
            while (it.hasNext()) {
                int i4 = FlutterError + 17;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    Map.Entry<String, Object> next = it.next();
                    String key = next.getKey();
                    Object value = next.getValue();
                    Intrinsics.checkNotNull(value, "");
                    bundle.putString(key, (String) value);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Map.Entry<String, Object> next2 = it.next();
                String key2 = next2.getKey();
                Object value2 = next2.getValue();
                Intrinsics.checkNotNull(value2, "");
                bundle.putString(key2, (String) value2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(AnalyticsUserInteraction analyticsUserInteraction, Bundle bundle) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(analyticsUserInteraction, bundle);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(analyticsUserInteraction, bundle);
        int i3 = IsEnabledMessageCompanion + 51;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }
}
