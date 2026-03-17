package com.dynatrace.android.agent;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes.dex */
public class ErrorSegment extends CustomSegment {
    protected String exceptionName;
    protected boolean forwardToGrail;
    protected String platformType;
    protected String reason;
    protected String stacktrace;

    protected ErrorSegment(String str, String str2, String str3, String str4, long j, Session session, int i, String str5, boolean z) {
        this(str, 6, EventType.ERROR_EXCEPTION, str2, str3, str4, j, session, i, str5, z);
    }

    protected ErrorSegment(String str, int i, EventType eventType, String str2, String str3, String str4, long j, Session session, int i2, String str5, boolean z) {
        super(str, i, eventType, j, session, i2, z);
        this.exceptionName = str2;
        this.reason = str3;
        this.stacktrace = str4;
        this.platformType = str5;
        this.forwardToGrail = z;
    }

    @Override // com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
    public StringBuilder createEventData() {
        StringBuilder sb = new StringBuilder();
        sb.append(SegmentConstants.E_ET);
        sb.append(this.eventType.getProtocolId());
        sb.append("&na=");
        sb.append(Utility.urlEncode(getName()));
        sb.append("&it=");
        sb.append(Thread.currentThread().getId());
        sb.append("&pa=");
        sb.append(getParentTagId());
        sb.append("&s0=");
        sb.append(getLcSeqNum());
        sb.append("&t0=");
        sb.append(getStartTime());
        appendOptionalValue(sb, "&rs=", Utility.urlEncode(this.reason));
        appendOptionalValue(sb, "&ev=", Utility.urlEncode(this.exceptionName));
        appendOptionalValue(sb, "&st=", Utility.urlEncode(this.stacktrace));
        sb.append("&tt=");
        sb.append(this.platformType);
        sb.append("&fw=");
        sb.append(this.forwardToGrail ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        return sb;
    }
}
