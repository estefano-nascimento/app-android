package androidx.content.preferences.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class WireFormat {
    static final int ColorUtils = 26;
    static final int ColorUtilsCompanion = 12;
    static final int FlutterError = 16;
    static final int IsEnabledMessageCompanion = 11;

    static int ColorUtils(int i, int i2) {
        return (i << 3) | i2;
    }

    public static int FlutterError(int i) {
        return i & 7;
    }

    public static int IsEnabledMessage(int i) {
        return i >>> 3;
    }

    private WireFormat() {
    }

    public enum JavaType {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(ByteString.ColorUtils),
        ENUM(null),
        MESSAGE(null);

        private final Object WakelockPlusApiCompanionExternalSyntheticLambda0;

        JavaType(Object obj) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = obj;
        }
    }

    public enum FieldType {
        DOUBLE(JavaType.DOUBLE, 1),
        FLOAT(JavaType.FLOAT, 5),
        INT64(JavaType.LONG, 0),
        UINT64(JavaType.LONG, 0),
        INT32(JavaType.INT, 0),
        FIXED64(JavaType.LONG, 1),
        FIXED32(JavaType.INT, 5),
        BOOL(JavaType.BOOLEAN, 0),
        STRING { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.1
        },
        GROUP { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.2
        },
        MESSAGE { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.3
        },
        BYTES { // from class: androidx.datastore.preferences.protobuf.WireFormat.FieldType.4
        },
        UINT32(JavaType.INT, 0),
        ENUM(JavaType.ENUM, 0),
        SFIXED32(JavaType.INT, 5),
        SFIXED64(JavaType.LONG, 1),
        SINT32(JavaType.INT, 0),
        SINT64(JavaType.LONG, 0);

        final int ICustomTabsCallback;
        final JavaType ICustomTabsCallbackDefault;

        /* synthetic */ FieldType(JavaType javaType, int i, byte b) {
            this(javaType, i);
        }

        FieldType(JavaType javaType, int i) {
            this.ICustomTabsCallbackDefault = javaType;
            this.ICustomTabsCallback = i;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    enum Utf8Validation {
        LOOSE { // from class: androidx.datastore.preferences.protobuf.WireFormat.Utf8Validation.1
        },
        STRICT { // from class: androidx.datastore.preferences.protobuf.WireFormat.Utf8Validation.2
        },
        LAZY { // from class: androidx.datastore.preferences.protobuf.WireFormat.Utf8Validation.3
        };

        /* synthetic */ Utf8Validation(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.WireFormat$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[FieldType.values().length];
            FlutterError = iArr;
            try {
                iArr[FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                FlutterError[FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                FlutterError[FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                FlutterError[FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                FlutterError[FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                FlutterError[FieldType.BYTES.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                FlutterError[FieldType.UINT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                FlutterError[FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                FlutterError[FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                FlutterError[FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                FlutterError[FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                FlutterError[FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                FlutterError[FieldType.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                FlutterError[FieldType.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                FlutterError[FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }
}
