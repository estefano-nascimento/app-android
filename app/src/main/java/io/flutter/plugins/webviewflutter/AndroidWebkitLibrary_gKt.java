package io.flutter.plugins.webviewflutter;

import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\r"}, d2 = {"", "channelName", "Lio/flutter/plugins/webviewflutter/AndroidWebKitError;", "createConnectionError", "(Ljava/lang/String;)Lio/flutter/plugins/webviewflutter/AndroidWebKitError;", "", Constants.EXCEPTION, "", "", "wrapError", "(Ljava/lang/Throwable;)Ljava/util/List;", "result", "wrapResult", "(Ljava/lang/Object;)Ljava/util/List;"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class AndroidWebkitLibrary_gKt {
    public static final List<Object> wrapResult(Object obj) {
        return CollectionsKt.listOf(obj);
    }

    public static final List<Object> wrapError(Throwable th) {
        if (th instanceof AndroidWebKitError) {
            AndroidWebKitError androidWebKitError = (AndroidWebKitError) th;
            return CollectionsKt.listOf(androidWebKitError.getCode(), th.getMessage(), androidWebKitError.getDetails());
        }
        String simpleName = th.getClass().getSimpleName();
        String string = th.toString();
        Throwable cause = th.getCause();
        String stackTraceString = Log.getStackTraceString(th);
        StringBuilder sb = new StringBuilder("Cause: ");
        sb.append(cause);
        sb.append(", Stacktrace: ");
        sb.append(stackTraceString);
        return CollectionsKt.listOf((Object[]) new String[]{simpleName, string, sb.toString()});
    }

    public static final AndroidWebKitError createConnectionError(String str) {
        StringBuilder sb = new StringBuilder("Unable to establish connection on channel: '");
        sb.append(str);
        sb.append("'.");
        return new AndroidWebKitError("channel-error", sb.toString(), "");
    }
}
