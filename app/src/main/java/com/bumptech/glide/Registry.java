package com.bumptech.glide;

import androidx.core.util.Pools;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.data.DataRewinderRegistry;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderRegistry;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.load.resource.transcode.TranscoderRegistry;
import com.bumptech.glide.provider.EncoderRegistry;
import com.bumptech.glide.provider.ImageHeaderParserRegistry;
import com.bumptech.glide.provider.LoadPathCache;
import com.bumptech.glide.provider.ModelToResourceClassCache;
import com.bumptech.glide.provider.ResourceDecoderRegistry;
import com.bumptech.glide.provider.ResourceEncoderRegistry;
import com.bumptech.glide.util.MultiClassKey;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Registry {
    public final ModelLoaderRegistry ColorUtils;
    public final EncoderRegistry ColorUtilsCompanion;
    public final ResourceEncoderRegistry FlutterError;
    public final DataRewinderRegistry IsEnabledMessage;
    public final ImageHeaderParserRegistry IsEnabledMessageCompanion;
    private final TranscoderRegistry ToggleMessage;
    private final ResourceDecoderRegistry ToggleMessageCompanion;
    private final Pools.Pool<List<Throwable>> WakelockPlusApiCompanion;
    private final ModelToResourceClassCache WakelockPlusApi = new ModelToResourceClassCache();
    private final LoadPathCache Messages_gKt = new LoadPathCache();

    public Registry() {
        Pools.Pool<List<Throwable>> poolFlutterError = FactoryPools.FlutterError();
        this.WakelockPlusApiCompanion = poolFlutterError;
        this.ColorUtils = new ModelLoaderRegistry(poolFlutterError);
        this.ColorUtilsCompanion = new EncoderRegistry();
        ResourceDecoderRegistry resourceDecoderRegistry = new ResourceDecoderRegistry();
        this.ToggleMessageCompanion = resourceDecoderRegistry;
        this.FlutterError = new ResourceEncoderRegistry();
        this.IsEnabledMessage = new DataRewinderRegistry();
        this.ToggleMessage = new TranscoderRegistry();
        this.IsEnabledMessageCompanion = new ImageHeaderParserRegistry();
        List listAsList = Arrays.asList("Gif", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.addAll(listAsList);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        synchronized (resourceDecoderRegistry) {
            ArrayList<String> arrayList2 = new ArrayList(resourceDecoderRegistry.FlutterError);
            resourceDecoderRegistry.FlutterError.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                resourceDecoderRegistry.FlutterError.add((String) it.next());
            }
            for (String str : arrayList2) {
                if (!arrayList.contains(str)) {
                    resourceDecoderRegistry.FlutterError.add(str);
                }
            }
        }
    }

    public final <Data> Registry ColorUtilsCompanion(Class<Data> cls, Encoder<Data> encoder) {
        this.ColorUtilsCompanion.ColorUtilsCompanion(cls, encoder);
        return this;
    }

    public final <Data, TResource> Registry IsEnabledMessage(String str, Class<Data> cls, Class<TResource> cls2, ResourceDecoder<Data, TResource> resourceDecoder) {
        this.ToggleMessageCompanion.ColorUtilsCompanion(str, resourceDecoder, cls, cls2);
        return this;
    }

    public final <TResource> Registry ColorUtils(Class<TResource> cls, ResourceEncoder<TResource> resourceEncoder) {
        this.FlutterError.IsEnabledMessageCompanion(cls, resourceEncoder);
        return this;
    }

    public final Registry FlutterError(DataRewinder.Factory<?> factory) {
        DataRewinderRegistry dataRewinderRegistry = this.IsEnabledMessage;
        synchronized (dataRewinderRegistry) {
            dataRewinderRegistry.IsEnabledMessageCompanion.put(factory.FlutterError(), factory);
        }
        return this;
    }

    public final <TResource, Transcode> Registry ColorUtilsCompanion(Class<TResource> cls, Class<Transcode> cls2, ResourceTranscoder<TResource, Transcode> resourceTranscoder) {
        this.ToggleMessage.ColorUtilsCompanion(cls, cls2, resourceTranscoder);
        return this;
    }

    public final Registry ColorUtilsCompanion(ImageHeaderParser imageHeaderParser) {
        ImageHeaderParserRegistry imageHeaderParserRegistry = this.IsEnabledMessageCompanion;
        synchronized (imageHeaderParserRegistry) {
            imageHeaderParserRegistry.FlutterError.add(imageHeaderParser);
        }
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> IsEnabledMessageCompanion(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        LoadPath<Data, TResource, Transcode> loadPathFlutterError = this.Messages_gKt.FlutterError(cls, cls2, cls3);
        if (LoadPathCache.IsEnabledMessage(loadPathFlutterError)) {
            return null;
        }
        if (loadPathFlutterError == null) {
            ArrayList arrayList = new ArrayList();
            for (Class cls4 : this.ToggleMessageCompanion.FlutterError(cls, cls2)) {
                for (Class cls5 : this.ToggleMessage.FlutterError(cls4, cls3)) {
                    arrayList.add(new DecodePath(cls, cls4, cls5, this.ToggleMessageCompanion.IsEnabledMessage(cls, cls4), this.ToggleMessage.IsEnabledMessage(cls4, cls5), this.WakelockPlusApiCompanion));
                }
            }
            loadPathFlutterError = arrayList.isEmpty() ? null : new LoadPath<>(cls, cls2, cls3, arrayList, this.WakelockPlusApiCompanion);
            LoadPathCache loadPathCache = this.Messages_gKt;
            synchronized (loadPathCache.FlutterError) {
                loadPathCache.FlutterError.put(new MultiClassKey(cls, cls2, cls3), loadPathFlutterError == null ? LoadPathCache.IsEnabledMessageCompanion : loadPathFlutterError);
            }
        }
        return loadPathFlutterError;
    }

    public final <Model, TResource, Transcode> List<Class<?>> ColorUtils(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listFlutterError = this.WakelockPlusApi.FlutterError(cls, cls2, cls3);
        if (listFlutterError == null) {
            listFlutterError = new ArrayList<>();
            Iterator<Class<?>> it = this.ColorUtils.getDataClasses(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.ToggleMessageCompanion.FlutterError(it.next(), cls2)) {
                    if (!this.ToggleMessage.FlutterError(cls4, cls3).isEmpty() && !listFlutterError.contains(cls4)) {
                        listFlutterError.add(cls4);
                    }
                }
            }
            ModelToResourceClassCache modelToResourceClassCache = this.WakelockPlusApi;
            List<Class<?>> listUnmodifiableList = Collections.unmodifiableList(listFlutterError);
            synchronized (modelToResourceClassCache.ColorUtils) {
                modelToResourceClassCache.ColorUtils.put(new MultiClassKey(cls, cls2, cls3), listUnmodifiableList);
            }
        }
        return listFlutterError;
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(Object obj) {
            StringBuilder sb = new StringBuilder("Failed to find any ModelLoaders registered for model class: ");
            sb.append(obj.getClass());
            super(sb.toString());
        }

        public <M> NoModelLoaderAvailableException(M m, List<ModelLoader<M, ?>> list) {
            StringBuilder sb = new StringBuilder("Found ModelLoaders for model class: ");
            sb.append(list);
            sb.append(", but none that handle this specific model instance: ");
            sb.append(m);
            super(sb.toString());
        }

        public NoModelLoaderAvailableException(Class<?> cls, Class<?> cls2) {
            StringBuilder sb = new StringBuilder("Failed to find any ModelLoaders for model: ");
            sb.append(cls);
            sb.append(" and data: ");
            sb.append(cls2);
            super(sb.toString());
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(Class<?> cls) {
            StringBuilder sb = new StringBuilder("Failed to find result encoder for resource class: ");
            sb.append(cls);
            sb.append(", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
            super(sb.toString());
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(Class<?> cls) {
            StringBuilder sb = new StringBuilder("Failed to find source encoder for data class: ");
            sb.append(cls);
            super(sb.toString());
        }
    }

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }
}
