package com.dynatrace.android.agent;

import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.crash.JavaStacktraceProcessor;
import com.dynatrace.android.agent.crash.PlatformType;
import com.dynatrace.android.agent.crash.StacktraceData;
import com.dynatrace.android.agent.crash.StacktraceProcessorFactory;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import java.net.HttpURLConnection;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class DTXActionImpl extends CustomSegment implements DTXAction {
    private static final String DEPTH_WARNING = "Maximum depth of actions reached (10). Discarding creation of '%s'";
    public static final int MAX_DEPTH = 10;
    protected Vector<CustomSegment> childEventVector;
    protected int endActionSequenceNum;
    protected boolean forwardToGrail;
    int numberOfParentActions;
    protected final DTXActionImpl parentAction;
    private static final String LOGTAG = Global.LOG_PREFIX + "DTXActionImpl";
    private static ConcurrentHashMap<Long, Vector<CustomSegment>> orphanEvents = new ConcurrentHashMap<>();

    public int getNumberOfParentActions() {
        return this.numberOfParentActions;
    }

    protected void notifyChildAdded(CustomSegment customSegment) {
    }

    public DTXActionImpl(String str, EventType eventType, long j, Session session, int i, boolean z, DTXActionImpl dTXActionImpl) {
        super(str, 5, eventType, j, session, i, z);
        this.endActionSequenceNum = -1;
        this.childEventVector = new Vector<>();
        this.numberOfParentActions = 0;
        this.parentAction = dTXActionImpl;
        this.forwardToGrail = z;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "New action " + str);
        }
        if (nameMissing()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "The action name is null or empty hence this action will be deactivated");
            }
            disable();
        }
    }

    protected static DTXAction createAction(String str, DTXAction dTXAction) {
        Session sessionDetermineActiveSession;
        int i;
        long tagId;
        DTXActionImpl dTXActionImpl = dTXAction instanceof DTXActionImpl ? (DTXActionImpl) dTXAction : null;
        if (dTXActionImpl != null && !dTXActionImpl.isFinalized()) {
            tagId = dTXActionImpl.getTagId();
            sessionDetermineActiveSession = dTXActionImpl.session;
            i = dTXActionImpl.serverId;
        } else {
            sessionDetermineActiveSession = Session.determineActiveSession(false);
            i = AdkSettings.getInstance().serverId;
            tagId = 0;
        }
        DTXActionImpl dTXActionImpl2 = new DTXActionImpl(str, EventType.ACTION_MANUAL, tagId, sessionDetermineActiveSession, i, true, dTXActionImpl);
        if (dTXActionImpl != null && dTXActionImpl.isFinished()) {
            dTXActionImpl2.disable();
        }
        if (tagId != 0) {
            dTXActionImpl2.numberOfParentActions = dTXActionImpl.numberOfParentActions + 1;
            dTXActionImpl.addChildEvent(dTXActionImpl2);
            if (dTXActionImpl2.numberOfParentActions >= 10) {
                if (Global.DEBUG) {
                    Utility.zlogW(LOGTAG, String.format(DEPTH_WARNING, dTXActionImpl2.getName()));
                }
                return dTXActionImpl2;
            }
        }
        ActionThreadLocal.addAction(dTXActionImpl2);
        Core.addEvent(str, 1, tagId, dTXActionImpl2, sessionDetermineActiveSession, i, new String[0]);
        return dTXActionImpl2;
    }

    @Deprecated
    static void addOrphanEvent(CustomSegment customSegment) {
        Configuration configuration = AdkSettings.getInstance().getConfiguration();
        if (configuration == null || configuration.mode != AgentMode.SAAS) {
            Vector<CustomSegment> vector = orphanEvents.get(Long.valueOf(Thread.currentThread().getId()));
            if (vector == null) {
                vector = new Vector<>();
                orphanEvents.put(Long.valueOf(Thread.currentThread().getId()), vector);
            }
            vector.add(customSegment);
        }
    }

    @Deprecated
    static Vector<CustomSegment> getOrphanEvents() {
        Configuration configuration = AdkSettings.getInstance().getConfiguration();
        if (configuration == null || configuration.mode != AgentMode.SAAS) {
            return orphanEvents.remove(Long.valueOf(Thread.currentThread().getId()));
        }
        return null;
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public void leaveAction() {
        leaveAction(true);
    }

    public void discardAction() {
        leaveAction(false);
    }

    public void leaveAction(boolean z) {
        if (isFinalized()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("Action %s is already closed", getName()));
                return;
            }
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Action %s closing ... saving=%b", getName(), Boolean.valueOf(z)));
        }
        ActionThreadLocal.removeAction(this);
        boolean preconditions = getPreconditions();
        if (preconditions) {
            this.mEventEndTime = this.session.getRunningTime();
            adoptOrphans();
            leaveInnerActions(z);
            this.endActionSequenceNum = Utility.getEventSeqNum();
            if (z) {
                Core.addEvent(getName(), 2, getParentTagId(), this, this.session, this.serverId, new String[0]);
            } else {
                updateEndTime();
                Core.removeFromCalloutTable(this);
            }
        } else {
            leaveInnerActions(false);
            updateEndTime();
            Core.removeFromCalloutTable(this);
        }
        DTXActionImpl dTXActionImpl = this.parentAction;
        if (dTXActionImpl != null && (dTXActionImpl instanceof DTXAutoAction)) {
            ((DTXAutoAction) dTXActionImpl).onLeaveAction(this);
        }
        if (Global.DEBUG) {
            String str = LOGTAG;
            Utility.zlogD(str, String.format("Action %s closed: shouldSave=%b rc=%b", getName(), Boolean.valueOf(z), Boolean.valueOf(preconditions)));
            if (preconditions) {
                return;
            }
            Utility.zlogW(str, String.format("Discard %s tagId=%d capture state=%b", getName(), Long.valueOf(getTagId()), Boolean.valueOf(preconditions)));
        }
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportEvent(String str) {
        addChildEvent(str, 4, new String[0]);
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, int i) {
        addChildEvent(str, 6, String.valueOf(i));
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, long j) {
        addChildEvent(str, 6, String.valueOf(j));
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, double d) {
        addChildEvent(str, 7, String.valueOf(d));
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportValue(String str, String str2) {
        addChildEvent(str, 8, str2);
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportError(String str, int i) {
        addChildEvent(str, 9, String.valueOf(i));
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportError(String str, Throwable th) {
        StacktraceData stacktraceDataProcess;
        if (str != null && getPreconditions()) {
            int i = AdkSettings.getInstance().getConfiguration().mode == AgentMode.APP_MON ? 10 : Integer.MAX_VALUE;
            if (th == null) {
                stacktraceDataProcess = new StacktraceData(null, null, null, PlatformType.JAVA);
            } else {
                stacktraceDataProcess = new JavaStacktraceProcessor(th, i).process();
            }
            addChildEvent(str, 10, stacktraceDataProcess.getName(), stacktraceDataProcess.getReason(), stacktraceDataProcess.getStacktrace(), stacktraceDataProcess.getType().getProtocolValue());
        }
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final boolean isFinished() {
        return isFinalized();
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void cancel() {
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "Action '" + getName() + "' was canceled by the developer");
        }
        discardAction();
    }

    void reportError(PlatformType platformType, String str, String str2, String str3, String str4) {
        if (platformType == null || str == null) {
            return;
        }
        addChildEvent(str, 10, Utility.truncateString(str2, 250), Utility.truncateString(str3, 1000), Utility.truncateString(str4, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH), platformType.getProtocolValue());
    }

    @Deprecated
    void reportCrash(PlatformType platformType, String str, String str2, String str3) {
        Dynatrace.reportCrash(platformType, str, str2, str3);
    }

    @Override // com.dynatrace.android.agent.DTXAction
    @Deprecated
    public void tagRequest(HttpURLConnection httpURLConnection) {
        internalTagRequest(httpURLConnection);
    }

    WebReqTag internalTagRequest(HttpURLConnection httpURLConnection) {
        WebReqTag webReqTagInternalTagRequest;
        if (httpURLConnection == null || (webReqTagInternalTagRequest = internalTagRequest()) == null) {
            return null;
        }
        try {
            httpURLConnection.setRequestProperty(Dynatrace.getRequestTagHeader(), webReqTagInternalTagRequest.toString());
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, e.toString());
            }
        }
        return webReqTagInternalTagRequest;
    }

    public String tagRequest() {
        return WebReqTag.tagToString(internalTagRequest());
    }

    WebReqTag internalTagRequest() {
        WebReqTag internalRequestTag = getInternalRequestTag();
        if (internalRequestTag == null) {
            return null;
        }
        addChildEvent(new CustomSegment(internalRequestTag.toString(), 110, EventType.PLACEHOLDER, getTagId(), this.session, this.serverId, this.forwardToGrail));
        return internalRequestTag;
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final String getRequestTagHeader() {
        return Dynatrace.getRequestTagHeader();
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public String getRequestTag() {
        return WebReqTag.tagToString(getInternalRequestTag());
    }

    protected WebReqTag getInternalRequestTag() {
        if (getPreconditions() && this.session.getPrivacyRules().shouldCollectEvent(EventType.WEB_REQUEST)) {
            return new WebReqTag(getTagId(), this.serverId, this.session);
        }
        return null;
    }

    public final void addChildEvent(CustomSegment customSegment) {
        if (customSegment == null || !customSegment.isEnabled()) {
            return;
        }
        this.childEventVector.add(customSegment);
        notifyChildAdded(customSegment);
    }

    private void addChildEvent(String str, int i, String... strArr) {
        CustomSegment customSegmentAddEvent;
        if (getPreconditions() && (customSegmentAddEvent = Core.addEvent(str, i, getTagId(), null, this.session, this.serverId, strArr)) != null) {
            addChildEvent(customSegmentAddEvent);
        }
    }

    protected boolean getPreconditions() {
        if (isFinalized()) {
            return false;
        }
        if (this.numberOfParentActions >= 10) {
            if (Global.DEBUG) {
                Utility.zlogW(LOGTAG, String.format(DEPTH_WARNING, getName()));
            }
            return false;
        }
        return Dynatrace.getCaptureStatus();
    }

    @Deprecated
    protected void adoptOrphans() {
        Vector<CustomSegment> orphanEvents2 = getOrphanEvents();
        if (orphanEvents2 == null) {
            return;
        }
        for (CustomSegment customSegment : orphanEvents2) {
            if (customSegment.getStartTime() > getStartTime() && customSegment.getStartTime() < getEndTime()) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, String.format("%s adopting %s tagId=%s", getName(), customSegment.getName(), Long.valueOf(customSegment.getTagId())));
                }
                customSegment.setParentTagId(getTagId());
                addChildEvent(customSegment);
            } else if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("%s not adopting %s tagId=%s", getName(), customSegment.getName(), Long.valueOf(customSegment.getTagId())));
            }
        }
    }

    protected void leaveInnerActions(boolean z) {
        Vector<CustomSegment> vector = this.childEventVector;
        if (vector == null) {
            return;
        }
        synchronized (vector) {
            for (int size = this.childEventVector.size() - 1; size >= 0; size--) {
                CustomSegment customSegment = this.childEventVector.get(size);
                if (customSegment.getType() == 5) {
                    ((DTXActionImpl) customSegment).leaveAction(z);
                }
            }
        }
    }

    public Vector<CustomSegment> getChildEventVector() {
        Vector<CustomSegment> vector;
        synchronized (this.childEventVector) {
            vector = new Vector<>(this.childEventVector);
        }
        return vector;
    }

    public void removeChildEvent(String str) {
        if (str == null) {
            return;
        }
        for (CustomSegment customSegment : getChildEventVector()) {
            if (customSegment.getName().equals(str)) {
                this.childEventVector.remove(customSegment);
                Core.removeFromCalloutTable(customSegment);
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Removing child: " + str);
                    return;
                }
                return;
            }
        }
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
        sb.append("&ca=");
        sb.append(getTagId());
        sb.append("&pa=");
        sb.append(getParentTagId());
        sb.append("&s0=");
        sb.append(getLcSeqNum());
        sb.append("&t0=");
        sb.append(getStartTime());
        sb.append("&s1=");
        sb.append(this.endActionSequenceNum);
        sb.append("&t1=");
        sb.append(getEndTime() - getStartTime());
        sb.append("&fw=");
        sb.append(this.forwardToGrail ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        return sb;
    }
}
