package com.dynatrace.android.agent.communication;

import com.dynatrace.android.agent.conf.ServerConfiguration;

/* JADX INFO: loaded from: classes.dex */
public interface CommunicationManagerBridge {
    void updateConfigurationInNewAgent(ServerConfiguration serverConfiguration);

    void updateServerId(int i);
}
