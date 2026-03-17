package com.dynatrace.android.agent;

import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ConfigurationPreset;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.useraction.LifecyclePlaceholderSegment;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class DTXAutoAction extends DTXActionImpl {
    private static final int INTERVAL = 100;
    private static volatile DTXAutoAction theAutoAction;
    private boolean abandonThis;
    private volatile int actionCount;
    private volatile long adjustedEndTime;
    private volatile boolean graceTimeOver;
    private volatile boolean hasEvents;
    private volatile boolean haveAction;
    private volatile boolean haveWebReq;
    private boolean modifiedName;
    private volatile Timer theTimer;
    private volatile boolean waitTimeStarted;
    private volatile int webReqCount;
    private static final String LOGTAG = Global.LOG_PREFIX + "DTXAutoAction";
    static int graceTime = ConfigurationPreset.generateImproperConfiguration().graceTime;
    static int waitTime = ConfigurationPreset.generateImproperConfiguration().waitTime;
    static boolean sendEmptyActions = true;
    static UserActionModifier autoUserActionModifier = null;
    private static List<DTXAutoAction> outstandingGaua = Collections.synchronizedList(new ArrayList(5));

    public static DTXAutoAction getAutoAction() {
        return theAutoAction;
    }

    boolean isAbandoned() {
        return this.abandonThis;
    }

    public boolean isGraceTimeOver() {
        return this.graceTimeOver;
    }

    boolean isNameModified() {
        return this.modifiedName;
    }

    protected DTXAutoAction(String str, Session session, int i, boolean z) {
        super(str, EventType.ACTION_AUTO, 0L, session, i, z, null);
        this.adjustedEndTime = 0L;
        this.webReqCount = 0;
        this.actionCount = 0;
        this.haveWebReq = false;
        this.haveAction = false;
        this.hasEvents = false;
        this.waitTimeStarted = false;
        this.abandonThis = false;
        this.theTimer = null;
        this.modifiedName = false;
        Core.addEvent(str, 1, getParentTagId(), this, session, i, new String[0]);
    }

    public static DTXAutoAction createAutoAction(String str, Session session, int i) {
        return createAutoAction(str, session, i, true);
    }

    static DTXAutoAction createAutoAction(String str, Session session, int i, boolean z) {
        DTXAutoAction dTXAutoAction = new DTXAutoAction(str, session, i, z);
        swapGaua(dTXAutoAction);
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: new GAUA %s @ %d", str, Long.valueOf(dTXAutoAction.getStartTime())));
        }
        if (autoUserActionModifier != null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "invoking the AUA modifier on the current auto action");
            }
            autoUserActionModifier.modify(new ExposedUserAction(dTXAutoAction));
        }
        return dTXAutoAction;
    }

    public static void setAutoInstrProperties(Configuration configuration) {
        graceTime = configuration.graceTime;
        waitTime = configuration.waitTime;
        sendEmptyActions = configuration.sendEmptyAction;
        autoUserActionModifier = configuration.autoUserActionModifier;
    }

    private static DTXAutoAction swapGaua(DTXAutoAction dTXAutoAction) {
        DTXAutoAction dTXAutoAction2;
        synchronized (DTXAutoAction.class) {
            dTXAutoAction2 = theAutoAction;
            theAutoAction = dTXAutoAction;
            if (dTXAutoAction2 != null) {
                outstandingGaua.add(dTXAutoAction2);
            }
        }
        return dTXAutoAction2;
    }

    public static void closeAll() {
        ArrayList arrayList;
        swapGaua(null);
        synchronized (outstandingGaua) {
            arrayList = new ArrayList(outstandingGaua);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((DTXAutoAction) it.next()).leaveAction();
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogE(LOGTAG, "GAUA close all internal errors", e);
                }
            }
        }
    }

    public void startTimer() {
        startTimer(graceTime);
        markOverrideEndTime();
    }

    public void startTimerIfNeeded() {
        if (this.theTimer == null) {
            startTimer(graceTime);
        }
    }

    public void startTimer(int i) {
        cancelTimer();
        if (i <= 0) {
            onTimerPop(0);
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: start grace period for %s", getName()));
        }
        long j = i;
        startTimer(j, j, 0, false);
    }

    private void startTimer(long j, long j2, int i, boolean z) {
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: startTimer for %s delay=%dms period=%dms #period=%d", getName(), Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(i)));
        }
        AnonymousClass1 anonymousClass1 = new TimerTask(i, z) { // from class: com.dynatrace.android.agent.DTXAutoAction.1
            int intervals;
            final /* synthetic */ boolean val$execOnEachInterval;
            final /* synthetic */ int val$numPeriods;

            AnonymousClass1(int i2, boolean z2) {
                this.val$numPeriods = i2;
                this.val$execOnEachInterval = z2;
                this.intervals = i2;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int i2 = this.intervals;
                if (i2 > 0) {
                    this.intervals = i2 - 1;
                    if (!this.val$execOnEachInterval) {
                        return;
                    }
                } else {
                    DTXAutoAction.this.cancelTimer();
                }
                DTXAutoAction.this.onTimerPop(this.intervals);
            }
        };
        for (int i2 = 3; i2 > 0; i2--) {
            try {
                getTimer(true).schedule(anonymousClass1, j, j2);
                return;
            } catch (IllegalArgumentException unused) {
                return;
            } catch (IllegalStateException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.dynatrace.android.agent.DTXAutoAction$1 */
    class AnonymousClass1 extends TimerTask {
        int intervals;
        final /* synthetic */ boolean val$execOnEachInterval;
        final /* synthetic */ int val$numPeriods;

        AnonymousClass1(int i2, boolean z2) {
            this.val$numPeriods = i2;
            this.val$execOnEachInterval = z2;
            this.intervals = i2;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i2 = this.intervals;
            if (i2 > 0) {
                this.intervals = i2 - 1;
                if (!this.val$execOnEachInterval) {
                    return;
                }
            } else {
                DTXAutoAction.this.cancelTimer();
            }
            DTXAutoAction.this.onTimerPop(this.intervals);
        }
    }

    public void onTimerPop(int i) {
        int i2;
        this.graceTimeOver = true;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: onTimerPop for %s intv=%d WR=%d action=%d", getName(), Integer.valueOf(i), Integer.valueOf(this.webReqCount), Integer.valueOf(this.actionCount)));
        }
        if (!this.waitTimeStarted) {
            bootGauaOff(this, true);
        }
        if (this.webReqCount > 0 || this.actionCount > 0) {
            if (!this.waitTimeStarted) {
                this.waitTimeStarted = true;
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, String.format("onUA: starting waiting period for %s", getName()));
                }
                long sessionRunningTime = ((long) waitTime) - (getSessionRunningTime() - getStartTime());
                if (sessionRunningTime > 1000) {
                    i2 = 1000;
                } else {
                    if (sessionRunningTime < 0) {
                        sessionRunningTime = 0;
                    }
                    i2 = 100;
                }
                long j = i2;
                startTimer(j, j, Math.round(sessionRunningTime / i2) - 1, true);
                return;
            }
            if (i > 0) {
                return;
            }
        }
        cancelTimer();
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: closing %s", getName()));
        }
        leaveAction();
    }

    public void cancelTimer() {
        cancelTimer(getTimer(false));
    }

    private void cancelTimer(Timer timer) {
        this.graceTimeOver = this.waitTimeStarted;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "onUA: cancel timer=" + timer + " graceTimeOver=" + this.graceTimeOver);
        }
        if (timer != null) {
            timer.cancel();
            timer.purge();
        }
    }

    private Timer getTimer(boolean z) {
        Timer timer;
        synchronized (this) {
            if (z) {
                if (this.theTimer != null) {
                    cancelTimer(this.theTimer);
                }
                timer = new Timer(LOGTAG);
                this.theTimer = timer;
            } else {
                timer = this.theTimer;
                this.theTimer = null;
            }
        }
        return timer;
    }

    private void bootGauaOff(DTXAutoAction dTXAutoAction, boolean z) {
        synchronized (this) {
            if (theAutoAction == dTXAutoAction) {
                theAutoAction = null;
                if (z && dTXAutoAction != null) {
                    outstandingGaua.add(dTXAutoAction);
                }
            }
        }
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.DTXAction
    public void tagRequest(HttpURLConnection httpURLConnection) {
        if (this.graceTimeOver) {
            return;
        }
        super.tagRequest(httpURLConnection);
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    public String tagRequest() {
        if (this.graceTimeOver) {
            return Dynatrace.getRequestTag();
        }
        return super.tagRequest();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.DTXAction
    public String getRequestTag() {
        if (this.graceTimeOver) {
            return Dynatrace.getRequestTag();
        }
        return super.getRequestTag();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    protected WebReqTag getInternalRequestTag() {
        if (this.graceTimeOver) {
            return null;
        }
        return super.getInternalRequestTag();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    protected void notifyChildAdded(CustomSegment customSegment) {
        if (customSegment == null) {
            return;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("onUA: add child %s to %s", customSegment.getName(), getName()));
        }
        int type = customSegment.getType();
        if (type == 5) {
            this.actionCount++;
            this.haveAction = true;
        } else if (type != 100 && type != 110) {
            this.hasEvents = isAnEvent(customSegment);
        } else {
            this.webReqCount++;
            this.haveWebReq = true;
        }
    }

    /* JADX INFO: renamed from: com.dynatrace.android.agent.DTXAutoAction$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$dynatrace$android$agent$EventType;

        static {
            int[] iArr = new int[EventType.values().length];
            $SwitchMap$com$dynatrace$android$agent$EventType = iArr;
            try {
                iArr[EventType.VALUE_INT64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.VALUE_DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.VALUE_STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.ERROR_INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.ERROR_EXCEPTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$EventType[EventType.NAMED_EVENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private boolean isAnEvent(CustomSegment customSegment) {
        switch (AnonymousClass2.$SwitchMap$com$dynatrace$android$agent$EventType[customSegment.getEventType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.DTXAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void leaveAction() {
        /*
            r10 = this;
            r10.cancelTimer()
            r0 = 1
            r10.waitTimeStarted = r0
            r10.graceTimeOver = r0
            r1 = 0
            r10.bootGauaOff(r10, r1)
            java.util.List<com.dynatrace.android.agent.DTXAutoAction> r2 = com.dynatrace.android.agent.DTXAutoAction.outstandingGaua
            r2.remove(r10)
            boolean r2 = com.dynatrace.android.agent.Global.DEBUG
            if (r2 == 0) goto L55
            java.lang.String r2 = com.dynatrace.android.agent.DTXAutoAction.LOGTAG
            java.lang.String r3 = r10.getName()
            boolean r4 = r10.abandonThis
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            boolean r5 = r10.haveWebReq
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            boolean r6 = r10.haveAction
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            boolean r7 = r10.hasEvents
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            long r8 = r10.adjustedEndTime
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r9 = 6
            java.lang.Object[] r9 = new java.lang.Object[r9]
            r9[r1] = r3
            r9[r0] = r4
            r3 = 2
            r9[r3] = r5
            r3 = 3
            r9[r3] = r6
            r3 = 4
            r9[r3] = r7
            r3 = 5
            r9[r3] = r8
            java.lang.String r3 = "onUA: leave %s - abandon=%b WR=%b action=%b modified=%b eT=%d"
            java.lang.String r3 = java.lang.String.format(r3, r9)
            com.dynatrace.android.agent.util.Utility.zlogD(r2, r3)
        L55:
            boolean r2 = r10.abandonThis
            if (r2 == 0) goto L5d
            super.leaveAction(r1)
            goto Lbd
        L5d:
            boolean r2 = r10.haveWebReq
            if (r2 != 0) goto L65
            boolean r2 = r10.haveAction
            if (r2 == 0) goto L6d
        L65:
            long r2 = r10.adjustedEndTime
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L77
        L6d:
            boolean r2 = com.dynatrace.android.agent.DTXAutoAction.sendEmptyActions
            if (r2 != 0) goto L77
            boolean r2 = r10.hasEvents
            if (r2 == 0) goto L76
            goto L77
        L76:
            r0 = r1
        L77:
            if (r0 == 0) goto Lb9
            int r2 = r10.actionCount
            if (r2 <= 0) goto Lb9
            java.lang.String r2 = r10.getName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Loading "
            r3.<init>(r4)
            java.lang.String r4 = com.dynatrace.android.agent.AdkSettings.applName
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto Lb9
            java.util.Vector r2 = r10.getChildEventVector()
            int r3 = r2.size()
            if (r3 <= 0) goto Lb9
            boolean r3 = r10.hasLifecycleChildEvents(r2)
            if (r3 != 0) goto Lb9
            java.lang.Object r3 = r2.get(r1)
            boolean r3 = r3 instanceof com.dynatrace.android.useraction.AppStartPlaceholderSegment
            if (r3 == 0) goto Lb9
            java.lang.Object r0 = r2.get(r1)
            com.dynatrace.android.useraction.AppStartPlaceholderSegment r0 = (com.dynatrace.android.useraction.AppStartPlaceholderSegment) r0
            r0.discardAction()
            goto Lba
        Lb9:
            r1 = r0
        Lba:
            super.leaveAction(r1)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dynatrace.android.agent.DTXAutoAction.leaveAction():void");
    }

    private boolean hasLifecycleChildEvents(Vector<CustomSegment> vector) {
        Iterator<CustomSegment> it = vector.iterator();
        while (it.hasNext()) {
            if (it.next() instanceof LifecyclePlaceholderSegment) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    protected boolean getPreconditions() {
        return super.getPreconditions();
    }

    @Override // com.dynatrace.android.agent.CustomSegment
    protected long getOverrideEndTime() {
        if (this.haveWebReq || this.haveAction) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("onUA: use adjusted eT=%d dur=%d", Long.valueOf(this.adjustedEndTime), Long.valueOf(this.adjustedEndTime - getStartTime())));
            }
            return this.adjustedEndTime;
        }
        if (this.adjustedEndTime > 0) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("onUA (empty): use adjusted eT=%d dur=%d", Long.valueOf(this.adjustedEndTime), Long.valueOf(this.adjustedEndTime - getStartTime())));
            }
            return this.adjustedEndTime;
        }
        return super.getOverrideEndTime();
    }

    public void markOverrideEndTime() {
        synchronized (this) {
            if (isFinalized()) {
                return;
            }
            this.adjustedEndTime = getSessionRunningTime();
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("onUA: new eT=%d dur=%d", Long.valueOf(this.adjustedEndTime), Long.valueOf(this.adjustedEndTime - getStartTime())));
            }
        }
    }

    public int onWrFinished(long j) {
        if (isFinalized()) {
            return this.webReqCount;
        }
        if (this.webReqCount > 0 && j == getTagId()) {
            markOverrideEndTime();
            this.webReqCount--;
        }
        return this.webReqCount;
    }

    public void onLeaveAction(DTXActionImpl dTXActionImpl) {
        if (getChildEventVector().contains(dTXActionImpl)) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("onUA: child %s of %s done", dTXActionImpl.getName(), getName()));
            }
            markOverrideEndTime();
            this.actionCount--;
        }
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    public void discardAction() {
        this.abandonThis = true;
        leaveAction();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    public void removeChildEvent(String str) {
        if (str.startsWith(WebReqTag.getTagPrefix())) {
            this.webReqCount--;
        } else {
            this.actionCount--;
        }
        super.removeChildEvent(str);
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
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
        sb.append("&mo=");
        boolean z = this.modifiedName;
        String str = AdkSettings.PLATFORM_TYPE_MOBILE;
        sb.append(z ? "1" : AdkSettings.PLATFORM_TYPE_MOBILE);
        sb.append("&fw=");
        if (this.forwardToGrail) {
            str = "1";
        }
        sb.append(str);
        return sb;
    }

    public void cancelGracefully() {
        this.abandonThis = true;
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "AutoAction '" + getName() + "' was canceled by the developer");
        }
    }

    public void modifyName(String str) {
        String name = getName();
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "changing the action name from '" + name + "' to '" + str + "'");
        }
        setName(str);
        if (getName().equals(name)) {
            return;
        }
        this.modifiedName = true;
    }
}
