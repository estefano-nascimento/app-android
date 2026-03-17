package com.dynatrace.android.agent;

import android.content.Context;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.PreferencesManager;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.ServerConfigurationManager;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.dynatrace.android.agent.util.Utility;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class AdkSettings {
    public static final int GLOBAL_CHAR_LIMIT = 250;
    static final String ONE_AGENT_PROTOCOL_VERSION = "3";
    public static final String PLATFORM_TYPE_MOBILE = "0";
    public static final int SELF_MONITORING_PAYLOAD_CHAR_LIMIT = 1000;
    public static final String TECHNOLOGY_TYPE = "maandroid";
    private AgentStateListener agentStateListener;
    private Configuration configuration;
    private Context context;
    private volatile ServerConfiguration serverConfiguration;
    private static final String LOGTAG = Global.LOG_PREFIX + "AdkSettings";
    public static String appIdEncoded = "";
    public static String applName = "";
    public static String applIdentifier = "";
    private static AdkSettings theInstance = new AdkSettings();
    public AtomicBoolean newVisitorSentPending = new AtomicBoolean(false);
    public AtomicBoolean newVisitorSent = new AtomicBoolean(true);
    public int serverId = 1;
    public PreferencesManager preferencesManager = null;
    boolean hybridApp = false;

    static String getADKName() {
        return "Dynatrace OneAgent (Android)";
    }

    public static AdkSettings getInstance() {
        return theInstance;
    }

    public final AgentStateListener getAgentStateListener() {
        return this.agentStateListener;
    }

    public final Configuration getConfiguration() {
        return this.configuration;
    }

    public final Context getContext() {
        return this.context;
    }

    public final ServerConfiguration getServerConfiguration() {
        return this.serverConfiguration;
    }

    public final void setAgentStateListener(AgentStateListener agentStateListener) {
        this.agentStateListener = agentStateListener;
    }

    private AdkSettings() {
        switchServerConfiguration(new ServerConfiguration.Builder().withServerId(1).build());
    }

    public final void setup(Configuration configuration, Context context) {
        this.configuration = configuration;
        this.hybridApp = configuration.hybridApp;
        if (context == null || this.context == context.getApplicationContext()) {
            return;
        }
        this.context = context;
        String string = context.getApplicationInfo().loadLabel(this.context.getPackageManager()).toString();
        applName = string;
        applName = Utility.truncateString(string, 250);
        applIdentifier = this.context.getPackageName();
        PreferencesManager preferencesManagerCreatePreferencesManager = PreferencesManager.createPreferencesManager(this.context, new ServerConfigurationManager(configuration.appIdEncoded));
        this.preferencesManager = preferencesManagerCreatePreferencesManager;
        this.newVisitorSent.set(preferencesManagerCreatePreferencesManager.getNewVisitorFlag());
    }

    public final void setNewVisitorSent(boolean z) {
        this.newVisitorSent.set(z);
        this.preferencesManager.setNewVisitorSent(z);
    }

    public final void switchServerConfiguration(ServerConfiguration serverConfiguration) {
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "switching settings: " + serverConfiguration);
        }
        this.serverConfiguration = serverConfiguration;
    }

    public final SessionSplitConfiguration getSessionSplitConfiguration() {
        return this.serverConfiguration.getSessionSplitConfiguration();
    }
}
