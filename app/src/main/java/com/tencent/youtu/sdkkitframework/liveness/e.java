package com.tencent.youtu.sdkkitframework.liveness;

import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.sdkkitframework.liveness.YtLivenessNetProtoHelper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class e implements YtSDKKitFramework.IYtSDKKitNetResponseParser {
    public final /* synthetic */ YtLivenessNetProtoHelper.GetLiveTypeReqData a;
    public final /* synthetic */ NetFetchState b;

    public class a extends HashMap<String, Object> {
        public final /* synthetic */ String a;

        public a(e eVar, String str) {
            this.a = str;
            put("ui_error", "Response failed");
            put(StateEvent.Name.UI_TIPS, StringCode.NET_FETCH_FAILED);
            put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
            put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_NETWORK_ERROR));
            put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_NETWORK_ERROR, StringCode.NET_FETCH_FAILED, str));
        }
    }

    public e(NetFetchState netFetchState, YtLivenessNetProtoHelper.GetLiveTypeReqData getLiveTypeReqData) {
        this.b = netFetchState;
        this.a = getLiveTypeReqData;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0241  */
    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitNetResponseParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNetworkResponseEvent(java.util.HashMap<java.lang.String, java.lang.String> r21, java.lang.Exception r22) {
        /*
            Method dump skipped, instruction units count: 597
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.liveness.e.onNetworkResponseEvent(java.util.HashMap, java.lang.Exception):void");
    }
}
