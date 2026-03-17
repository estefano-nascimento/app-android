package androidx.transition;

import android.os.IBinder;

/* JADX INFO: loaded from: classes6.dex */
class WindowIdApi14 implements WindowIdImpl {
    private final IBinder FlutterError;

    public boolean equals(Object obj) {
        return (obj instanceof WindowIdApi14) && ((WindowIdApi14) obj).FlutterError.equals(this.FlutterError);
    }

    public int hashCode() {
        return this.FlutterError.hashCode();
    }
}
