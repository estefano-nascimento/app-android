package com.dynatrace.android.agent.comm;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.Version;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.ServerConfigurationParser;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class RequestExecutor {
    public static final String APPMON_DEFAULT_MONITOR = "dynaTraceMonitor";
    private static final int BEACON_MAX_ATTEMPTS = 3;
    private static final String TAG = Global.LOG_PREFIX + "RequestExecutor";
    private CommHandler commHandler;
    private Configuration configuration;
    private AtomicInteger failedBeaconAttempts = new AtomicInteger(0);
    private String monitor;
    private String serverUrl;
    private ServerConfigurationParser settingsParser;

    public RequestExecutor(CommHandler commHandler, Configuration configuration, ServerConfigurationParser serverConfigurationParser) {
        this.configuration = configuration;
        this.commHandler = commHandler;
        this.settingsParser = serverConfigurationParser;
        if (configuration.mode == AgentMode.SAAS) {
            this.serverUrl = configuration.getServerUrl();
            return;
        }
        this.monitor = AdkSettings.getInstance().preferencesManager.getBeacon();
        this.serverUrl = configuration.getServerUrl() + "/" + this.monitor;
    }

    String getUriParms(ServerConfiguration serverConfiguration, boolean z, int i, long j, long j2) {
        StringBuilder sb = new StringBuilder(this.serverUrl);
        sb.append("?type=m&srvid=");
        sb.append(i);
        sb.append("&app=");
        sb.append(AdkSettings.appIdEncoded);
        sb.append("&va=");
        sb.append(Utility.urlEncode(Version.getFullVersion()));
        sb.append("&tt=maandroid&pt=0");
        if (this.configuration.mode == AgentMode.SAAS) {
            sb.append("&resp=json&cts=");
            sb.append(serverConfiguration.getTimestamp());
        }
        if (z) {
            sb.append("&ns=1");
        }
        sb.append("&si=");
        sb.append(j);
        sb.append(Global.UNDERSCORE);
        sb.append(j2);
        return sb.toString();
    }

    public ServerConfiguration sendBeacon(ServerConfiguration serverConfiguration, boolean z, int i, Session session) throws Exception {
        return handleBeaconRequest(serverConfiguration, z, null, i, session.visitorId, session.sessionId, false);
    }

    public ServerConfiguration sendData(ServerConfiguration serverConfiguration, String str, int i, long j, long j2, boolean z) throws Exception {
        return handleBeaconRequest(serverConfiguration, false, str, i, j, j2, z);
    }

    private ServerConfiguration handleBeaconRequest(ServerConfiguration serverConfiguration, boolean z, String str, int i, long j, long j2, boolean z2) throws Exception {
        HttpResponse httpResponseExecuteRequest = this.commHandler.executeRequest(getUriParms(serverConfiguration, z, i, j, j2), str, z2);
        if (httpResponseExecuteRequest.isSuccessful()) {
            return processConfigResponse(serverConfiguration, httpResponseExecuteRequest);
        }
        if (httpResponseExecuteRequest.responseCode == 404) {
            handleInvalidBeacon();
        }
        throw new InvalidResponseException("invalid response code " + httpResponseExecuteRequest.responseCode, httpResponseExecuteRequest);
    }

    ServerConfiguration processConfigResponse(ServerConfiguration serverConfiguration, HttpResponse httpResponse) throws InvalidResponseException {
        if (httpResponse == null || httpResponse.body == null) {
            throw new InvalidResponseException("no message body", httpResponse);
        }
        if (httpResponse.body.startsWith("{")) {
            if (this.configuration.mode == AgentMode.APP_MON) {
                throw new InvalidResponseException("invalid configuration format", httpResponse);
            }
            try {
                return this.settingsParser.fromJSON(serverConfiguration, httpResponse.body);
            } catch (InvalidConfigurationException | ClassCastException | JSONException e) {
                throw new InvalidResponseException("invalid message protocol", e, httpResponse);
            }
        }
        Map<String, String> keyValueString = Utility.parseKeyValueString(httpResponse.body);
        if (keyValueString == null || !"m".equals(keyValueString.get("type"))) {
            throw new InvalidResponseException("invalid message protocol", httpResponse);
        }
        ServerConfiguration serverConfigurationFromMap = this.settingsParser.fromMap(keyValueString, this.configuration.mode);
        if (this.configuration.mode == AgentMode.APP_MON) {
            setMonitor(keyValueString.get("bn"));
        }
        return serverConfigurationFromMap;
    }

    private void setMonitor(String str) {
        if (str == null || str.length() <= 0 || this.failedBeaconAttempts.get() > 3) {
            str = APPMON_DEFAULT_MONITOR;
        } else if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Setting dtMonitor: %s attempt: %s ", str, Integer.valueOf(this.failedBeaconAttempts.get())));
        }
        if (str.equals(this.monitor)) {
            return;
        }
        this.monitor = str;
        this.serverUrl = this.configuration.getServerUrl() + "/" + this.monitor;
        AdkSettings.getInstance().preferencesManager.setBeacon(this.monitor);
    }

    public void resetBeaconRetries() {
        this.failedBeaconAttempts.set(0);
    }

    private void handleInvalidBeacon() {
        if (this.configuration.mode != AgentMode.APP_MON || APPMON_DEFAULT_MONITOR.equals(this.monitor)) {
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Resetting beacon signal (%s) to (%s)", this.monitor, APPMON_DEFAULT_MONITOR));
        }
        this.monitor = APPMON_DEFAULT_MONITOR;
        AdkSettings.getInstance().preferencesManager.removeBeacon();
        this.failedBeaconAttempts.incrementAndGet();
    }
}
