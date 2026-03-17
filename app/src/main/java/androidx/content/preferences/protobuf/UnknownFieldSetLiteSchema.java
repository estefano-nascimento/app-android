package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Writer;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class UnknownFieldSetLiteSchema extends UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> {
    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ void ColorUtils(UnknownFieldSetLite unknownFieldSetLite, int i, long j) {
        unknownFieldSetLite.FlutterError(WireFormat.ColorUtils(i, 0), Long.valueOf(j));
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* bridge */ /* synthetic */ void ColorUtils(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        ((GeneratedMessageLite) obj).unknownFields = unknownFieldSetLite;
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ int ColorUtilsCompanion(UnknownFieldSetLite unknownFieldSetLite) {
        UnknownFieldSetLite unknownFieldSetLite2 = unknownFieldSetLite;
        int i = unknownFieldSetLite2.ColorUtils;
        if (i != -1) {
            return i;
        }
        int iFlutterError = 0;
        for (int i2 = 0; i2 < unknownFieldSetLite2.IsEnabledMessageCompanion; i2++) {
            iFlutterError += CodedOutputStream.FlutterError(WireFormat.IsEnabledMessage(unknownFieldSetLite2.IsEnabledMessage[i2]), (ByteString) unknownFieldSetLite2.ColorUtilsCompanion[i2]);
        }
        unknownFieldSetLite2.ColorUtils = iFlutterError;
        return iFlutterError;
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ void ColorUtilsCompanion(UnknownFieldSetLite unknownFieldSetLite, int i, long j) {
        unknownFieldSetLite.FlutterError(WireFormat.ColorUtils(i, 1), Long.valueOf(j));
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ void ColorUtilsCompanion(UnknownFieldSetLite unknownFieldSetLite, int i, ByteString byteString) {
        unknownFieldSetLite.FlutterError(WireFormat.ColorUtils(i, 2), byteString);
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ void ColorUtilsCompanion(UnknownFieldSetLite unknownFieldSetLite, int i, UnknownFieldSetLite unknownFieldSetLite2) {
        unknownFieldSetLite.FlutterError(WireFormat.ColorUtils(i, 3), unknownFieldSetLite2);
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ void ColorUtilsCompanion(UnknownFieldSetLite unknownFieldSetLite, Writer writer) throws IOException {
        unknownFieldSetLite.FlutterError(writer);
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ void FlutterError(UnknownFieldSetLite unknownFieldSetLite, Writer writer) throws IOException {
        UnknownFieldSetLite unknownFieldSetLite2 = unknownFieldSetLite;
        if (writer.IsEnabledMessageCompanion() == Writer.FieldOrder.DESCENDING) {
            for (int i = unknownFieldSetLite2.IsEnabledMessageCompanion - 1; i >= 0; i--) {
                writer.ColorUtilsCompanion(WireFormat.IsEnabledMessage(unknownFieldSetLite2.IsEnabledMessage[i]), unknownFieldSetLite2.ColorUtilsCompanion[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < unknownFieldSetLite2.IsEnabledMessageCompanion; i2++) {
            writer.ColorUtilsCompanion(WireFormat.IsEnabledMessage(unknownFieldSetLite2.IsEnabledMessage[i2]), unknownFieldSetLite2.ColorUtilsCompanion[i2]);
        }
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* bridge */ /* synthetic */ void FlutterError(Object obj, UnknownFieldSetLite unknownFieldSetLite) {
        ((GeneratedMessageLite) obj).unknownFields = unknownFieldSetLite;
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ UnknownFieldSetLite IsEnabledMessage(UnknownFieldSetLite unknownFieldSetLite, UnknownFieldSetLite unknownFieldSetLite2) {
        UnknownFieldSetLite unknownFieldSetLite3 = unknownFieldSetLite;
        UnknownFieldSetLite unknownFieldSetLite4 = unknownFieldSetLite2;
        return !unknownFieldSetLite4.equals(UnknownFieldSetLite.IsEnabledMessageCompanion()) ? UnknownFieldSetLite.IsEnabledMessage(unknownFieldSetLite3, unknownFieldSetLite4) : unknownFieldSetLite3;
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ int IsEnabledMessageCompanion(UnknownFieldSetLite unknownFieldSetLite) {
        return unknownFieldSetLite.IsEnabledMessage();
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ void IsEnabledMessageCompanion(UnknownFieldSetLite unknownFieldSetLite, int i, int i2) {
        unknownFieldSetLite.FlutterError(WireFormat.ColorUtils(i, 5), Integer.valueOf(i2));
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* bridge */ /* synthetic */ UnknownFieldSetLite Messages_gKt(UnknownFieldSetLite unknownFieldSetLite) {
        UnknownFieldSetLite unknownFieldSetLite2 = unknownFieldSetLite;
        unknownFieldSetLite2.FlutterError = false;
        return unknownFieldSetLite2;
    }

    UnknownFieldSetLiteSchema() {
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ UnknownFieldSetLite IsEnabledMessage(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.IsEnabledMessageCompanion()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteFlutterError = UnknownFieldSetLite.FlutterError();
        generatedMessageLite.unknownFields = unknownFieldSetLiteFlutterError;
        return unknownFieldSetLiteFlutterError;
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* bridge */ /* synthetic */ UnknownFieldSetLite FlutterError(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final void ColorUtils(Object obj) {
        ((GeneratedMessageLite) obj).unknownFields.FlutterError = false;
    }

    @Override // androidx.content.preferences.protobuf.UnknownFieldSchema
    final /* synthetic */ UnknownFieldSetLite IsEnabledMessageCompanion() {
        return UnknownFieldSetLite.FlutterError();
    }
}
