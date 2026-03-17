package br.com.xpinc.stock.services.survey.domain;

import android.os.Bundle;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0013R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00128\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalyticsImpl;", "Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "", "FlutterError", "(Ljava/lang/String;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/util/List;)V", "", "IsEnabledMessage", "(Z)V", "Landroid/os/Bundle;", "(Ljava/lang/String;)Landroid/os/Bundle;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "ColorUtils", "Landroid/os/Bundle;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyAnalyticsImpl implements SurveyAnalytics {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Bundle FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i5 | i | i3);
        int i13 = i11 | i12;
        int i14 = i10 | i;
        int i15 = i + i3 + i6 + (112060874 * i4) + ((-1891258303) * i2);
        int i16 = i15 * i15;
        int i17 = (i * 1286644997) + 1783103488 + (1286644997 * i3) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i6) + ((-1427111936) * i4) + (1712848896 * i2) + (159514624 * i16);
        int i18 = ((i * (-1669307009)) - 1771304782) + (i3 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i6 * (-1669306445)) + (i4 * (-1582645698)) + (i2 * (-198941581)) + (i16 * (-203030528));
        if (i17 + (i18 * i18 * (-2008154112)) == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        SurveyAnalyticsImpl surveyAnalyticsImpl = (SurveyAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[2];
        int i19 = 2 % 2;
        Intrinsics.checkNotNullParameter(surveyAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = surveyAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - formulario");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "SurveyActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Formulario Interesses");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", "Oportunidades RV");
        StringBuilder sb2 = new StringBuilder("questionId");
        sb2.append(str);
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion(sb2.toString(), "Lista de opções");
        int i20 = FlutterError + 45;
        ColorUtils = i20 % 128;
        int i21 = i20 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Inject
    public SurveyAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.ColorUtilsCompanion = analytics;
        this.ColorUtils = xpIncBrandsRepository;
        this.FlutterError = new Bundle();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final SurveyAnalyticsImpl surveyAnalyticsImpl = (SurveyAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        surveyAnalyticsImpl.ColorUtilsCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.survey.domain.SurveyAnalyticsImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = SurveyAnalyticsImpl.ColorUtils(this.IsEnabledMessage, str, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 1;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilderColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.services.survey.domain.SurveyAnalytics
    public final void ColorUtilsCompanion(final String p0, final List<String> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.survey.domain.SurveyAnalyticsImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SurveyAnalyticsImpl surveyAnalyticsImpl = this.FlutterError;
                if (i4 != 0) {
                    return SurveyAnalyticsImpl.ColorUtils(surveyAnalyticsImpl, p0, p1, (CustomAnalyticsEventBuilder) obj);
                }
                SurveyAnalyticsImpl.ColorUtils(surveyAnalyticsImpl, p0, p1, (CustomAnalyticsEventBuilder) obj);
                throw null;
            }
        });
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(SurveyAnalyticsImpl surveyAnalyticsImpl, String str, List list, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(surveyAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = surveyAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - formulario");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "SurveyQuestionFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Formulario Interesses");
        StringBuilder sb2 = new StringBuilder("questionId");
        sb2.append(str);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(sb2.toString(), CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null));
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", "Oportunidades RV");
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 56 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.services.survey.domain.SurveyAnalytics
    public final void IsEnabledMessage(final boolean p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.survey.domain.SurveyAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = SurveyAnalyticsImpl.IsEnabledMessage(this.FlutterError, p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 31;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(SurveyAnalyticsImpl surveyAnalyticsImpl, boolean z, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(surveyAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = surveyAnalyticsImpl.ColorUtils.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - formulario");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "SurveyActivity");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        if (!z) {
            str = "Ativar - Tentar novamente";
        } else {
            int i2 = FlutterError;
            int i3 = i2 + 101;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 43;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = "Ativar - Sucesso";
        }
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", str);
        return customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", "Oportunidades RV");
    }

    @Override // br.com.xpinc.stock.services.survey.domain.SurveyAnalytics
    public final Bundle IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Bundle bundle = this.FlutterError;
            bundle.putString("screen", "Bolsa_Servicos");
            bundle.putString("service_id", "Oportunidades RV");
            bundle.putString("encaminhar_servico", p0);
            return bundle;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Bundle bundle2 = this.FlutterError;
        bundle2.putString("screen", "Bolsa_Servicos");
        bundle2.putString("service_id", "Oportunidades RV");
        bundle2.putString("encaminhar_servico", p0);
        int i3 = 27 / 0;
        return bundle2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/survey/domain/SurveyAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.stock.services.survey.domain.SurveyAnalytics
    public final void FlutterError(String p0) {
        int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        ColorUtils(-1307755808, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1307755809, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{this, p0}, iColorUtilsCompanion, iColorUtilsCompanion2);
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(SurveyAnalyticsImpl surveyAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtils(95229354, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -95229354, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{surveyAnalyticsImpl, str, customAnalyticsEventBuilder}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
    }

    static {
        int i = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(SurveyAnalyticsImpl surveyAnalyticsImpl, boolean z, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(surveyAnalyticsImpl, z, customAnalyticsEventBuilder);
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(SurveyAnalyticsImpl surveyAnalyticsImpl, String str, List list, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(surveyAnalyticsImpl, str, list, customAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return analyticsEventBuilderIsEnabledMessage;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(SurveyAnalyticsImpl surveyAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtils(95229354, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -95229354, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), new Object[]{surveyAnalyticsImpl, str, customAnalyticsEventBuilder}, iColorUtilsCompanion, iColorUtilsCompanion2);
        int i4 = ColorUtils + 117;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilder;
    }
}
