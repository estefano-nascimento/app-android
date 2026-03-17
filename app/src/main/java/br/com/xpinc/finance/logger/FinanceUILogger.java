package br.com.xpinc.finance.logger;

import br.com.xpinc.finance.financecomponents.patterns.facade.ISchedulersFacade;
import br.com.xpinc.finance.logger.model.FinanceEventAnalytics;
import br.com.xpinc.finance.logger.model.FinanceEventFirestore;
import br.com.xpinc.finance.logger.model.IBuildModelProvider;
import br.com.xpinc.finance.logger.model.IFinanceEvent;
import br.com.xpinc.finance.logger.model.ITimestampProvider;
import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 12\u00020\u0001:\u00011BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0014\"\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0019\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0014\u0010(\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010&\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010-R\u0014\u0010+\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00100"}, d2 = {"Lbr/com/xpinc/finance/logger/FinanceUILogger;", "Lbr/com/xpinc/finance/logger/IFinanceUILogger;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p0", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p1", "Lbr/com/xpinc/finance/financecomponents/patterns/facade/ISchedulersFacade;", "p2", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p3", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p4", "Lbr/com/xpinc/finance/logger/model/IBuildModelProvider;", "p5", "Lbr/com/xpinc/finance/logger/model/ITimestampProvider;", "p6", "", "p7", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lbr/com/xpinc/mobile/commons/firestore/IFirestore;Lbr/com/xpinc/finance/financecomponents/patterns/facade/ISchedulersFacade;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/finance/logger/model/IBuildModelProvider;Lbr/com/xpinc/finance/logger/model/ITimestampProvider;Ljava/lang/String;)V", "", "Lbr/com/xpinc/finance/logger/model/IFinanceEvent;", "", "FlutterError", "([Lbr/com/xpinc/finance/logger/model/IFinanceEvent;)V", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/finance/logger/model/FinanceEventAnalytics;", "(Lbr/com/xpinc/finance/logger/model/FinanceEventAnalytics;)V", "Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/logger/model/FinanceEventFirestore;)V", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "WakelockPlusApi", "Lbr/com/xpinc/finance/financecomponents/patterns/facade/ISchedulersFacade;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "ColorUtils", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/logger/model/IBuildModelProvider;", "ToggleMessageCompanion", "ToggleMessage", "Lbr/com/xpinc/finance/logger/model/ITimestampProvider;", "Ljava/lang/String;", "WakelockPlusApiCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceUILogger implements IFinanceUILogger {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CompositeDisposable ToggleMessage;
    private final IFirestore ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CustomerCache ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IBuildModelProvider ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SelectedEnvironment IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ITimestampProvider Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ISchedulersFacade FlutterError;

    @Inject
    public FinanceUILogger(IAnalytics iAnalytics, IFirestore iFirestore, ISchedulersFacade iSchedulersFacade, CustomerCache customerCache, SelectedEnvironment selectedEnvironment, IBuildModelProvider iBuildModelProvider, ITimestampProvider iTimestampProvider, String str) {
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Intrinsics.checkNotNullParameter(iFirestore, "");
        Intrinsics.checkNotNullParameter(iSchedulersFacade, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        Intrinsics.checkNotNullParameter(iBuildModelProvider, "");
        Intrinsics.checkNotNullParameter(iTimestampProvider, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = iAnalytics;
        this.ColorUtilsCompanion = iFirestore;
        this.FlutterError = iSchedulersFacade;
        this.ColorUtils = customerCache;
        this.IsEnabledMessageCompanion = selectedEnvironment;
        this.ToggleMessageCompanion = iBuildModelProvider;
        this.Messages_gKt = iTimestampProvider;
        this.WakelockPlusApiCompanion = str;
        this.ToggleMessage = new CompositeDisposable();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/logger/FinanceUILogger$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.logger.IFinanceUILogger
    public final void FlutterError(IFinanceEvent... p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int length = p0.length;
        int i2 = WakelockPlusApiCompanion + 91;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = ArtificialStackFrames + 123;
            int i6 = i5 % 128;
            WakelockPlusApiCompanion = i6;
            Object obj = null;
            if (i5 % 2 != 0) {
                boolean z = p0[i4] instanceof FinanceEventAnalytics;
                throw null;
            }
            IFinanceEvent iFinanceEvent = p0[i4];
            if (iFinanceEvent instanceof FinanceEventAnalytics) {
                ColorUtilsCompanion((FinanceEventAnalytics) iFinanceEvent);
            } else if (iFinanceEvent instanceof FinanceEventFirestore) {
                int i7 = i6 + 37;
                ArtificialStackFrames = i7 % 128;
                int i8 = i7 % 2;
                IsEnabledMessage((FinanceEventFirestore) iFinanceEvent);
                if (i8 == 0) {
                    obj.hashCode();
                    throw null;
                }
            } else {
                continue;
            }
        }
    }

    @Override // br.com.xpinc.finance.logger.IFinanceUILogger
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ToggleMessage.ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        this.ToggleMessage.ColorUtilsCompanion();
        int i3 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(final FinanceEventAnalytics p0) {
        int i = 2 % 2;
        IAnalytics.DefaultImpls.IsEnabledMessage(this.IsEnabledMessage, new Function1() { // from class: br.com.xpinc.finance.logger.FinanceUILogger$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 45;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    analyticsParamsColorUtilsCompanion = FinanceUILogger.ColorUtilsCompanion(p0, (AnalyticsImpl.AnalyticsParams) obj);
                    int i4 = 6 / 0;
                } else {
                    analyticsParamsColorUtilsCompanion = FinanceUILogger.ColorUtilsCompanion(p0, (AnalyticsImpl.AnalyticsParams) obj);
                }
                int i5 = ColorUtils + 75;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return analyticsParamsColorUtilsCompanion;
            }
        });
        int i2 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsImpl.AnalyticsParams FlutterError(FinanceEventAnalytics financeEventAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeEventAnalytics, "");
        Intrinsics.checkNotNullParameter(analyticsParams, "");
        analyticsParams.ColorUtils(financeEventAnalytics.getCategory());
        analyticsParams.FlutterError(financeEventAnalytics.getAction());
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = analyticsParams.IsEnabledMessage(financeEventAnalytics.getLabel());
        int i4 = WakelockPlusApiCompanion + 125;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0060 A[PHI: r2 r3 r4 r5
      0x0060: PHI (r2v10 br.com.xpinc.mobile.commons.firestore.IFirestore) = (r2v4 br.com.xpinc.mobile.commons.firestore.IFirestore), (r2v11 br.com.xpinc.mobile.commons.firestore.IFirestore) binds: [B:8:0x004b, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r3v6 java.lang.String) = (r3v2 java.lang.String), (r3v8 java.lang.String) binds: [B:8:0x004b, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:8:0x004b, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r5v5 java.lang.String) = (r5v2 java.lang.String), (r5v8 java.lang.String) binds: [B:8:0x004b, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004d A[PHI: r2 r3 r4 r5 r6
      0x004d: PHI (r2v5 br.com.xpinc.mobile.commons.firestore.IFirestore) = (r2v4 br.com.xpinc.mobile.commons.firestore.IFirestore), (r2v11 br.com.xpinc.mobile.commons.firestore.IFirestore) binds: [B:8:0x004b, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v8 java.lang.String) binds: [B:8:0x004b, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:8:0x004b, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v8 java.lang.String) binds: [B:8:0x004b, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r6v2 br.com.xpinc.mobile.commons.session.customer.data.model.Customer) = 
      (r6v1 br.com.xpinc.mobile.commons.session.customer.data.model.Customer)
      (r6v8 br.com.xpinc.mobile.commons.session.customer.data.model.Customer)
     binds: [B:8:0x004b, B:5:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xpinc.finance.logger.model.FinanceEventFirestore r22) {
        /*
            r21 = this;
            r0 = r21
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.finance.logger.FinanceUILogger.WakelockPlusApiCompanion
            int r2 = r2 + 65
            int r3 = r2 % 128
            br.com.xpinc.finance.logger.FinanceUILogger.ArtificialStackFrames = r3
            int r2 = r2 % r1
            if (r2 != 0) goto L31
            br.com.xpinc.mobile.commons.firestore.IFirestore r2 = r0.ColorUtilsCompanion
            br.com.xpinc.finance.logger.model.IBuildModelProvider r3 = r0.ToggleMessageCompanion
            java.lang.String r3 = r3.ColorUtilsCompanion()
            java.lang.String r4 = r0.WakelockPlusApiCompanion
            br.com.xpinc.mobile.commons.environment.SelectedEnvironment r5 = r0.IsEnabledMessageCompanion
            br.com.xpinc.mobile.commons.environment.Environments r5 = r5.IsEnabledMessageCompanion()
            java.lang.String r5 = r5.FlutterError()
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r6 = r0.ColorUtils
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r6 = r6.ColorUtils()
            r7 = 72
            int r7 = r7 / 0
            if (r6 == 0) goto L60
            goto L4d
        L31:
            br.com.xpinc.mobile.commons.firestore.IFirestore r2 = r0.ColorUtilsCompanion
            br.com.xpinc.finance.logger.model.IBuildModelProvider r3 = r0.ToggleMessageCompanion
            java.lang.String r3 = r3.ColorUtilsCompanion()
            java.lang.String r4 = r0.WakelockPlusApiCompanion
            br.com.xpinc.mobile.commons.environment.SelectedEnvironment r5 = r0.IsEnabledMessageCompanion
            br.com.xpinc.mobile.commons.environment.Environments r5 = r5.IsEnabledMessageCompanion()
            java.lang.String r5 = r5.FlutterError()
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r6 = r0.ColorUtils
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r6 = r6.ColorUtils()
            if (r6 == 0) goto L60
        L4d:
            int r7 = br.com.xpinc.finance.logger.FinanceUILogger.ArtificialStackFrames
            int r7 = r7 + 119
            int r8 = r7 % 128
            br.com.xpinc.finance.logger.FinanceUILogger.WakelockPlusApiCompanion = r8
            int r7 = r7 % r1
            java.lang.String r1 = r6.getAccount()
        L5a:
            r16 = r1
            r10 = r3
            r8 = r4
            r9 = r5
            goto L6f
        L60:
            int r6 = br.com.xpinc.finance.logger.FinanceUILogger.ArtificialStackFrames
            int r6 = r6 + 65
            int r7 = r6 % 128
            br.com.xpinc.finance.logger.FinanceUILogger.WakelockPlusApiCompanion = r7
            int r6 = r6 % r1
            if (r6 == 0) goto L6d
            int r1 = r1 / 3
        L6d:
            r1 = 0
            goto L5a
        L6f:
            br.com.xpinc.finance.logger.model.ITimestampProvider r1 = r0.Messages_gKt
            java.lang.String r18 = r1.IsEnabledMessage()
            r7 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r19 = 1521(0x5f1, float:2.131E-42)
            r20 = 0
            r6 = r22
            br.com.xpinc.finance.logger.model.FinanceEventFirestore r1 = br.com.xpinc.finance.logger.model.FinanceEventFirestore.copy$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            java.util.HashMap r1 = r1.toField()
            java.lang.String r3 = "userTracking/"
            io.reactivex.Single r1 = r2.IsEnabledMessage(r3, r1)
            br.com.xpinc.finance.financecomponents.patterns.facade.ISchedulersFacade r2 = r0.FlutterError
            io.reactivex.Scheduler r2 = r2.IsEnabledMessageCompanion()
            io.reactivex.Single r1 = r1.subscribeOn(r2)
            io.reactivex.disposables.Disposable r1 = r1.subscribe()
            io.reactivex.disposables.CompositeDisposable r2 = r0.ToggleMessage
            r2.ColorUtilsCompanion(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.logger.FinanceUILogger.IsEnabledMessage(br.com.xpinc.finance.logger.model.FinanceEventFirestore):void");
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsImpl.AnalyticsParams ColorUtilsCompanion(FinanceEventAnalytics financeEventAnalytics, AnalyticsImpl.AnalyticsParams analyticsParams) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FlutterError(financeEventAnalytics, analyticsParams);
        int i4 = WakelockPlusApiCompanion + 89;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
