package com.dynatrace.android.agent.data;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.RageTapConfiguration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.dynatrace.android.agent.util.Utility;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class Session {
    private static final int SELF_MONITORING_SESSION_LIMIT = 20;
    static final int TC_MAX_VALUE = 100;
    private volatile long lastInteractionTime;
    private PrivacyRules privacyRules;
    private final RageTapConfiguration rageTapConfiguration;
    private Random random;
    public long sessionId;
    public final long sessionStartTime;
    public String userTag;
    public long visitorId;
    private static final String TAG = Global.LOG_PREFIX + "Session";
    static RandomFactory randomFactory = new RandomFactory();
    private static volatile Session currentSession = null;
    public int sequenceNumber = 0;
    public int multiplicity = -1;
    public String srBasicParam = null;
    private SessionState state = SessionState.CREATED;
    private boolean isGrailEventsShouldBeCaptured = false;
    private volatile int selfMonitoringCount = 0;

    public static Session determineActiveSessionForInternalEvent() {
        return currentSession;
    }

    public void addSelfMonitoringEvent() {
        this.selfMonitoringCount++;
    }

    public PrivacyRules getPrivacyRules() {
        return this.privacyRules;
    }

    public RageTapConfiguration getRageTapConfiguration() {
        return this.rageTapConfiguration;
    }

    public long getSessionStartTime() {
        return this.sessionStartTime;
    }

    public String getUserTag() {
        return this.userTag;
    }

    @Deprecated
    public void internalSetPrivacyRules(PrivacyRules privacyRules) {
        this.privacyRules = privacyRules;
    }

    public boolean isGrailEventsShouldBeCaptured() {
        return this.isGrailEventsShouldBeCaptured;
    }

    public boolean isSelfMonitoringLimitReached() {
        return this.selfMonitoringCount >= 20;
    }

    public void setGrailEventsShouldBeCaptured(boolean z) {
        this.isGrailEventsShouldBeCaptured = z;
    }

    public void setUserTag(String str) {
        this.userTag = str;
    }

    public Session(long j, Random random, PrivacyRules privacyRules, RageTapConfiguration rageTapConfiguration) {
        this.sessionStartTime = j;
        this.lastInteractionTime = j;
        this.random = random;
        this.privacyRules = privacyRules;
        this.rageTapConfiguration = rageTapConfiguration;
    }

    public static Session startNewSessionIfNeeded(PrivacyRules privacyRules) {
        if (currentSession == null) {
            synchronized (Session.class) {
                if (currentSession == null) {
                    return startNewSession(privacyRules);
                }
            }
        }
        return currentSession;
    }

    public static void startNewSessionIfNeeded(PrivacyRules privacyRules, boolean z) {
        if (currentSession == null) {
            synchronized (Session.class) {
                if (currentSession == null) {
                    startNewSession(privacyRules).setGrailEventsShouldBeCaptured(z);
                }
            }
        }
    }

    public static Session startNewSession(PrivacyRules privacyRules) {
        return startNewSession(privacyRules, TimeLineProvider.getSystemTime());
    }

    public static void startNewSession(PrivacyRules privacyRules, boolean z) {
        startNewSession(privacyRules, TimeLineProvider.getSystemTime()).setGrailEventsShouldBeCaptured(z);
    }

    public static Session startNewSession(PrivacyRules privacyRules, long j) {
        ServerConfiguration serverConfiguration = AdkSettings.getInstance().getServerConfiguration();
        boolean zIsGrailEventsShouldBeCaptured = currentSession != null ? currentSession.isGrailEventsShouldBeCaptured() : false;
        currentSession = new Session(j, randomFactory.generateRandom(), privacyRules, serverConfiguration.getRageTapConfiguration());
        currentSession.setGrailEventsShouldBeCaptured(zIsGrailEventsShouldBeCaptured);
        return currentSession;
    }

    public static Session currentSession() {
        return currentSession != null ? currentSession : startNewSessionIfNeeded(PrivacyRules.PRIVACY_MODE_DEACTIVATED);
    }

    public static Session determineActiveSession(boolean z, long j) {
        Session sessionCurrentSession = currentSession();
        if (!z) {
            SessionSplitConfiguration sessionSplitConfiguration = AdkSettings.getInstance().getSessionSplitConfiguration();
            if (sessionCurrentSession.lastInteractionTime + sessionSplitConfiguration.getInactivityTimeoutMs() < j || sessionCurrentSession.sessionStartTime + sessionSplitConfiguration.getMaxSessionDurationMs() < j) {
                Core.startNewSession(true, sessionCurrentSession.getPrivacyRules(), j);
                if (sessionCurrentSession.getUserTag() != null) {
                    currentSession.setUserTag(sessionCurrentSession.userTag);
                    Core.reportUserTag(currentSession);
                }
                sessionCurrentSession = currentSession;
            }
        }
        sessionCurrentSession.lastInteractionTime = j;
        return sessionCurrentSession;
    }

    public static Session determineActiveSession(boolean z) {
        return determineActiveSession(z, TimeLineProvider.getSystemTime());
    }

    public long getRunningTime() {
        return TimeLineProvider.getSystemTime() - this.sessionStartTime;
    }

    public void updateLastInteractionTime(long j) {
        synchronized (this) {
            if (j > this.lastInteractionTime) {
                this.lastInteractionTime = j;
            }
        }
    }

    public void handleTrafficLimitation(ServerConfiguration serverConfiguration) {
        if (this.state != SessionState.CREATED) {
            return;
        }
        int multiplicity = serverConfiguration.getMultiplicity();
        this.multiplicity = multiplicity;
        boolean zRollDice = multiplicity > 0;
        if (!zRollDice && Global.DEBUG) {
            Utility.zlogD(TAG, "Session disabled by overload prevention (mp=0)");
        }
        if (zRollDice && !(zRollDice = rollDice(100, serverConfiguration.getTrafficControlPercentage())) && Global.DEBUG) {
            Utility.zlogD(TAG, "Session disabled by traffic control: tc=" + serverConfiguration.getTrafficControlPercentage());
        }
        this.state = zRollDice ? SessionState.ENABLED : SessionState.DISABLED;
    }

    private boolean rollDice(int i, int i2) {
        return this.random.nextInt(i) < i2;
    }

    public boolean isConfigurationApplied() {
        return this.state.isConfigurationApplied();
    }

    public boolean isActive() {
        return this.state.isActive();
    }
}
