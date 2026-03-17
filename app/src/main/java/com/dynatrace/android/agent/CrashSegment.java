package com.dynatrace.android.agent;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* JADX INFO: loaded from: classes.dex */
public class CrashSegment extends ErrorSegment {
    private boolean sendImmediately;

    public void setSendImmediately(boolean z) {
        this.sendImmediately = z;
    }

    public CrashSegment(String str, String str2, String str3, Session session, int i, String str4, boolean z) {
        super(str, 11, EventType.CRASH, str, str2, str3, 0L, session, i, str4, z);
        this.forwardToGrail = z;
        this.sendImmediately = true;
    }

    @Override // com.dynatrace.android.agent.ErrorSegment, com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
    public StringBuilder createEventData() {
        StringBuilder sb = new StringBuilder();
        sb.append(SegmentConstants.E_ET);
        sb.append(this.eventType.getProtocolId());
        sb.append("&na=");
        sb.append(Utility.urlEncode(getName()));
        sb.append("&it=");
        sb.append(Thread.currentThread().getId());
        sb.append("&pa=0&s0=");
        sb.append(this.lcSeqNum);
        sb.append("&t0=");
        sb.append(getStartTime());
        appendOptionalValue(sb, "&rs=", Utility.urlEncode(this.reason));
        appendOptionalValue(sb, "&st=", Utility.urlEncode(this.stacktrace));
        sb.append("&tt=");
        sb.append(this.platformType);
        sb.append("&im=");
        boolean z = this.sendImmediately;
        String str = AdkSettings.PLATFORM_TYPE_MOBILE;
        sb.append(z ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        sb.append("&fw=");
        if (this.forwardToGrail) {
            str = "1";
        }
        sb.append(str);
        return sb;
    }
}
