package androidx.content.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class UnsafeUtil {
    private static final boolean ArtificialStackFrames;
    static final boolean ColorUtils;
    private static final long ColorUtilsCompanion;
    private static final Class<?> CoroutineDebuggingKt;
    private static final long FlutterError;
    private static final MemoryAccessor ICustomTabsCallback;
    private static final long ICustomTabsCallbackDefault;
    private static final long ICustomTabsCallbackStub;
    private static final Unsafe ICustomTabsCallbackStubProxy;
    private static final Logger ICustomTabsCallback_Parcel = Logger.getLogger(UnsafeUtil.class.getName());
    private static final long ICustomTabsService;
    private static final long IsEnabledMessage;
    static final long IsEnabledMessageCompanion;
    private static final long Messages_gKt;
    private static final int ToggleMessage;
    private static final long ToggleMessageCompanion;
    private static final long WakelockPlusApi;
    private static final boolean WakelockPlusApiCodec;
    private static final long WakelockPlusApiCompanion;
    private static final long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final long WakelockPlusApiCompanioncodec2;
    private static final long _BOUNDARY;
    private static final boolean _CREATION;

    static {
        Unsafe unsafeColorUtils = ColorUtils();
        ICustomTabsCallbackStubProxy = unsafeColorUtils;
        CoroutineDebuggingKt = Android.IsEnabledMessage();
        boolean zColorUtilsCompanion = ColorUtilsCompanion(Long.TYPE);
        _CREATION = zColorUtilsCompanion;
        boolean zColorUtilsCompanion2 = ColorUtilsCompanion(Integer.TYPE);
        WakelockPlusApiCompanionExternalSyntheticLambda1 = zColorUtilsCompanion2;
        MemoryAccessor jvmMemoryAccessor = null;
        if (unsafeColorUtils != null) {
            if (!Android.ColorUtilsCompanion()) {
                jvmMemoryAccessor = new JvmMemoryAccessor(unsafeColorUtils);
            } else if (zColorUtilsCompanion) {
                jvmMemoryAccessor = new Android64MemoryAccessor(unsafeColorUtils);
            } else if (zColorUtilsCompanion2) {
                jvmMemoryAccessor = new Android32MemoryAccessor(unsafeColorUtils);
            }
        }
        ICustomTabsCallback = jvmMemoryAccessor;
        WakelockPlusApiCodec = ToggleMessageCompanion();
        boolean zIsEnabledMessage = IsEnabledMessage();
        ArtificialStackFrames = zIsEnabledMessage;
        long jArrayBaseOffset = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayBaseOffset(byte[].class) : -1;
        IsEnabledMessageCompanion = jArrayBaseOffset;
        ColorUtilsCompanion = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayBaseOffset(boolean[].class) : -1;
        IsEnabledMessage = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayIndexScale(boolean[].class) : -1;
        WakelockPlusApiCompanioncodec2 = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayBaseOffset(int[].class) : -1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayIndexScale(int[].class) : -1;
        _BOUNDARY = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayBaseOffset(long[].class) : -1;
        ICustomTabsCallbackDefault = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayIndexScale(long[].class) : -1;
        ToggleMessageCompanion = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayBaseOffset(float[].class) : -1;
        Messages_gKt = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayIndexScale(float[].class) : -1;
        WakelockPlusApiCompanion = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayBaseOffset(double[].class) : -1;
        WakelockPlusApi = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayIndexScale(double[].class) : -1;
        ICustomTabsService = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayBaseOffset(Object[].class) : -1;
        ICustomTabsCallbackStub = zIsEnabledMessage ? jvmMemoryAccessor.IsEnabledMessage.arrayIndexScale(Object[].class) : -1;
        Field fieldIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        FlutterError = (fieldIsEnabledMessageCompanion == null || jvmMemoryAccessor == null) ? -1L : jvmMemoryAccessor.IsEnabledMessage.objectFieldOffset(fieldIsEnabledMessageCompanion);
        ToggleMessage = (int) (7 & jArrayBaseOffset);
        ColorUtils = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private UnsafeUtil() {
    }

    static <T> T FlutterError(Class<T> cls) {
        try {
            return (T) ICustomTabsCallbackStubProxy.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    static long IsEnabledMessage(Field field) {
        return ICustomTabsCallback.IsEnabledMessage.objectFieldOffset(field);
    }

    static int Messages_gKt(Object obj, long j) {
        return ICustomTabsCallback.IsEnabledMessage.getInt(obj, j);
    }

    static void ColorUtils(Object obj, long j, int i) {
        ICustomTabsCallback.IsEnabledMessage.putInt(obj, j, i);
    }

    static long WakelockPlusApiCompanion(Object obj, long j) {
        return ICustomTabsCallback.IsEnabledMessage.getLong(obj, j);
    }

    static void IsEnabledMessageCompanion(Object obj, long j, long j2) {
        ICustomTabsCallback.IsEnabledMessage.putLong(obj, j, j2);
    }

    static boolean FlutterError(Object obj, long j) {
        return ICustomTabsCallback.FlutterError(obj, j);
    }

    static void FlutterError(Object obj, long j, boolean z) {
        ICustomTabsCallback.IsEnabledMessageCompanion(obj, j, z);
    }

    static float ToggleMessage(Object obj, long j) {
        return ICustomTabsCallback.ColorUtils(obj, j);
    }

    static void ColorUtilsCompanion(Object obj, long j, float f) {
        ICustomTabsCallback.IsEnabledMessage(obj, j, f);
    }

    static double ToggleMessageCompanion(Object obj, long j) {
        return ICustomTabsCallback.IsEnabledMessage(obj, j);
    }

    static void ColorUtils(Object obj, long j, double d) {
        ICustomTabsCallback.FlutterError(obj, j, d);
    }

    static Object WakelockPlusApi(Object obj, long j) {
        return ICustomTabsCallback.IsEnabledMessage.getObject(obj, j);
    }

    static void ColorUtilsCompanion(Object obj, long j, Object obj2) {
        ICustomTabsCallback.IsEnabledMessage.putObject(obj, j, obj2);
    }

    static byte FlutterError(byte[] bArr, long j) {
        return ICustomTabsCallback.ColorUtilsCompanion(bArr, IsEnabledMessageCompanion + j);
    }

    static void IsEnabledMessageCompanion(byte[] bArr, long j, byte b) {
        ICustomTabsCallback.ColorUtilsCompanion(bArr, IsEnabledMessageCompanion + j, b);
    }

    static void IsEnabledMessageCompanion(byte[] bArr, long j, long j2, long j3) {
        ICustomTabsCallback.FlutterError(bArr, j, j2, j3);
    }

    static void FlutterError(long j, byte[] bArr, long j2, long j3) {
        ICustomTabsCallback.ColorUtils(j, bArr, j2, j3);
    }

    static byte ColorUtils(long j) {
        return ICustomTabsCallback.IsEnabledMessageCompanion(j);
    }

    static void ColorUtilsCompanion(long j, byte b) {
        ICustomTabsCallback.ColorUtils(j, b);
    }

    static long IsEnabledMessage(long j) {
        return ICustomTabsCallback.ColorUtils(j);
    }

    static long FlutterError(ByteBuffer byteBuffer) {
        MemoryAccessor memoryAccessor = ICustomTabsCallback;
        return memoryAccessor.IsEnabledMessage.getLong(byteBuffer, FlutterError);
    }

    static Unsafe ColorUtils() {
        try {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: androidx.datastore.preferences.protobuf.UnsafeUtil.1
                @Override // java.security.PrivilegedExceptionAction
                public final /* synthetic */ Unsafe run() throws Exception {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    return null;
                }
            });
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean IsEnabledMessage() {
        Unsafe unsafe = ICustomTabsCallbackStubProxy;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            cls.getMethod("getInt", Object.class, Long.TYPE);
            cls.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            cls.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
            cls.getMethod("getObject", Object.class, Long.TYPE);
            cls.getMethod("putObject", Object.class, Long.TYPE, Object.class);
            if (Android.ColorUtilsCompanion()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, Long.TYPE);
            cls.getMethod("putByte", Object.class, Long.TYPE, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, Long.TYPE);
            cls.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, Long.TYPE);
            cls.getMethod("putFloat", Object.class, Long.TYPE, Float.TYPE);
            cls.getMethod("getDouble", Object.class, Long.TYPE);
            cls.getMethod("putDouble", Object.class, Long.TYPE, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger = ICustomTabsCallback_Parcel;
            Level level = Level.WARNING;
            StringBuilder sb = new StringBuilder("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(th);
            logger.log(level, sb.toString());
            return false;
        }
    }

    private static boolean ToggleMessageCompanion() {
        Unsafe unsafe = ICustomTabsCallbackStubProxy;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("getLong", Object.class, Long.TYPE);
            if (IsEnabledMessageCompanion() == null) {
                return false;
            }
            if (Android.ColorUtilsCompanion()) {
                return true;
            }
            cls.getMethod("getByte", Long.TYPE);
            cls.getMethod("putByte", Long.TYPE, Byte.TYPE);
            cls.getMethod("getInt", Long.TYPE);
            cls.getMethod("putInt", Long.TYPE, Integer.TYPE);
            cls.getMethod("getLong", Long.TYPE);
            cls.getMethod("putLong", Long.TYPE, Long.TYPE);
            cls.getMethod("copyMemory", Long.TYPE, Long.TYPE, Long.TYPE);
            cls.getMethod("copyMemory", Object.class, Long.TYPE, Object.class, Long.TYPE, Long.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger = ICustomTabsCallback_Parcel;
            Level level = Level.WARNING;
            StringBuilder sb = new StringBuilder("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(th);
            logger.log(level, sb.toString());
            return false;
        }
    }

    private static boolean ColorUtilsCompanion(Class<?> cls) {
        if (!Android.ColorUtilsCompanion()) {
            return false;
        }
        try {
            Class<?> cls2 = CoroutineDebuggingKt;
            cls2.getMethod("peekLong", cls, Boolean.TYPE);
            cls2.getMethod("pokeLong", cls, Long.TYPE, Boolean.TYPE);
            cls2.getMethod("pokeInt", cls, Integer.TYPE, Boolean.TYPE);
            cls2.getMethod("peekInt", cls, Boolean.TYPE);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            cls2.getMethod("peekByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field IsEnabledMessageCompanion() {
        Field fieldIsEnabledMessageCompanion;
        if (Android.ColorUtilsCompanion() && (fieldIsEnabledMessageCompanion = IsEnabledMessageCompanion((Class<?>) Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldIsEnabledMessageCompanion;
        }
        Field fieldIsEnabledMessageCompanion2 = IsEnabledMessageCompanion((Class<?>) Buffer.class, "address");
        if (fieldIsEnabledMessageCompanion2 == null || fieldIsEnabledMessageCompanion2.getType() != Long.TYPE) {
            return null;
        }
        return fieldIsEnabledMessageCompanion2;
    }

    private static Field IsEnabledMessageCompanion(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static abstract class MemoryAccessor {
        Unsafe IsEnabledMessage;

        public abstract float ColorUtils(Object obj, long j);

        public abstract long ColorUtils(long j);

        public abstract void ColorUtils(long j, byte b);

        public abstract void ColorUtils(long j, byte[] bArr, long j2, long j3);

        public abstract byte ColorUtilsCompanion(Object obj, long j);

        public abstract void ColorUtilsCompanion(Object obj, long j, byte b);

        public abstract void FlutterError(Object obj, long j, double d);

        public abstract void FlutterError(byte[] bArr, long j, long j2, long j3);

        public abstract boolean FlutterError(Object obj, long j);

        public abstract double IsEnabledMessage(Object obj, long j);

        public abstract void IsEnabledMessage(Object obj, long j, float f);

        public abstract byte IsEnabledMessageCompanion(long j);

        public abstract void IsEnabledMessageCompanion(Object obj, long j, boolean z);

        MemoryAccessor(Unsafe unsafe) {
            this.IsEnabledMessage = unsafe;
        }
    }

    static final class JvmMemoryAccessor extends MemoryAccessor {
        JvmMemoryAccessor(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final byte IsEnabledMessageCompanion(long j) {
            return this.IsEnabledMessage.getByte(j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void ColorUtils(long j, byte b) {
            this.IsEnabledMessage.putByte(j, b);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final long ColorUtils(long j) {
            return this.IsEnabledMessage.getLong(j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final byte ColorUtilsCompanion(Object obj, long j) {
            return this.IsEnabledMessage.getByte(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void ColorUtilsCompanion(Object obj, long j, byte b) {
            this.IsEnabledMessage.putByte(obj, j, b);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final boolean FlutterError(Object obj, long j) {
            return this.IsEnabledMessage.getBoolean(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void IsEnabledMessageCompanion(Object obj, long j, boolean z) {
            this.IsEnabledMessage.putBoolean(obj, j, z);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final float ColorUtils(Object obj, long j) {
            return this.IsEnabledMessage.getFloat(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void IsEnabledMessage(Object obj, long j, float f) {
            this.IsEnabledMessage.putFloat(obj, j, f);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final double IsEnabledMessage(Object obj, long j) {
            return this.IsEnabledMessage.getDouble(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void FlutterError(Object obj, long j, double d) {
            this.IsEnabledMessage.putDouble(obj, j, d);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void ColorUtils(long j, byte[] bArr, long j2, long j3) {
            this.IsEnabledMessage.copyMemory((Object) null, j, bArr, UnsafeUtil.IsEnabledMessageCompanion + j2, j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void FlutterError(byte[] bArr, long j, long j2, long j3) {
            this.IsEnabledMessage.copyMemory(bArr, UnsafeUtil.IsEnabledMessageCompanion + j, (Object) null, j2, j3);
        }
    }

    static final class Android64MemoryAccessor extends MemoryAccessor {
        Android64MemoryAccessor(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final byte IsEnabledMessageCompanion(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void ColorUtils(long j, byte b) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final long ColorUtils(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final byte ColorUtilsCompanion(Object obj, long j) {
            if (UnsafeUtil.ColorUtils) {
                return UnsafeUtil.ColorUtilsCompanion(obj, j);
            }
            return UnsafeUtil.IsEnabledMessage(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void ColorUtilsCompanion(Object obj, long j, byte b) {
            if (UnsafeUtil.ColorUtils) {
                UnsafeUtil.IsEnabledMessageCompanion(obj, j, b);
            } else {
                UnsafeUtil.ColorUtils(obj, j, b);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final boolean FlutterError(Object obj, long j) {
            if (UnsafeUtil.ColorUtils) {
                return UnsafeUtil.IsEnabledMessageCompanion(obj, j);
            }
            return UnsafeUtil.ColorUtils(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void IsEnabledMessageCompanion(Object obj, long j, boolean z) {
            if (UnsafeUtil.ColorUtils) {
                UnsafeUtil.ColorUtilsCompanion(obj, j, z);
            } else {
                UnsafeUtil.IsEnabledMessageCompanion(obj, j, z);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final float ColorUtils(Object obj, long j) {
            return Float.intBitsToFloat(this.IsEnabledMessage.getInt(obj, j));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void IsEnabledMessage(Object obj, long j, float f) {
            this.IsEnabledMessage.putInt(obj, j, Float.floatToIntBits(f));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final double IsEnabledMessage(Object obj, long j) {
            return Double.longBitsToDouble(this.IsEnabledMessage.getLong(obj, j));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void FlutterError(Object obj, long j, double d) {
            this.IsEnabledMessage.putLong(obj, j, Double.doubleToLongBits(d));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void ColorUtils(long j, byte[] bArr, long j2, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void FlutterError(byte[] bArr, long j, long j2, long j3) {
            throw new UnsupportedOperationException();
        }
    }

    static final class Android32MemoryAccessor extends MemoryAccessor {
        Android32MemoryAccessor(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final byte IsEnabledMessageCompanion(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void ColorUtils(long j, byte b) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final long ColorUtils(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final byte ColorUtilsCompanion(Object obj, long j) {
            if (UnsafeUtil.ColorUtils) {
                return UnsafeUtil.ColorUtilsCompanion(obj, j);
            }
            return UnsafeUtil.IsEnabledMessage(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void ColorUtilsCompanion(Object obj, long j, byte b) {
            if (UnsafeUtil.ColorUtils) {
                UnsafeUtil.IsEnabledMessageCompanion(obj, j, b);
            } else {
                UnsafeUtil.ColorUtils(obj, j, b);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final boolean FlutterError(Object obj, long j) {
            if (UnsafeUtil.ColorUtils) {
                return UnsafeUtil.IsEnabledMessageCompanion(obj, j);
            }
            return UnsafeUtil.ColorUtils(obj, j);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void IsEnabledMessageCompanion(Object obj, long j, boolean z) {
            if (UnsafeUtil.ColorUtils) {
                UnsafeUtil.ColorUtilsCompanion(obj, j, z);
            } else {
                UnsafeUtil.IsEnabledMessageCompanion(obj, j, z);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final float ColorUtils(Object obj, long j) {
            return Float.intBitsToFloat(this.IsEnabledMessage.getInt(obj, j));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void IsEnabledMessage(Object obj, long j, float f) {
            this.IsEnabledMessage.putInt(obj, j, Float.floatToIntBits(f));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final double IsEnabledMessage(Object obj, long j) {
            return Double.longBitsToDouble(this.IsEnabledMessage.getLong(obj, j));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void FlutterError(Object obj, long j, double d) {
            this.IsEnabledMessage.putLong(obj, j, Double.doubleToLongBits(d));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void ColorUtils(long j, byte[] bArr, long j2, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        public final void FlutterError(byte[] bArr, long j, long j2, long j3) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void IsEnabledMessageCompanion(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        MemoryAccessor memoryAccessor = ICustomTabsCallback;
        int i = memoryAccessor.IsEnabledMessage.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        memoryAccessor.IsEnabledMessage.putInt(obj, j2, ((~(255 << i2)) & i) | ((b & 255) << i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ColorUtils(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        MemoryAccessor memoryAccessor = ICustomTabsCallback;
        int i = (((int) j) & 3) << 3;
        int i2 = (b & 255) << i;
        memoryAccessor.IsEnabledMessage.putInt(obj, j2, ((~(255 << i)) & memoryAccessor.IsEnabledMessage.getInt(obj, j2)) | i2);
    }

    static /* synthetic */ byte ColorUtilsCompanion(Object obj, long j) {
        return (byte) ((ICustomTabsCallback.IsEnabledMessage.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    static /* synthetic */ byte IsEnabledMessage(Object obj, long j) {
        return (byte) ((ICustomTabsCallback.IsEnabledMessage.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    static /* synthetic */ boolean IsEnabledMessageCompanion(Object obj, long j) {
        return ((byte) ((ICustomTabsCallback.IsEnabledMessage.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    static /* synthetic */ boolean ColorUtils(Object obj, long j) {
        return ((byte) ((ICustomTabsCallback.IsEnabledMessage.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    static /* synthetic */ void ColorUtilsCompanion(Object obj, long j, boolean z) {
        IsEnabledMessageCompanion(obj, j, z ? (byte) 1 : (byte) 0);
    }

    static /* synthetic */ void IsEnabledMessageCompanion(Object obj, long j, boolean z) {
        ColorUtils(obj, j, z ? (byte) 1 : (byte) 0);
    }

    static boolean FlutterError() {
        return WakelockPlusApiCodec;
    }

    static boolean ColorUtilsCompanion() {
        return ArtificialStackFrames;
    }
}
