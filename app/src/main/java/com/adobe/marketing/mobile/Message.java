package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface Message {
    void dismiss();

    boolean getAutoTrack();

    String getId();

    Map<String, Object> getMetadata();

    void recordDisplay();

    void setAutoTrack(boolean z);

    void show();

    void track(String str, MessagingEdgeEventType messagingEdgeEventType);

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.Message$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes9.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$getAutoTrack(Message message) {
            return true;
        }
    }
}
