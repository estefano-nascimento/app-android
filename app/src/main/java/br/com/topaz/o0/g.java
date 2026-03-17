package br.com.topaz.o0;

import br.com.topaz.heartbeat.telemetry.TelemetryFacePresenter;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes6.dex */
public class g {
    private final TelemetryFacePresenter a;
    private final ExecutorService b;
    private final e c;

    public static class a {
        public byte[] a;
        public String b;
        public String c;
    }

    public interface b {
        void onFinish(int i);
    }

    public void b(final String str, final String str2, final List<a> list, final String str3, final String str4, final int i, final b bVar) {
        this.b.submit(new Runnable() { // from class: br.com.topaz.o0.g$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(str, str2, list, str3, str4, i, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, List list, String str3, String str4, int i, b bVar) {
        try {
            int iA = this.c.a(str, str2, list, str3, str4, i);
            TelemetryFacePresenter telemetryFacePresenter = this.a;
            if (telemetryFacePresenter != null) {
                telemetryFacePresenter.a(this.c.b(), this.c.c(), this.c.a());
            }
            bVar.onFinish(iA);
        } catch (Exception unused) {
            bVar.onFinish(142);
        }
    }

    public g(ExecutorService executorService, e eVar, TelemetryFacePresenter telemetryFacePresenter) {
        this.b = executorService;
        this.c = eVar;
        this.a = telemetryFacePresenter;
    }

    public g(TelemetryFacePresenter telemetryFacePresenter) {
        this(Executors.newSingleThreadExecutor(), new br.com.topaz.o0.a(), telemetryFacePresenter);
    }
}
