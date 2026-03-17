package br.com.topaz.q0;

import android.os.FileObserver;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static a b;
    private FileObserver a;

    public interface b {
        void a(String str);
    }

    public void b() {
        FileObserver fileObserver = this.a;
        if (fileObserver != null) {
            fileObserver.stopWatching();
            this.a = null;
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.q0.a$a, reason: collision with other inner class name */
    class FileObserverC0127a extends FileObserver {
        final /* synthetic */ b a;
        final /* synthetic */ String b;

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            this.a.a(this.b);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        FileObserverC0127a(String str, int i, b bVar, String str2) {
            super(str, i);
            this.a = bVar;
            this.b = str2;
        }
    }

    public void a(String str, b bVar) {
        if (this.a == null) {
            FileObserverC0127a fileObserverC0127a = new FileObserverC0127a(str, 256, bVar, str);
            this.a = fileObserverC0127a;
            fileObserverC0127a.startWatching();
        }
    }

    public static a a() {
        if (b == null) {
            b = new a();
        }
        return b;
    }

    private a() {
    }
}
