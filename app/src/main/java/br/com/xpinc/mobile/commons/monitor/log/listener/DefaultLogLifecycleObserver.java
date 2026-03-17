package br.com.xpinc.mobile.commons.monitor.log.listener;

import android.app.Application;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0016\u0010\u0013\u001a\u00020\u00168\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver;", "Landroidx/lifecycle/LifecycleObserver;", "Landroid/app/Application;", "p0", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p1", "", "p2", "p3", "<init>", "(Landroid/app/Application;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Ljava/lang/String;Ljava/lang/String;)V", "", "onAppCreate", "()V", "ColorUtils", "ColorUtilsCompanion", "FlutterError", "Landroid/app/Application;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver$DefaultLogApplicationObserverState;", "Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver$DefaultLogApplicationObserverState;", "DefaultLogApplicationObserverState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultLogLifecycleObserver implements LifecycleObserver {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final FirebaseRemoteConfig ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final Application FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public DefaultLogApplicationObserverState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    @Inject
    public DefaultLogLifecycleObserver(Application application, FirebaseRemoteConfig firebaseRemoteConfig, String str, String str2) {
        Intrinsics.checkNotNullParameter(application, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.FlutterError = application;
        this.ColorUtils = firebaseRemoteConfig;
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = str2;
        this.IsEnabledMessageCompanion = DefaultLogApplicationObserverState.None.INSTANCE;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onAppCreate() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            ColorUtilsCompanion();
            int i3 = ToggleMessage + 9;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 95 / 0;
                return;
            }
            return;
        }
        ColorUtils();
        ColorUtilsCompanion();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.monitor.log.listener.DefaultLogLifecycleObserver.ToggleMessage
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.monitor.log.listener.DefaultLogLifecycleObserver.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = "is_dynatrace_enabled"
            r3 = 0
            if (r1 != 0) goto L1c
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r5.ColorUtils
            boolean r1 = r1.getBoolean(r2)
            r2 = 7
            int r2 = r2 / r3
            if (r1 == 0) goto L52
            goto L24
        L1c:
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r5.ColorUtils
            boolean r1 = r1.getBoolean(r2)
            if (r1 == 0) goto L52
        L24:
            com.dynatrace.android.agent.conf.DynatraceConfigurationBuilder r1 = new com.dynatrace.android.agent.conf.DynatraceConfigurationBuilder
            java.lang.String r2 = r5.ColorUtilsCompanion
            java.lang.String r4 = r5.IsEnabledMessage
            r1.<init>(r2, r4)
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r2 = r5.ColorUtils
            java.lang.String r4 = "is_dynatrace_user_optin_enabled"
            boolean r2 = r2.getBoolean(r4)
            com.dynatrace.android.agent.conf.ConfigurationBuilder r1 = r1.withUserOptIn(r2)
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r2 = r5.ColorUtils
            java.lang.String r4 = "is_dynatrace_crash_reporting_enabled"
            boolean r2 = r2.getBoolean(r4)
            com.dynatrace.android.agent.conf.ConfigurationBuilder r1 = r1.withCrashReporting(r2)
            com.dynatrace.android.agent.conf.ConfigurationBuilder r1 = r1.withDebugLogging(r3)
            com.dynatrace.android.agent.conf.Configuration r1 = r1.buildConfiguration()
            android.app.Application r2 = r5.FlutterError
            com.dynatrace.android.agent.Dynatrace.startup(r2, r1)
        L52:
            int r1 = br.com.xpinc.mobile.commons.monitor.log.listener.DefaultLogLifecycleObserver.WakelockPlusApiCompanion
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.monitor.log.listener.DefaultLogLifecycleObserver.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L60
            r0 = 14
            int r0 = r0 / r3
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.monitor.log.listener.DefaultLogLifecycleObserver.ColorUtils():void");
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.IsEnabledMessageCompanion = new DefaultLogApplicationObserverState.Toggles(this.ColorUtils.getBoolean("is_dynatrace_enabled"), this.ColorUtils.getBoolean("is_dynatrace_user_optin_enabled"), this.ColorUtils.getBoolean("is_dynatrace_crash_reporting_enabled"));
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver$DefaultLogApplicationObserverState;", "", "<init>", "()V", CoreConstants.Wrapper.Name.NONE, "Toggles", "Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver$DefaultLogApplicationObserverState$None;", "Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver$DefaultLogApplicationObserverState$Toggles;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class DefaultLogApplicationObserverState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver$DefaultLogApplicationObserverState$None;", "Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver$DefaultLogApplicationObserverState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class None extends DefaultLogApplicationObserverState {
            private static int ColorUtilsCompanion = 0;
            public static final None INSTANCE = new None();
            private static int IsEnabledMessageCompanion = 1;

            private None() {
                super(null);
            }

            static {
                int i = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i % 128;
                if (i % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        private DefaultLogApplicationObserverState() {
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver$DefaultLogApplicationObserverState$Toggles;", "Lbr/com/xpinc/mobile/commons/monitor/log/listener/DefaultLogLifecycleObserver$DefaultLogApplicationObserverState;", "", "p0", "p1", "p2", "<init>", "(ZZZ)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Toggles extends DefaultLogApplicationObserverState {
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final boolean IsEnabledMessageCompanion;
            private final boolean FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final boolean ColorUtilsCompanion;

            public Toggles(boolean z, boolean z2, boolean z3) {
                super(null);
                this.FlutterError = z;
                this.IsEnabledMessageCompanion = z2;
                this.ColorUtilsCompanion = z3;
            }

            public final String toString() {
                int i = 2 % 2;
                boolean z = this.FlutterError;
                boolean z2 = this.IsEnabledMessageCompanion;
                boolean z3 = this.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("Toggles(FlutterError=");
                sb.append(z);
                sb.append(", IsEnabledMessageCompanion=");
                sb.append(z2);
                sb.append(", ColorUtilsCompanion=");
                sb.append(z3);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 113;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtils + 11;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iM = (((UByte$$ExternalSyntheticBackport0.m(this.FlutterError) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
                int i4 = ColorUtils + 47;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return iM;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Toggles)) {
                    return false;
                }
                Toggles toggles = (Toggles) p0;
                if (this.FlutterError != toggles.FlutterError) {
                    int i2 = ColorUtils + 109;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    return false;
                }
                if (this.IsEnabledMessageCompanion == toggles.IsEnabledMessageCompanion) {
                    return this.ColorUtilsCompanion == toggles.ColorUtilsCompanion;
                }
                int i4 = ColorUtils + 107;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
        }

        public /* synthetic */ DefaultLogApplicationObserverState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
