package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.FieldSet;
import androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class ExtensionSchema<T extends FieldSet.FieldDescriptorLite<T>> {
    abstract void ColorUtils(Object obj);

    abstract Object ColorUtilsCompanion(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i);

    abstract void ColorUtilsCompanion(Writer writer, Map.Entry<?, ?> entry) throws IOException;

    abstract FieldSet<T> IsEnabledMessage(Object obj);

    abstract <UT, UB> UB IsEnabledMessage(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<T> fieldSet, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) throws IOException;

    abstract void IsEnabledMessage(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<T> fieldSet) throws IOException;

    abstract int IsEnabledMessageCompanion(Map.Entry<?, ?> entry);

    abstract FieldSet<T> IsEnabledMessageCompanion(Object obj);

    abstract void IsEnabledMessageCompanion(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<T> fieldSet) throws IOException;

    abstract boolean IsEnabledMessageCompanion(MessageLite messageLite);

    ExtensionSchema() {
    }
}
