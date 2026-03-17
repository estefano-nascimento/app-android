package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.ExtensionRegistryLite;
import androidx.content.preferences.protobuf.GeneratedMessageLite;
import androidx.content.preferences.protobuf.Internal;
import androidx.content.preferences.protobuf.WireFormat;
import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class ArrayDecoders {
    ArrayDecoders() {
    }

    static final class Registers {
        public final ExtensionRegistryLite ColorUtils;
        public Object ColorUtilsCompanion;
        public long IsEnabledMessage;
        public int IsEnabledMessageCompanion;

        Registers() {
            this.ColorUtils = ExtensionRegistryLite.IsEnabledMessage();
        }

        Registers(ExtensionRegistryLite extensionRegistryLite) {
            this.ColorUtils = extensionRegistryLite;
        }
    }

    static int ColorUtilsCompanion(byte[] bArr, int i, Registers registers) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
            return i2;
        }
        return IsEnabledMessage((int) b, bArr, i2, registers);
    }

    static int IsEnabledMessage(int i, byte[] bArr, int i2, Registers registers) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            registers.IsEnabledMessageCompanion = i5 | (b2 << Ascii.SO);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            registers.IsEnabledMessageCompanion = i7 | (b3 << Ascii.NAK);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            registers.IsEnabledMessageCompanion = i9 | (b4 << Ascii.FS);
            return i10;
        }
        while (true) {
            int i11 = i10 + 1;
            if (bArr[i10] >= 0) {
                registers.IsEnabledMessageCompanion = i9 | ((b4 & 127) << 28);
                return i11;
            }
            i10 = i11;
        }
    }

    static int IsEnabledMessage(byte[] bArr, int i, Registers registers) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            registers.IsEnabledMessage = j;
            return i2;
        }
        return IsEnabledMessage(j, bArr, i2, registers);
    }

    private static int IsEnabledMessage(long j, byte[] bArr, int i, Registers registers) {
        int i2 = i + 1;
        byte b = bArr[i];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i3 = 7;
        while (b < 0) {
            b = bArr[i2];
            i3 += 7;
            j2 |= ((long) (b & 127)) << i3;
            i2++;
        }
        registers.IsEnabledMessage = j2;
        return i2;
    }

    static int FlutterError(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static long ColorUtils(byte[] bArr, int i) {
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    static double IsEnabledMessage(byte[] bArr, int i) {
        return Double.longBitsToDouble(ColorUtils(bArr, i));
    }

    static float ColorUtilsCompanion(byte[] bArr, int i) {
        return Float.intBitsToFloat(FlutterError(bArr, i));
    }

    static int ColorUtilsCompanion(Schema schema, byte[] bArr, int i, int i2, Registers registers) throws IOException {
        int iIsEnabledMessage = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iIsEnabledMessage = IsEnabledMessage(i3, bArr, iIsEnabledMessage, registers);
            i3 = registers.IsEnabledMessageCompanion;
        }
        int i4 = iIsEnabledMessage;
        if (i3 < 0 || i3 > i2 - i4) {
            throw InvalidProtocolBufferException.Messages_gKt();
        }
        Object objFlutterError = schema.FlutterError();
        int i5 = i3 + i4;
        schema.ColorUtils(objFlutterError, bArr, i4, i5, registers);
        schema.IsEnabledMessageCompanion(objFlutterError);
        registers.ColorUtilsCompanion = objFlutterError;
        return i5;
    }

    static int ColorUtilsCompanion(Schema schema, byte[] bArr, int i, int i2, int i3, Registers registers) throws IOException {
        MessageSchema messageSchema = (MessageSchema) schema;
        Object objIsEnabledMessageCompanion = messageSchema.IsEnabledMessageCompanion.IsEnabledMessageCompanion(messageSchema.ColorUtilsCompanion);
        int iFlutterError = messageSchema.FlutterError(objIsEnabledMessageCompanion, bArr, i, i2, i3, registers);
        messageSchema.IsEnabledMessageCompanion(objIsEnabledMessageCompanion);
        registers.ColorUtilsCompanion = objIsEnabledMessageCompanion;
        return iFlutterError;
    }

    static int WakelockPlusApiCompanioncodec2(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iIsEnabledMessage = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        intArrayList.IsEnabledMessageCompanion(registers.IsEnabledMessageCompanion);
        while (iIsEnabledMessage < i3) {
            int iIsEnabledMessage2 = iIsEnabledMessage + 1;
            byte b2 = bArr[iIsEnabledMessage];
            if (b2 >= 0) {
                registers.IsEnabledMessageCompanion = b2;
            } else {
                iIsEnabledMessage2 = IsEnabledMessage((int) b2, bArr, iIsEnabledMessage2, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iIsEnabledMessage = iIsEnabledMessage2 + 1;
            byte b3 = bArr[iIsEnabledMessage2];
            if (b3 >= 0) {
                registers.IsEnabledMessageCompanion = b3;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b3, bArr, iIsEnabledMessage, registers);
            }
            intArrayList.IsEnabledMessageCompanion(registers.IsEnabledMessageCompanion);
        }
        return iIsEnabledMessage;
    }

    static int WakelockPlusApiCompanionExternalSyntheticLambda0(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iIsEnabledMessage = IsEnabledMessage(bArr, i2, registers);
        longArrayList.IsEnabledMessageCompanion(registers.IsEnabledMessage);
        while (iIsEnabledMessage < i3) {
            int iIsEnabledMessage2 = iIsEnabledMessage + 1;
            byte b = bArr[iIsEnabledMessage];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage2 = IsEnabledMessage((int) b, bArr, iIsEnabledMessage2, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iIsEnabledMessage = IsEnabledMessage(bArr, iIsEnabledMessage2, registers);
            longArrayList.IsEnabledMessageCompanion(registers.IsEnabledMessage);
        }
        return iIsEnabledMessage;
    }

    static int FlutterError(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        intArrayList.IsEnabledMessageCompanion(FlutterError(bArr, i2));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iIsEnabledMessage = i4 + 1;
            byte b = bArr[i4];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            intArrayList.IsEnabledMessageCompanion(FlutterError(bArr, iIsEnabledMessage));
            i4 = iIsEnabledMessage + 4;
        }
        return i4;
    }

    static int IsEnabledMessage(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        longArrayList.IsEnabledMessageCompanion(ColorUtils(bArr, i2));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iIsEnabledMessage = i4 + 1;
            byte b = bArr[i4];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            longArrayList.IsEnabledMessageCompanion(ColorUtils(bArr, iIsEnabledMessage));
            i4 = iIsEnabledMessage + 8;
        }
        return i4;
    }

    static int ToggleMessage(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) {
        FloatArrayList floatArrayList = (FloatArrayList) protobufList;
        floatArrayList.ColorUtilsCompanion(Float.intBitsToFloat(FlutterError(bArr, i2)));
        int i4 = i2 + 4;
        while (i4 < i3) {
            int iIsEnabledMessage = i4 + 1;
            byte b = bArr[i4];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            floatArrayList.ColorUtilsCompanion(Float.intBitsToFloat(FlutterError(bArr, iIsEnabledMessage)));
            i4 = iIsEnabledMessage + 4;
        }
        return i4;
    }

    static int ColorUtils(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) {
        DoubleArrayList doubleArrayList = (DoubleArrayList) protobufList;
        doubleArrayList.IsEnabledMessageCompanion(Double.longBitsToDouble(ColorUtils(bArr, i2)));
        int i4 = i2 + 8;
        while (i4 < i3) {
            int iIsEnabledMessage = i4 + 1;
            byte b = bArr[i4];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            doubleArrayList.IsEnabledMessageCompanion(Double.longBitsToDouble(ColorUtils(bArr, iIsEnabledMessage)));
            i4 = iIsEnabledMessage + 8;
        }
        return i4;
    }

    static int IsEnabledMessageCompanion(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) {
        BooleanArrayList booleanArrayList = (BooleanArrayList) protobufList;
        int iIsEnabledMessage = IsEnabledMessage(bArr, i2, registers);
        booleanArrayList.IsEnabledMessageCompanion(registers.IsEnabledMessage != 0);
        while (iIsEnabledMessage < i3) {
            int iIsEnabledMessage2 = iIsEnabledMessage + 1;
            byte b = bArr[iIsEnabledMessage];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage2 = IsEnabledMessage((int) b, bArr, iIsEnabledMessage2, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iIsEnabledMessage = IsEnabledMessage(bArr, iIsEnabledMessage2, registers);
            booleanArrayList.IsEnabledMessageCompanion(registers.IsEnabledMessage != 0);
        }
        return iIsEnabledMessage;
    }

    static int WakelockPlusApi(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iIsEnabledMessage = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        intArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(registers.IsEnabledMessageCompanion));
        while (iIsEnabledMessage < i3) {
            int iIsEnabledMessage2 = iIsEnabledMessage + 1;
            byte b2 = bArr[iIsEnabledMessage];
            if (b2 >= 0) {
                registers.IsEnabledMessageCompanion = b2;
            } else {
                iIsEnabledMessage2 = IsEnabledMessage((int) b2, bArr, iIsEnabledMessage2, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iIsEnabledMessage = iIsEnabledMessage2 + 1;
            byte b3 = bArr[iIsEnabledMessage2];
            if (b3 >= 0) {
                registers.IsEnabledMessageCompanion = b3;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b3, bArr, iIsEnabledMessage, registers);
            }
            intArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(registers.IsEnabledMessageCompanion));
        }
        return iIsEnabledMessage;
    }

    static int Messages_gKt(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iIsEnabledMessage = IsEnabledMessage(bArr, i2, registers);
        longArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(registers.IsEnabledMessage));
        while (iIsEnabledMessage < i3) {
            int iIsEnabledMessage2 = iIsEnabledMessage + 1;
            byte b = bArr[iIsEnabledMessage];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage2 = IsEnabledMessage((int) b, bArr, iIsEnabledMessage2, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iIsEnabledMessage = IsEnabledMessage(bArr, iIsEnabledMessage2, registers);
            longArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(registers.IsEnabledMessage));
        }
        return iIsEnabledMessage;
    }

    static int WakelockPlusApiCompanion(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion + iIsEnabledMessage;
        while (iIsEnabledMessage < i2) {
            int i3 = iIsEnabledMessage + 1;
            byte b2 = bArr[iIsEnabledMessage];
            if (b2 >= 0) {
                registers.IsEnabledMessageCompanion = b2;
                iIsEnabledMessage = i3;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b2, bArr, i3, registers);
            }
            intArrayList.IsEnabledMessageCompanion(registers.IsEnabledMessageCompanion);
        }
        if (iIsEnabledMessage == i2) {
            return iIsEnabledMessage;
        }
        throw InvalidProtocolBufferException.Messages_gKt();
    }

    static int Messages_gKt(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion + iIsEnabledMessage;
        while (iIsEnabledMessage < i2) {
            iIsEnabledMessage = IsEnabledMessage(bArr, iIsEnabledMessage, registers);
            longArrayList.IsEnabledMessageCompanion(registers.IsEnabledMessage);
        }
        if (iIsEnabledMessage == i2) {
            return iIsEnabledMessage;
        }
        throw InvalidProtocolBufferException.Messages_gKt();
    }

    static int IsEnabledMessage(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion + iIsEnabledMessage;
        while (iIsEnabledMessage < i2) {
            intArrayList.IsEnabledMessageCompanion(FlutterError(bArr, iIsEnabledMessage));
            iIsEnabledMessage += 4;
        }
        if (iIsEnabledMessage == i2) {
            return iIsEnabledMessage;
        }
        throw InvalidProtocolBufferException.Messages_gKt();
    }

    static int FlutterError(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion + iIsEnabledMessage;
        while (iIsEnabledMessage < i2) {
            longArrayList.IsEnabledMessageCompanion(ColorUtils(bArr, iIsEnabledMessage));
            iIsEnabledMessage += 8;
        }
        if (iIsEnabledMessage == i2) {
            return iIsEnabledMessage;
        }
        throw InvalidProtocolBufferException.Messages_gKt();
    }

    static int ColorUtils(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        FloatArrayList floatArrayList = (FloatArrayList) protobufList;
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion + iIsEnabledMessage;
        while (iIsEnabledMessage < i2) {
            floatArrayList.ColorUtilsCompanion(Float.intBitsToFloat(FlutterError(bArr, iIsEnabledMessage)));
            iIsEnabledMessage += 4;
        }
        if (iIsEnabledMessage == i2) {
            return iIsEnabledMessage;
        }
        throw InvalidProtocolBufferException.Messages_gKt();
    }

    static int ColorUtilsCompanion(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        DoubleArrayList doubleArrayList = (DoubleArrayList) protobufList;
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion + iIsEnabledMessage;
        while (iIsEnabledMessage < i2) {
            doubleArrayList.IsEnabledMessageCompanion(Double.longBitsToDouble(ColorUtils(bArr, iIsEnabledMessage)));
            iIsEnabledMessage += 8;
        }
        if (iIsEnabledMessage == i2) {
            return iIsEnabledMessage;
        }
        throw InvalidProtocolBufferException.Messages_gKt();
    }

    static int IsEnabledMessageCompanion(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        BooleanArrayList booleanArrayList = (BooleanArrayList) protobufList;
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion + iIsEnabledMessage;
        while (iIsEnabledMessage < i2) {
            iIsEnabledMessage = IsEnabledMessage(bArr, iIsEnabledMessage, registers);
            booleanArrayList.IsEnabledMessageCompanion(registers.IsEnabledMessage != 0);
        }
        if (iIsEnabledMessage == i2) {
            return iIsEnabledMessage;
        }
        throw InvalidProtocolBufferException.Messages_gKt();
    }

    static int WakelockPlusApi(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        IntArrayList intArrayList = (IntArrayList) protobufList;
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion + iIsEnabledMessage;
        while (iIsEnabledMessage < i2) {
            int i3 = iIsEnabledMessage + 1;
            byte b2 = bArr[iIsEnabledMessage];
            if (b2 >= 0) {
                registers.IsEnabledMessageCompanion = b2;
                iIsEnabledMessage = i3;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b2, bArr, i3, registers);
            }
            intArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(registers.IsEnabledMessageCompanion));
        }
        if (iIsEnabledMessage == i2) {
            return iIsEnabledMessage;
        }
        throw InvalidProtocolBufferException.Messages_gKt();
    }

    static int ToggleMessage(byte[] bArr, int i, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        LongArrayList longArrayList = (LongArrayList) protobufList;
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion + iIsEnabledMessage;
        while (iIsEnabledMessage < i2) {
            iIsEnabledMessage = IsEnabledMessage(bArr, iIsEnabledMessage, registers);
            longArrayList.IsEnabledMessageCompanion(CodedInputStream.ColorUtils(registers.IsEnabledMessage));
        }
        if (iIsEnabledMessage == i2) {
            return iIsEnabledMessage;
        }
        throw InvalidProtocolBufferException.Messages_gKt();
    }

    static int ColorUtils(Schema<?> schema, int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        int iColorUtilsCompanion = ColorUtilsCompanion(schema, bArr, i2, i3, registers);
        protobufList.add(registers.ColorUtilsCompanion);
        while (iColorUtilsCompanion < i3) {
            int iIsEnabledMessage = iColorUtilsCompanion + 1;
            byte b = bArr[iColorUtilsCompanion];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iColorUtilsCompanion = ColorUtilsCompanion(schema, bArr, iIsEnabledMessage, i3, registers);
            protobufList.add(registers.ColorUtilsCompanion);
        }
        return iColorUtilsCompanion;
    }

    static int IsEnabledMessageCompanion(Schema schema, int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) throws IOException {
        int i4 = (i & (-8)) | 4;
        int iColorUtilsCompanion = ColorUtilsCompanion(schema, bArr, i2, i3, i4, registers);
        protobufList.add(registers.ColorUtilsCompanion);
        while (iColorUtilsCompanion < i3) {
            int iIsEnabledMessage = iColorUtilsCompanion + 1;
            byte b = bArr[iColorUtilsCompanion];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
            }
            int i5 = iIsEnabledMessage;
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iColorUtilsCompanion = ColorUtilsCompanion(schema, bArr, i5, i3, i4, registers);
            protobufList.add(registers.ColorUtilsCompanion);
        }
        return iColorUtilsCompanion;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int IsEnabledMessage(int i, byte[] bArr, int i2, int i3, Object obj, MessageLite messageLite, UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> unknownFieldSchema, Registers registers) throws IOException {
        Object objValueOf;
        Object objValueOf2;
        int i4 = i >>> 3;
        GeneratedMessageLite.GeneratedExtension<?, ?> generatedExtension = registers.ColorUtils.ColorUtilsCompanion.get(new ExtensionRegistryLite.ObjectIntPair(messageLite, i4));
        if (generatedExtension == null) {
            return IsEnabledMessage(i, bArr, i2, i3, MessageSchema.ColorUtils(obj), registers);
        }
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        extendableMessage.IsEnabledMessage();
        FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet = extendableMessage.extensions;
        if (generatedExtension.IsEnabledMessage.IsEnabledMessageCompanion && generatedExtension.IsEnabledMessage.FlutterError) {
            switch (AnonymousClass1.FlutterError[generatedExtension.IsEnabledMessage.ColorUtilsCompanion.ordinal()]) {
                case 1:
                    DoubleArrayList doubleArrayList = new DoubleArrayList();
                    int iColorUtilsCompanion = ColorUtilsCompanion(bArr, i2, doubleArrayList, registers);
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, doubleArrayList);
                    return iColorUtilsCompanion;
                case 2:
                    FloatArrayList floatArrayList = new FloatArrayList();
                    int iColorUtils = ColorUtils(bArr, i2, floatArrayList, registers);
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, floatArrayList);
                    return iColorUtils;
                case 3:
                case 4:
                    LongArrayList longArrayList = new LongArrayList();
                    int iMessages_gKt = Messages_gKt(bArr, i2, longArrayList, registers);
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, longArrayList);
                    return iMessages_gKt;
                case 5:
                case 6:
                    IntArrayList intArrayList = new IntArrayList();
                    int iWakelockPlusApiCompanion = WakelockPlusApiCompanion(bArr, i2, intArrayList, registers);
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, intArrayList);
                    return iWakelockPlusApiCompanion;
                case 7:
                case 8:
                    LongArrayList longArrayList2 = new LongArrayList();
                    int iFlutterError = FlutterError(bArr, i2, longArrayList2, registers);
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, longArrayList2);
                    return iFlutterError;
                case 9:
                case 10:
                    IntArrayList intArrayList2 = new IntArrayList();
                    int iIsEnabledMessage = IsEnabledMessage(bArr, i2, intArrayList2, registers);
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, intArrayList2);
                    return iIsEnabledMessage;
                case 11:
                    BooleanArrayList booleanArrayList = new BooleanArrayList();
                    int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(bArr, i2, booleanArrayList, registers);
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, booleanArrayList);
                    return iIsEnabledMessageCompanion;
                case 12:
                    IntArrayList intArrayList3 = new IntArrayList();
                    int iWakelockPlusApi = WakelockPlusApi(bArr, i2, intArrayList3, registers);
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, intArrayList3);
                    return iWakelockPlusApi;
                case 13:
                    LongArrayList longArrayList3 = new LongArrayList();
                    int iToggleMessage = ToggleMessage(bArr, i2, longArrayList3, registers);
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, longArrayList3);
                    return iToggleMessage;
                case 14:
                    IntArrayList intArrayList4 = new IntArrayList();
                    int iWakelockPlusApiCompanion2 = WakelockPlusApiCompanion(bArr, i2, intArrayList4, registers);
                    UnknownFieldSetLite unknownFieldSetLite = extendableMessage.unknownFields;
                    UnknownFieldSetLite unknownFieldSetLite2 = (UnknownFieldSetLite) SchemaUtil.IsEnabledMessage(i4, intArrayList4, generatedExtension.IsEnabledMessage.ColorUtils, unknownFieldSetLite != UnknownFieldSetLite.IsEnabledMessageCompanion() ? unknownFieldSetLite : null, unknownFieldSchema);
                    if (unknownFieldSetLite2 != null) {
                        extendableMessage.unknownFields = unknownFieldSetLite2;
                    }
                    fieldSet.ColorUtils(generatedExtension.IsEnabledMessage, intArrayList4);
                    return iWakelockPlusApiCompanion2;
                default:
                    StringBuilder sb = new StringBuilder("Type cannot be packed: ");
                    sb.append(generatedExtension.IsEnabledMessage.ColorUtilsCompanion);
                    throw new IllegalStateException(sb.toString());
            }
        }
        if (generatedExtension.IsEnabledMessage.ColorUtilsCompanion != WireFormat.FieldType.ENUM) {
            switch (AnonymousClass1.FlutterError[generatedExtension.IsEnabledMessage.ColorUtilsCompanion.ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(Double.longBitsToDouble(ColorUtils(bArr, i2)));
                    objValueOf = objValueOf;
                    i2 += 8;
                    break;
                case 2:
                    objValueOf2 = Float.valueOf(Float.intBitsToFloat(FlutterError(bArr, i2)));
                    objValueOf = objValueOf2;
                    i2 += 4;
                    break;
                case 3:
                case 4:
                    i2 = IsEnabledMessage(bArr, i2, registers);
                    objValueOf = Long.valueOf(registers.IsEnabledMessage);
                    break;
                case 5:
                case 6:
                    int i5 = i2 + 1;
                    byte b = bArr[i2];
                    if (b >= 0) {
                        registers.IsEnabledMessageCompanion = b;
                        i2 = i5;
                    } else {
                        i2 = IsEnabledMessage((int) b, bArr, i5, registers);
                    }
                    objValueOf = Integer.valueOf(registers.IsEnabledMessageCompanion);
                    break;
                case 7:
                case 8:
                    objValueOf = Long.valueOf(ColorUtils(bArr, i2));
                    objValueOf = objValueOf;
                    i2 += 8;
                    break;
                case 9:
                case 10:
                    objValueOf2 = Integer.valueOf(FlutterError(bArr, i2));
                    objValueOf = objValueOf2;
                    i2 += 4;
                    break;
                case 11:
                    i2 = IsEnabledMessage(bArr, i2, registers);
                    objValueOf = Boolean.valueOf(registers.IsEnabledMessage != 0);
                    break;
                case 12:
                    int i6 = i2 + 1;
                    byte b2 = bArr[i2];
                    if (b2 >= 0) {
                        registers.IsEnabledMessageCompanion = b2;
                        i2 = i6;
                    } else {
                        i2 = IsEnabledMessage((int) b2, bArr, i6, registers);
                    }
                    objValueOf = Integer.valueOf(CodedInputStream.ColorUtils(registers.IsEnabledMessageCompanion));
                    break;
                case 13:
                    i2 = IsEnabledMessage(bArr, i2, registers);
                    objValueOf = Long.valueOf(CodedInputStream.ColorUtils(registers.IsEnabledMessage));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i2 = ColorUtils(bArr, i2, registers);
                    objValueOf = registers.ColorUtilsCompanion;
                    break;
                case 16:
                    i2 = FlutterError(bArr, i2, registers);
                    objValueOf = registers.ColorUtilsCompanion;
                    break;
                case 17:
                    i2 = ColorUtilsCompanion(Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(generatedExtension.ColorUtilsCompanion.getClass()), bArr, i2, i3, (i4 << 3) | 4, registers);
                    objValueOf = registers.ColorUtilsCompanion;
                    break;
                case 18:
                    i2 = ColorUtilsCompanion(Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(generatedExtension.ColorUtilsCompanion.getClass()), bArr, i2, i3, registers);
                    objValueOf = registers.ColorUtilsCompanion;
                    break;
            }
        } else {
            int i7 = i2 + 1;
            byte b3 = bArr[i2];
            if (b3 >= 0) {
                registers.IsEnabledMessageCompanion = b3;
                i2 = i7;
            } else {
                i2 = IsEnabledMessage((int) b3, bArr, i7, registers);
            }
            if (generatedExtension.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion(registers.IsEnabledMessageCompanion) == null) {
                UnknownFieldSetLite unknownFieldSetLiteFlutterError = extendableMessage.unknownFields;
                if (unknownFieldSetLiteFlutterError == UnknownFieldSetLite.IsEnabledMessageCompanion()) {
                    unknownFieldSetLiteFlutterError = UnknownFieldSetLite.FlutterError();
                    extendableMessage.unknownFields = unknownFieldSetLiteFlutterError;
                }
                SchemaUtil.IsEnabledMessage(i4, registers.IsEnabledMessageCompanion, unknownFieldSetLiteFlutterError, (UnknownFieldSchema<UT, UnknownFieldSetLite>) unknownFieldSchema);
                return i2;
            }
            objValueOf = Integer.valueOf(registers.IsEnabledMessageCompanion);
        }
        if (generatedExtension.IsEnabledMessage.IsEnabledMessageCompanion) {
            fieldSet.IsEnabledMessageCompanion(generatedExtension.IsEnabledMessage, objValueOf);
        } else {
            int i8 = AnonymousClass1.FlutterError[generatedExtension.IsEnabledMessage.ColorUtilsCompanion.ordinal()];
            if (i8 == 17 || i8 == 18) {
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
        return i2;
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.ArrayDecoders$1 */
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
                FlutterError[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                FlutterError[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                FlutterError[WireFormat.FieldType.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                FlutterError[WireFormat.FieldType.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                FlutterError[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                FlutterError[WireFormat.FieldType.BOOL.ordinal()] = 11;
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

    static int IsEnabledMessage(int i, byte[] bArr, int i2, int i3, UnknownFieldSetLite unknownFieldSetLite, Registers registers) throws InvalidProtocolBufferException {
        int iIsEnabledMessage;
        if (WireFormat.IsEnabledMessage(i) == 0) {
            throw InvalidProtocolBufferException.ColorUtilsCompanion();
        }
        int iFlutterError = WireFormat.FlutterError(i);
        if (iFlutterError == 0) {
            int iIsEnabledMessage2 = IsEnabledMessage(bArr, i2, registers);
            unknownFieldSetLite.FlutterError(i, Long.valueOf(registers.IsEnabledMessage));
            return iIsEnabledMessage2;
        }
        if (iFlutterError == 1) {
            unknownFieldSetLite.FlutterError(i, Long.valueOf(ColorUtils(bArr, i2)));
            return i2 + 8;
        }
        if (iFlutterError == 2) {
            int iIsEnabledMessage3 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage3 = IsEnabledMessage((int) b, bArr, iIsEnabledMessage3, registers);
            }
            int i4 = registers.IsEnabledMessageCompanion;
            if (i4 < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            if (i4 > bArr.length - iIsEnabledMessage3) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            if (i4 == 0) {
                unknownFieldSetLite.FlutterError(i, ByteString.ColorUtils);
            } else {
                unknownFieldSetLite.FlutterError(i, ByteString.FlutterError(bArr, iIsEnabledMessage3, i4));
            }
            return iIsEnabledMessage3 + i4;
        }
        if (iFlutterError != 3) {
            if (iFlutterError == 5) {
                unknownFieldSetLite.FlutterError(i, Integer.valueOf(FlutterError(bArr, i2)));
                return i2 + 4;
            }
            throw InvalidProtocolBufferException.ColorUtilsCompanion();
        }
        UnknownFieldSetLite unknownFieldSetLiteFlutterError = UnknownFieldSetLite.FlutterError();
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int i7 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                registers.IsEnabledMessageCompanion = b2;
                iIsEnabledMessage = i7;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b2, bArr, i7, registers);
            }
            int i8 = registers.IsEnabledMessageCompanion;
            if (i8 == i5) {
                i6 = i8;
                i2 = iIsEnabledMessage;
                break;
            }
            i6 = i8;
            i2 = IsEnabledMessage(i8, bArr, iIsEnabledMessage, i3, unknownFieldSetLiteFlutterError, registers);
        }
        if (i2 > i3 || i6 != i5) {
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        }
        unknownFieldSetLite.FlutterError(i, unknownFieldSetLiteFlutterError);
        return i2;
    }

    static int IsEnabledMessageCompanion(int i, byte[] bArr, int i2, int i3, Registers registers) throws InvalidProtocolBufferException {
        if (WireFormat.IsEnabledMessage(i) == 0) {
            throw InvalidProtocolBufferException.ColorUtilsCompanion();
        }
        int iFlutterError = WireFormat.FlutterError(i);
        if (iFlutterError == 0) {
            return IsEnabledMessage(bArr, i2, registers);
        }
        if (iFlutterError == 1) {
            return i2 + 8;
        }
        if (iFlutterError == 2) {
            int iIsEnabledMessage = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                registers.IsEnabledMessageCompanion = b;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
            }
            return iIsEnabledMessage + registers.IsEnabledMessageCompanion;
        }
        if (iFlutterError != 3) {
            if (iFlutterError == 5) {
                return i2 + 4;
            }
            throw InvalidProtocolBufferException.ColorUtilsCompanion();
        }
        int i4 = (i & (-8)) | 4;
        int i5 = 0;
        while (i2 < i3) {
            int i6 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                registers.IsEnabledMessageCompanion = b2;
                i2 = i6;
            } else {
                i2 = IsEnabledMessage((int) b2, bArr, i6, registers);
            }
            i5 = registers.IsEnabledMessageCompanion;
            if (i5 == i4) {
                break;
            }
            i2 = IsEnabledMessageCompanion(i5, bArr, i2, i3, registers);
        }
        if (i2 > i3 || i5 != i4) {
            throw InvalidProtocolBufferException.WakelockPlusApiCompanion();
        }
        return i2;
    }

    static int ColorUtils(byte[] bArr, int i, Registers registers) throws InvalidProtocolBufferException {
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.WakelockPlusApi();
        }
        if (i2 > bArr.length - iIsEnabledMessage) {
            throw InvalidProtocolBufferException.Messages_gKt();
        }
        if (i2 == 0) {
            registers.ColorUtilsCompanion = ByteString.ColorUtils;
            return iIsEnabledMessage;
        }
        registers.ColorUtilsCompanion = ByteString.FlutterError(bArr, iIsEnabledMessage, i2);
        return iIsEnabledMessage + i2;
    }

    static int ColorUtilsCompanion(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) throws InvalidProtocolBufferException {
        int iIsEnabledMessage = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i4 = registers.IsEnabledMessageCompanion;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.WakelockPlusApi();
        }
        if (i4 > bArr.length - iIsEnabledMessage) {
            throw InvalidProtocolBufferException.Messages_gKt();
        }
        if (i4 == 0) {
            protobufList.add(ByteString.ColorUtils);
        } else {
            protobufList.add(ByteString.FlutterError(bArr, iIsEnabledMessage, i4));
            iIsEnabledMessage += i4;
        }
        while (iIsEnabledMessage < i3) {
            int iIsEnabledMessage2 = iIsEnabledMessage + 1;
            byte b2 = bArr[iIsEnabledMessage];
            if (b2 >= 0) {
                registers.IsEnabledMessageCompanion = b2;
            } else {
                iIsEnabledMessage2 = IsEnabledMessage((int) b2, bArr, iIsEnabledMessage2, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iIsEnabledMessage = iIsEnabledMessage2 + 1;
            byte b3 = bArr[iIsEnabledMessage2];
            if (b3 >= 0) {
                registers.IsEnabledMessageCompanion = b3;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b3, bArr, iIsEnabledMessage, registers);
            }
            int i5 = registers.IsEnabledMessageCompanion;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            if (i5 > bArr.length - iIsEnabledMessage) {
                throw InvalidProtocolBufferException.Messages_gKt();
            }
            if (i5 == 0) {
                protobufList.add(ByteString.ColorUtils);
            } else {
                protobufList.add(ByteString.FlutterError(bArr, iIsEnabledMessage, i5));
                iIsEnabledMessage += i5;
            }
        }
        return iIsEnabledMessage;
    }

    static int FlutterError(byte[] bArr, int i, Registers registers) throws InvalidProtocolBufferException {
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.WakelockPlusApi();
        }
        if (i2 == 0) {
            registers.ColorUtilsCompanion = "";
            return iIsEnabledMessage;
        }
        registers.ColorUtilsCompanion = new String(bArr, iIsEnabledMessage, i2, Internal.IsEnabledMessage);
        return iIsEnabledMessage + i2;
    }

    static int ToggleMessageCompanion(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) throws InvalidProtocolBufferException {
        int iIsEnabledMessage = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i4 = registers.IsEnabledMessageCompanion;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.WakelockPlusApi();
        }
        if (i4 == 0) {
            protobufList.add("");
        } else {
            protobufList.add(new String(bArr, iIsEnabledMessage, i4, Internal.IsEnabledMessage));
            iIsEnabledMessage += i4;
        }
        while (iIsEnabledMessage < i3) {
            int iIsEnabledMessage2 = iIsEnabledMessage + 1;
            byte b2 = bArr[iIsEnabledMessage];
            if (b2 >= 0) {
                registers.IsEnabledMessageCompanion = b2;
            } else {
                iIsEnabledMessage2 = IsEnabledMessage((int) b2, bArr, iIsEnabledMessage2, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iIsEnabledMessage = iIsEnabledMessage2 + 1;
            byte b3 = bArr[iIsEnabledMessage2];
            if (b3 >= 0) {
                registers.IsEnabledMessageCompanion = b3;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b3, bArr, iIsEnabledMessage, registers);
            }
            int i5 = registers.IsEnabledMessageCompanion;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            if (i5 == 0) {
                protobufList.add("");
            } else {
                protobufList.add(new String(bArr, iIsEnabledMessage, i5, Internal.IsEnabledMessage));
                iIsEnabledMessage += i5;
            }
        }
        return iIsEnabledMessage;
    }

    static int WakelockPlusApiCompanion(int i, byte[] bArr, int i2, int i3, Internal.ProtobufList<?> protobufList, Registers registers) throws InvalidProtocolBufferException {
        int iIsEnabledMessage = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i4 = registers.IsEnabledMessageCompanion;
        if (i4 < 0) {
            throw InvalidProtocolBufferException.WakelockPlusApi();
        }
        if (i4 == 0) {
            protobufList.add("");
        } else {
            int i5 = iIsEnabledMessage + i4;
            if (!Utf8.IsEnabledMessageCompanion(bArr, iIsEnabledMessage, i5)) {
                throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
            }
            protobufList.add(new String(bArr, iIsEnabledMessage, i4, Internal.IsEnabledMessage));
            iIsEnabledMessage = i5;
        }
        while (iIsEnabledMessage < i3) {
            int iIsEnabledMessage2 = iIsEnabledMessage + 1;
            byte b2 = bArr[iIsEnabledMessage];
            if (b2 >= 0) {
                registers.IsEnabledMessageCompanion = b2;
            } else {
                iIsEnabledMessage2 = IsEnabledMessage((int) b2, bArr, iIsEnabledMessage2, registers);
            }
            if (i != registers.IsEnabledMessageCompanion) {
                break;
            }
            iIsEnabledMessage = iIsEnabledMessage2 + 1;
            byte b3 = bArr[iIsEnabledMessage2];
            if (b3 >= 0) {
                registers.IsEnabledMessageCompanion = b3;
            } else {
                iIsEnabledMessage = IsEnabledMessage((int) b3, bArr, iIsEnabledMessage, registers);
            }
            int i6 = registers.IsEnabledMessageCompanion;
            if (i6 < 0) {
                throw InvalidProtocolBufferException.WakelockPlusApi();
            }
            if (i6 == 0) {
                protobufList.add("");
            } else {
                int i7 = iIsEnabledMessage + i6;
                if (!Utf8.IsEnabledMessageCompanion(bArr, iIsEnabledMessage, i7)) {
                    throw InvalidProtocolBufferException.IsEnabledMessageCompanion();
                }
                protobufList.add(new String(bArr, iIsEnabledMessage, i6, Internal.IsEnabledMessage));
                iIsEnabledMessage = i7;
            }
        }
        return iIsEnabledMessage;
    }

    static int IsEnabledMessageCompanion(byte[] bArr, int i, Registers registers) throws InvalidProtocolBufferException {
        int iIsEnabledMessage = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            registers.IsEnabledMessageCompanion = b;
        } else {
            iIsEnabledMessage = IsEnabledMessage((int) b, bArr, iIsEnabledMessage, registers);
        }
        int i2 = registers.IsEnabledMessageCompanion;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.WakelockPlusApi();
        }
        if (i2 == 0) {
            registers.ColorUtilsCompanion = "";
            return iIsEnabledMessage;
        }
        registers.ColorUtilsCompanion = Utf8.FlutterError(bArr, iIsEnabledMessage, i2);
        return iIsEnabledMessage + i2;
    }
}
