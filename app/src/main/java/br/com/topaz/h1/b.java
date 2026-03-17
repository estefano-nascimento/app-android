package br.com.topaz.h1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.ResultReceiver;
import br.com.topaz.heartbeat.WebsocketServer;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.websocket.WebSocketAppCloseService;
import br.com.topaz.heartbeat.websocket.WebSocketStructure;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final AtomicBoolean a = new AtomicBoolean(false);
    private final HandlerThread b = new HandlerThread("3681feaa18f397f8001492a35b08bfa8");
    private final Context c;
    private final OFDException d;

    public void a(WebSocketStructure webSocketStructure, WebsocketServer websocketServer) {
        try {
            if (!webSocketStructure.h() || this.a.getAndSet(true) || this.b.isAlive()) {
                return;
            }
            this.b.start();
            this.c.startService(a(websocketServer));
        } catch (Exception e) {
            this.d.b(e, "311");
            this.b.quit();
            try {
                this.b.join(1000L);
            } catch (Exception unused) {
                Thread.currentThread().interrupt();
            }
            this.a.set(false);
        }
    }

    class a extends ResultReceiver {
        final /* synthetic */ WebsocketServer a;

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            if (i == 0) {
                try {
                    try {
                        this.a.b();
                    } catch (Throwable th) {
                        b.this.b.quit();
                        try {
                            b.this.b.join(1000L);
                        } catch (Exception unused) {
                            Thread.currentThread().interrupt();
                        }
                        b.this.a.set(false);
                        throw th;
                    }
                } catch (Exception unused2) {
                    OFDException.a("312");
                }
            }
            b.this.b.quit();
            try {
                b.this.b.join(1000L);
            } catch (Exception unused3) {
                Thread.currentThread().interrupt();
            }
            b.this.a.set(false);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Handler handler, WebsocketServer websocketServer) {
            super(handler);
            this.a = websocketServer;
        }
    }

    private Intent a(WebsocketServer websocketServer) {
        Intent intent = new Intent(this.c, (Class<?>) WebSocketAppCloseService.class);
        intent.putExtra("rr", new a(new Handler(this.b.getLooper()), websocketServer));
        return intent;
    }

    public b(Context context, OFDException oFDException) {
        this.c = context;
        this.d = oFDException;
    }
}
