package com.dynatrace.android.agent.events.eventsapi;

import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.data.Session;

/* JADX INFO: loaded from: classes4.dex */
public class EventSegment extends CustomSegment {
    private final String eventName;
    private final boolean forwardToGrail;
    private final String urlEncodedJsonPayload;

    public String getEventName() {
        return this.eventName;
    }

    public boolean getForwardToGrail() {
        return this.forwardToGrail;
    }

    public String getUrlEncodedJsonPayload() {
        return this.urlEncodedJsonPayload;
    }

    private EventSegment(Builder builder) {
        super(builder.eventName, 17, builder.session, builder.serverId, builder.forwardToGrail);
        this.eventType = EventType.EVENT_API;
        this.mEventStartTime = builder.session.getRunningTime();
        this.eventName = builder.eventName;
        this.urlEncodedJsonPayload = builder.urlEncodedJsonPayload;
        this.mFinalized = true;
        this.forwardToGrail = builder.forwardToGrail;
    }

    @Override // com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
    public StringBuilder createEventData() {
        return new EventWriter().toBeaconString(this);
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder {
        private String eventName;
        private boolean forwardToGrail;
        private int serverId;
        private Session session;
        private String urlEncodedJsonPayload;

        public Builder withEventName(String str) {
            this.eventName = str;
            return this;
        }

        public Builder withForwardToGrail(boolean z) {
            this.forwardToGrail = z;
            return this;
        }

        public Builder withServerId(int i) {
            this.serverId = i;
            return this;
        }

        public Builder withSession(Session session) {
            this.session = session;
            return this;
        }

        public Builder withUrlEncodedJsonPayload(String str) {
            this.urlEncodedJsonPayload = str;
            return this;
        }

        public EventSegment build() {
            return new EventSegment(this);
        }
    }
}
