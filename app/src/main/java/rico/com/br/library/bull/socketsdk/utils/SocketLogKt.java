package rico.com.br.library.bull.socketsdk.utils;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.BaseSocket;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005\u001a\"\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t¨\u0006\u000b"}, d2 = {"logState", "", "state", "Lrico/com/br/library/bull/socketsdk/connection/socket/BaseSocket$SocketState;", Constants.IDENTIFIER, "", "message", "log", FirebaseAnalytics.Param.LEVEL, "", "currentLevel", "socketsdk_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SocketLogKt {
    public static final void ColorUtilsCompanion(BaseSocket.SocketState socketState, String str, String str2) {
        Intrinsics.checkNotNullParameter(socketState, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        StringBuilder sb = new StringBuilder("[");
        sb.append(socketState);
        sb.append("]: ");
        sb.append(str);
        sb.append(" - ");
        sb.append(str2);
        FlutterError(sb.toString(), 11, 4);
    }

    public static /* synthetic */ void IsEnabledMessage(String str, int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = 4;
        }
        if ((i3 & 4) != 0) {
            i2 = 4;
        }
        FlutterError(str, i, i2);
    }

    public static final void FlutterError(String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "");
        LogLevel logLevel = LogLevel.INSTANCE;
        if (!LogLevel.IsEnabledMessageCompanion(i2, 1)) {
            LogLevel logLevel2 = LogLevel.INSTANCE;
            if (!LogLevel.IsEnabledMessageCompanion(i2, i)) {
                return;
            }
        }
        LogLevel logLevel3 = LogLevel.INSTANCE;
        LogLevel.IsEnabledMessageCompanion(i);
    }
}
