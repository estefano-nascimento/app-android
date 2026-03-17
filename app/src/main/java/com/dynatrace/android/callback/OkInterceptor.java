package com.dynatrace.android.callback;

import com.dynatrace.android.agent.AgentUtil;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.WebReqTag;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import java.io.IOException;
import java.util.WeakHashMap;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
class OkInterceptor implements Interceptor {
    static final OkInterceptor theInterceptor = new OkInterceptor();
    private static final String LOGTAG = Global.LOG_PREFIX + "OkInterceptor";
    static WeakHashMap<Request, CbWebReqTracker> reqTracker = new WeakHashMap<>();

    private OkInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        WebReqTag webReqTag;
        if (!Global.isAlive.get()) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        Request requestFetchOrigReq = fetchOrigReq(request);
        CbWebReqTracker cbWebReqTracker = requestFetchOrigReq == null ? null : reqTracker.get(requestFetchOrigReq);
        if (cbWebReqTracker == null) {
            if (Global.DEBUG) {
                String str = LOGTAG;
                Object[] objArr = new Object[3];
                objArr[0] = request.url().toString();
                objArr[1] = Integer.valueOf(requestFetchOrigReq != null ? requestFetchOrigReq.hashCode() : 0);
                objArr[2] = Integer.valueOf(request.hashCode());
                Utility.zlogD(str, String.format("missed request %s - orig hc=%s, cur hc=%s", objArr));
            }
            return chain.proceed(request);
        }
        String strHeader = request.header(Dynatrace.getRequestTagHeader());
        if (strHeader == null) {
            return chain.proceed(tagRequest(request, cbWebReqTracker));
        }
        if (Global.DEBUG) {
            String str2 = LOGTAG;
            Object[] objArr2 = new Object[2];
            objArr2[0] = strHeader;
            objArr2[1] = Integer.valueOf(requestFetchOrigReq != null ? requestFetchOrigReq.hashCode() : 0);
            Utility.zlogD(str2, String.format("Existing %s - linked to hc=%s", objArr2));
        }
        synchronized (reqTracker) {
            reqTracker.remove(requestFetchOrigReq);
        }
        DTXAutoAction dTXAutoAction = cbWebReqTracker.action;
        if (dTXAutoAction != null && (webReqTag = cbWebReqTracker.webReqTag) != null) {
            dTXAutoAction.onWrFinished(webReqTag.getParentTagId());
        }
        cbWebReqTracker.setWebReqTag(null);
        return chain.proceed(request);
    }

    Request fetchOrigReq(Request request) {
        if (request == null) {
            return null;
        }
        if (reqTracker.containsKey(request)) {
            return request;
        }
        Object objTag = request.tag();
        while (!request.equals(objTag) && (objTag instanceof Request)) {
            request = (Request) objTag;
            if (reqTracker.containsKey(request)) {
                return request;
            }
            objTag = request.tag();
        }
        return null;
    }

    CbWebReqTracker addRequest(Request request, OkRequestStateParms okRequestStateParms) {
        DTXAutoAction autoAction;
        WebReqTag webReqTagGenerateWebReqTag;
        if (request == null) {
            return null;
        }
        if (!CallbackCore.isInitialized.get()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "OneAgent not correctly initialized");
            }
            return null;
        }
        if (!Dynatrace.getCaptureStatus() || !Session.currentSession().getPrivacyRules().shouldCollectEvent(EventType.WEB_REQUEST)) {
            return null;
        }
        if (request.header(Dynatrace.getRequestTagHeader()) != null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("Ignore WR %s to %s (hc=%d)", request.getClass().getName(), okRequestStateParms.getRequestDesc(), Integer.valueOf(okRequestStateParms.request.hashCode())));
            }
            return null;
        }
        if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, String.format("Add WR %s to %s (hc=%d)", request.getClass().getName(), okRequestStateParms.getRequestDesc(), Integer.valueOf(okRequestStateParms.request.hashCode())));
        }
        if (!CallbackCore.configuration.webRequestTiming || (webReqTagGenerateWebReqTag = generateWebReqTag((autoAction = DTXAutoAction.getAutoAction()))) == null) {
            return null;
        }
        CbWebReqTracker cbWebReqTracker = new CbWebReqTracker(autoAction, webReqTagGenerateWebReqTag.getSession());
        cbWebReqTracker.stateParm = okRequestStateParms;
        cbWebReqTracker.setWebReqTag(webReqTagGenerateWebReqTag);
        synchronized (reqTracker) {
            reqTracker.put(request, cbWebReqTracker);
        }
        return cbWebReqTracker;
    }

    private WebReqTag generateWebReqTag(DTXAutoAction dTXAutoAction) {
        WebReqTag webReqTagInternalTagRequest;
        return (dTXAutoAction == null || (webReqTagInternalTagRequest = AgentUtil.internalTagRequest(dTXAutoAction)) == null) ? AgentUtil.getRequestTag() : webReqTagInternalTagRequest;
    }

    Request tagRequest(Request request, CbWebReqTracker cbWebReqTracker) {
        Request requestBuild;
        if (cbWebReqTracker == null) {
            return request;
        }
        OkRequestStateParms okRequestStateParms = (OkRequestStateParms) cbWebReqTracker.stateParm;
        WebReqTag webReqTag = cbWebReqTracker.webReqTag;
        if (webReqTag != null) {
            requestBuild = request.newBuilder().header(Dynatrace.getRequestTagHeader(), webReqTag.toString()).build();
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, String.format("Tagged WR %s (hc=%d) with %s", okRequestStateParms.getRequestDesc(), Integer.valueOf(okRequestStateParms.request.hashCode()), webReqTag));
            }
        } else {
            requestBuild = null;
        }
        if (requestBuild != null) {
            return requestBuild;
        }
        cbWebReqTracker.setWebReqTag(null);
        return request;
    }
}
