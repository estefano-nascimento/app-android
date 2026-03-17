package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class Surface implements Serializable {
    private static final String LOG_TAG = "Messaging";
    private static final String SELF_TAG = "Surface";
    private static final String SURFACE_BASE = "mobileapp://";
    private static final String UNKNOWN_SURFACE = "unknown";
    private static final String URI_KEY = "uri";
    private String uri;

    public Surface(String str) {
        this(false, str);
    }

    public Surface() {
        String string;
        if (StringUtils.isNullOrEmpty(ServiceProvider.getInstance().getDeviceInfoService().getApplicationPackageName())) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder(SURFACE_BASE);
            sb.append(ServiceProvider.getInstance().getDeviceInfoService().getApplicationPackageName());
            string = sb.toString();
        }
        this(true, string);
    }

    private Surface(boolean z, String str) {
        String string = "unknown";
        if (!z) {
            String applicationPackageName = ServiceProvider.getInstance().getDeviceInfoService().getApplicationPackageName();
            if (!StringUtils.isNullOrEmpty(applicationPackageName)) {
                if (StringUtils.isNullOrEmpty(str)) {
                    StringBuilder sb = new StringBuilder(SURFACE_BASE);
                    sb.append(applicationPackageName);
                    string = sb.toString();
                } else {
                    StringBuilder sb2 = new StringBuilder(SURFACE_BASE);
                    sb2.append(applicationPackageName);
                    sb2.append(File.separator);
                    sb2.append(str);
                    string = sb2.toString();
                }
            }
            this.uri = string;
            return;
        }
        this.uri = StringUtils.isNullOrEmpty(str) ? "unknown" : str;
    }

    public boolean isValid() {
        try {
            new URI(this.uri);
            return this.uri.startsWith(SURFACE_BASE);
        } catch (URISyntaxException unused) {
            Log.warning("Messaging", SELF_TAG, "Invalid surface URI found: %s", this.uri);
            return false;
        }
    }

    public int hashCode() {
        return this.uri.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Surface) {
            return ((Surface) obj).getUri().equals(this.uri);
        }
        return false;
    }

    static Surface fromUriString(String str) {
        Surface surface = new Surface(true, str);
        if (surface.isValid()) {
            return surface;
        }
        return null;
    }

    public Map<String, Object> toEventData() {
        HashMap map = new HashMap();
        map.put(URI_KEY, this.uri);
        return map;
    }

    public static Surface fromEventData(Map<String, Object> map) {
        if (MapUtils.isNullOrEmpty(map) || !map.containsKey(URI_KEY)) {
            Log.debug("Messaging", SELF_TAG, "Cannot create Surface object, provided data Map is empty or null.", new Object[0]);
            return null;
        }
        String strOptString = DataReader.optString(map, URI_KEY, null);
        if (StringUtils.isNullOrEmpty(strOptString)) {
            Log.debug("Messaging", SELF_TAG, "Cannot create Surface object, provided data does not contain a valid uri.", new Object[0]);
            return null;
        }
        return fromUriString(strOptString);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        this.uri = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.uri);
    }

    public String toString() {
        return this.uri;
    }

    public String getUri() {
        return this.uri;
    }
}
