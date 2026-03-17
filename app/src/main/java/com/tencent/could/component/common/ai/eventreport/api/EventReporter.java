package com.tencent.could.component.common.ai.eventreport.api;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.could.component.common.ai.eventreport.entry.NetWorkParam;
import com.tencent.could.component.common.ai.eventreport.utils.DeviceInfoUtil;
import com.tencent.could.component.common.ai.eventreport.utils.a;
import com.tencent.could.component.common.ai.eventreport.utils.c;
import com.tencent.could.component.common.ai.eventreport.utils.e;
import com.tencent.could.component.common.ai.net.HttpMethod;
import com.tencent.could.component.common.ai.net.TXCHttp;
import com.tencent.could.component.common.ai.utils.ThreadPoolUtil;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class EventReporter {
    public static String d = EventReportConfig.STRING_INIT;
    public WeakReference<Context> a;
    public EventReportConfig b;
    public String c = EventReportConfig.STRING_INIT;

    public static final class EventReporterHolder {
        public static final EventReporter a = new EventReporter();
    }

    public static EventReporter getInstance() {
        return EventReporterHolder.a;
    }

    public void doReportDeviceInfo(String str) {
        String strA = e.a(getInstance().getEventReportConfig().getDeviceInfoUrl(), str);
        String strCreateDeviceInfo = DeviceInfoUtil.createDeviceInfo();
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        TXCHttp.sendRequest(NetWorkParam.NetWorkParamBuilder.newBuilder().setUrl(strA).setGzip(true).setHttpMethod(HttpMethod.POST).setRequestData(strCreateDeviceInfo).setRequestHeaders(null).createNetWorkParam(), new a());
    }

    public void doReportErrorInfo(String str, String str2, String str3) {
        ThreadPoolUtil.getInstance().addWork(new c(str, str2, str3));
    }

    public void initEventReporter(Context context, EventReportConfig eventReportConfig) {
        this.a = new WeakReference<>(context);
        this.b = eventReportConfig;
    }

    public EventReportConfig getEventReportConfig() {
        EventReportConfig eventReportConfig = this.b;
        return eventReportConfig == null ? EventReportConfig.builder().create() : eventReportConfig;
    }

    public Context getContext() {
        WeakReference<Context> weakReference = this.a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void doReportDeviceInfo(java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.component.common.ai.eventreport.api.EventReporter.doReportDeviceInfo(java.lang.String, java.lang.String):void");
    }

    public void setDeviceModel(String str) {
        d = str;
    }

    public void setDeviceId(String str) {
        this.c = str;
    }

    public String getDeviceModel() {
        return d;
    }

    public String getDeviceId() {
        return this.c;
    }
}
