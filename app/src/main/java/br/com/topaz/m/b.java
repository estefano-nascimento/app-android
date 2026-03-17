package br.com.topaz.m;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import br.com.topaz.heartbeat.broadcast.CronListener;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private AlarmManager a;
    private Context b;

    public void a(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            this.a.cancel(a(it.next().intValue()));
        }
    }

    public void a(Calendar calendar, int i) {
        this.a.setInexactRepeating(0, calendar.getTimeInMillis(), 86400000L, a(i));
    }

    private PendingIntent a(int i) {
        return PendingIntent.getBroadcast(this.b, i, new Intent(this.b, (Class<?>) CronListener.class), 67108864);
    }

    public b(Context context) {
        this.a = (AlarmManager) context.getSystemService("alarm");
        this.b = context;
    }
}
