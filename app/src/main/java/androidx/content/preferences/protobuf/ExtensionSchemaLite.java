package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.ExtensionRegistryLite;
import androidx.content.preferences.protobuf.GeneratedMessageLite;
import androidx.content.preferences.protobuf.WireFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class ExtensionSchemaLite extends ExtensionSchema<GeneratedMessageLite.ExtensionDescriptor> {
    ExtensionSchemaLite() {
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final boolean IsEnabledMessageCompanion(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final FieldSet<GeneratedMessageLite.ExtensionDescriptor> IsEnabledMessage(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final FieldSet<GeneratedMessageLite.ExtensionDescriptor> IsEnabledMessageCompanion(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).IsEnabledMessage();
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final <UT, UB> UB IsEnabledMessage(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) throws IOException {
        Object objValueOf;
        ArrayList arrayList;
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        int i = generatedExtension.IsEnabledMessage.IsEnabledMessage;
        if (generatedExtension.IsEnabledMessage.IsEnabledMessageCompanion && generatedExtension.IsEnabledMessage.FlutterError) {
            switch (AnonymousClass1.FlutterError[generatedExtension.IsEnabledMessage.ColorUtilsCompanion.ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    reader.IsEnabledMessageCompanion(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    reader.WakelockPlusApiCompanion(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    reader.Messages_gKt(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    reader._BOUNDARY(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    reader.WakelockPlusApi(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    reader.ToggleMessage(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    reader.FlutterError(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    reader.ColorUtilsCompanion(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    reader.CoroutineDebuggingKt(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    reader.ToggleMessageCompanion(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    reader.WakelockPlusApiCompanionExternalSyntheticLambda0(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    reader.ArtificialStackFrames(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    reader.WakelockPlusApiCompanioncodec2(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    reader.ColorUtils(arrayList);
                    ub = (UB) SchemaUtil.IsEnabledMessage(i, arrayList, generatedExtension.IsEnabledMessage.ColorUtils, ub, unknownFieldSchema);
                    break;
                default:
                    StringBuilder sb = new StringBuilder("Type cannot be packed: ");
                    sb.append(generatedExtension.IsEnabledMessage.ColorUtilsCompanion);
                    throw new IllegalStateException(sb.toString());
            }
            fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, arrayList);
        } else {
            if (generatedExtension.IsEnabledMessage.ColorUtilsCompanion == WireFormat.FieldType.ENUM) {
                int iToggleMessage = reader.ToggleMessage();
                if (generatedExtension.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion(iToggleMessage) == null) {
                    return (UB) SchemaUtil.IsEnabledMessage(i, iToggleMessage, ub, unknownFieldSchema);
                }
                objValueOf = Integer.valueOf(iToggleMessage);
            } else {
                switch (AnonymousClass1.FlutterError[generatedExtension.IsEnabledMessage.ColorUtilsCompanion.ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(reader.ColorUtils());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(reader.WakelockPlusApiCompanion());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(reader.WakelockPlusApiCompanionExternalSyntheticLambda0());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(reader.ICustomTabsCallbackDefault());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(reader.ToggleMessage());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(reader.Messages_gKt());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(reader.ToggleMessageCompanion());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(reader.IsEnabledMessageCompanion());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(reader.CoroutineDebuggingKt());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(reader.WakelockPlusApiCompanionExternalSyntheticLambda1());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(reader.WakelockPlusApiCompanioncodec2());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(reader.ArtificialStackFrames());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(reader.WakelockPlusApiCodec());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = reader.ColorUtilsCompanion();
                        break;
                    case 16:
                        objValueOf = reader._CREATION();
                        break;
                    case 17:
                        objValueOf = reader.ColorUtilsCompanion(generatedExtension.ColorUtilsCompanion.getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        objValueOf = reader.IsEnabledMessageCompanion(generatedExtension.ColorUtilsCompanion.getClass(), extensionRegistryLite);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            }
            if (generatedExtension.IsEnabledMessage.IsEnabledMessageCompanion) {
                fieldSet.IsEnabledMessageCompanion(generatedExtension.IsEnabledMessage, objValueOf);
            } else {
                int i2 = AnonymousClass1.FlutterError[generatedExtension.IsEnabledMessage.ColorUtilsCompanion.ordinal()];
                if (i2 == 17 || i2 == 18) {
                    Object objIsEnabledMessageCompanion = fieldSet.ColorUtilsCompanion.get(generatedExtension.IsEnabledMessage);
                    if (objIsEnabledMessageCompanion instanceof LazyField) {
                        LazyField lazyField = (LazyField) objIsEnabledMessageCompanion;
                        objIsEnabledMessageCompanion = lazyField.IsEnabledMessageCompanion(lazyField.IsEnabledMessage);
                    }
                    if (objIsEnabledMessageCompanion != null) {
                        objValueOf = Internal.IsEnabledMessage(objIsEnabledMessageCompanion, objValueOf);
                    }
                }
                fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, objValueOf);
            }
        }
        return ub;
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.ExtensionSchemaLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            FlutterError = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                FlutterError[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                FlutterError[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                FlutterError[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                FlutterError[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                FlutterError[WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                FlutterError[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                FlutterError[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                FlutterError[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                FlutterError[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                FlutterError[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                FlutterError[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                FlutterError[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                FlutterError[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                FlutterError[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final int IsEnabledMessageCompanion(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.ExtensionDescriptor) entry.getKey()).IsEnabledMessage;
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final void ColorUtilsCompanion(Writer writer, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.ExtensionDescriptor extensionDescriptor = (GeneratedMessageLite.ExtensionDescriptor) entry.getKey();
        if (extensionDescriptor.IsEnabledMessageCompanion) {
            switch (AnonymousClass1.FlutterError[extensionDescriptor.ColorUtilsCompanion.ordinal()]) {
                case 1:
                    SchemaUtil.IsEnabledMessage(extensionDescriptor.IsEnabledMessage, (List<Double>) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 2:
                    SchemaUtil.WakelockPlusApi(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 3:
                    SchemaUtil.ToggleMessageCompanion(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 4:
                    SchemaUtil.WakelockPlusApiCompanionExternalSyntheticLambda1(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 5:
                    SchemaUtil.WakelockPlusApiCompanion(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 6:
                    SchemaUtil.ColorUtils(extensionDescriptor.IsEnabledMessage, (List<Long>) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 7:
                    SchemaUtil.FlutterError(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 8:
                    SchemaUtil.IsEnabledMessageCompanion(extensionDescriptor.IsEnabledMessage, (List<Boolean>) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 9:
                    SchemaUtil.WakelockPlusApiCompanionExternalSyntheticLambda0(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 10:
                    SchemaUtil.Messages_gKt(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 11:
                    SchemaUtil.ToggleMessage(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 12:
                    SchemaUtil.ArtificialStackFrames(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 13:
                    SchemaUtil.WakelockPlusApiCodec(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 14:
                    SchemaUtil.WakelockPlusApiCompanion(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer, extensionDescriptor.FlutterError);
                    break;
                case 15:
                    SchemaUtil.ColorUtilsCompanion(extensionDescriptor.IsEnabledMessage, (List) entry.getValue(), writer);
                    break;
                case 16:
                    SchemaUtil.ColorUtils(extensionDescriptor.IsEnabledMessage, (List<String>) entry.getValue(), writer);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        SchemaUtil.IsEnabledMessageCompanion(extensionDescriptor.IsEnabledMessage, (List<?>) entry.getValue(), writer, Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        SchemaUtil.ColorUtils(extensionDescriptor.IsEnabledMessage, (List<?>) entry.getValue(), writer, Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (AnonymousClass1.FlutterError[extensionDescriptor.ColorUtilsCompanion.ordinal()]) {
            case 1:
                writer.IsEnabledMessageCompanion(extensionDescriptor.IsEnabledMessage, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                writer.ColorUtils(extensionDescriptor.IsEnabledMessage, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                writer.IsEnabledMessage(extensionDescriptor.IsEnabledMessage, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                writer.IsEnabledMessageCompanion(extensionDescriptor.IsEnabledMessage, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                writer.IsEnabledMessageCompanion(extensionDescriptor.IsEnabledMessage, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                writer.FlutterError(extensionDescriptor.IsEnabledMessage, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                writer.FlutterError(extensionDescriptor.IsEnabledMessage, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                writer.ColorUtils(extensionDescriptor.IsEnabledMessage, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                writer.WakelockPlusApi(extensionDescriptor.IsEnabledMessage, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                writer.ColorUtilsCompanion(extensionDescriptor.IsEnabledMessage, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                writer.ColorUtilsCompanion(extensionDescriptor.IsEnabledMessage, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                writer.ToggleMessage(extensionDescriptor.IsEnabledMessage, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                writer.ColorUtils(extensionDescriptor.IsEnabledMessage, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                writer.IsEnabledMessageCompanion(extensionDescriptor.IsEnabledMessage, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                writer.FlutterError(extensionDescriptor.IsEnabledMessage, (ByteString) entry.getValue());
                break;
            case 16:
                writer.ColorUtils(extensionDescriptor.IsEnabledMessage, (String) entry.getValue());
                break;
            case 17:
                writer.ColorUtils(extensionDescriptor.IsEnabledMessage, entry.getValue(), Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(entry.getValue().getClass()));
                break;
            case 18:
                writer.FlutterError(extensionDescriptor.IsEnabledMessage, entry.getValue(), Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(entry.getValue().getClass()));
                break;
        }
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final Object ColorUtilsCompanion(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i) {
        return extensionRegistryLite.ColorUtilsCompanion.get(new ExtensionRegistryLite.ObjectIntPair(messageLite, i));
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final void IsEnabledMessageCompanion(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, reader.IsEnabledMessageCompanion(generatedExtension.ColorUtilsCompanion.getClass(), extensionRegistryLite));
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final void IsEnabledMessage(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        MessageLite messageLiteColorUtils = generatedExtension.ColorUtilsCompanion._CREATION().ColorUtils();
        BinaryReader binaryReaderFlutterError = BinaryReader.FlutterError(ByteBuffer.wrap(byteString.WakelockPlusApiCompanion()));
        Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(messageLiteColorUtils.getClass()).ColorUtilsCompanion(messageLiteColorUtils, binaryReaderFlutterError, extensionRegistryLite);
        fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, messageLiteColorUtils);
        if (binaryReaderFlutterError.FlutterError() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.ColorUtils();
        }
    }

    @Override // androidx.content.preferences.protobuf.ExtensionSchema
    final void ColorUtils(Object obj) {
        FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet = ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
        if (fieldSet.IsEnabledMessageCompanion) {
            return;
        }
        fieldSet.ColorUtilsCompanion.IsEnabledMessageCompanion();
        fieldSet.IsEnabledMessageCompanion = true;
    }
}
