package br.com.xpinc.mobile.commons.monitor.log.logger.dynatrace;

import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import br.com.xpinc.mobile.commons.monitor.log.logger.model.LogEvent;
import br.com.xpinc.mobile.commons.monitor.log.logger.model.StackTraceErrorEvent;
import com.dynatrace.android.agent.DTXAction;
import com.dynatrace.android.agent.Dynatrace;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\b\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/logger/dynatrace/DynatraceLoggerImpl;", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/Logger;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/StackTraceErrorEvent;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/StackTraceErrorEvent;)V", "Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/LogEvent;", "Lkotlin/Function1;", "Lcom/dynatrace/android/agent/DTXAction;", "p1", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/LogEvent;Lkotlin/jvm/functions/Function1;)V", "(Lcom/dynatrace/android/agent/DTXAction;Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/LogEvent;)V", "", "IsEnabledMessageCompanion", "()Z", "FlutterError", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynatraceLoggerImpl implements Logger {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessageCompanion;

    @Inject
    public DynatraceLoggerImpl(FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.IsEnabledMessageCompanion = firebaseRemoteConfig;
    }

    @Override // br.com.xpinc.mobile.commons.monitor.log.logger.Logger
    public final void ColorUtilsCompanion(StackTraceErrorEvent p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (IsEnabledMessageCompanion()) {
            Dynatrace.reportError(p0.getMessage(), p0.getThrowable());
            int i2 = IsEnabledMessageCompanion + 125;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
    }

    public final void IsEnabledMessage(LogEvent p0, Function1<? super DTXAction, Unit> p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessageCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (IsEnabledMessageCompanion()) {
            int i3 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            DTXAction dTXActionEnterAction = Dynatrace.enterAction(p0.getMessage());
            Intrinsics.checkNotNull(dTXActionEnterAction);
            ColorUtilsCompanion(dTXActionEnterAction, p0);
            p1.invoke(dTXActionEnterAction);
            dTXActionEnterAction.leaveAction();
        }
    }

    private static void ColorUtilsCompanion(DTXAction p0, LogEvent p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            p1.getErrorCode();
            obj.hashCode();
            throw null;
        }
        Integer errorCode = p1.getErrorCode();
        if (errorCode != null) {
            p0.reportError(p1.getMessage(), errorCode.intValue());
        }
        p0.reportValue("business_service", p1.getBusinessService());
        p0.reportValue("ComponentId", p1.getTechnicalService());
        p0.reportValue("technical_service", p1.getTechnicalService());
        int i3 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.getBoolean("is_dynatrace_enabled");
            throw null;
        }
        boolean z = this.IsEnabledMessageCompanion.getBoolean("is_dynatrace_enabled");
        int i3 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return z;
        }
        throw null;
    }
}
