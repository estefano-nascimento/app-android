package com.tencent.cloud.ai.network.okhttp3.internal.http;

import com.tencent.cloud.ai.network.okhttp3.MediaType;
import com.tencent.cloud.ai.network.okhttp3.ResponseBody;
import com.tencent.cloud.ai.network.okio.g;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends ResponseBody {

    @Nullable
    public final String ColorUtils;
    public final g ColorUtilsCompanion;
    public final long IsEnabledMessageCompanion;

    public d(@Nullable String str, long j, g gVar) {
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = j;
        this.ColorUtilsCompanion = gVar;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.ResponseBody
    public final MediaType ColorUtils() {
        String str = this.ColorUtils;
        if (str != null) {
            return MediaType.FlutterError(str);
        }
        return null;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.ResponseBody
    public final g FlutterError() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.ResponseBody
    public final long IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
