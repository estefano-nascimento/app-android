package androidx.content.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
abstract class UnknownFieldSchema<T, B> {
    abstract void ColorUtils(Object obj);

    abstract void ColorUtils(B b, int i, long j);

    abstract void ColorUtils(Object obj, T t);

    abstract int ColorUtilsCompanion(T t);

    abstract void ColorUtilsCompanion(B b, int i, long j);

    abstract void ColorUtilsCompanion(B b, int i, ByteString byteString);

    abstract void ColorUtilsCompanion(B b, int i, T t);

    abstract void ColorUtilsCompanion(T t, Writer writer) throws IOException;

    abstract T FlutterError(Object obj);

    abstract void FlutterError(T t, Writer writer) throws IOException;

    abstract void FlutterError(Object obj, B b);

    abstract B IsEnabledMessage(Object obj);

    abstract T IsEnabledMessage(T t, T t2);

    abstract int IsEnabledMessageCompanion(T t);

    abstract B IsEnabledMessageCompanion();

    abstract void IsEnabledMessageCompanion(B b, int i, int i2);

    abstract T Messages_gKt(B b);

    UnknownFieldSchema() {
    }

    final boolean ColorUtils(B b, Reader reader) throws IOException {
        int iIsEnabledMessage = reader.IsEnabledMessage();
        int iIsEnabledMessage2 = WireFormat.IsEnabledMessage(iIsEnabledMessage);
        int iFlutterError = WireFormat.FlutterError(iIsEnabledMessage);
        if (iFlutterError == 0) {
            ColorUtils(b, iIsEnabledMessage2, reader.WakelockPlusApiCompanionExternalSyntheticLambda0());
            return true;
        }
        if (iFlutterError == 1) {
            ColorUtilsCompanion(b, iIsEnabledMessage2, reader.Messages_gKt());
            return true;
        }
        if (iFlutterError == 2) {
            ColorUtilsCompanion((Object) b, iIsEnabledMessage2, reader.ColorUtilsCompanion());
            return true;
        }
        if (iFlutterError != 3) {
            if (iFlutterError == 4) {
                return false;
            }
            if (iFlutterError == 5) {
                IsEnabledMessageCompanion(b, iIsEnabledMessage2, reader.ToggleMessageCompanion());
                return true;
            }
            throw InvalidProtocolBufferException.FlutterError();
        }
        B bIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int iColorUtils = WireFormat.ColorUtils(iIsEnabledMessage2, 4);
        while (reader.FlutterError() != Integer.MAX_VALUE && ColorUtils((Object) bIsEnabledMessageCompanion, reader)) {
        }
        if (iColorUtils != reader.IsEnabledMessage()) {
            throw InvalidProtocolBufferException.ColorUtils();
        }
        ColorUtilsCompanion(b, iIsEnabledMessage2, Messages_gKt(bIsEnabledMessageCompanion));
        return true;
    }
}
