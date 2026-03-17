package com.dynatrace.android.callback;

import com.dynatrace.android.agent.AutoWebRequestEventGenerator;
import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.WebReqSegment;
import com.dynatrace.android.agent.WebReqTag;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.callback.CbConstants;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class CbWebReqTracker {
    private static final String LOGTAG = Global.LOG_PREFIX + "CbWebReqTracker";
    DTXAutoAction action;
    boolean canFinalize;
    private long endTime;
    private String eventData;
    private String server;
    Session session;
    long startTime;
    WebReqStateParms stateParm;
    WebReqTag webReqTag;
    JSONObject webRequestObject;
    private CustomSegment wrtEvent;
    private long requestLength = -1;
    private long responseLength = -1;
    private Map<String, List<String>> requestHeaders = null;
    private Map<String, List<String>> responseHeaders = null;

    final void setWebReqTag(WebReqTag webReqTag) {
        this.webReqTag = webReqTag;
    }

    CbWebReqTracker(DTXAutoAction dTXAutoAction, Session session) {
        this.action = dTXAutoAction;
        this.session = session;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(this.canFinalize));
        sb.append("&&");
        sb.append(String.valueOf(this.startTime));
        sb.append("&&");
        sb.append(String.valueOf(this.endTime));
        sb.append("&&");
        sb.append(String.valueOf(this.server));
        sb.append("&&");
        WebReqTag webReqTag = this.webReqTag;
        if (webReqTag != null) {
            sb.append(webReqTag.toString());
            sb.append("&&");
        } else {
            sb.append("NA&&");
        }
        DTXAutoAction dTXAutoAction = this.action;
        if (dTXAutoAction != null) {
            sb.append(dTXAutoAction.createEventData().toString());
            sb.append("&&");
        } else {
            sb.append("NA&&");
        }
        if (this.wrtEvent != null) {
            sb.append(this.eventData);
        } else {
            sb.append("NA");
        }
        return sb.toString();
    }

    final void procNewState(WebReqStateParms webReqStateParms) {
        if (this.server == null) {
            this.server = webReqStateParms.getRequestHost();
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, webReqStateParms.getRequestMethod() + "/" + webReqStateParms.trackingMethod + "/" + webReqStateParms.state);
        }
        int i = AnonymousClass1.$SwitchMap$com$dynatrace$android$callback$CbConstants$WrStates[webReqStateParms.state.ordinal()];
        if (i == 1) {
            if (this.startTime <= 0) {
                this.startTime = this.session.getRunningTime();
            }
            long j = this.requestLength;
            if (j >= 0) {
                webReqStateParms.requestLength = j;
            } else if (webReqStateParms instanceof ConnStateParms) {
                ((ConnStateParms) webReqStateParms).calcRequestBytes(webReqStateParms.trackingMethod == CbConstants.WrMethod.getOutputStream);
            }
            long j2 = this.responseLength;
            if (j2 >= 0) {
                webReqStateParms.responseLength = j2;
            }
            Map<String, List<String>> map = this.requestHeaders;
            if (map != null) {
                webReqStateParms.requestHeaders = map;
            } else if (webReqStateParms instanceof ConnStateParms) {
                ((ConnStateParms) webReqStateParms).parseRequestHeaders();
            }
            Map<String, List<String>> map2 = this.responseHeaders;
            if (map2 != null) {
                webReqStateParms.responseHeaders = map2;
                return;
            }
            return;
        }
        if (i == 2) {
            if (webReqStateParms.requestLength >= 0) {
                this.requestLength = webReqStateParms.requestLength;
            }
            if (webReqStateParms.responseLength >= 0) {
                this.responseLength = webReqStateParms.responseLength;
            }
            if (webReqStateParms.responseHeaders != null) {
                this.responseHeaders = webReqStateParms.responseHeaders;
            }
            if (webReqStateParms.requestHeaders != null) {
                this.requestHeaders = webReqStateParms.requestHeaders;
            }
            if (webReqStateParms.trackingMethod == CbConstants.WrMethod.getOutputStream && this.endTime > 0) {
                this.endTime = 0L;
                return;
            } else {
                this.canFinalize = true;
                this.endTime = this.session.getRunningTime();
                return;
            }
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            webReqStateParms.canFinalize = true;
            this.canFinalize = true;
            if (this.endTime <= 0) {
                this.endTime = this.session.getRunningTime();
                return;
            }
            return;
        }
        if ((webReqStateParms instanceof ConnStateParms) && webReqStateParms.trackingMethod != CbConstants.WrMethod.getOutputStream) {
            ConnStateParms connStateParms = (ConnStateParms) webReqStateParms;
            connStateParms.calcResponseBytes();
            connStateParms.evaluateServerTiming();
            connStateParms.parseResponseHeaders();
        }
        if (webReqStateParms.requestLength >= 0) {
            this.requestLength = webReqStateParms.requestLength;
        }
        if (webReqStateParms.responseLength >= 0) {
            this.responseLength = webReqStateParms.responseLength;
        }
        if (webReqStateParms.responseHeaders != null) {
            this.responseHeaders = webReqStateParms.responseHeaders;
        }
        if (webReqStateParms.requestHeaders != null) {
            this.requestHeaders = webReqStateParms.requestHeaders;
        }
        if (webReqStateParms.trackingMethod == CbConstants.WrMethod.getOutputStream) {
            this.endTime = this.session.getRunningTime();
            return;
        }
        this.canFinalize = webReqStateParms.canFinalize;
        if (this.endTime <= 0) {
            this.endTime = this.session.getRunningTime();
        }
    }

    /* JADX INFO: renamed from: com.dynatrace.android.callback.CbWebReqTracker$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dynatrace$android$callback$CbConstants$WrStates;

        static {
            int[] iArr = new int[CbConstants.WrStates.values().length];
            $SwitchMap$com$dynatrace$android$callback$CbConstants$WrStates = iArr;
            try {
                iArr[CbConstants.WrStates.PRE_EXEC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dynatrace$android$callback$CbConstants$WrStates[CbConstants.WrStates.POST_EXEC_ERR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dynatrace$android$callback$CbConstants$WrStates[CbConstants.WrStates.POST_EXEC_OK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dynatrace$android$callback$CbConstants$WrStates[CbConstants.WrStates.POST_EXEC_FINALIZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    final void checkForManualTag(String str) {
        WebReqTag webReqTag = this.webReqTag;
        if (webReqTag == null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("ManualTag '%s' is used", str));
            }
        } else {
            if (webReqTag.sameAs(str)) {
                return;
            }
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("AutoTag %s != ManualTag '%s'", this.webReqTag.toString(), str));
            }
            DTXAutoAction dTXAutoAction = this.action;
            if (dTXAutoAction != null) {
                dTXAutoAction.removeChildEvent(this.webReqTag.toString());
            }
            this.webReqTag = null;
        }
    }

    final void sendEvents(WebReqStateParms webReqStateParms) {
        WebReqTag webReqTag;
        WebReqTag webReqTag2;
        if (Global.DEBUG) {
            WebReqTag webReqTag3 = this.webReqTag;
            String string = webReqTag3 != null ? webReqTag3.toString() : "none!";
            String str = LOGTAG;
            Utility.zlogD(str, String.format("WRE: sT=%d eT=%d server=%s tag=%s", Long.valueOf(this.startTime), Long.valueOf(this.endTime), this.server, string));
            Utility.zlogD(str, String.format("WRE: desc=%s rc=%d msg=%s", webReqStateParms.getRequestDesc(), Integer.valueOf(webReqStateParms.respCode), webReqStateParms.reason));
        }
        String requestDesc = webReqStateParms.getRequestDesc();
        if (Dynatrace.getCaptureStatus() && (webReqTag2 = this.webReqTag) != null) {
            WebReqSegment webReqSegment = new WebReqSegment(webReqTag2.getParentTagId(), this.webReqTag.getSeqNumber(), this.startTime, this.endTime, webReqStateParms.respCode, webReqStateParms.reason, requestDesc, webReqStateParms.requestLength, webReqStateParms.responseLength, this.session, this.webReqTag.getServerId(), webReqStateParms.serverTimingValue, true);
            if (Session.currentSession().isGrailEventsShouldBeCaptured() && webReqStateParms.isSupportedByGrail()) {
                JSONObject jSONObjectGenerate = new AutoWebRequestEventGenerator().setStartTime(this.startTime).setEndTime(this.endTime).setStatusCode(webReqStateParms.respCode).setException(webReqStateParms.exception).setUrlFull(requestDesc).setNetworkProtocolName(webReqStateParms.getUrl().getProtocol()).setHttpRequestMethod(webReqStateParms.getRequestMethod()).setHttpResponseReasonPhrase(webReqStateParms.reason).setHttpRequestHeaders(this.requestHeaders).setHttpResponseHeaders(this.responseHeaders).generate();
                if (CallbackCore.captureTestData) {
                    this.webRequestObject = jSONObjectGenerate;
                }
            }
            if (CallbackCore.captureTestData) {
                this.wrtEvent = webReqSegment;
                this.eventData = webReqSegment.createEventData().toString();
            }
            Core.saveSegment(webReqSegment);
        }
        DTXAutoAction dTXAutoAction = this.action;
        if (dTXAutoAction == null || (webReqTag = this.webReqTag) == null) {
            return;
        }
        dTXAutoAction.onWrFinished(webReqTag.getParentTagId());
    }
}
