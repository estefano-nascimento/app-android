package br.com.topaz.heartbeat;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class Event {
    private EventInitializer eventInitializer;

    public void sendEvent() {
        this.eventInitializer.e();
    }

    public void addParameter(String str, String str2) {
        this.eventInitializer.a(str, str2);
    }

    public void addParameter(String str, Object obj) {
        this.eventInitializer.a(str, obj);
    }

    private void init(Context context) {
        this.eventInitializer = new EventInitializer(context);
    }

    public Event(Context context) {
        try {
            init(context.getApplicationContext());
        } catch (Error | Exception unused) {
            System.out.println("OFDHB:054");
        }
    }
}
