package br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem;

import br.com.xpinc.global.customeradditionalquestions.features.data.model.ActionAnalytics;
import br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemAnalyticsImpl;", "Lbr/com/xpinc/global/customeradditionalquestions/features/presentation/questionsformitem/QuestionsFormItemAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ViewAnalytics;)V", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuestionsFormItemAnalyticsImpl implements QuestionsFormItemAnalytics {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IReporter IsEnabledMessageCompanion;
    private final Analytics FlutterError;
    private final CustomerCache IsEnabledMessage;

    @Inject
    public QuestionsFormItemAnalyticsImpl(Analytics analytics, IReporter iReporter, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.FlutterError = analytics;
        this.IsEnabledMessageCompanion = iReporter;
        this.IsEnabledMessage = customerCache;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalytics
    public final void IsEnabledMessageCompanion(final ViewAnalytics p0) {
        int i = 2 % 2;
        this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 29;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                QuestionsFormItemAnalyticsImpl questionsFormItemAnalyticsImpl = this.IsEnabledMessageCompanion;
                if (i4 == 0) {
                    return QuestionsFormItemAnalyticsImpl.ColorUtils(questionsFormItemAnalyticsImpl, p0, (ScreenViewAnalyticsEventBuilder) obj);
                }
                QuestionsFormItemAnalyticsImpl.ColorUtils(questionsFormItemAnalyticsImpl, p0, (ScreenViewAnalyticsEventBuilder) obj);
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b2 A[PHI: r6
      0x00b2: PHI (r6v13 java.lang.String) = (r6v9 java.lang.String), (r6v14 java.lang.String) binds: [B:27:0x00a6, B:24:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder ColorUtilsCompanion(br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl r6, br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics r7, br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            br.com.xpinc.mobile.commons.analytics.v4.Analytics r2 = r6.FlutterError
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]
            if (r7 == 0) goto L21
            int r4 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion
            int r4 = r4 + 53
            int r5 = r4 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils = r5
            int r4 = r4 % r0
            java.lang.String r4 = r7.getScreenName()
            if (r4 != 0) goto L22
        L21:
            r4 = r1
        L22:
            r5 = 0
            r3[r5] = r4
            java.lang.String r2 = r2.IsEnabledMessage(r3)
            r8.IsEnabledMessage(r2)
            java.lang.Class<br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment> r2 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemFragment.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            java.lang.String r2 = r2.getSimpleName()
            if (r2 != 0) goto L42
            int r2 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion
            int r2 = r2 + 63
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils = r3
            int r2 = r2 % r0
            r2 = r1
        L42:
            r8.FlutterError(r2)
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r6.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            if (r2 == 0) goto L5f
            int r3 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion
            int r3 = r3 + 59
            int r4 = r3 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils = r4
            int r3 = r3 % r0
            int r2 = r2.getType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L69
        L5f:
            int r2 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils
            int r2 = r2 + 117
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r2 = 0
        L69:
            java.lang.String r3 = "tipo_fluxo_cliente"
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r8.IsEnabledMessageCompanion(r3, r2)
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r6 = r6.IsEnabledMessage
            java.lang.String r6 = r6.ColorUtilsCompanion()
            java.lang.String r2 = "numero_conta_cliente"
            r8.IsEnabledMessageCompanion(r2, r6)
            if (r7 == 0) goto L85
            java.lang.String r6 = r7.getAttributionFlow()
            if (r6 != 0) goto L86
        L85:
            r6 = r1
        L86:
            java.lang.String r2 = "attribution_flow"
            r8.IsEnabledMessageCompanion(r2, r6)
            if (r7 == 0) goto Lb3
            int r6 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils
            int r6 = r6 + 31
            int r2 = r6 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion = r2
            int r6 = r6 % r0
            if (r6 != 0) goto La2
            java.lang.String r6 = r7.getTaggingVersion()
            r7 = 13
            int r7 = r7 / r5
            if (r6 != 0) goto Lb2
            goto La8
        La2:
            java.lang.String r6 = r7.getTaggingVersion()
            if (r6 != 0) goto Lb2
        La8:
            int r6 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion
            int r6 = r6 + 117
            int r7 = r6 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils = r7
            int r6 = r6 % r0
            goto Lb3
        Lb2:
            r1 = r6
        Lb3:
            br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder r6 = r8.WakelockPlusApi(r1)
            int r7 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion
            int r7 = r7 + 11
            int r8 = r7 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils = r8
            int r7 = r7 % r0
            if (r7 == 0) goto Lc5
            r7 = 49
            int r7 = r7 / r5
        Lc5:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtilsCompanion(br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl, br.com.xpinc.global.customeradditionalquestions.features.data.model.ViewAnalytics, br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder):br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder");
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalytics
    public final void IsEnabledMessage(final ActionAnalytics p0) {
        int i = 2 % 2;
        this.FlutterError.ToggleMessage(new Function1() { // from class: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ActionAnalytics actionAnalytics = p0;
                SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = (SelectContentAnalyticsEventBuilder) obj;
                if (i4 != 0) {
                    return QuestionsFormItemAnalyticsImpl.ColorUtils(actionAnalytics, selectContentAnalyticsEventBuilder);
                }
                QuestionsFormItemAnalyticsImpl.ColorUtils(actionAnalytics, selectContentAnalyticsEventBuilder);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder FlutterError(br.com.xpinc.global.customeradditionalquestions.features.data.model.ActionAnalytics r4, br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            java.lang.String r2 = "botao"
            r5.ColorUtilsCompanion(r2)
            if (r4 == 0) goto L1e
            int r2 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion
            int r2 = r2 + 63
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils = r3
            int r2 = r2 % r0
            java.lang.String r2 = r4.getItemId()
            if (r2 != 0) goto L1f
        L1e:
            r2 = r1
        L1f:
            r5.IsEnabledMessageCompanion(r2)
            if (r4 == 0) goto L2a
            java.lang.String r2 = r4.getItemLabel()
            if (r2 != 0) goto L2b
        L2a:
            r2 = r1
        L2b:
            r5.IsEnabledMessage(r2)
            if (r4 == 0) goto L3f
            int r2 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion
            int r2 = r2 + 79
            int r3 = r2 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils = r3
            int r2 = r2 % r0
            java.lang.String r2 = r4.getAttributionFlow()
            if (r2 != 0) goto L40
        L3f:
            r2 = r1
        L40:
            java.lang.String r3 = "attribution_flow"
            r5.IsEnabledMessageCompanion(r3, r2)
            if (r4 == 0) goto L58
            java.lang.String r4 = r4.getTaggingVersion()
            if (r4 != 0) goto L57
            int r4 = br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.ColorUtils
            int r4 = r4 + 35
            int r2 = r4 % 128
            br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.IsEnabledMessageCompanion = r2
            int r4 = r4 % r0
            goto L58
        L57:
            r1 = r4
        L58:
            br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder r4 = r5.WakelockPlusApi(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.customeradditionalquestions.features.presentation.questionsformitem.QuestionsFormItemAnalyticsImpl.FlutterError(br.com.xpinc.global.customeradditionalquestions.features.data.model.ActionAnalytics, br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder):br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder");
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(QuestionsFormItemAnalyticsImpl questionsFormItemAnalyticsImpl, ViewAnalytics viewAnalytics, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(questionsFormItemAnalyticsImpl, viewAnalytics, screenViewAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(questionsFormItemAnalyticsImpl, viewAnalytics, screenViewAnalyticsEventBuilder);
        int i3 = ColorUtils + 43;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(ActionAnalytics actionAnalytics, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(actionAnalytics, selectContentAnalyticsEventBuilder);
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
        return analyticsEventBuilderFlutterError;
    }
}
