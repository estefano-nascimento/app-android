package br.com.xpinc.acquisition.analytics;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventType;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import br.com.xpinc.acquisition.analytics.model.AcquisitionSendErrorEventVO;
import br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ErrorAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.BeginCheckoutAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.OperationPerformedAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsWithQuantityBuilder;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.koin.androidx.scope.R;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\n\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0012J\u001f\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u000f\u0010\u0014J#\u0010\r\u001a\u00020\u00182\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\r\u0010\u0019J#\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001e"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/AcquisitionAnalytics;", "Lbr/com/xpinc/acquisition/analytics/model/IAcquisitionAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionSendErrorEventVO;", "", "ColorUtils", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionSendErrorEventVO;)V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "(Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "(Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/ProductAnalyticsEventBuilder;", "", "", "", "", "(Ljava/util/Map;)D", "", "FlutterError", "(Ljava/util/Map;)J", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionAnalytics implements IAcquisitionAnalytics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IReporter FlutterError;
    private final Analytics ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i);
        int i9 = (~(i7 | (~i) | i5)) | (~(i5 | i2 | i));
        int i10 = ~i5;
        int i11 = (~(i | i2)) | (~(i10 | i)) | (~(i10 | i2));
        int i12 = i5 + i2 + i4 + (1698977638 * i3) + (1466394737 * i6);
        int i13 = i12 * i12;
        int i14 = (((-1250291696) * i5) - 490274816) + ((-1116082190) * i2) + (i8 * (-67104753)) + ((-67104753) * i9) + (67104753 * i11) + ((-1183186944) * i4) + (1553727488 * i3) + (1859780608 * i6) + (925827072 * i13);
        int i15 = ((i5 * (-1787956080)) - 1478154965) + (i2 * (-1787955198)) + (i8 * (-441)) + (i9 * (-441)) + (i11 * 441) + (i4 * (-1787955639)) + (i3 * 552005654) + (i6 * (-2013897159)) + (i13 * (-429457408));
        int i16 = i14 + (i15 * i15 * (-402587648));
        if (i16 != 1) {
            return i16 != 2 ? i16 != 3 ? i16 != 4 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr);
        }
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = (AcquisitionAnalyticsEventVO) objArr[0];
        ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = (ScreenViewAnalyticsEventBuilder) objArr[1];
        int i17 = 2 % 2;
        int i18 = IsEnabledMessageCompanion + 23;
        FlutterError = i18 % 128;
        int i19 = i18 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(acquisitionAnalyticsEventVO, screenViewAnalyticsEventBuilder);
        int i20 = IsEnabledMessageCompanion + 75;
        FlutterError = i20 % 128;
        int i21 = i20 % 2;
        return analyticsEventBuilderColorUtils;
    }

    @Inject
    public AcquisitionAnalytics(Analytics analytics, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = analytics;
        this.FlutterError = iReporter;
    }

    @Override // br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics
    public final void ColorUtils(final AcquisitionSendErrorEventVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.acquisition.analytics.AcquisitionAnalytics$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = AcquisitionAnalytics.IsEnabledMessage(p0, (ErrorAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 61;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 46 / 0;
                }
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder FlutterError(AcquisitionSendErrorEventVO acquisitionSendErrorEventVO, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(acquisitionSendErrorEventVO, "");
        Intrinsics.checkNotNullParameter(errorAnalyticsEventBuilder, "");
        String message = acquisitionSendErrorEventVO.getError().getMessage();
        if (message == null) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 115;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 91;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str = message;
        }
        errorAnalyticsEventBuilder.ColorUtils(str);
        return errorAnalyticsEventBuilder.ColorUtilsCompanion(acquisitionSendErrorEventVO.getScreenName());
    }

    @Override // br.com.xpinc.acquisition.analytics.model.IAcquisitionAnalytics
    public final void IsEnabledMessage(AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.getType().ordinal()];
        if (i2 == 1) {
            IsEnabledMessageCompanion(p0);
        } else {
            if (i2 == 2) {
                ColorUtilsCompanion(p0);
                return;
            }
            int i3 = FlutterError;
            int i4 = i3 + 19;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0 ? i2 == 3 : i2 == 2) {
                FlutterError(R.dimen.IsEnabledMessage(), new Object[]{this, p0}, -1380588391, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 1380588395, R.dimen.IsEnabledMessage());
                return;
            }
            int i5 = i3 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0 ? i2 == 4 : i2 == 3) {
                FlutterError(p0);
                return;
            }
        }
        int i6 = FlutterError + 51;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionScreenAnalyticsVO, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        String str2 = (String) acquisitionScreenAnalyticsVO.getScreenView().getParameters().get(FirebaseAnalytics.Param.SCREEN_CLASS);
        if (str2 != null) {
            int i4 = FlutterError + 123;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 56 / 0;
            }
            str = str2;
        }
        screenViewAnalyticsEventBuilder.WakelockPlusApi(acquisitionScreenAnalyticsVO.getScreenView().getTaggingVersion());
        String str3 = (String) acquisitionScreenAnalyticsVO.getScreenView().getParameters().get(FirebaseAnalytics.Param.SCREEN_NAME);
        screenViewAnalyticsEventBuilder.IsEnabledMessage(str3 != null ? str3 : "");
        screenViewAnalyticsEventBuilder.FlutterError(str);
        for (Map.Entry<String, Object> entry : acquisitionScreenAnalyticsVO.getScreenView().getParameters().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                int i6 = IsEnabledMessageCompanion + 51;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion(key, (String) value);
            } else if (value instanceof Long) {
                screenViewAnalyticsEventBuilder.ColorUtilsCompanion(key, ((Number) value).longValue());
            } else if (!(!(value instanceof Double))) {
                screenViewAnalyticsEventBuilder.ColorUtilsCompanion(key, ((Number) value).doubleValue());
                int i8 = IsEnabledMessageCompanion + 13;
                FlutterError = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 3 % 4;
                }
            }
        }
        return screenViewAnalyticsEventBuilder;
    }

    private static final AnalyticsEventBuilder ColorUtils(Map map, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(errorAnalyticsEventBuilder, "");
        errorAnalyticsEventBuilder.ColorUtilsCompanion(String.valueOf(map.get(FirebaseAnalytics.Param.SCREEN_NAME)));
        map.remove(FirebaseAnalytics.Param.SCREEN_NAME);
        errorAnalyticsEventBuilder.ColorUtils(String.valueOf(map.get("mensagem_erro")));
        map.remove("mensagem_erro");
        errorAnalyticsEventBuilder.FlutterError(String.valueOf(map.get("tipo_erro")));
        map.remove("tipo_erro");
        errorAnalyticsEventBuilder.WakelockPlusApi(String.valueOf(map.get("tagging_version")));
        map.remove("tagging_version");
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = errorAnalyticsEventBuilder.ColorUtilsCompanion((Map<String, ? extends Object>) map);
        int i4 = FlutterError + 93;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }

    private final void IsEnabledMessageCompanion(final AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.acquisition.analytics.AcquisitionAnalytics$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return (AnalyticsEventBuilder) AcquisitionAnalytics.FlutterError(R.dimen.IsEnabledMessage(), new Object[]{p0, (ScreenViewAnalyticsEventBuilder) obj}, -2096579723, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 2096579724, R.dimen.IsEnabledMessage());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtils(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.WakelockPlusApi(acquisitionAnalyticsEventVO.getTaggingVersion());
        String str2 = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.SCREEN_NAME);
        if (str2 == null) {
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 85 / 0;
            }
            str2 = "";
        }
        screenViewAnalyticsEventBuilder.IsEnabledMessage(str2);
        String str3 = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.SCREEN_CLASS);
        Object obj = null;
        if (str3 == null) {
            int i4 = FlutterError + 1;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
        } else {
            str = str3;
        }
        screenViewAnalyticsEventBuilder.FlutterError(str);
        for (Map.Entry<String, Object> entry : acquisitionAnalyticsEventVO.getParameters().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                int i5 = IsEnabledMessageCompanion + 3;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion(key, (String) value);
                    throw null;
                }
                screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion(key, (String) value);
                int i6 = FlutterError + 41;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            } else if (value instanceof Long) {
                screenViewAnalyticsEventBuilder.ColorUtilsCompanion(key, ((Number) value).longValue());
            } else if (value instanceof Double) {
                screenViewAnalyticsEventBuilder.ColorUtilsCompanion(key, ((Number) value).doubleValue());
            }
        }
        return screenViewAnalyticsEventBuilder;
    }

    private final void ColorUtilsCompanion(final AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.FlutterError(new Function1() { // from class: br.com.xpinc.acquisition.analytics.AcquisitionAnalytics$$ExternalSyntheticLambda6
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = AcquisitionAnalytics.ColorUtilsCompanion(this.ColorUtils, p0, (BeginCheckoutAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessage + 119;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 17 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionAnalytics acquisitionAnalytics = (AcquisitionAnalytics) objArr[0];
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = (AcquisitionAnalyticsEventVO) objArr[1];
        BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilder = (BeginCheckoutAnalyticsEventBuilder) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(acquisitionAnalytics, "");
            Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
            Intrinsics.checkNotNullParameter(beginCheckoutAnalyticsEventBuilder, "");
            return (ProductAnalyticsEventBuilder) FlutterError(R.dimen.IsEnabledMessage(), new Object[]{beginCheckoutAnalyticsEventBuilder, acquisitionAnalyticsEventVO}, -1996929746, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 1996929749, R.dimen.IsEnabledMessage());
        }
        Intrinsics.checkNotNullParameter(acquisitionAnalytics, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        Intrinsics.checkNotNullParameter(beginCheckoutAnalyticsEventBuilder, "");
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessageCompanion(AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO, AcquisitionAnalytics acquisitionAnalytics, BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEcommerceEventVO, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalytics, "");
        Intrinsics.checkNotNullParameter(beginCheckoutAnalyticsEventBuilder, "");
        for (Map.Entry<String, Object> entry : acquisitionAnalyticsEcommerceEventVO.getParameters().entrySet()) {
            int i4 = IsEnabledMessageCompanion + 27;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                if (!Intrinsics.areEqual(key, "value")) {
                    beginCheckoutAnalyticsEventBuilder.IsEnabledMessageCompanion(key, (String) value);
                    int i6 = FlutterError + 57;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            } else if (value instanceof Long) {
                beginCheckoutAnalyticsEventBuilder.ColorUtilsCompanion(key, ((Number) value).longValue());
            } else if (value instanceof Double) {
                int i8 = FlutterError + 75;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    beginCheckoutAnalyticsEventBuilder.ColorUtilsCompanion(key, ((Number) value).doubleValue());
                    throw null;
                }
                beginCheckoutAnalyticsEventBuilder.ColorUtilsCompanion(key, ((Number) value).doubleValue());
            } else {
                continue;
            }
        }
        ProductAnalyticsEventBuilder productAnalyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(beginCheckoutAnalyticsEventBuilder, acquisitionAnalyticsEcommerceEventVO);
        int i9 = IsEnabledMessageCompanion + 69;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return productAnalyticsEventBuilderIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final AcquisitionAnalytics acquisitionAnalytics = (AcquisitionAnalytics) objArr[0];
        final AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = (AcquisitionAnalyticsEventVO) objArr[1];
        int i = 2 % 2;
        acquisitionAnalytics.ColorUtilsCompanion.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.acquisition.analytics.AcquisitionAnalytics$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = AcquisitionAnalytics.ColorUtils(this.ColorUtils, acquisitionAnalyticsEventVO, (OperationPerformedAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 42 / 0;
                }
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(AcquisitionAnalytics acquisitionAnalytics, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(acquisitionAnalytics, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        Intrinsics.checkNotNullParameter(operationPerformedAnalyticsEventBuilder, "");
        String str2 = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.TRANSACTION_ID);
        if (str2 == null) {
            int i2 = IsEnabledMessageCompanion + 1;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                int i4 = 71 / 0;
            }
            int i5 = i3 + 35;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = "";
        }
        operationPerformedAnalyticsEventBuilder.FlutterError(str2);
        String str3 = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.AFFILIATION);
        if (str3 == null) {
            int i7 = FlutterError + 65;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                throw null;
            }
        } else {
            str = str3;
        }
        return operationPerformedAnalyticsEventBuilder.ColorUtils(str);
    }

    private static final AnalyticsEventBuilder FlutterError(AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO, AcquisitionAnalytics acquisitionAnalytics, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEcommerceEventVO, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalytics, "");
        Intrinsics.checkNotNullParameter(operationPerformedAnalyticsEventBuilder, "");
        for (Map.Entry<String, Object> entry : acquisitionAnalyticsEcommerceEventVO.getParameters().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                if (Intrinsics.areEqual(key, "value")) {
                    continue;
                } else {
                    int i4 = FlutterError + 73;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion(key, (String) value);
                        throw null;
                    }
                    operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion(key, (String) value);
                }
            } else if (value instanceof Long) {
                int i5 = IsEnabledMessageCompanion + 21;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion(key, ((Number) value).longValue());
            } else if (value instanceof Double) {
                operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion(key, ((Number) value).doubleValue());
            }
        }
        IsEnabledMessageCompanion(operationPerformedAnalyticsEventBuilder, acquisitionAnalyticsEcommerceEventVO);
        String str = (String) acquisitionAnalyticsEcommerceEventVO.getParameters().get(FirebaseAnalytics.Param.TRANSACTION_ID);
        if (str == null) {
            int i7 = FlutterError + 103;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 72 / 0;
            }
            str = "";
        }
        operationPerformedAnalyticsEventBuilder.FlutterError(str);
        String str2 = (String) acquisitionAnalyticsEcommerceEventVO.getParameters().get(FirebaseAnalytics.Param.AFFILIATION);
        return operationPerformedAnalyticsEventBuilder.ColorUtils(str2 != null ? str2 : "");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ProductAnalyticsEventBuilder productAnalyticsEventBuilder = (ProductAnalyticsEventBuilder) objArr[0];
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = (AcquisitionAnalyticsEventVO) objArr[1];
        int i = 2 % 2;
        productAnalyticsEventBuilder.WakelockPlusApi(acquisitionAnalyticsEventVO.getTaggingVersion());
        productAnalyticsEventBuilder.ColorUtilsCompanion("BRL");
        Pair pair = new Pair(Double.valueOf(IsEnabledMessage((Map<String, ? extends Object>) acquisitionAnalyticsEventVO.getParameters())), Long.valueOf(FlutterError((Map<String, ? extends Object>) acquisitionAnalyticsEventVO.getParameters())));
        double dDoubleValue = ((Number) pair.component1()).doubleValue();
        long jLongValue = ((Number) pair.component2()).longValue();
        ItemAnalyticsParamsWithQuantityBuilder itemAnalyticsParamsWithQuantityBuilder = new ItemAnalyticsParamsWithQuantityBuilder();
        String str = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.ITEM_ID);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion(str);
        String str3 = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.ITEM_NAME);
        if (str3 == null) {
            int i2 = IsEnabledMessageCompanion + 63;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            str3 = "";
        }
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessageCompanion(str3);
        String str4 = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.ITEM_CATEGORY2);
        if (str4 == null) {
            str4 = "";
        }
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage(str4);
        itemAnalyticsParamsWithQuantityBuilder.FlutterError(FirebaseAnalytics.Param.ITEM_CATEGORY2, str4);
        String str5 = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.ITEM_VARIANT);
        if (str5 == null) {
            str5 = "";
        }
        itemAnalyticsParamsWithQuantityBuilder.Messages_gKt(str5);
        String str6 = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.ITEM_BRAND);
        if (str6 == null) {
            int i4 = FlutterError + 47;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            if (i4 % 2 != 0) {
                int i6 = 79 / 0;
            }
            int i7 = i5 + 5;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        } else {
            str2 = str6;
        }
        itemAnalyticsParamsWithQuantityBuilder.ColorUtils(str2);
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion(dDoubleValue);
        Object obj = acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.QUANTITY);
        if (obj != null) {
            int i9 = FlutterError + 69;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            jLongValue = Long.valueOf(obj instanceof Long ? ((Number) obj).longValue() : 0L).longValue();
        }
        itemAnalyticsParamsWithQuantityBuilder.FlutterError(jLongValue);
        productAnalyticsEventBuilder.FlutterError(itemAnalyticsParamsWithQuantityBuilder);
        productAnalyticsEventBuilder.IsEnabledMessageCompanion(jLongValue * dDoubleValue);
        return productAnalyticsEventBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder r7, br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceEventVO r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = r8.getTaggingVersion()
            r7.WakelockPlusApi(r1)
            java.lang.String r1 = "BRL"
            r7.ColorUtilsCompanion(r1)
            java.util.List r1 = r8.getItems()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r3)
            r2.<init>(r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L26:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L73
            java.lang.Object r3 = r1.next()
            br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceItemVO r3 = (br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceItemVO) r3
            br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsWithQuantityBuilder r4 = new br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsWithQuantityBuilder
            r4.<init>()
            java.lang.String r5 = r3.getIndex()
            r4.FlutterError(r5)
            java.lang.String r5 = r3.getItemId()
            r4.ColorUtilsCompanion(r5)
            java.lang.String r5 = r3.getItemName()
            r4.IsEnabledMessageCompanion(r5)
            java.lang.String r5 = r3.getItemCategory()
            r4.IsEnabledMessage(r5)
            java.lang.String r5 = r3.getItemVariant()
            r4.Messages_gKt(r5)
            java.lang.String r5 = r3.getItemBrand()
            r4.ColorUtils(r5)
            double r5 = r3.getPrice()
            r4.ColorUtilsCompanion(r5)
            long r5 = r3.getQuantity()
            r4.FlutterError(r5)
            r2.add(r4)
            goto L26
        L73:
            java.util.List r2 = (java.util.List) r2
            r7.ColorUtils(r2)
            java.util.Map r8 = r8.getParameters()
            java.lang.String r1 = "value"
            java.lang.Object r8 = r8.get(r1)
            r1 = 0
            if (r8 == 0) goto L8a
            java.lang.String r8 = r8.toString()
            goto L8b
        L8a:
            r8 = r1
        L8b:
            if (r8 == 0) goto Lb3
            int r2 = br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessageCompanion
            int r2 = r2 + 103
            int r3 = r2 % 128
            br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.FlutterError = r3
            int r2 = r2 % r0
            java.lang.Double r8 = kotlin.text.StringsKt.toDoubleOrNull(r8)
            if (r8 == 0) goto Lb3
            int r2 = br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessageCompanion
            int r2 = r2 + 83
            int r3 = r2 % 128
            br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.FlutterError = r3
            int r2 = r2 % r0
            double r2 = r8.doubleValue()
            int r8 = br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.FlutterError
            int r8 = r8 + 57
            int r4 = r8 % 128
            br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessageCompanion = r4
            int r8 = r8 % r0
            goto Lb5
        Lb3:
            r2 = 0
        Lb5:
            r7.IsEnabledMessageCompanion(r2)
            int r8 = br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessageCompanion
            int r8 = r8 + 103
            int r2 = r8 % 128
            br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.FlutterError = r2
            int r8 = r8 % r0
            if (r8 == 0) goto Lc4
            return r7
        Lc4:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder, br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEcommerceEventVO):br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r5
      0x0023: PHI (r5v2 java.lang.Object) = (r5v1 java.lang.Object), (r5v10 java.lang.Object) binds: [B:8:0x0021, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static double IsEnabledMessage(java.util.Map<java.lang.String, ? extends java.lang.Object> r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessageCompanion
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r4 = "item_price"
            if (r1 != 0) goto L1d
            java.lang.Object r5 = r5.get(r4)
            r1 = 75
            int r1 = r1 / 0
            if (r5 == 0) goto L33
            goto L23
        L1d:
            java.lang.Object r5 = r5.get(r4)
            if (r5 == 0) goto L33
        L23:
            r0 = r5
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L2d
            double r0 = java.lang.Double.parseDouble(r5)     // Catch: java.lang.Exception -> L2d
            goto L2e
        L2d:
            r0 = r2
        L2e:
            java.lang.Double r5 = java.lang.Double.valueOf(r0)
            goto L3d
        L33:
            int r5 = br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.FlutterError
            int r5 = r5 + 27
            int r1 = r5 % 128
            br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
            r5 = 0
        L3d:
            if (r5 == 0) goto L43
            double r2 = r5.doubleValue()
        L43:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessage(java.util.Map):double");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long FlutterError(java.util.Map<java.lang.String, ? extends java.lang.Object> r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = "quantity"
            java.lang.Object r5 = r5.get(r1)
            r1 = 0
            if (r5 == 0) goto L3f
            int r3 = br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessageCompanion
            int r3 = r3 + 53
            int r4 = r3 % 128
            br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.FlutterError = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L21
            boolean r3 = r5 instanceof java.lang.Long
            r4 = 45
            int r4 = r4 / 0
            if (r3 == 0) goto L2c
            goto L25
        L21:
            boolean r3 = r5 instanceof java.lang.Long
            if (r3 == 0) goto L2c
        L25:
            java.lang.Number r5 = (java.lang.Number) r5
            long r3 = r5.longValue()
            goto L2d
        L2c:
            r3 = r1
        L2d:
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            int r3 = br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.FlutterError
            int r3 = r3 + 75
            int r4 = r3 % 128
            br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L40
            r0 = 3
            int r0 = r0 % r0
            goto L40
        L3f:
            r5 = 0
        L40:
            if (r5 == 0) goto L46
            long r1 = r5.longValue()
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.analytics.AcquisitionAnalytics.FlutterError(java.util.Map):long");
    }

    private final void FlutterError(final AcquisitionAnalyticsEventVO p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.ToggleMessage(new Function1() { // from class: br.com.xpinc.acquisition.analytics.AcquisitionAnalytics$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    AcquisitionAnalytics.ColorUtilsCompanion(p0, (SelectContentAnalyticsEventBuilder) obj);
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = AcquisitionAnalytics.ColorUtilsCompanion(p0, (SelectContentAnalyticsEventBuilder) obj);
                int i4 = ColorUtilsCompanion + 31;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return analyticsEventBuilderColorUtilsCompanion;
                }
                throw null;
            }
        });
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtils(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        String str = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.CONTENT_TYPE);
        if (str == null) {
            int i2 = FlutterError + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            str = "";
        }
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion(str);
        selectContentAnalyticsEventBuilder.WakelockPlusApi(acquisitionAnalyticsEventVO.getTaggingVersion());
        String str2 = (String) acquisitionAnalyticsEventVO.getParameters().get(FirebaseAnalytics.Param.ITEM_ID);
        if (str2 == null) {
            int i4 = IsEnabledMessageCompanion + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            str2 = "";
        }
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion(str2);
        selectContentAnalyticsEventBuilder.WakelockPlusApi(acquisitionAnalyticsEventVO.getTaggingVersion());
        String str3 = (String) acquisitionAnalyticsEventVO.getParameters().get("item_label");
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilderIsEnabledMessage = selectContentAnalyticsEventBuilder.IsEnabledMessage(str3 != null ? str3 : "");
        int i6 = IsEnabledMessageCompanion + 111;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return selectContentAnalyticsEventBuilderIsEnabledMessage;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/AcquisitionAnalytics$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Map map = (Map) objArr[0];
        ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder = (ErrorAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(map, errorAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtils;
    }

    private static ProductAnalyticsEventBuilder ColorUtilsCompanion(ProductAnalyticsEventBuilder p0, AcquisitionAnalyticsEventVO p1) {
        return (ProductAnalyticsEventBuilder) FlutterError(R.dimen.IsEnabledMessage(), new Object[]{p0, p1}, -1996929746, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 1996929749, R.dimen.IsEnabledMessage());
    }

    private final void ColorUtils(AcquisitionAnalyticsEventVO p0) {
        FlutterError(R.dimen.IsEnabledMessage(), new Object[]{this, p0}, -1380588391, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 1380588395, R.dimen.IsEnabledMessage());
    }

    private static final AnalyticsEventBuilder ColorUtils(AcquisitionAnalytics acquisitionAnalytics, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) FlutterError(R.dimen.IsEnabledMessage(), new Object[]{acquisitionAnalytics, acquisitionAnalyticsEventVO, beginCheckoutAnalyticsEventBuilder}, 1539944857, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -1539944857, R.dimen.IsEnabledMessage());
    }

    static {
        int i = IsEnabledMessage + 101;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 81 / 0;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(AcquisitionAnalytics acquisitionAnalytics, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(acquisitionAnalytics, acquisitionAnalyticsEventVO, operationPerformedAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(AcquisitionAnalytics acquisitionAnalytics, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return (AnalyticsEventBuilder) FlutterError(R.dimen.IsEnabledMessage(), new Object[]{acquisitionAnalytics, acquisitionAnalyticsEventVO, beginCheckoutAnalyticsEventBuilder}, 1539944857, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -1539944857, R.dimen.IsEnabledMessage());
        }
        Object[] objArr = {acquisitionAnalytics, acquisitionAnalyticsEventVO, beginCheckoutAnalyticsEventBuilder};
        int i3 = 98 / 0;
        return (AnalyticsEventBuilder) FlutterError(R.dimen.IsEnabledMessage(), objArr, 1539944857, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), -1539944857, R.dimen.IsEnabledMessage());
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO, AcquisitionAnalytics acquisitionAnalytics, BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionAnalyticsEcommerceEventVO, acquisitionAnalytics, beginCheckoutAnalyticsEventBuilder);
        int i4 = FlutterError + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(AcquisitionSendErrorEventVO acquisitionSendErrorEventVO, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(acquisitionSendErrorEventVO, errorAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, String str, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(acquisitionScreenAnalyticsVO, str, screenViewAnalyticsEventBuilder);
        int i4 = FlutterError + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(acquisitionAnalyticsEventVO, selectContentAnalyticsEventBuilder);
        int i4 = IsEnabledMessageCompanion + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) FlutterError(R.dimen.IsEnabledMessage(), new Object[]{acquisitionAnalyticsEventVO, screenViewAnalyticsEventBuilder}, -2096579723, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 2096579724, R.dimen.IsEnabledMessage());
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[AcquisitionAnalyticsEventType.values().length];
            try {
                iArr[AcquisitionAnalyticsEventType.SCREEN_VIEW.ordinal()] = 1;
                int i = FlutterError + 95;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AcquisitionAnalyticsEventType.BEGIN_CHECKOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AcquisitionAnalyticsEventType.PURCHASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AcquisitionAnalyticsEventType.SELECT_CONTENT.ordinal()] = 4;
                int i4 = FlutterError + 63;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(Map map, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) FlutterError(R.dimen.IsEnabledMessage(), new Object[]{map, errorAnalyticsEventBuilder}, -296541682, R.dimen.IsEnabledMessage(), R.dimen.IsEnabledMessage(), 296541684, R.dimen.IsEnabledMessage());
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO, AcquisitionAnalytics acquisitionAnalytics, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(acquisitionAnalyticsEcommerceEventVO, acquisitionAnalytics, operationPerformedAnalyticsEventBuilder);
        int i4 = FlutterError + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderFlutterError;
    }
}
