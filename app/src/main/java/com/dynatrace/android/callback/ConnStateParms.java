package com.dynatrace.android.callback;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.callback.CbConstants;
import com.google.common.net.HttpHeaders;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ConnStateParms extends WebReqStateParms {
    private static final Map<String, Integer> additionalHeader;
    HttpURLConnection conn;
    private final boolean useRequestHeaders;
    private final boolean useResponseHeaders;
    private static final String LOGTAG = Global.LOG_PREFIX + "ConnStateParms";
    private static final int BYTES_CONTENT_TYPE_HEADER = 49;

    @Override // com.dynatrace.android.callback.WebReqStateParms
    boolean isSupportedByGrail() {
        return true;
    }

    static {
        HashMap map = new HashMap();
        additionalHeader = map;
        map.put(HttpHeaders.USER_AGENT, Integer.valueOf(CallbackCore.defaultUserAgent().length() + 12));
        map.put(HttpHeaders.CONNECTION, 22);
        map.put(HttpHeaders.ACCEPT_ENCODING, 21);
    }

    ConnStateParms(HttpURLConnection httpURLConnection, CbConstants.WrMethod wrMethod, CbConstants.WrStates wrStates, int i, boolean z, boolean z2) {
        super(wrMethod, wrStates, i);
        this.conn = httpURLConnection;
        this.useResponseHeaders = z;
        this.useRequestHeaders = z2;
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    String getRequestDesc() {
        if (this.desc != null) {
            return this.desc;
        }
        this.desc = "NA";
        HttpURLConnection httpURLConnection = this.conn;
        if (httpURLConnection != null) {
            this.desc = Utility.truncateWebRequest(httpURLConnection.getURL().toString());
        }
        return this.desc;
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    public Map<String, List<String>> getResponseHeaders() {
        return this.responseHeaders;
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    public Map<String, List<String>> getRequestHeaders() {
        return this.requestHeaders;
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    String getRequestHost() {
        HttpURLConnection httpURLConnection = this.conn;
        return httpURLConnection != null ? httpURLConnection.getURL().getHost() : "NA";
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    String getRequestMethod() {
        HttpURLConnection httpURLConnection = this.conn;
        return httpURLConnection != null ? httpURLConnection.getRequestMethod() : "NA";
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    URL getUrl() {
        HttpURLConnection httpURLConnection = this.conn;
        if (httpURLConnection != null) {
            return httpURLConnection.getURL();
        }
        return null;
    }

    @Override // com.dynatrace.android.callback.WebReqStateParms
    protected String getRequestClassName() {
        return getRequestClassName(this.conn);
    }

    void calcRequestBytes(boolean z) {
        if (this.requestLength >= 0) {
            return;
        }
        try {
            this.requestLength = calcRequestFirstLineLength(this.conn.getRequestMethod(), this.conn.getURL().getFile());
            Map<String, List<String>> requestProperties = this.conn.getRequestProperties();
            this.requestLength += calcHeader(requestProperties) + 2;
            for (Map.Entry<String, Integer> entry : additionalHeader.entrySet()) {
                if (!requestProperties.containsKey(entry.getKey())) {
                    this.requestLength += (long) (entry.getValue().intValue() + 2);
                }
            }
            if (!requestProperties.containsKey(HttpHeaders.HOST)) {
                this.requestLength += (long) (this.conn.getURL().toURI().getAuthority().length() + 8);
            }
            if (!z || requestProperties.containsKey("Content-Type")) {
                return;
            }
            this.requestLength += (long) BYTES_CONTENT_TYPE_HEADER;
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "can't calculate request size", e);
            }
            this.requestLength = -1L;
        }
    }

    void calcResponseBytes() {
        if (this.responseLength >= 0) {
            return;
        }
        try {
            this.responseLength = calcHeader(this.conn.getHeaderFields()) + 2;
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "can't calculate request size", e);
            }
            this.responseLength = -1L;
        }
    }

    public void parseRequestHeaders() {
        try {
            if (this.useRequestHeaders) {
                this.requestHeaders = this.conn.getRequestProperties();
            }
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Not possible to parse headers as connection is already established", e);
            }
        }
    }

    public void parseResponseHeaders() {
        try {
            if (this.useResponseHeaders) {
                this.responseHeaders = this.conn.getHeaderFields();
            }
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Response headers can not be received", e);
            }
        }
    }

    private int calcRequestFirstLineLength(String str, String str2) {
        int length = str.length();
        return (str2 == null || str2.length() < 1) ? length + 13 : length + 12 + str2.length();
    }

    private long calcHeader(Map<String, List<String>> map) {
        long length;
        long length2 = 0;
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() == null) {
                if (entry.getValue().size() > 0) {
                    length = entry.getValue().get(0).length() + 2;
                    length2 += length;
                }
            } else if (!entry.getKey().startsWith("X-Android")) {
                long length3 = entry.getKey().length() + 4;
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    length2 += ((long) it.next().length()) + length3;
                }
                if (HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(entry.getKey()) && entry.getValue().size() > 0) {
                    try {
                        length = Long.parseLong(entry.getValue().get(0));
                        length2 += length;
                    } catch (NumberFormatException e) {
                        if (Global.DEBUG) {
                            Utility.zlogD(LOGTAG, "invalid content length", e);
                        }
                    }
                }
            }
        }
        return length2;
    }

    public void evaluateServerTiming() {
        evaluateServerTiming(this.conn.getHeaderFields().get(HttpHeaders.SERVER_TIMING));
    }
}
