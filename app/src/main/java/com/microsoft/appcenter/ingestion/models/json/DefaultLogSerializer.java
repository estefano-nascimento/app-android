package com.microsoft.appcenter.ingestion.models.json;

import com.microsoft.appcenter.ingestion.models.Log;
import com.microsoft.appcenter.ingestion.models.LogContainer;
import com.microsoft.appcenter.utils.AppCenterLog;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultLogSerializer implements LogSerializer {
    private static final String LOGS = "logs";
    private final Map<String, LogFactory> mLogFactories = new HashMap();

    private JSONStringer writeLog(JSONStringer jSONStringer, Log log) throws JSONException {
        jSONStringer.object();
        log.write(jSONStringer);
        jSONStringer.endObject();
        return jSONStringer;
    }

    private Log readLog(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("type");
        LogFactory logFactory = this.mLogFactories.get(string);
        if (logFactory == null) {
            StringBuilder sb = new StringBuilder("Unknown log type: ");
            sb.append(string);
            throw new JSONException(sb.toString());
        }
        Log logIsEnabledMessage = logFactory.IsEnabledMessage();
        logIsEnabledMessage.read(jSONObject);
        return logIsEnabledMessage;
    }

    @Override // com.microsoft.appcenter.ingestion.models.json.LogSerializer
    public String serializeLog(Log log) throws JSONException {
        return writeLog(new JSONStringer(), log).toString();
    }

    @Override // com.microsoft.appcenter.ingestion.models.json.LogSerializer
    public Log deserializeLog(String str) throws JSONException {
        return readLog(new JSONObject(str));
    }

    @Override // com.microsoft.appcenter.ingestion.models.json.LogSerializer
    public String serializeContainer(LogContainer logContainer) throws JSONException {
        JSONStringer jSONStringer;
        if (AppCenterLog.ColorUtils() <= 2) {
            try {
                Constructor declaredConstructor = JSONStringer.class.getDeclaredConstructor(Integer.TYPE);
                declaredConstructor.setAccessible(true);
                jSONStringer = (JSONStringer) declaredConstructor.newInstance(2);
            } catch (Exception unused) {
                AppCenterLog.ColorUtilsCompanion();
                jSONStringer = null;
            }
        } else {
            jSONStringer = null;
        }
        if (jSONStringer == null) {
            jSONStringer = new JSONStringer();
        }
        jSONStringer.object();
        jSONStringer.key(LOGS).array();
        Iterator<Log> it = logContainer.getLogs().iterator();
        while (it.hasNext()) {
            writeLog(jSONStringer, it.next());
        }
        jSONStringer.endArray();
        jSONStringer.endObject();
        return jSONStringer.toString();
    }

    public LogContainer deserializeContainer(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        LogContainer logContainer = new LogContainer();
        JSONArray jSONArray = jSONObject.getJSONArray(LOGS);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(readLog(jSONArray.getJSONObject(i)));
        }
        logContainer.setLogs(arrayList);
        return logContainer;
    }

    @Override // com.microsoft.appcenter.ingestion.models.json.LogSerializer
    public void addLogFactory(String str, LogFactory logFactory) {
        this.mLogFactories.put(str, logFactory);
    }
}
