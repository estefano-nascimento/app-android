package com.dynatrace.android.mixed;

import android.content.Context;
import com.dynatrace.android.agent.BasicMetricsProvider;
import com.dynatrace.android.agent.OneAgentStartup;
import com.dynatrace.android.agent.communication.CommunicationManagerBridge;

/* JADX INFO: loaded from: classes.dex */
public class AgentServiceLocatorImpl implements AgentServiceLocator {
    @Override // com.dynatrace.android.mixed.AgentServiceLocator
    public void init() {
    }

    @Override // com.dynatrace.android.mixed.AgentServiceLocator
    public CommunicationManagerBridge provideCommunicationManagerBridge() {
        return null;
    }

    @Override // com.dynatrace.android.mixed.AgentServiceLocator
    public OneAgentStartup provideOneAgentStartup() {
        return null;
    }

    @Override // com.dynatrace.android.mixed.AgentServiceLocator
    public boolean useMixedAgent() {
        return false;
    }

    public AgentServiceLocatorImpl(String str, String str2, String str3, Context context, BasicMetricsProvider basicMetricsProvider) {
    }
}
