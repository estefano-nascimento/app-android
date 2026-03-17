package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.os.Build;
import com.bumptech.glide.util.Util;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class SizeConfigStrategy implements LruPoolStrategy {
    private static final Bitmap.Config[] ColorUtils;
    private static final Bitmap.Config[] ColorUtilsCompanion;
    private static final Bitmap.Config[] FlutterError;
    private static final Bitmap.Config[] IsEnabledMessage;
    private static final Bitmap.Config[] IsEnabledMessageCompanion;
    private final KeyPool WakelockPlusApiCompanion = new KeyPool();
    private final GroupedLinkedMap<Key, Bitmap> WakelockPlusApi = new GroupedLinkedMap<>();
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> Messages_gKt = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        ColorUtils = configArr;
        IsEnabledMessage = configArr;
        FlutterError = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        IsEnabledMessageCompanion = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        ColorUtilsCompanion = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final void ColorUtils(Bitmap bitmap) {
        int iIsEnabledMessage = Util.IsEnabledMessage(bitmap);
        KeyPool keyPool = this.WakelockPlusApiCompanion;
        Bitmap.Config config = bitmap.getConfig();
        Object objColorUtils = (Poolable) keyPool.FlutterError.poll();
        if (objColorUtils == null) {
            objColorUtils = keyPool.ColorUtils();
        }
        Key key = (Key) objColorUtils;
        key.ColorUtilsCompanion = iIsEnabledMessage;
        key.FlutterError = config;
        this.WakelockPlusApi.IsEnabledMessage(key, bitmap);
        NavigableMap<Integer, Integer> navigableMapIsEnabledMessage = IsEnabledMessage(bitmap.getConfig());
        Integer num = (Integer) navigableMapIsEnabledMessage.get(Integer.valueOf(key.ColorUtilsCompanion));
        navigableMapIsEnabledMessage.put(Integer.valueOf(key.ColorUtilsCompanion), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final Bitmap IsEnabledMessageCompanion(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iColorUtils = Util.ColorUtils(i, i2, config);
        KeyPool keyPool = this.WakelockPlusApiCompanion;
        Object objColorUtils = (Poolable) keyPool.FlutterError.poll();
        if (objColorUtils == null) {
            objColorUtils = keyPool.ColorUtils();
        }
        Key key = (Key) objColorUtils;
        key.ColorUtilsCompanion = iColorUtils;
        key.FlutterError = config;
        int i3 = 0;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i4 = AnonymousClass1.IsEnabledMessage[config.ordinal()];
            configArr = i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? new Bitmap.Config[]{config} : ColorUtilsCompanion : IsEnabledMessageCompanion : FlutterError : ColorUtils;
        } else {
            configArr = IsEnabledMessage;
        }
        int length = configArr.length;
        while (true) {
            if (i3 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i3];
            Integer numCeilingKey = IsEnabledMessage(config2).ceilingKey(Integer.valueOf(iColorUtils));
            if (numCeilingKey == null || numCeilingKey.intValue() > iColorUtils * 8) {
                i3++;
            } else if (numCeilingKey.intValue() != iColorUtils || (config2 != null ? !config2.equals(config) : config != null)) {
                KeyPool keyPool2 = this.WakelockPlusApiCompanion;
                if (keyPool2.FlutterError.size() < 20) {
                    keyPool2.FlutterError.offer(key);
                }
                KeyPool keyPool3 = this.WakelockPlusApiCompanion;
                int iIntValue = numCeilingKey.intValue();
                Object objColorUtils2 = (Poolable) keyPool3.FlutterError.poll();
                if (objColorUtils2 == null) {
                    objColorUtils2 = keyPool3.ColorUtils();
                }
                key = (Key) objColorUtils2;
                key.ColorUtilsCompanion = iIntValue;
                key.FlutterError = config2;
            }
        }
        Bitmap bitmapFlutterError = this.WakelockPlusApi.FlutterError(key);
        if (bitmapFlutterError != null) {
            ColorUtils(Integer.valueOf(key.ColorUtilsCompanion), bitmapFlutterError);
            bitmapFlutterError.reconfigure(i, i2, config);
        }
        return bitmapFlutterError;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final Bitmap ColorUtils() {
        Bitmap bitmapIsEnabledMessageCompanion = this.WakelockPlusApi.IsEnabledMessageCompanion();
        if (bitmapIsEnabledMessageCompanion != null) {
            ColorUtils(Integer.valueOf(Util.IsEnabledMessage(bitmapIsEnabledMessageCompanion)), bitmapIsEnabledMessageCompanion);
        }
        return bitmapIsEnabledMessageCompanion;
    }

    private void ColorUtils(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapIsEnabledMessage = IsEnabledMessage(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapIsEnabledMessage.get(num);
        if (num2 == null) {
            StringBuilder sb = new StringBuilder("Tried to decrement empty size, size: ");
            sb.append(num);
            sb.append(", removed: ");
            sb.append(FlutterError(Util.IsEnabledMessage(bitmap), bitmap.getConfig()));
            sb.append(", this: ");
            sb.append(this);
            throw new NullPointerException(sb.toString());
        }
        if (num2.intValue() == 1) {
            navigableMapIsEnabledMessage.remove(num);
        } else {
            navigableMapIsEnabledMessage.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    private NavigableMap<Integer, Integer> IsEnabledMessage(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.Messages_gKt.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.Messages_gKt.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final String FlutterError(Bitmap bitmap) {
        return FlutterError(Util.IsEnabledMessage(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final String FlutterError(int i, int i2, Bitmap.Config config) {
        return FlutterError(Util.ColorUtils(i, i2, config), config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final int IsEnabledMessage(Bitmap bitmap) {
        return Util.IsEnabledMessage(bitmap);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.WakelockPlusApi);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.Messages_gKt.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.Messages_gKt.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    static class KeyPool extends BaseKeyPool<Key> {
        KeyPool() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        protected final /* synthetic */ Poolable ColorUtils() {
            return new Key(this);
        }
    }

    static final class Key implements Poolable {
        private final KeyPool ColorUtils;
        int ColorUtilsCompanion;
        Bitmap.Config FlutterError;

        public Key(KeyPool keyPool) {
            this.ColorUtils = keyPool;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.bumptech.glide.load.engine.bitmap_recycle.SizeConfigStrategy$Key for r3v1 'this'  java.lang.Object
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
                com.bumptech.glide.load.engine.bitmap_recycle.SizeConfigStrategy$KeyPool r0 = r3.ColorUtils
                java.util.Queue<T extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable> r1 = r0.FlutterError
                int r1 = r1.size()
                r2 = 20
                if (r1 >= r2) goto L11
                java.util.Queue<T extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable> r0 = r0.FlutterError
                r0.offer(r3)
            L11:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.SizeConfigStrategy.Key.ColorUtilsCompanion():void");
        }

        public final String toString() {
            return SizeConfigStrategy.FlutterError(this.ColorUtilsCompanion, this.FlutterError);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return this.ColorUtilsCompanion == key.ColorUtilsCompanion && Util.ColorUtilsCompanion(this.FlutterError, key.FlutterError);
        }

        public final int hashCode() {
            int i = this.ColorUtilsCompanion;
            Bitmap.Config config = this.FlutterError;
            return (i * 31) + (config != null ? config.hashCode() : 0);
        }
    }

    static String FlutterError(int i, Bitmap.Config config) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(i);
        sb.append("](");
        sb.append(config);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.bitmap_recycle.SizeConfigStrategy$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessage[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
