package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"okio/Okio__JvmOkioKt", "okio/Okio__OkioKt"}, k = 4, mv = {1, 4, 1})
public final class Okio {
    public static final Sink ColorUtils(File file) throws FileNotFoundException {
        return Okio__JvmOkioKt.ColorUtils(file);
    }

    public static final Sink ColorUtilsCompanion() {
        return Okio__OkioKt.ColorUtilsCompanion();
    }

    public static final Source ColorUtilsCompanion(File file) throws FileNotFoundException {
        return Okio__JvmOkioKt.ColorUtilsCompanion(file);
    }

    public static final Source ColorUtilsCompanion(Socket socket) throws IOException {
        return Okio__JvmOkioKt.ColorUtilsCompanion(socket);
    }

    public static final BufferedSink FlutterError(Sink sink) {
        return Okio__OkioKt.FlutterError(sink);
    }

    public static final Sink FlutterError(File file, boolean z) throws FileNotFoundException {
        return Okio__JvmOkioKt.FlutterError(file, z);
    }

    public static final Sink FlutterError(OutputStream outputStream) {
        return Okio__JvmOkioKt.FlutterError(outputStream);
    }

    public static final Sink FlutterError(Socket socket) throws IOException {
        return Okio__JvmOkioKt.FlutterError(socket);
    }

    public static final Source FlutterError(InputStream inputStream) {
        return Okio__JvmOkioKt.FlutterError(inputStream);
    }

    public static final BufferedSource IsEnabledMessage(Source source) {
        return Okio__OkioKt.IsEnabledMessage(source);
    }

    public static final boolean IsEnabledMessage(AssertionError assertionError) {
        return Okio__JvmOkioKt.IsEnabledMessage(assertionError);
    }

    public static final Sink IsEnabledMessageCompanion(File file) throws FileNotFoundException {
        return FlutterError(file, false);
    }
}
