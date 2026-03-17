package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.FieldSet;
import androidx.content.preferences.protobuf.LazyField;
import androidx.content.preferences.protobuf.SmallSortedMap;
import androidx.content.preferences.protobuf.WireFormat;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class MessageSetSchema<T> implements Schema<T> {
    private final MessageLite ColorUtils;
    private final ExtensionSchema<?> FlutterError;
    private final UnknownFieldSchema<?, ?> IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;

    private MessageSetSchema(UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MessageLite messageLite) {
        this.IsEnabledMessage = unknownFieldSchema;
        this.IsEnabledMessageCompanion = extensionSchema.IsEnabledMessageCompanion(messageLite);
        this.FlutterError = extensionSchema;
        this.ColorUtils = messageLite;
    }

    static <T> MessageSetSchema<T> IsEnabledMessage(UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MessageLite messageLite) {
        return new MessageSetSchema<>(unknownFieldSchema, extensionSchema, messageLite);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final T FlutterError() {
        return (T) this.ColorUtils._CREATION().ColorUtils();
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final boolean IsEnabledMessageCompanion(T t, T t2) {
        if (!this.IsEnabledMessage.FlutterError(t).equals(this.IsEnabledMessage.FlutterError(t2))) {
            return false;
        }
        if (this.IsEnabledMessageCompanion) {
            return this.FlutterError.IsEnabledMessage(t).equals(this.FlutterError.IsEnabledMessage(t2));
        }
        return true;
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final int ColorUtilsCompanion(T t) {
        int iHashCode = this.IsEnabledMessage.FlutterError(t).hashCode();
        return this.IsEnabledMessageCompanion ? (iHashCode * 53) + this.FlutterError.IsEnabledMessage(t).hashCode() : iHashCode;
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final void ColorUtils(T t, T t2) {
        SchemaUtil.ColorUtils(this.IsEnabledMessage, t, t2);
        if (this.IsEnabledMessageCompanion) {
            SchemaUtil.IsEnabledMessage(this.FlutterError, t, t2);
        }
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final void IsEnabledMessage(T t, Writer writer) throws IOException {
        Iterator itIsEnabledMessage = this.FlutterError.IsEnabledMessage(t).IsEnabledMessage();
        while (itIsEnabledMessage.hasNext()) {
            Map.Entry entry = (Map.Entry) itIsEnabledMessage.next();
            FieldSet.FieldDescriptorLite fieldDescriptorLite = (FieldSet.FieldDescriptorLite) entry.getKey();
            if (fieldDescriptorLite.IsEnabledMessageCompanion() != WireFormat.JavaType.MESSAGE || fieldDescriptorLite.ColorUtilsCompanion() || fieldDescriptorLite.IsEnabledMessage()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof LazyField.LazyEntry) {
                writer.ColorUtilsCompanion(fieldDescriptorLite.FlutterError(), ((LazyField.LazyEntry) entry).ColorUtils.getValue().ColorUtils());
            } else {
                writer.ColorUtilsCompanion(fieldDescriptorLite.FlutterError(), entry.getValue());
            }
        }
        UnknownFieldSchema<?, ?> unknownFieldSchema = this.IsEnabledMessage;
        unknownFieldSchema.FlutterError(unknownFieldSchema.FlutterError(t), writer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c5 A[EDGE_INSN: B:56:0x00c5->B:32:0x00c5 BREAK  A[LOOP:1: B:18:0x006b->B:59:0x006b], SYNTHETIC] */
    @Override // androidx.content.preferences.protobuf.Schema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(T r11, byte[] r12, int r13, int r14, androidx.datastore.preferences.protobuf.ArrayDecoders.Registers r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.MessageSetSchema.ColorUtils(java.lang.Object, byte[], int, int, androidx.datastore.preferences.protobuf.ArrayDecoders$Registers):void");
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final void IsEnabledMessageCompanion(T t) {
        this.IsEnabledMessage.ColorUtils(t);
        this.FlutterError.ColorUtils(t);
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final boolean IsEnabledMessage(T t) {
        return this.FlutterError.IsEnabledMessage(t).FlutterError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.content.preferences.protobuf.Schema
    public final int FlutterError(T t) {
        Iterable iterableEntrySet;
        UnknownFieldSchema<?, ?> unknownFieldSchema = this.IsEnabledMessage;
        int iColorUtilsCompanion = unknownFieldSchema.ColorUtilsCompanion(unknownFieldSchema.FlutterError(t));
        if (!this.IsEnabledMessageCompanion) {
            return iColorUtilsCompanion;
        }
        FieldSet<T> fieldSetIsEnabledMessage = this.FlutterError.IsEnabledMessage(t);
        int iFlutterError = 0;
        for (int i = 0; i < fieldSetIsEnabledMessage.ColorUtilsCompanion.IsEnabledMessageCompanion.size(); i++) {
            iFlutterError += FieldSet.FlutterError(fieldSetIsEnabledMessage.ColorUtilsCompanion.IsEnabledMessageCompanion.get(i));
        }
        SmallSortedMap<T, Object> smallSortedMap = fieldSetIsEnabledMessage.ColorUtilsCompanion;
        if (smallSortedMap.FlutterError.isEmpty()) {
            iterableEntrySet = SmallSortedMap.EmptySet.FlutterError();
        } else {
            iterableEntrySet = smallSortedMap.FlutterError.entrySet();
        }
        Iterator<T> it = iterableEntrySet.iterator();
        while (it.hasNext()) {
            iFlutterError += FieldSet.FlutterError((Map.Entry) it.next());
        }
        return iColorUtilsCompanion + iFlutterError;
    }

    @Override // androidx.content.preferences.protobuf.Schema
    public final void ColorUtilsCompanion(T t, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        boolean zICustomTabsCallback;
        UnknownFieldSchema<?, ?> unknownFieldSchema = this.IsEnabledMessage;
        ExtensionSchema<?> extensionSchema = this.FlutterError;
        Object objIsEnabledMessage = unknownFieldSchema.IsEnabledMessage(t);
        FieldSet<T> fieldSetIsEnabledMessageCompanion = extensionSchema.IsEnabledMessageCompanion(t);
        while (reader.FlutterError() != Integer.MAX_VALUE) {
            try {
                int iIsEnabledMessage = reader.IsEnabledMessage();
                if (iIsEnabledMessage != WireFormat.IsEnabledMessageCompanion) {
                    if (WireFormat.FlutterError(iIsEnabledMessage) == 2) {
                        Object objColorUtilsCompanion = extensionSchema.ColorUtilsCompanion(extensionRegistryLite, this.ColorUtils, WireFormat.IsEnabledMessage(iIsEnabledMessage));
                        if (objColorUtilsCompanion != null) {
                            extensionSchema.IsEnabledMessageCompanion(reader, objColorUtilsCompanion, extensionRegistryLite, fieldSetIsEnabledMessageCompanion);
                        } else {
                            zICustomTabsCallback = unknownFieldSchema.ColorUtils(objIsEnabledMessage, reader);
                        }
                    } else {
                        zICustomTabsCallback = reader.ICustomTabsCallback();
                    }
                    if (!zICustomTabsCallback) {
                        return;
                    }
                } else {
                    Object objColorUtilsCompanion2 = null;
                    int iCoroutineDebuggingKt = 0;
                    ByteString byteStringColorUtilsCompanion = null;
                    while (reader.FlutterError() != Integer.MAX_VALUE) {
                        int iIsEnabledMessage2 = reader.IsEnabledMessage();
                        if (iIsEnabledMessage2 == WireFormat.FlutterError) {
                            iCoroutineDebuggingKt = reader.CoroutineDebuggingKt();
                            objColorUtilsCompanion2 = extensionSchema.ColorUtilsCompanion(extensionRegistryLite, this.ColorUtils, iCoroutineDebuggingKt);
                        } else if (iIsEnabledMessage2 == WireFormat.ColorUtils) {
                            if (objColorUtilsCompanion2 != null) {
                                extensionSchema.IsEnabledMessageCompanion(reader, objColorUtilsCompanion2, extensionRegistryLite, fieldSetIsEnabledMessageCompanion);
                            } else {
                                byteStringColorUtilsCompanion = reader.ColorUtilsCompanion();
                            }
                        } else if (!reader.ICustomTabsCallback()) {
                            break;
                        }
                    }
                    if (reader.IsEnabledMessage() != WireFormat.ColorUtilsCompanion) {
                        throw InvalidProtocolBufferException.ColorUtils();
                    }
                    if (byteStringColorUtilsCompanion != null) {
                        if (objColorUtilsCompanion2 != null) {
                            extensionSchema.IsEnabledMessage(byteStringColorUtilsCompanion, objColorUtilsCompanion2, extensionRegistryLite, fieldSetIsEnabledMessageCompanion);
                        } else {
                            unknownFieldSchema.ColorUtilsCompanion(objIsEnabledMessage, iCoroutineDebuggingKt, byteStringColorUtilsCompanion);
                        }
                    }
                }
            } finally {
                unknownFieldSchema.FlutterError(t, objIsEnabledMessage);
            }
        }
    }
}
