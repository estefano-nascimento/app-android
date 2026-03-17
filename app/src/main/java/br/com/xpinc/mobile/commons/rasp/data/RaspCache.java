package br.com.xpinc.mobile.commons.rasp.data;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\r\bf\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fR\u001c\u0010\u0007\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0003\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0004\"\u0004\b\u0003\u0010\u0006R\u001c\u0010\u0005\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\b\u0010\u0006R\u001c\u0010\r\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0004\"\u0004\b\f\u0010\u0006R\u001c\u0010\u000b\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\u0004\"\u0004\b\r\u0010\u0006R\u001c\u0010\b\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0004\"\u0004\b\u0007\u0010\u0006R\u001c\u0010\u000e\u001a\u00020\u00028'@'X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u0004\"\u0004\b\n\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;", "", "", "ColorUtilsCompanion", "()Z", "ColorUtils", "(Z)V", "FlutterError", "WakelockPlusApi", "Messages_gKt", "IsEnabledMessage", "ToggleMessage", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RaspCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtilsCompanion;

    void ColorUtils(boolean z);

    boolean ColorUtils();

    void ColorUtilsCompanion(boolean z);

    boolean ColorUtilsCompanion();

    void FlutterError(boolean z);

    boolean FlutterError();

    void IsEnabledMessage(boolean z);

    boolean IsEnabledMessage();

    void IsEnabledMessageCompanion(boolean z);

    boolean IsEnabledMessageCompanion();

    void Messages_gKt(boolean z);

    boolean Messages_gKt();

    boolean ToggleMessage();

    void WakelockPlusApi(boolean z);

    boolean WakelockPlusApi();

    void WakelockPlusApiCompanion(boolean z);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        static {
            int i = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }
}
