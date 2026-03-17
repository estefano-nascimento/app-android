package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes9.dex */
class AttributeStrategy implements LruPoolStrategy {
    private final KeyPool IsEnabledMessageCompanion = new KeyPool();
    private final GroupedLinkedMap<Key, Bitmap> ColorUtilsCompanion = new GroupedLinkedMap<>();

    AttributeStrategy() {
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final void ColorUtils(Bitmap bitmap) {
        KeyPool keyPool = this.IsEnabledMessageCompanion;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        Object objColorUtils = (Poolable) keyPool.FlutterError.poll();
        if (objColorUtils == null) {
            objColorUtils = keyPool.ColorUtils();
        }
        Key key = (Key) objColorUtils;
        key.IsEnabledMessageCompanion = width;
        key.IsEnabledMessage = height;
        key.ColorUtilsCompanion = config;
        this.ColorUtilsCompanion.IsEnabledMessage(key, bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final Bitmap ColorUtils() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final String FlutterError(int i, int i2, Bitmap.Config config) {
        return ColorUtils(i, i2, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final int IsEnabledMessage(Bitmap bitmap) {
        return Util.IsEnabledMessage(bitmap);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AttributeStrategy:\n  ");
        sb.append(this.ColorUtilsCompanion);
        return sb.toString();
    }

    static String ColorUtils(int i, int i2, Bitmap.Config config) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append("], ");
        sb.append(config);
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

    static class Key implements Poolable {
        Bitmap.Config ColorUtilsCompanion;
        private final KeyPool FlutterError;
        int IsEnabledMessage;
        int IsEnabledMessageCompanion;

        public Key(KeyPool keyPool) {
            this.FlutterError = keyPool;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return this.IsEnabledMessageCompanion == key.IsEnabledMessageCompanion && this.IsEnabledMessage == key.IsEnabledMessage && this.ColorUtilsCompanion == key.ColorUtilsCompanion;
        }

        public int hashCode() {
            int i = this.IsEnabledMessageCompanion;
            int i2 = this.IsEnabledMessage;
            Bitmap.Config config = this.ColorUtilsCompanion;
            return (((i * 31) + i2) * 31) + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return AttributeStrategy.ColorUtils(this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtilsCompanion);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.bumptech.glide.load.engine.bitmap_recycle.AttributeStrategy$Key for r3v1 'this'  java.lang.Object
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
                com.bumptech.glide.load.engine.bitmap_recycle.AttributeStrategy$KeyPool r0 = r3.FlutterError
                java.util.Queue<T extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable> r1 = r0.FlutterError
                int r1 = r1.size()
                r2 = 20
                if (r1 >= r2) goto L11
                java.util.Queue<T extends com.bumptech.glide.load.engine.bitmap_recycle.Poolable> r0 = r0.FlutterError
                r0.offer(r3)
            L11:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.bitmap_recycle.AttributeStrategy.Key.ColorUtilsCompanion():void");
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final Bitmap IsEnabledMessageCompanion(int i, int i2, Bitmap.Config config) {
        KeyPool keyPool = this.IsEnabledMessageCompanion;
        Object objColorUtils = (Poolable) keyPool.FlutterError.poll();
        if (objColorUtils == null) {
            objColorUtils = keyPool.ColorUtils();
        }
        Key key = (Key) objColorUtils;
        key.IsEnabledMessageCompanion = i;
        key.IsEnabledMessage = i2;
        key.ColorUtilsCompanion = config;
        return this.ColorUtilsCompanion.FlutterError(key);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public final String FlutterError(Bitmap bitmap) {
        return ColorUtils(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }
}
