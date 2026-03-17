package androidx.compose.ui.text.style;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LineBreak_androidKt {
    public static final /* synthetic */ int ColorUtils(int i) {
        return i & 255;
    }

    public static final /* synthetic */ int FlutterError(int i) {
        return (i >> 8) & 255;
    }

    public static final /* synthetic */ int IsEnabledMessage(int i, int i2, int i3) {
        return i | (i2 << 8) | (i3 << 16);
    }

    public static final /* synthetic */ int IsEnabledMessageCompanion(int i) {
        return (i >> 16) & 255;
    }
}
