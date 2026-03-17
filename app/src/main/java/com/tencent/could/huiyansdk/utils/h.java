package com.tencent.could.huiyansdk.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.widget.TextView;
import com.tencent.could.huiyansdk.manager.e;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes10.dex */
public class h {
    public HandlerThread a;
    public volatile Handler b;
    public TextView c;
    public String d = "";
    public Queue<String> e;

    public h() {
        LinkedList linkedList = new LinkedList();
        this.e = linkedList;
        linkedList.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        this.c.setText(str);
    }

    public void a(String str) {
        if (this.d.equals(str)) {
            return;
        }
        this.d = str;
        this.c.setText(str);
    }

    public final void b() {
        if (this.b == null) {
            return;
        }
        try {
            Message messageObtainMessage = this.b.obtainMessage();
            messageObtainMessage.what = 1;
            this.b.sendMessageDelayed(messageObtainMessage, 1000L);
        } catch (Exception e) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("failed to send wait extra tips event");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, "ShowTipsHelper", sb.toString());
        }
    }

    public final void a() {
        if (this.c != null && this.e.size() > 0) {
            final String strPoll = this.e.poll();
            this.c.post(new Runnable() { // from class: com.tencent.could.huiyansdk.utils.h$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(strPoll);
                }
            });
        }
    }
}
