package com.tencent.youtu.sdkkitframework.liveness;

import com.tencent.youtu.sdkkitframework.common.CommonUtils;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class j implements YtSDKKitFramework.IYtSDKKitNetResponseParser {
    public final /* synthetic */ NetLivenessReqResultState a;

    public j(NetLivenessReqResultState netLivenessReqResultState) {
        this.a = netLivenessReqResultState;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitNetResponseParser
    public void onNetworkResponseEvent(HashMap<String, String> map, Exception exc) {
        CommonUtils.benchMarkEnd("reflect_request_s2");
        CommonUtils.benchMarkBegin("reflect_request_s3");
        YtLogger.i("NetLivenessReqResultState", "handle reflection response");
        NetLivenessReqResultState.a(this.a, map, null);
        CommonUtils.benchMarkEnd("reflect_request_s3");
        NetLivenessReqResultState.a(this.a);
    }
}
