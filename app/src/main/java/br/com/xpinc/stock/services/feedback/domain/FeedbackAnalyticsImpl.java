package br.com.xpinc.stock.services.feedback.domain;

import android.os.Bundle;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalyticsImpl;", "Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "Landroid/os/Bundle;", "", "", "IsEnabledMessage", "(Landroid/os/Bundle;Ljava/lang/String;)V", "FlutterError", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackAnalyticsImpl implements FeedbackAnalytics {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtilsCompanion;

    @Inject
    public FeedbackAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.IsEnabledMessageCompanion = analytics;
        this.ColorUtilsCompanion = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.services.feedback.domain.FeedbackAnalytics
    public final void IsEnabledMessage(final Bundle p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.services.feedback.domain.FeedbackAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    analyticsEventBuilderColorUtilsCompanion = FeedbackAnalyticsImpl.ColorUtilsCompanion(p0, p1, (CustomAnalyticsEventBuilder) obj);
                    int i4 = 87 / 0;
                } else {
                    analyticsEventBuilderColorUtilsCompanion = FeedbackAnalyticsImpl.ColorUtilsCompanion(p0, p1, (CustomAnalyticsEventBuilder) obj);
                }
                int i5 = IsEnabledMessage + 109;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 48 / 0;
        }
    }

    private static final AnalyticsEventBuilder ColorUtils(Bundle bundle, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
            Set<String> setKeySet = bundle.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "");
            setKeySet.iterator();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        Set<String> setKeySet2 = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "");
        Iterator<T> it = setKeySet2.iterator();
        while (it.hasNext()) {
            int i3 = ColorUtilsCompanion + 49;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                String str2 = (String) it.next();
                Intrinsics.checkNotNull(str2);
                customAnalyticsEventBuilder.IsEnabledMessageCompanion(str2, String.valueOf(bundle.get(str2)));
                throw null;
            }
            String str3 = (String) it.next();
            Intrinsics.checkNotNull(str3);
            customAnalyticsEventBuilder.IsEnabledMessageCompanion(str3, String.valueOf(bundle.get(str3)));
        }
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtilsCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str4 = String.format("app_renda-variavel-feeback_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str4);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        return customAnalyticsEventBuilder.WakelockPlusApi("v2");
    }

    @Override // br.com.xpinc.stock.services.feedback.domain.FeedbackAnalytics
    public final void FlutterError(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.feedback.domain.FeedbackAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    FeedbackAnalyticsImpl.ColorUtilsCompanion(this.IsEnabledMessage, p0, (CustomAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = FeedbackAnalyticsImpl.ColorUtilsCompanion(this.IsEnabledMessage, p0, (CustomAnalyticsEventBuilder) obj);
                int i4 = FlutterError + 75;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderColorUtilsCompanion;
            }
        });
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtils(FeedbackAnalyticsImpl feedbackAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(feedbackAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = feedbackAnalyticsImpl.ColorUtilsCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - TODO");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "ServicesFeedbackActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Ativar - Erro Perfil desenquadrado");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", str);
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.services.feedback.domain.FeedbackAnalytics
    public final void ColorUtilsCompanion(final String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessageCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.services.feedback.domain.FeedbackAnalyticsImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = FeedbackAnalyticsImpl.IsEnabledMessageCompanion(p1, p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = FlutterError + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 61 / 0;
        }
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(String str, String str2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.ColorUtils.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("app_renda-variavel-feeback_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str3);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str4 = String.format("app_renda-variavel-feeback_click_%1$s", Arrays.copyOf(new Object[]{"Ir para o perfil do investidor"}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str4);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", "Ir para o perfil do investidor");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Ir para o perfil do investidor");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", str2);
        int i4 = ColorUtilsCompanion + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/domain/FeedbackAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 45;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(FeedbackAnalyticsImpl feedbackAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(feedbackAnalyticsImpl, str, customAnalyticsEventBuilder);
        int i4 = FlutterError + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(String str, String str2, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(str, str2, customAnalyticsEventBuilder);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(str, str2, customAnalyticsEventBuilder);
        int i3 = FlutterError + 57;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 2 / 0;
        }
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(Bundle bundle, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(bundle, str, customAnalyticsEventBuilder);
        int i4 = ColorUtilsCompanion + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtils;
    }
}
