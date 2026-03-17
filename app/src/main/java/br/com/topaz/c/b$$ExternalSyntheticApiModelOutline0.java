package br.com.topaz.c;

import android.app.ApplicationExitInfo;
import android.app.job.JobInfo;
import android.net.Uri;
import android.os.Binder;
import android.view.DisplayCutout;
import android.view.WindowMetrics;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ServiceWorkerWebSettings;
import android.webkit.TracingConfig;
import android.webkit.WebViewRenderProcess;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b$$ExternalSyntheticApiModelOutline0 {
    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m54m() {
    }

    /* JADX INFO: renamed from: m$1, reason: collision with other method in class */
    public static /* synthetic */ void m63m$1() {
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m60m(Object obj) {
        return obj instanceof DisplayCutout;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m49m() {
        return WindowMetrics.class;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ WebViewRenderProcess m47m(Object obj) {
        return (WebViewRenderProcess) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ TracingConfig.Builder m42m() {
        return new TracingConfig.Builder();
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ ServiceWorkerWebSettings m41m(Object obj) {
        return (ServiceWorkerWebSettings) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ SafeBrowsingResponse m39m(Object obj) {
        return (SafeBrowsingResponse) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ WindowMetrics m38m(Object obj) {
        return (WindowMetrics) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ DisplayCutout m36m(Object obj) {
        return (DisplayCutout) obj;
    }

    public static /* synthetic */ Binder m(String str) {
        return new Binder(str);
    }

    public static /* synthetic */ JobInfo.TriggerContentUri m(Uri uri, int i) {
        return new JobInfo.TriggerContentUri(uri, i);
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo m(Object obj) {
        return (ApplicationExitInfo) obj;
    }
}
