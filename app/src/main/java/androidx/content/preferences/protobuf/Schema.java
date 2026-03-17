package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.ArrayDecoders;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
interface Schema<T> {
    void ColorUtils(T t, T t2);

    void ColorUtils(T t, byte[] bArr, int i, int i2, ArrayDecoders.Registers registers) throws IOException;

    int ColorUtilsCompanion(T t);

    void ColorUtilsCompanion(T t, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    int FlutterError(T t);

    T FlutterError();

    void IsEnabledMessage(T t, Writer writer) throws IOException;

    boolean IsEnabledMessage(T t);

    void IsEnabledMessageCompanion(T t);

    boolean IsEnabledMessageCompanion(T t, T t2);
}
