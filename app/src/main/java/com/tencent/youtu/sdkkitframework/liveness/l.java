package com.tencent.youtu.sdkkitframework.liveness;

import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class l implements YtSDKKitFramework.IYtSDKKitNetResponseParser {
    public final /* synthetic */ NetLivenessReqResultState a;

    public l(NetLivenessReqResultState netLivenessReqResultState) {
        this.a = netLivenessReqResultState;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitNetResponseParser
    public void onNetworkResponseEvent(HashMap<String, String> map, Exception exc) {
        YtLogger.i("NetLivenessReqResultState", "handle actreflect response");
        NetLivenessReqResultState.a(this.a, map, null);
        NetLivenessReqResultState.a(this.a);
    }
}
