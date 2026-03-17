package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.SessionReplayComponentProvider;
import com.dynatrace.android.agent.UserActionModifier;
import com.dynatrace.android.agent.comm.CommunicationProblemListener;
import com.google.maps.android.BuildConfig;
import java.security.KeyStore;
import java.util.Arrays;
import javax.net.ssl.KeyManager;

/* JADX INFO: loaded from: classes.dex */
public class Configuration {
    public final boolean activityMonitoring;
    public final String appIdEncoded;
    public final String applicationId;
    public final boolean applicationMonitoring;
    public final boolean autoStart;
    public final UserActionModifier autoUserActionModifier;
    public final String beaconUrl;
    public final boolean certificateValidation;
    public final CommunicationProblemListener communicationProblemListener;
    public final boolean crashReporting;
    public final boolean debugLogLevel;
    public final boolean fileDomainCookies;
    public final int graceTime;
    public final boolean hybridApp;
    public final InstrumentationFlavor instrumentationFlavor;
    public final boolean isRageTapDetectionEnabled;
    public final KeyManager[] keyManagers;
    public final KeyStore keyStore;
    public final AgentMode mode;
    public final String[] monitoredDomains;
    public final String[] monitoredHttpsDomains;
    public final boolean namePrivacy;
    public final boolean sendEmptyAction;
    public final SessionReplayComponentProvider sessionReplayComponentProvider;
    public final boolean startupLoadBalancing;
    public final boolean userOptIn;
    public final int waitTime;
    public final boolean webRequestTiming;

    public String getServerUrl() {
        return this.beaconUrl;
    }

    Configuration(String str, String str2, String str3, AgentMode agentMode, boolean z, KeyStore keyStore, KeyManager[] keyManagerArr, int i, int i2, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String[] strArr, String[] strArr2, boolean z8, boolean z9, boolean z10, boolean z11, CommunicationProblemListener communicationProblemListener, boolean z12, boolean z13, InstrumentationFlavor instrumentationFlavor, SessionReplayComponentProvider sessionReplayComponentProvider, boolean z14, UserActionModifier userActionModifier) {
        this.applicationId = str;
        this.appIdEncoded = str2;
        this.beaconUrl = str3;
        this.mode = agentMode;
        this.certificateValidation = z;
        this.keyStore = keyStore;
        this.keyManagers = keyManagerArr;
        this.graceTime = i;
        this.waitTime = i2;
        this.sendEmptyAction = z2;
        this.namePrivacy = z3;
        this.applicationMonitoring = z4;
        this.activityMonitoring = z5;
        this.crashReporting = z6;
        this.webRequestTiming = z7;
        this.monitoredDomains = strArr;
        this.monitoredHttpsDomains = strArr2;
        this.hybridApp = z8;
        this.fileDomainCookies = z9;
        this.debugLogLevel = z10;
        this.autoStart = z11;
        this.communicationProblemListener = communicationProblemListener;
        this.userOptIn = z12;
        this.startupLoadBalancing = z13;
        this.instrumentationFlavor = instrumentationFlavor;
        this.sessionReplayComponentProvider = sessionReplayComponentProvider;
        this.isRageTapDetectionEnabled = z14;
        this.autoUserActionModifier = userActionModifier;
    }

    private static String objectToString(Object obj) {
        if (obj == null) {
            return BuildConfig.TRAVIS;
        }
        return obj.getClass().getName() + "@" + System.identityHashCode(obj);
    }

    public String toString() {
        return "Configuration{applicationId='" + this.applicationId + "', appIdEncoded='" + this.appIdEncoded + "', beaconUrl='" + this.beaconUrl + "', mode=" + this.mode + ", certificateValidation=" + this.certificateValidation + ", keyStore=" + this.keyStore + ", keyManagers=" + Arrays.toString(this.keyManagers) + ", graceTime=" + this.graceTime + ", waitTime=" + this.waitTime + ", sendEmptyAction=" + this.sendEmptyAction + ", namePrivacy=" + this.namePrivacy + ", applicationMonitoring=" + this.applicationMonitoring + ", activityMonitoring=" + this.activityMonitoring + ", crashReporting=" + this.crashReporting + ", webRequestTiming=" + this.webRequestTiming + ", monitoredDomains=" + Arrays.toString(this.monitoredDomains) + ", monitoredHttpsDomains=" + Arrays.toString(this.monitoredHttpsDomains) + ", hybridApp=" + this.hybridApp + ", fileDomainCookies=" + this.fileDomainCookies + ", debugLogLevel=" + this.debugLogLevel + ", autoStart=" + this.autoStart + ", communicationProblemListener=" + objectToString(this.communicationProblemListener) + ", userOptIn=" + this.userOptIn + ", startupLoadBalancing=" + this.startupLoadBalancing + ", instrumentationFlavor=" + this.instrumentationFlavor + ", sessionReplayComponentProvider=" + this.sessionReplayComponentProvider + ", isRageTapDetectionEnabled=" + this.isRageTapDetectionEnabled + ", autoUserActionModifier=" + objectToString(this.autoUserActionModifier) + '}';
    }
}
