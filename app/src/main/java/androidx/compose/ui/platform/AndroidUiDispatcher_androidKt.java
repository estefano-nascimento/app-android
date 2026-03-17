package androidx.compose.ui.platform;

import android.os.Looper;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidUiDispatcher_androidKt {
    public static final /* synthetic */ boolean IsEnabledMessageCompanion() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
