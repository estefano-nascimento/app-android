package br.com.topaz.heartbeat.class912;

import android.content.Context;
import br.com.topaz.f1.v;
import br.com.topaz.h1.d;
import br.com.topaz.heartbeat.Event;
import br.com.topaz.heartbeat.websocket.WebSocketStructure;
import br.com.topaz.o.q;

/* JADX INFO: loaded from: classes6.dex */
class Class912Impl implements Class912 {
    private final Context context;
    private String keyEnabled;
    private String keyWebsocketClientId;
    private String keyWebsocketEvent;
    private String keyWebsocketIdleTimeout;
    private String keyWebsocketNumberOfPorts;
    private String keyWebsocketPort;
    private String keyWebsocketPublicKey;
    private String keyWebsocketPublicKeyIndex;
    private String keyWebsocketSecure;
    private WebSocketStructure webSocketStructure;

    @Override // br.com.topaz.heartbeat.class912.Class912
    public String function434() {
        try {
            return new d(this.context).a();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // br.com.topaz.heartbeat.class912.Class912
    public String function273(String str) {
        loadConfiguration();
        if (this.webSocketStructure == null || str == null) {
            return null;
        }
        try {
            if (str.equals(this.keyEnabled)) {
                return Boolean.toString(this.webSocketStructure.h());
            }
            if (str.equals(this.keyWebsocketClientId)) {
                return this.webSocketStructure.b();
            }
            if (str.equals(this.keyWebsocketPublicKey)) {
                return this.webSocketStructure.f();
            }
            if (str.equals(this.keyWebsocketPublicKeyIndex)) {
                return Integer.toString(this.webSocketStructure.g());
            }
            if (str.equals(this.keyWebsocketIdleTimeout)) {
                return Integer.toString(this.webSocketStructure.c());
            }
            if (str.equals(this.keyWebsocketPort)) {
                return Integer.toString(this.webSocketStructure.e());
            }
            if (str.equals(this.keyWebsocketNumberOfPorts)) {
                return Integer.toString(this.webSocketStructure.d());
            }
            if (str.equals(this.keyWebsocketSecure)) {
                return Boolean.toString(this.webSocketStructure.i());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // br.com.topaz.heartbeat.class912.Class912
    public void function123(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            Event event = new Event(this.context);
            event.addParameter(this.keyWebsocketEvent, str);
            event.sendEvent();
        } catch (Exception unused) {
        }
    }

    private void loadKeys() {
        v vVar = new v();
        this.keyEnabled = vVar.a(219);
        this.keyWebsocketClientId = vVar.a(220);
        this.keyWebsocketPublicKey = vVar.a(221);
        this.keyWebsocketPublicKeyIndex = vVar.a(222);
        this.keyWebsocketIdleTimeout = vVar.a(223);
        this.keyWebsocketPort = vVar.a(224);
        this.keyWebsocketNumberOfPorts = vVar.a(225);
        this.keyWebsocketSecure = vVar.a(226);
        this.keyWebsocketEvent = vVar.a(227);
    }

    private void loadConfiguration() {
        try {
            this.webSocketStructure = q.a(this.context).l().q0();
        } catch (Exception unused) {
            this.webSocketStructure = new WebSocketStructure();
        }
    }

    Class912Impl(Context context) {
        this.context = context;
        loadKeys();
    }
}
