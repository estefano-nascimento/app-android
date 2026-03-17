package com.google.crypto.tink.internal;

import com.google.crypto.tink.Parameters;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class MutableParametersRegistry {
    private static final MutableParametersRegistry globalInstance = new MutableParametersRegistry();
    private final Map<String, Parameters> parametersMap = new HashMap();

    MutableParametersRegistry() {
    }

    public final void put(String str, Parameters parameters) throws GeneralSecurityException {
        synchronized (this) {
            if (this.parametersMap.containsKey(str)) {
                if (this.parametersMap.get(str).equals(parameters)) {
                    return;
                }
                StringBuilder sb = new StringBuilder("Parameters object with name ");
                sb.append(str);
                sb.append(" already exists (");
                sb.append(this.parametersMap.get(str));
                sb.append("), cannot insert ");
                sb.append(parameters);
                throw new GeneralSecurityException(sb.toString());
            }
            this.parametersMap.put(str, parameters);
        }
    }

    public final Parameters get(String str) throws GeneralSecurityException {
        Parameters parameters;
        synchronized (this) {
            if (this.parametersMap.containsKey(str)) {
                parameters = this.parametersMap.get(str);
            } else {
                StringBuilder sb = new StringBuilder("Name ");
                sb.append(str);
                sb.append(" does not exist");
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return parameters;
    }

    public final void putAll(Map<String, Parameters> map) throws GeneralSecurityException {
        synchronized (this) {
            for (Map.Entry<String, Parameters> entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }
    }

    public final List<String> getNames() {
        List<String> listUnmodifiableList;
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.parametersMap.keySet());
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return listUnmodifiableList;
    }

    public static MutableParametersRegistry globalInstance() {
        return globalInstance;
    }
}
