package com.dynatrace.android.agent.events.ragetap;

import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.events.ragetap.RageTapSegment;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.ragetap.detection.RageTap;

/* JADX INFO: loaded from: classes4.dex */
public class RageTapSegmentFactory {
    public RageTapSegment createSegment(RageTap rageTap, String str, Session session, int i) {
        long sessionStartTime = session.getSessionStartTime();
        long timestamp = rageTap.getFirstTap().getTapDown().getTimestamp() - sessionStartTime;
        long timestamp2 = rageTap.getLastTap().getTapUp().getTimestamp();
        return new RageTapSegment.Builder().withActivityName(str).withSession(session).withServerId(i).withSequenceNumber(Utility.getEventSeqNum()).withFirstTapDown(timestamp).withLastTapUp((timestamp2 - timestamp) - sessionStartTime).withNumOfTaps(rageTap.getNumOfTaps()).withForwardToGrail(true).build();
    }
}
