package com.dynatrace.android.mixed;

import com.dynatrace.android.agent.OneAgentStartup;
import com.dynatrace.android.agent.communication.CommunicationManagerBridge;

/* JADX INFO: loaded from: classes.dex */
public interface AgentServiceLocator {
    void init();

    CommunicationManagerBridge provideCommunicationManagerBridge();

    OneAgentStartup provideOneAgentStartup();

    boolean useMixedAgent();
}
