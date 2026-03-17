package androidx.emoji2.text.flatbuffer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.maps.android.BuildConfig;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.UShort;

/* JADX INFO: loaded from: classes6.dex */
public class FlexBuffers {
    private static final ReadBuf IsEnabledMessage = new ArrayReadWriteBuf(new byte[]{0}, (byte) 0);

    static int ColorUtilsCompanion(int i) {
        return i - 10;
    }

    static boolean FlutterError(int i) {
        return (i >= 11 && i <= 15) || i == 36;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long WakelockPlusApi(ReadBuf readBuf, int i, int i2) {
        if (i2 == 1) {
            return Unsigned.FlutterError(readBuf.ColorUtils(i));
        }
        if (i2 == 2) {
            return Unsigned.IsEnabledMessage(readBuf.WakelockPlusApiCompanion(i));
        }
        if (i2 == 4) {
            return Unsigned.IsEnabledMessageCompanion(readBuf.ColorUtilsCompanion(i));
        }
        if (i2 != 8) {
            return -1L;
        }
        return readBuf.IsEnabledMessageCompanion(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long WakelockPlusApiCompanion(ReadBuf readBuf, int i, int i2) {
        int iColorUtils;
        if (i2 == 1) {
            iColorUtils = readBuf.ColorUtils(i);
        } else if (i2 == 2) {
            iColorUtils = readBuf.WakelockPlusApiCompanion(i);
        } else {
            if (i2 != 4) {
                if (i2 != 8) {
                    return -1L;
                }
                return readBuf.IsEnabledMessageCompanion(i);
            }
            iColorUtils = readBuf.ColorUtilsCompanion(i);
        }
        return iColorUtils;
    }

    public static class Reference {
        private static final Reference IsEnabledMessage = new Reference(FlexBuffers.IsEnabledMessage, 0, 1, 0);
        private ReadBuf ColorUtils;
        private int ColorUtilsCompanion;
        private int FlutterError;
        private int IsEnabledMessageCompanion;
        private int Messages_gKt;

        Reference(ReadBuf readBuf, int i, int i2, int i3) {
            this(readBuf, i, i2, 1 << (i3 & 3), i3 >> 2);
        }

        Reference(ReadBuf readBuf, int i, int i2, int i3, int i4) {
            this.ColorUtils = readBuf;
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = i2;
            this.ColorUtilsCompanion = i3;
            this.Messages_gKt = i4;
        }

        private long WakelockPlusApi() {
            int i = this.Messages_gKt;
            if (i == 2) {
                return FlexBuffers.WakelockPlusApi(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            if (i == 1) {
                return FlexBuffers.WakelockPlusApiCompanion(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            if (i == 3) {
                return (long) FlexBuffers.FlutterError(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            if (i == 10) {
                return ToggleMessage().IsEnabledMessageCompanion();
            }
            if (i == 26) {
                return FlexBuffers.ColorUtils(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            if (i == 5) {
                return Long.parseLong(WakelockPlusApiCompanion());
            }
            if (i == 6) {
                ReadBuf readBuf = this.ColorUtils;
                return FlexBuffers.WakelockPlusApiCompanion(readBuf, FlexBuffers.IsEnabledMessage(readBuf, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
            }
            if (i == 7) {
                ReadBuf readBuf2 = this.ColorUtils;
                return FlexBuffers.WakelockPlusApi(readBuf2, FlexBuffers.IsEnabledMessage(readBuf2, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
            }
            if (i != 8) {
                return 0L;
            }
            ReadBuf readBuf3 = this.ColorUtils;
            return (long) FlexBuffers.FlutterError(readBuf3, FlexBuffers.IsEnabledMessage(readBuf3, this.FlutterError, this.IsEnabledMessageCompanion), this.IsEnabledMessageCompanion);
        }

        private long ToggleMessageCompanion() {
            int i = this.Messages_gKt;
            if (i == 1) {
                return FlexBuffers.WakelockPlusApiCompanion(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            if (i == 2) {
                return FlexBuffers.WakelockPlusApi(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            if (i == 3) {
                return (long) FlexBuffers.FlutterError(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            if (i == 5) {
                try {
                    return Long.parseLong(WakelockPlusApiCompanion());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            if (i == 6) {
                ReadBuf readBuf = this.ColorUtils;
                return FlexBuffers.WakelockPlusApiCompanion(readBuf, FlexBuffers.IsEnabledMessage(readBuf, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
            }
            if (i == 7) {
                ReadBuf readBuf2 = this.ColorUtils;
                return FlexBuffers.WakelockPlusApi(readBuf2, FlexBuffers.IsEnabledMessage(readBuf2, this.FlutterError, this.IsEnabledMessageCompanion), this.IsEnabledMessageCompanion);
            }
            if (i == 8) {
                ReadBuf readBuf3 = this.ColorUtils;
                return (long) FlexBuffers.FlutterError(readBuf3, FlexBuffers.IsEnabledMessage(readBuf3, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
            }
            if (i == 10) {
                return ToggleMessage().IsEnabledMessageCompanion();
            }
            if (i != 26) {
                return 0L;
            }
            return FlexBuffers.ColorUtils(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
        }

        private double ColorUtils() {
            int i = this.Messages_gKt;
            if (i == 3) {
                return FlexBuffers.FlutterError(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 5) {
                        return Double.parseDouble(WakelockPlusApiCompanion());
                    }
                    if (i == 6) {
                        ReadBuf readBuf = this.ColorUtils;
                        return FlexBuffers.ColorUtils(readBuf, FlexBuffers.IsEnabledMessage(readBuf, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
                    }
                    if (i == 7) {
                        ReadBuf readBuf2 = this.ColorUtils;
                        return FlexBuffers.WakelockPlusApi(readBuf2, FlexBuffers.IsEnabledMessage(readBuf2, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
                    }
                    if (i == 8) {
                        ReadBuf readBuf3 = this.ColorUtils;
                        return FlexBuffers.FlutterError(readBuf3, FlexBuffers.IsEnabledMessage(readBuf3, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
                    }
                    if (i == 10) {
                        return ToggleMessage().IsEnabledMessageCompanion();
                    }
                    if (i != 26) {
                        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    }
                }
                return FlexBuffers.WakelockPlusApi(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            return FlexBuffers.ColorUtils(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
        }

        public String toString() {
            return FlutterError(new StringBuilder(128)).toString();
        }

        final StringBuilder FlutterError(StringBuilder sb) {
            int i = this.Messages_gKt;
            if (i != 36) {
                switch (i) {
                    case 0:
                        sb.append(BuildConfig.TRAVIS);
                        return sb;
                    case 1:
                    case 6:
                        sb.append(ToggleMessageCompanion());
                        return sb;
                    case 2:
                    case 7:
                        sb.append(WakelockPlusApi());
                        return sb;
                    case 3:
                    case 8:
                        sb.append(ColorUtils());
                        return sb;
                    case 4:
                        Key keyIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                        sb.append('\"');
                        StringBuilder sbColorUtils = keyIsEnabledMessageCompanion.ColorUtils(sb);
                        sbColorUtils.append('\"');
                        return sbColorUtils;
                    case 5:
                        sb.append('\"');
                        sb.append(WakelockPlusApiCompanion());
                        sb.append('\"');
                        return sb;
                    case 9:
                        return Messages_gKt().ColorUtils(sb);
                    case 10:
                        return ToggleMessage().ColorUtils(sb);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        StringBuilder sb2 = new StringBuilder("not_implemented:");
                        sb2.append(this.Messages_gKt);
                        throw new FlexBufferException(sb2.toString());
                    case 25:
                        return ColorUtilsCompanion().ColorUtils(sb);
                    case 26:
                        sb.append(IsEnabledMessage());
                        return sb;
                    default:
                        return sb;
                }
            }
            sb.append(ToggleMessage());
            return sb;
        }

        private Blob ColorUtilsCompanion() {
            int i = this.Messages_gKt;
            if (i == 25 || i == 5) {
                ReadBuf readBuf = this.ColorUtils;
                return new Blob(readBuf, FlexBuffers.IsEnabledMessage(readBuf, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
            }
            return Blob.ColorUtilsCompanion();
        }

        private boolean IsEnabledMessage() {
            return this.Messages_gKt == 26 ? this.ColorUtils.ColorUtils(this.FlutterError) != 0 : WakelockPlusApi() != 0;
        }

        private Key IsEnabledMessageCompanion() {
            if (this.Messages_gKt == 4) {
                ReadBuf readBuf = this.ColorUtils;
                return new Key(readBuf, FlexBuffers.IsEnabledMessage(readBuf, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
            }
            return Key.FlutterError();
        }

        private Map Messages_gKt() {
            if (this.Messages_gKt == 9) {
                ReadBuf readBuf = this.ColorUtils;
                return new Map(readBuf, FlexBuffers.IsEnabledMessage(readBuf, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
            }
            return Map.IsEnabledMessage();
        }

        private String WakelockPlusApiCompanion() {
            int i = this.Messages_gKt;
            if (i == 5) {
                int iIsEnabledMessage = FlexBuffers.IsEnabledMessage(this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion);
                ReadBuf readBuf = this.ColorUtils;
                int i2 = this.ColorUtilsCompanion;
                return this.ColorUtils.ColorUtils(iIsEnabledMessage, (int) FlexBuffers.WakelockPlusApi(readBuf, iIsEnabledMessage - i2, i2));
            }
            if (i != 4) {
                return "";
            }
            int iIsEnabledMessage2 = FlexBuffers.IsEnabledMessage(this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion);
            int i3 = iIsEnabledMessage2;
            while (this.ColorUtils.ColorUtils(i3) != 0) {
                i3++;
            }
            return this.ColorUtils.ColorUtils(iIsEnabledMessage2, i3 - iIsEnabledMessage2);
        }

        private Vector ToggleMessage() {
            int i = this.Messages_gKt;
            if (i == 10 || i == 9) {
                ReadBuf readBuf = this.ColorUtils;
                return new Vector(readBuf, FlexBuffers.IsEnabledMessage(readBuf, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion);
            }
            if (i == 15) {
                ReadBuf readBuf2 = this.ColorUtils;
                return new TypedVector(readBuf2, FlexBuffers.IsEnabledMessage(readBuf2, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion, 4);
            }
            if (FlexBuffers.FlutterError(i)) {
                ReadBuf readBuf3 = this.ColorUtils;
                return new TypedVector(readBuf3, FlexBuffers.IsEnabledMessage(readBuf3, this.FlutterError, this.IsEnabledMessageCompanion), this.ColorUtilsCompanion, FlexBuffers.ColorUtilsCompanion(this.Messages_gKt));
            }
            return Vector.FlutterError();
        }
    }

    static abstract class Object {
        ReadBuf ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;

        public abstract StringBuilder ColorUtils(StringBuilder sb);

        Object(ReadBuf readBuf, int i, int i2) {
            this.ColorUtilsCompanion = readBuf;
            this.IsEnabledMessage = i;
            this.FlutterError = i2;
        }

        public String toString() {
            return ColorUtils(new StringBuilder(128)).toString();
        }
    }

    static abstract class Sized extends Object {
        protected final int ColorUtils;

        Sized(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
            this.ColorUtils = FlexBuffers.ColorUtils(this.ColorUtilsCompanion, i - i2, i2);
        }

        public int IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }
    }

    public static class Blob extends Sized {
        static final Blob IsEnabledMessageCompanion = new Blob(FlexBuffers.IsEnabledMessage, 1, 1);

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        public final /* bridge */ /* synthetic */ int IsEnabledMessageCompanion() {
            return super.IsEnabledMessageCompanion();
        }

        Blob(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            return this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessage, super.IsEnabledMessageCompanion());
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public final StringBuilder ColorUtils(StringBuilder sb) {
            sb.append('\"');
            sb.append(this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessage, super.IsEnabledMessageCompanion()));
            sb.append('\"');
            return sb;
        }

        public static Blob ColorUtilsCompanion() {
            return IsEnabledMessageCompanion;
        }
    }

    public static class Key extends Object {
        private static final Key IsEnabledMessageCompanion = new Key(FlexBuffers.IsEnabledMessage, 0, 0);

        Key(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public final StringBuilder ColorUtils(StringBuilder sb) {
            sb.append(toString());
            return sb;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            int i = this.IsEnabledMessage;
            while (this.ColorUtilsCompanion.ColorUtils(i) != 0) {
                i++;
            }
            return this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessage, i - this.IsEnabledMessage);
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return key.IsEnabledMessage == this.IsEnabledMessage && key.FlutterError == this.FlutterError;
        }

        public int hashCode() {
            return this.IsEnabledMessage ^ this.FlutterError;
        }

        public static Key FlutterError() {
            return IsEnabledMessageCompanion;
        }
    }

    public static class Map extends Vector {
        private static final Map IsEnabledMessageCompanion = new Map(FlexBuffers.IsEnabledMessage, 1, 1);

        Map(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector, androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public final StringBuilder ColorUtils(StringBuilder sb) {
            Key key;
            sb.append("{ ");
            int i = this.IsEnabledMessage - (this.FlutterError * 3);
            KeyVector keyVector = new KeyVector(new TypedVector(this.ColorUtilsCompanion, FlexBuffers.IsEnabledMessage(this.ColorUtilsCompanion, i, this.FlutterError), FlexBuffers.ColorUtils(this.ColorUtilsCompanion, i + this.FlutterError, this.FlutterError), 4));
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            Vector vector = new Vector(this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError);
            for (int i2 = 0; i2 < iIsEnabledMessageCompanion; i2++) {
                sb.append('\"');
                if (i2 < keyVector.IsEnabledMessageCompanion.IsEnabledMessageCompanion()) {
                    key = new Key(keyVector.IsEnabledMessageCompanion.ColorUtilsCompanion, FlexBuffers.IsEnabledMessage(keyVector.IsEnabledMessageCompanion.ColorUtilsCompanion, keyVector.IsEnabledMessageCompanion.IsEnabledMessage + (keyVector.IsEnabledMessageCompanion.FlutterError * i2), keyVector.IsEnabledMessageCompanion.FlutterError), 1);
                } else {
                    key = Key.IsEnabledMessageCompanion;
                }
                sb.append(key.toString());
                sb.append("\" : ");
                sb.append(vector.FlutterError(i2).toString());
                if (i2 != iIsEnabledMessageCompanion - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" }");
            return sb;
        }

        public static Map IsEnabledMessage() {
            return IsEnabledMessageCompanion;
        }
    }

    public static class Vector extends Sized {
        private static final Vector IsEnabledMessageCompanion = new Vector(FlexBuffers.IsEnabledMessage, 1, 1);

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        public final /* bridge */ /* synthetic */ int IsEnabledMessageCompanion() {
            return super.IsEnabledMessageCompanion();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }

        Vector(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public StringBuilder ColorUtils(StringBuilder sb) {
            sb.append("[ ");
            int iIsEnabledMessageCompanion = super.IsEnabledMessageCompanion();
            for (int i = 0; i < iIsEnabledMessageCompanion; i++) {
                FlutterError(i).FlutterError(sb);
                if (i != iIsEnabledMessageCompanion - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" ]");
            return sb;
        }

        public Reference FlutterError(int i) {
            long jIsEnabledMessageCompanion = super.IsEnabledMessageCompanion();
            long j = i;
            if (j < jIsEnabledMessageCompanion) {
                return new Reference(this.ColorUtilsCompanion, this.IsEnabledMessage + (i * this.FlutterError), this.FlutterError, Unsigned.FlutterError(this.ColorUtilsCompanion.ColorUtils((int) (((long) this.IsEnabledMessage) + (jIsEnabledMessageCompanion * ((long) this.FlutterError)) + j))));
            }
            return Reference.IsEnabledMessage;
        }

        public static Vector FlutterError() {
            return IsEnabledMessageCompanion;
        }
    }

    public static class TypedVector extends Vector {
        private static final TypedVector IsEnabledMessageCompanion = new TypedVector(FlexBuffers.IsEnabledMessage, 1, 1, 1);
        private final int WakelockPlusApiCompanion;

        TypedVector(ReadBuf readBuf, int i, int i2, int i3) {
            super(readBuf, i, i2);
            this.WakelockPlusApiCompanion = i3;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector
        public final Reference FlutterError(int i) {
            if (i < IsEnabledMessageCompanion()) {
                return new Reference(this.ColorUtilsCompanion, this.IsEnabledMessage + (i * this.FlutterError), this.FlutterError, 1, this.WakelockPlusApiCompanion);
            }
            return Reference.IsEnabledMessage;
        }
    }

    public static class KeyVector {
        final TypedVector IsEnabledMessageCompanion;

        KeyVector(TypedVector typedVector) {
            this.IsEnabledMessageCompanion = typedVector;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i = 0; i < this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(); i++) {
                this.IsEnabledMessageCompanion.FlutterError(i).FlutterError(sb);
                if (i != this.IsEnabledMessageCompanion.IsEnabledMessageCompanion() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public static class FlexBufferException extends RuntimeException {
        FlexBufferException(String str) {
            super(str);
        }
    }

    static class Unsigned {
        static int FlutterError(byte b) {
            return b & 255;
        }

        static int IsEnabledMessage(short s) {
            return s & UShort.MAX_VALUE;
        }

        static long IsEnabledMessageCompanion(int i) {
            return ((long) i) & KeyboardMap.kValueMask;
        }

        Unsigned() {
        }
    }

    static /* synthetic */ int ColorUtils(ReadBuf readBuf, int i, int i2) {
        return (int) WakelockPlusApiCompanion(readBuf, i, i2);
    }

    static /* synthetic */ int IsEnabledMessage(ReadBuf readBuf, int i, int i2) {
        return (int) (((long) i) - WakelockPlusApi(readBuf, i, i2));
    }

    static /* synthetic */ double FlutterError(ReadBuf readBuf, int i, int i2) {
        if (i2 == 4) {
            return readBuf.FlutterError(i);
        }
        if (i2 != 8) {
            return -1.0d;
        }
        return readBuf.IsEnabledMessage(i);
    }
}
