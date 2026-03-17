package com.dynatrace.android.agent;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes.dex */
public class WebReqTag {
    private static final String TAG_PREFIX = "MT_3_";
    private String applId;
    private long parentTagId;
    private int seqNumber;
    private int serverId;
    private Session session;
    private long threadId;

    public static String getTagPrefix() {
        return TAG_PREFIX;
    }

    public long getParentTagId() {
        return this.parentTagId;
    }

    public int getSeqNumber() {
        return this.seqNumber;
    }

    public int getServerId() {
        return this.serverId;
    }

    public Session getSession() {
        return this.session;
    }

    public WebReqTag(long j, int i, Session session) {
        this(i, session, AdkSettings.appIdEncoded, j, Thread.currentThread().getId(), Utility.getEventSeqNum());
    }

    public WebReqTag(int i, Session session, String str, long j, long j2, int i2) {
        this.serverId = i;
        this.session = session;
        this.applId = str;
        this.parentTagId = j;
        this.threadId = j2;
        this.seqNumber = i2;
    }

    public static WebReqTag parseTag(String str, Session session) {
        if (str != null && str.length() >= 1) {
            String[] strArrSplit = str.split(Global.UNDERSCORE);
            if (strArrSplit.length != 9) {
                return null;
            }
            try {
                long jLongValue = Long.valueOf(strArrSplit[3]).longValue();
                int iIndexOf = strArrSplit[4].indexOf(45);
                long jLongValue2 = Long.valueOf(strArrSplit[4].substring(0, iIndexOf)).longValue();
                int i = Integer.parseInt(strArrSplit[4].substring(iIndexOf + 1));
                if (session.visitorId == jLongValue && session.sessionId == jLongValue2 && session.sequenceNumber == i) {
                    return new WebReqTag(Integer.valueOf(strArrSplit[2]).intValue(), session, strArrSplit[5], Long.valueOf(strArrSplit[6]).longValue(), Long.valueOf(strArrSplit[7]).longValue(), Integer.valueOf(strArrSplit[8]).intValue());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String fetchWebReqTag(URLConnection uRLConnection) {
        if (uRLConnection == null) {
            return null;
        }
        try {
            return uRLConnection.getRequestProperty(Dynatrace.getRequestTagHeader());
        } catch (Exception unused) {
            return null;
        }
    }

    public static String tagToString(WebReqTag webReqTag) {
        return webReqTag == null ? "" : webReqTag.toString();
    }

    public String toString() {
        return TAG_PREFIX + this.serverId + Global.UNDERSCORE + this.session.visitorId + Global.UNDERSCORE + this.session.sessionId + Global.HYPHEN + this.session.sequenceNumber + Global.UNDERSCORE + this.applId + Global.UNDERSCORE + this.parentTagId + Global.UNDERSCORE + this.threadId + Global.UNDERSCORE + this.seqNumber;
    }

    public boolean sameAs(WebReqTag webReqTag) {
        if (webReqTag == null) {
            return false;
        }
        return sameAs(webReqTag.toString());
    }

    public boolean sameAs(String str) {
        if (str == null) {
            return false;
        }
        return toString().equals(str);
    }
}
