package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ContentScaleKt {
    public static final /* synthetic */ float IsEnabledMessage(long j, long j2) {
        return Size.FlutterError(j2) / Size.FlutterError(j);
    }

    public static final /* synthetic */ float FlutterError(long j, long j2) {
        return Size.IsEnabledMessage(j2) / Size.IsEnabledMessage(j);
    }
}
