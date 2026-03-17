package br.com.xpinc.mobile.commons.dynamic.extensions;

import android.os.Bundle;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.extensions.BundleExtensionsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AnalyticsExtensionsKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final void IsEnabledMessageCompanion(IAnalytics iAnalytics, final AnalyticsUserInteraction analyticsUserInteraction) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        if (analyticsUserInteraction != null) {
            iAnalytics.FlutterError(analyticsUserInteraction.getEventName(), new Function1() { // from class: br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 3;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    AnalyticsUserInteraction analyticsUserInteraction2 = analyticsUserInteraction;
                    Bundle bundle = (Bundle) obj;
                    if (i6 == 0) {
                        return AnalyticsExtensionsKt.ColorUtils(analyticsUserInteraction2, bundle);
                    }
                    AnalyticsExtensionsKt.ColorUtils(analyticsUserInteraction2, bundle);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
        }
        int i4 = IsEnabledMessageCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(AnalyticsUserInteraction analyticsUserInteraction, Bundle bundle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsUserInteraction, "");
        Intrinsics.checkNotNullParameter(bundle, "");
        Map<String, Object> parameters = analyticsUserInteraction.getParameters();
        if (parameters != null) {
            int i2 = IsEnabledMessageCompanion + 99;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                BundleExtensionsKt.IsEnabledMessage(bundle, parameters);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            BundleExtensionsKt.IsEnabledMessage(bundle, parameters);
        }
        Unit unit = Unit.INSTANCE;
        int i3 = ColorUtils + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(AnalyticsUserInteraction analyticsUserInteraction, Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(analyticsUserInteraction, bundle);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(analyticsUserInteraction, bundle);
        int i3 = IsEnabledMessageCompanion + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }
}
