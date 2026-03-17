package com.tencent.cloud.ai.network.okio;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes10.dex */
public interface f extends v, WritableByteChannel {
    e ColorUtils();

    f ColorUtilsCompanion(int i);

    f FlutterError(int i);

    f FlutterError(long j);

    f FlutterError(byte[] bArr);

    f IsEnabledMessage(int i);

    f IsEnabledMessageCompanion(String str);

    f ToggleMessageCompanion();

    f WakelockPlusApiCompanionExternalSyntheticLambda1();

    @Override // com.tencent.cloud.ai.network.okio.v, java.io.Flushable
    void flush();
}
