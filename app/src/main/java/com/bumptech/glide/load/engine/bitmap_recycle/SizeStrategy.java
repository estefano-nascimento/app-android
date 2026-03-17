package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import com.bumptech.glide.util.Util;
import java.util.NavigableMap;

/* JADX INFO: loaded from: classes9.dex */
final class SizeStrategy implements LruPoolStrategy {
    private final KeyPool ColorUtilsCompanion = new KeyPool();
    private final GroupedLinkedMap<Key, Bitmap> FlutterError = new GroupedLinkedMap<>();
    private final NavigableMap<Integer, Integer> IsEnabledMessage = new PrettyPrintTreeMap();

    SizeStrategy() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final void ColorUtils(Bitmap bitmap) {
        Key keyFlutterError = this.ColorUtilsCompanion.FlutterError(Util.IsEnabledMessage(bitmap));
        this.FlutterError.IsEnabledMessage(keyFlutterError, bitmap);
        Integer num = (Integer) this.IsEnabledMessage.get(Integer.valueOf(keyFlutterError.ColorUtilsCompanion));
        this.IsEnabledMessage.put(Integer.valueOf(keyFlutterError.ColorUtilsCompanion), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final Bitmap IsEnabledMessageCompanion(int i, int i2, Bitmap.Config config) {
        int iColorUtils = Util.ColorUtils(i, i2, config);
        Key keyFlutterError = this.ColorUtilsCompanion.FlutterError(iColorUtils);
        Integer numCeilingKey = this.IsEnabledMessage.ceilingKey(Integer.valueOf(iColorUtils));
        if (numCeilingKey != null && numCeilingKey.intValue() != iColorUtils && numCeilingKey.intValue() <= iColorUtils * 8) {
            KeyPool keyPool = this.ColorUtilsCompanion;
            if (keyPool.FlutterError.size() < 20) {
                keyPool.FlutterError.offer(keyFlutterError);
            }
            keyFlutterError = this.ColorUtilsCompanion.FlutterError(numCeilingKey.intValue());
        }
        Bitmap bitmapFlutterError = this.FlutterError.FlutterError(keyFlutterError);
        if (bitmapFlutterError != null) {
            bitmapFlutterError.reconfigure(i, i2, config);
            ColorUtils(numCeilingKey);
        }
        return bitmapFlutterError;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final Bitmap ColorUtils() {
        Bitmap bitmapIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        if (bitmapIsEnabledMessageCompanion != null) {
            ColorUtils(Integer.valueOf(Util.IsEnabledMessage(bitmapIsEnabledMessageCompanion)));
        }
        return bitmapIsEnabledMessageCompanion;
    }

    private void ColorUtils(Integer num) {
        Integer num2 = (Integer) this.IsEnabledMessage.get(num);
        if (num2.intValue() == 1) {
            this.IsEnabledMessage.remove(num);
        } else {
            this.IsEnabledMessage.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final String FlutterError(int i, int i2, Bitmap.Config config) {
        int iColorUtils = Util.ColorUtils(i, i2, config);
        StringBuilder sb = new StringBuilder("[");
        sb.append(iColorUtils);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final int IsEnabledMessage(Bitmap bitmap) {
        return Util.IsEnabledMessage(bitmap);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SizeStrategy:\n  ");
        sb.append(this.FlutterError);
        sb.append("\n  SortedSizes");
        sb.append(this.IsEnabledMessage);
        return sb.toString();
    }

    static String IsEnabledMessageCompanion(int i) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }

    static class KeyPool extends BaseKeyPool<Key> {
        KeyPool() {
        }

        public final Key FlutterError(int i) {
            Object objColorUtils = (Poolable) this.FlutterError.poll();
            if (objColorUtils == null) {
                objColorUtils = ColorUtils();
            }
            Key key = (Key) objColorUtils;
            key.ColorUtilsCompanion = i;
            return key;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.BaseKeyPool
        protected final /* synthetic */ Poolable ColorUtils() {
            return new Key(this);
        }
    }

    static final class Key implements Poolable {
        private final KeyPool ColorUtils;
        int ColorUtilsCompanion;

        Key(KeyPool keyPool) {
            this.ColorUtils = keyPool;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Key) && this.ColorUtilsCompanion == ((Key) obj).ColorUtilsCompanion;
        }

        public final String toString() {
            return SizeStrategy.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.bumptech.glide.load.engine.bitmap_recycle.SizeStrategy$Key for r3v1 'this'  java.lang.Object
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
                com.bumptech.glide.load.engine.bitmap_recycle.SizeStrategy$KeyPool r0 = r3.ColorUtils
                java.util.Queue<T extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable> r1 = r0.FlutterError
                int r1 = r1.size()
                r2 = 20
                if (r1 >= r2) goto L11
                java.util.Queue<T extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable> r0 = r0.FlutterError
                r0.offer(r3)
            L11:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.SizeStrategy.Key.ColorUtilsCompanion():void");
        }

        public final int hashCode() {
            return this.ColorUtilsCompanion;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final String FlutterError(Bitmap bitmap) {
        int iIsEnabledMessage = Util.IsEnabledMessage(bitmap);
        StringBuilder sb = new StringBuilder("[");
        sb.append(iIsEnabledMessage);
        sb.append("]");
        return sb.toString();
    }
}
