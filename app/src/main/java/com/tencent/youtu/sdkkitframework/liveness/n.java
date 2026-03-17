package com.tencent.youtu.sdkkitframework.liveness;

import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.RawImgData;

/* JADX INFO: loaded from: classes10.dex */
public class n implements YTAGReflectLiveCheckInterface.LightLiveCheckResult {
    public final /* synthetic */ ReflectLivenessState a;

    public n(ReflectLivenessState reflectLivenessState) {
        this.a = reflectLivenessState;
    }

    @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.LightLiveCheckResult
    public void onReflectLiveImgData(RawImgData rawImgData) {
    }

    @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.LightLiveCheckResult
    public void onSuccess(com.tencent.youtu.ytagreflectlivecheck.a aVar) {
        StringBuilder sb = new StringBuilder("reflect succeed,get frame count:");
        sb.append(aVar.a.length);
        YtLogger.o("ReflectLivenessState", sb.toString());
        this.a.a(aVar);
    }

    @Override // com.tencent.youtu.ytagreflectlivecheck.YTAGReflectLiveCheckInterface.LightLiveCheckResult
    public void onFailed(int i, String str, String str2) {
        this.a.a(i, str, str2);
    }
}
