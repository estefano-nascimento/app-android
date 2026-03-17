package br.com.topaz.p0;

/* JADX INFO: loaded from: classes2.dex */
public interface b {

    public enum a {
        Event,
        ClientEvent,
        ScanApps,
        Update
    }

    /* JADX INFO: renamed from: br.com.topaz.p0.b$b, reason: collision with other inner class name */
    public enum EnumC0126b {
        WorkManager,
        NoScheduler
    }

    int a();

    void a(a aVar, String str, int i);

    void a(String str);

    EnumC0126b b();
}
