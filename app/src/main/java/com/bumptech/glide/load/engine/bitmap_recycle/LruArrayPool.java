package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import com.bumptech.glide.util.Preconditions;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class LruArrayPool implements ArrayPool {
    private final GroupedLinkedMap<Key, Object> ColorUtils;
    private int ColorUtilsCompanion;
    private final Map<Class<?>, ArrayAdapterInterface<?>> FlutterError;
    private final KeyPool IsEnabledMessage;
    private final int IsEnabledMessageCompanion;
    private final Map<Class<?>, NavigableMap<Integer, Integer>> ToggleMessageCompanion;

    public LruArrayPool() {
        this.ColorUtils = new GroupedLinkedMap<>();
        this.IsEnabledMessage = new KeyPool();
        this.ToggleMessageCompanion = new HashMap();
        this.FlutterError = new HashMap();
        this.IsEnabledMessageCompanion = ErrorCode.YT_SDK_VERIFY_ERROR;
    }

    public LruArrayPool(int i) {
        this.ColorUtils = new GroupedLinkedMap<>();
        this.IsEnabledMessage = new KeyPool();
        this.ToggleMessageCompanion = new HashMap();
        this.FlutterError = new HashMap();
        this.IsEnabledMessageCompanion = i;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public final <T> void FlutterError(T t) {
        synchronized (this) {
            Class<?> cls = t.getClass();
            ArrayAdapterInterface<T> arrayAdapterInterfaceColorUtilsCompanion = ColorUtilsCompanion(cls);
            int iIsEnabledMessage = arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessage(t);
            int iIsEnabledMessageCompanion = arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessageCompanion() * iIsEnabledMessage;
            if (iIsEnabledMessageCompanion <= this.IsEnabledMessageCompanion / 2) {
                KeyPool keyPool = this.IsEnabledMessage;
                Object objColorUtils = (Poolable) keyPool.FlutterError.poll();
                if (objColorUtils == null) {
                    objColorUtils = keyPool.ColorUtils();
                }
                Key key = (Key) objColorUtils;
                key.ColorUtilsCompanion = iIsEnabledMessage;
                key.ColorUtils = cls;
                this.ColorUtils.IsEnabledMessage(key, t);
                NavigableMap<Integer, Integer> navigableMapIsEnabledMessage = IsEnabledMessage(cls);
                Integer num = (Integer) navigableMapIsEnabledMessage.get(Integer.valueOf(key.ColorUtilsCompanion));
                navigableMapIsEnabledMessage.put(Integer.valueOf(key.ColorUtilsCompanion), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
                this.ColorUtilsCompanion += iIsEnabledMessageCompanion;
                IsEnabledMessage(this.IsEnabledMessageCompanion);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public final <T> T IsEnabledMessageCompanion(int i, Class<T> cls) {
        Key key;
        T t;
        int i2;
        synchronized (this) {
            Integer numCeilingKey = IsEnabledMessage((Class<?>) cls).ceilingKey(Integer.valueOf(i));
            if (numCeilingKey != null && ((i2 = this.ColorUtilsCompanion) == 0 || this.IsEnabledMessageCompanion / i2 >= 2 || numCeilingKey.intValue() <= i * 8)) {
                KeyPool keyPool = this.IsEnabledMessage;
                int iIntValue = numCeilingKey.intValue();
                Object objColorUtils = (Poolable) keyPool.FlutterError.poll();
                if (objColorUtils == null) {
                    objColorUtils = keyPool.ColorUtils();
                }
                key = (Key) objColorUtils;
                key.ColorUtilsCompanion = iIntValue;
                key.ColorUtils = cls;
            } else {
                KeyPool keyPool2 = this.IsEnabledMessage;
                Object objColorUtils2 = (Poolable) keyPool2.FlutterError.poll();
                if (objColorUtils2 == null) {
                    objColorUtils2 = keyPool2.ColorUtils();
                }
                key = (Key) objColorUtils2;
                key.ColorUtilsCompanion = i;
                key.ColorUtils = cls;
            }
            t = (T) IsEnabledMessageCompanion(key, cls);
        }
        return t;
    }

    private <T> T IsEnabledMessageCompanion(Key key, Class<T> cls) {
        ArrayAdapterInterface<T> arrayAdapterInterfaceColorUtilsCompanion = ColorUtilsCompanion(cls);
        T t = (T) this.ColorUtils.FlutterError(key);
        if (t != null) {
            this.ColorUtilsCompanion -= arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessage(t) * arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessageCompanion();
            ColorUtils(arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessage(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(arrayAdapterInterfaceColorUtilsCompanion.ColorUtils(), 2)) {
            arrayAdapterInterfaceColorUtilsCompanion.ColorUtils();
            int i = key.ColorUtilsCompanion;
        }
        return arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessage(key.ColorUtilsCompanion);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public final void ColorUtilsCompanion() {
        synchronized (this) {
            IsEnabledMessage(0);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public final void ColorUtils(int i) {
        synchronized (this) {
            try {
                if (i >= 40) {
                    synchronized (this) {
                        IsEnabledMessage(0);
                    }
                } else if (i >= 20 || i == 15) {
                    IsEnabledMessage(this.IsEnabledMessageCompanion / 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void IsEnabledMessage(int i) {
        while (this.ColorUtilsCompanion > i) {
            Object objIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
            Preconditions.IsEnabledMessage(objIsEnabledMessageCompanion);
            ArrayAdapterInterface arrayAdapterInterfaceColorUtilsCompanion = ColorUtilsCompanion(objIsEnabledMessageCompanion.getClass());
            this.ColorUtilsCompanion -= arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessage(objIsEnabledMessageCompanion) * arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessageCompanion();
            ColorUtils(arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessage(objIsEnabledMessageCompanion), objIsEnabledMessageCompanion.getClass());
            if (Log.isLoggable(arrayAdapterInterfaceColorUtilsCompanion.ColorUtils(), 2)) {
                arrayAdapterInterfaceColorUtilsCompanion.ColorUtils();
                arrayAdapterInterfaceColorUtilsCompanion.IsEnabledMessage(objIsEnabledMessageCompanion);
            }
        }
    }

    private void ColorUtils(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapIsEnabledMessage = IsEnabledMessage(cls);
        Integer num = (Integer) navigableMapIsEnabledMessage.get(Integer.valueOf(i));
        if (num == null) {
            StringBuilder sb = new StringBuilder("Tried to decrement empty size, size: ");
            sb.append(i);
            sb.append(", this: ");
            sb.append(this);
            throw new NullPointerException(sb.toString());
        }
        if (num.intValue() == 1) {
            navigableMapIsEnabledMessage.remove(Integer.valueOf(i));
        } else {
            navigableMapIsEnabledMessage.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
        }
    }

    private NavigableMap<Integer, Integer> IsEnabledMessage(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.ToggleMessageCompanion.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.ToggleMessageCompanion.put(cls, treeMap);
        return treeMap;
    }

    private <T> ArrayAdapterInterface<T> ColorUtilsCompanion(Class<T> cls) {
        ArrayAdapterInterface<T> byteArrayAdapter = (ArrayAdapterInterface) this.FlutterError.get(cls);
        if (byteArrayAdapter == null) {
            if (cls.equals(int[].class)) {
                byteArrayAdapter = new IntegerArrayAdapter();
            } else if (cls.equals(byte[].class)) {
                byteArrayAdapter = new ByteArrayAdapter();
            } else {
                StringBuilder sb = new StringBuilder("No array pool found for: ");
                sb.append(cls.getSimpleName());
                throw new IllegalArgumentException(sb.toString());
            }
            this.FlutterError.put(cls, byteArrayAdapter);
        }
        return byteArrayAdapter;
    }

    static final class KeyPool extends BaseKeyPool<Key> {
        KeyPool() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        protected final /* synthetic */ Poolable ColorUtils() {
            return new Key(this);
        }
    }

    static final class Key implements Poolable {
        Class<?> ColorUtils;
        int ColorUtilsCompanion;
        private final KeyPool FlutterError;

        Key(KeyPool keyPool) {
            this.FlutterError = keyPool;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return this.ColorUtilsCompanion == key.ColorUtilsCompanion && this.ColorUtils == key.ColorUtils;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Key{size=");
            sb.append(this.ColorUtilsCompanion);
            sb.append("array=");
            sb.append(this.ColorUtils);
            sb.append('}');
            return sb.toString();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.bumptech.glide.load.engine.bitmap_recycle.LruArrayPool$Key for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public final void ColorUtilsCompanion() {
            /*
                r3 = this;
                com.bumptech.glide.load.engine.bitmap_recycle.LruArrayPool$KeyPool r0 = r3.FlutterError
                java.util.Queue<T extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable> r1 = r0.FlutterError
                int r1 = r1.size()
                r2 = 20
                if (r1 >= r2) goto L11
                java.util.Queue<T extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable> r0 = r0.FlutterError
                r0.offer(r3)
            L11:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.LruArrayPool.Key.ColorUtilsCompanion():void");
        }

        public final int hashCode() {
            int i = this.ColorUtilsCompanion;
            Class<?> cls = this.ColorUtils;
            return (i * 31) + (cls != null ? cls.hashCode() : 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool
    public final <T> T IsEnabledMessageCompanion(Class<T> cls) {
        T t;
        synchronized (this) {
            KeyPool keyPool = this.IsEnabledMessage;
            Object objColorUtils = (Poolable) keyPool.FlutterError.poll();
            if (objColorUtils == null) {
                objColorUtils = keyPool.ColorUtils();
            }
            Key key = (Key) objColorUtils;
            key.ColorUtilsCompanion = 8;
            key.ColorUtils = cls;
            t = (T) IsEnabledMessageCompanion(key, cls);
        }
        return t;
    }
}
