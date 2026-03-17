package io.flutter.plugins.firebase.installations.firebase_app_installations;

import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.installations.internal.FidListener;
import io.flutter.plugin.common.EventChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class TokenChannelStreamHandler implements EventChannel.StreamHandler {
    private final FirebaseInstallations firebaseInstallations;
    private FidListener listener;

    public TokenChannelStreamHandler(FirebaseInstallations firebaseInstallations) {
        this.firebaseInstallations = firebaseInstallations;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        FidListener fidListenerCreateTokenEventListener = createTokenEventListener(eventSink);
        this.listener = fidListenerCreateTokenEventListener;
        this.firebaseInstallations.registerFidListener(fidListenerCreateTokenEventListener);
    }

    FidListener createTokenEventListener(final EventChannel.EventSink eventSink) {
        return new FidListener() { // from class: io.flutter.plugins.firebase.installations.firebase_app_installations.TokenChannelStreamHandler$$ExternalSyntheticLambda0
            @Override // com.google.firebase.installations.internal.FidListener
            public final void onFidChanged(String str) {
                TokenChannelStreamHandler.lambda$createTokenEventListener$0(eventSink, str);
            }
        };
    }

    static /* synthetic */ void lambda$createTokenEventListener$0(EventChannel.EventSink eventSink, String str) {
        HashMap map = new HashMap();
        map.put("token", str);
        eventSink.success(map);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        if (this.listener != null) {
            this.listener = null;
        }
    }
}
