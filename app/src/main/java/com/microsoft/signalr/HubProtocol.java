package com.microsoft.signalr;

import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface HubProtocol {
    String getName();

    int getVersion();

    List<HubMessage> parseMessages(ByteBuffer byteBuffer, InvocationBinder invocationBinder);

    ByteBuffer writeMessage(HubMessage hubMessage);
}
