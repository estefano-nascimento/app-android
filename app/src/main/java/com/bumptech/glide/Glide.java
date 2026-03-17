package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Registry;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import com.bumptech.glide.load.engine.bitmap_recycle.LruArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool;
import com.bumptech.glide.load.engine.cache.InternalCacheDiskCacheFactory;
import com.bumptech.glide.load.engine.cache.LruResourceCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.load.model.AssetUriLoader;
import com.bumptech.glide.load.model.ByteArrayLoader;
import com.bumptech.glide.load.model.ByteBufferEncoder;
import com.bumptech.glide.load.model.ByteBufferFileLoader;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.MediaStoreFileLoader;
import com.bumptech.glide.load.model.ResourceLoader;
import com.bumptech.glide.load.model.StreamEncoder;
import com.bumptech.glide.load.model.StringLoader;
import com.bumptech.glide.load.model.UnitModelLoader;
import com.bumptech.glide.load.model.UriLoader;
import com.bumptech.glide.load.model.UrlUriLoader;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.model.stream.HttpUriLoader;
import com.bumptech.glide.load.model.stream.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.model.stream.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader;
import com.bumptech.glide.load.model.stream.UrlLoader;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableDecoder;
import com.bumptech.glide.load.resource.bitmap.BitmapDrawableEncoder;
import com.bumptech.glide.load.resource.bitmap.BitmapEncoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ByteBufferBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.ExifInterfaceImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.InputStreamBitmapImageDecoderResourceDecoder;
import com.bumptech.glide.load.resource.bitmap.ParcelFileDescriptorBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.ResourceBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.StreamBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.UnitBitmapDecoder;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bytes.ByteBufferRewinder;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.bumptech.glide.load.resource.drawable.UnitDrawableDecoder;
import com.bumptech.glide.load.resource.file.FileDecoder;
import com.bumptech.glide.load.resource.gif.ByteBufferGifDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.load.resource.gif.GifDrawableEncoder;
import com.bumptech.glide.load.resource.gif.GifFrameResourceDecoder;
import com.bumptech.glide.load.resource.gif.StreamGifDecoder;
import com.bumptech.glide.load.resource.transcode.BitmapBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.BitmapDrawableTranscoder;
import com.bumptech.glide.load.resource.transcode.DrawableBytesTranscoder;
import com.bumptech.glide.load.resource.transcode.GifDrawableBytesTranscoder;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.module.GlideModule;
import com.bumptech.glide.module.ManifestParser;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class Glide implements ComponentCallbacks2 {
    private static volatile Glide ToggleMessageCompanion;
    private static volatile boolean WakelockPlusApiCompanion;
    private final MemoryCache ArtificialStackFrames;
    public final BitmapPool ColorUtils;
    public final GlideContext ColorUtilsCompanion;
    public final ArrayPool IsEnabledMessage;
    final ConnectivityMonitorFactory IsEnabledMessageCompanion;
    public final Registry Messages_gKt;
    public final RequestManagerRetriever ToggleMessage;
    private final RequestOptionsFactory WakelockPlusApi;
    private final Engine WakelockPlusApiCompanionExternalSyntheticLambda0;
    final List<RequestManager> FlutterError = new ArrayList();
    private MemoryCategory WakelockPlusApiCompanionExternalSyntheticLambda1 = MemoryCategory.NORMAL;

    public interface RequestOptionsFactory {
        RequestOptions ColorUtilsCompanion();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    public static Glide IsEnabledMessageCompanion(Context context) {
        if (ToggleMessageCompanion == null) {
            GeneratedAppGlideModule generatedAppGlideModuleIsEnabledMessage = IsEnabledMessage(context.getApplicationContext());
            synchronized (Glide.class) {
                if (ToggleMessageCompanion == null) {
                    if (WakelockPlusApiCompanion) {
                        throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
                    }
                    WakelockPlusApiCompanion = true;
                    GlideBuilder glideBuilder = new GlideBuilder();
                    Context applicationContext = context.getApplicationContext();
                    Collections.emptyList();
                    List<GlideModule> listColorUtils = new ManifestParser(applicationContext).ColorUtils();
                    if (generatedAppGlideModuleIsEnabledMessage != null && !generatedAppGlideModuleIsEnabledMessage.ColorUtilsCompanion().isEmpty()) {
                        Set<Class<?>> setColorUtilsCompanion = generatedAppGlideModuleIsEnabledMessage.ColorUtilsCompanion();
                        Iterator<GlideModule> it = listColorUtils.iterator();
                        while (it.hasNext()) {
                            if (setColorUtilsCompanion.contains(it.next().getClass())) {
                                it.remove();
                            }
                        }
                    }
                    if (Log.isLoggable("Glide", 3)) {
                        for (GlideModule glideModule : listColorUtils) {
                        }
                    }
                    glideBuilder._BOUNDARY = null;
                    for (GlideModule glideModule2 : listColorUtils) {
                    }
                    if (glideBuilder.ICustomTabsCallback == null) {
                        glideBuilder.ICustomTabsCallback = GlideExecutor.IsEnabledMessageCompanion();
                    }
                    if (glideBuilder.WakelockPlusApi == null) {
                        glideBuilder.WakelockPlusApi = GlideExecutor.ColorUtils();
                    }
                    if (glideBuilder.ColorUtilsCompanion == null) {
                        glideBuilder.ColorUtilsCompanion = GlideExecutor.IsEnabledMessage();
                    }
                    if (glideBuilder._CREATION == null) {
                        glideBuilder._CREATION = new MemorySizeCalculator(new MemorySizeCalculator.Builder(applicationContext));
                    }
                    if (glideBuilder.IsEnabledMessageCompanion == null) {
                        glideBuilder.IsEnabledMessageCompanion = new DefaultConnectivityMonitorFactory();
                    }
                    if (glideBuilder.IsEnabledMessage == null) {
                        int i = glideBuilder._CREATION.IsEnabledMessageCompanion;
                        if (i > 0) {
                            glideBuilder.IsEnabledMessage = new LruBitmapPool(i);
                        } else {
                            glideBuilder.IsEnabledMessage = new BitmapPoolAdapter();
                        }
                    }
                    if (glideBuilder.ColorUtils == null) {
                        glideBuilder.ColorUtils = new LruArrayPool(glideBuilder._CREATION.FlutterError);
                    }
                    if (glideBuilder.WakelockPlusApiCodec == null) {
                        glideBuilder.WakelockPlusApiCodec = new LruResourceCache(glideBuilder._CREATION.ColorUtils);
                    }
                    if (glideBuilder.Messages_gKt == null) {
                        glideBuilder.Messages_gKt = new InternalCacheDiskCacheFactory(applicationContext);
                    }
                    if (glideBuilder.ToggleMessage == null) {
                        glideBuilder.ToggleMessage = new Engine(glideBuilder.WakelockPlusApiCodec, glideBuilder.Messages_gKt, glideBuilder.WakelockPlusApi, glideBuilder.ICustomTabsCallback, GlideExecutor.FlutterError(), glideBuilder.ColorUtilsCompanion, glideBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    }
                    List<RequestListener<Object>> list = glideBuilder.FlutterError;
                    if (list == null) {
                        glideBuilder.FlutterError = Collections.emptyList();
                    } else {
                        glideBuilder.FlutterError = Collections.unmodifiableList(list);
                    }
                    Glide glide = new Glide(applicationContext, glideBuilder.ToggleMessage, glideBuilder.WakelockPlusApiCodec, glideBuilder.IsEnabledMessage, glideBuilder.ColorUtils, new RequestManagerRetriever(glideBuilder._BOUNDARY), glideBuilder.IsEnabledMessageCompanion, glideBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1, glideBuilder.WakelockPlusApiCompanion, glideBuilder.ToggleMessageCompanion, glideBuilder.FlutterError, glideBuilder.ArtificialStackFrames, glideBuilder.WakelockPlusApiCompanioncodec2);
                    for (GlideModule glideModule3 : listColorUtils) {
                    }
                    applicationContext.registerComponentCallbacks(glide);
                    ToggleMessageCompanion = glide;
                    WakelockPlusApiCompanion = false;
                }
            }
        }
        return ToggleMessageCompanion;
    }

    private static GeneratedAppGlideModule IsEnabledMessage(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
        } catch (InstantiationException e2) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
        } catch (NoSuchMethodException e3) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
        } catch (InvocationTargetException e4) {
            throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
        }
    }

    Glide(Context context, Engine engine, MemoryCache memoryCache, BitmapPool bitmapPool, ArrayPool arrayPool, RequestManagerRetriever requestManagerRetriever, ConnectivityMonitorFactory connectivityMonitorFactory, int i, RequestOptionsFactory requestOptionsFactory, Map<Class<?>, TransitionOptions<?, ?>> map, List<RequestListener<Object>> list, boolean z, boolean z2) {
        ResourceDecoder byteBufferBitmapDecoder;
        ResourceDecoder streamBitmapDecoder;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = engine;
        this.ColorUtils = bitmapPool;
        this.IsEnabledMessage = arrayPool;
        this.ArtificialStackFrames = memoryCache;
        this.ToggleMessage = requestManagerRetriever;
        this.IsEnabledMessageCompanion = connectivityMonitorFactory;
        this.WakelockPlusApi = requestOptionsFactory;
        Resources resources = context.getResources();
        Registry registry = new Registry();
        this.Messages_gKt = registry;
        registry.ColorUtilsCompanion(new DefaultImageHeaderParser());
        if (Build.VERSION.SDK_INT >= 27) {
            registry.ColorUtilsCompanion(new ExifInterfaceImageHeaderParser());
        }
        List<ImageHeaderParser> listIsEnabledMessageCompanion = registry.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        if (!listIsEnabledMessageCompanion.isEmpty()) {
            ByteBufferGifDecoder byteBufferGifDecoder = new ByteBufferGifDecoder(context, listIsEnabledMessageCompanion, bitmapPool, arrayPool);
            ResourceDecoder<ParcelFileDescriptor, Bitmap> resourceDecoderColorUtils = VideoDecoder.ColorUtils(bitmapPool);
            List<ImageHeaderParser> listIsEnabledMessageCompanion2 = registry.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            if (!listIsEnabledMessageCompanion2.isEmpty()) {
                Downsampler downsampler = new Downsampler(listIsEnabledMessageCompanion2, resources.getDisplayMetrics(), bitmapPool, arrayPool);
                if (z2 && Build.VERSION.SDK_INT >= 28) {
                    streamBitmapDecoder = new InputStreamBitmapImageDecoderResourceDecoder();
                    byteBufferBitmapDecoder = new ByteBufferBitmapImageDecoderResourceDecoder();
                } else {
                    byteBufferBitmapDecoder = new ByteBufferBitmapDecoder(downsampler);
                    streamBitmapDecoder = new StreamBitmapDecoder(downsampler, arrayPool);
                }
                ResourceDrawableDecoder resourceDrawableDecoder = new ResourceDrawableDecoder(context);
                ResourceLoader.StreamFactory streamFactory = new ResourceLoader.StreamFactory(resources);
                ResourceLoader.UriFactory uriFactory = new ResourceLoader.UriFactory(resources);
                ResourceLoader.FileDescriptorFactory fileDescriptorFactory = new ResourceLoader.FileDescriptorFactory(resources);
                ResourceLoader.AssetFileDescriptorFactory assetFileDescriptorFactory = new ResourceLoader.AssetFileDescriptorFactory(resources);
                BitmapEncoder bitmapEncoder = new BitmapEncoder(arrayPool);
                BitmapBytesTranscoder bitmapBytesTranscoder = new BitmapBytesTranscoder();
                GifDrawableBytesTranscoder gifDrawableBytesTranscoder = new GifDrawableBytesTranscoder();
                ContentResolver contentResolver = context.getContentResolver();
                registry.ColorUtilsCompanion(ByteBuffer.class, new ByteBufferEncoder()).ColorUtilsCompanion(InputStream.class, new StreamEncoder(arrayPool)).IsEnabledMessage("Bitmap", ByteBuffer.class, Bitmap.class, byteBufferBitmapDecoder).IsEnabledMessage("Bitmap", InputStream.class, Bitmap.class, streamBitmapDecoder);
                ParcelFileDescriptorRewinder.IsEnabledMessage();
                registry.IsEnabledMessage("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new ParcelFileDescriptorBitmapDecoder(downsampler));
                Registry registryIsEnabledMessage = registry.IsEnabledMessage("Bitmap", ParcelFileDescriptor.class, Bitmap.class, resourceDecoderColorUtils).IsEnabledMessage("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.FlutterError(bitmapPool));
                registryIsEnabledMessage.ColorUtils.append(Bitmap.class, Bitmap.class, UnitModelLoader.Factory.getInstance());
                Registry registryColorUtils = registryIsEnabledMessage.IsEnabledMessage("Bitmap", Bitmap.class, Bitmap.class, new UnitBitmapDecoder()).ColorUtils(Bitmap.class, bitmapEncoder).IsEnabledMessage("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, byteBufferBitmapDecoder)).IsEnabledMessage("BitmapDrawable", InputStream.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, streamBitmapDecoder)).IsEnabledMessage("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, resourceDecoderColorUtils)).ColorUtils(BitmapDrawable.class, new BitmapDrawableEncoder(bitmapPool, bitmapEncoder)).IsEnabledMessage("Gif", InputStream.class, GifDrawable.class, new StreamGifDecoder(listIsEnabledMessageCompanion, byteBufferGifDecoder, arrayPool)).IsEnabledMessage("Gif", ByteBuffer.class, GifDrawable.class, byteBufferGifDecoder).ColorUtils(GifDrawable.class, new GifDrawableEncoder());
                registryColorUtils.ColorUtils.append(GifDecoder.class, GifDecoder.class, UnitModelLoader.Factory.getInstance());
                Registry registryIsEnabledMessage2 = registryColorUtils.IsEnabledMessage("Bitmap", GifDecoder.class, Bitmap.class, new GifFrameResourceDecoder(bitmapPool));
                registryIsEnabledMessage2.IsEnabledMessage("legacy_append", Uri.class, Drawable.class, resourceDrawableDecoder);
                registryIsEnabledMessage2.IsEnabledMessage("legacy_append", Uri.class, Bitmap.class, new ResourceBitmapDecoder(resourceDrawableDecoder, bitmapPool));
                Registry registryFlutterError = registryIsEnabledMessage2.FlutterError(new ByteBufferRewinder.Factory());
                registryFlutterError.ColorUtils.append(File.class, ByteBuffer.class, new ByteBufferFileLoader.Factory());
                registryFlutterError.ColorUtils.append(File.class, InputStream.class, new FileLoader.StreamFactory());
                registryFlutterError.IsEnabledMessage("legacy_append", File.class, File.class, new FileDecoder());
                registryFlutterError.ColorUtils.append(File.class, ParcelFileDescriptor.class, new FileLoader.FileDescriptorFactory());
                registryFlutterError.ColorUtils.append(File.class, File.class, UnitModelLoader.Factory.getInstance());
                registryFlutterError.FlutterError(new InputStreamRewinder.Factory(arrayPool));
                ParcelFileDescriptorRewinder.IsEnabledMessage();
                registry.FlutterError(new ParcelFileDescriptorRewinder.Factory());
                registry.ColorUtils.append(Integer.TYPE, InputStream.class, streamFactory);
                registry.ColorUtils.append(Integer.TYPE, ParcelFileDescriptor.class, fileDescriptorFactory);
                registry.ColorUtils.append(Integer.class, InputStream.class, streamFactory);
                registry.ColorUtils.append(Integer.class, ParcelFileDescriptor.class, fileDescriptorFactory);
                registry.ColorUtils.append(Integer.class, Uri.class, uriFactory);
                registry.ColorUtils.append(Integer.TYPE, AssetFileDescriptor.class, assetFileDescriptorFactory);
                registry.ColorUtils.append(Integer.class, AssetFileDescriptor.class, assetFileDescriptorFactory);
                registry.ColorUtils.append(Integer.TYPE, Uri.class, uriFactory);
                registry.ColorUtils.append(String.class, InputStream.class, new DataUrlLoader.StreamFactory());
                registry.ColorUtils.append(Uri.class, InputStream.class, new DataUrlLoader.StreamFactory());
                registry.ColorUtils.append(String.class, InputStream.class, new StringLoader.StreamFactory());
                registry.ColorUtils.append(String.class, ParcelFileDescriptor.class, new StringLoader.FileDescriptorFactory());
                registry.ColorUtils.append(String.class, AssetFileDescriptor.class, new StringLoader.AssetFileDescriptorFactory());
                registry.ColorUtils.append(Uri.class, InputStream.class, new HttpUriLoader.Factory());
                registry.ColorUtils.append(Uri.class, InputStream.class, new AssetUriLoader.StreamFactory(context.getAssets()));
                registry.ColorUtils.append(Uri.class, ParcelFileDescriptor.class, new AssetUriLoader.FileDescriptorFactory(context.getAssets()));
                registry.ColorUtils.append(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.Factory(context));
                registry.ColorUtils.append(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.Factory(context));
                if (Build.VERSION.SDK_INT >= 29) {
                    registry.ColorUtils.append(Uri.class, InputStream.class, new QMediaStoreUriLoader.InputStreamFactory(context));
                    registry.ColorUtils.append(Uri.class, ParcelFileDescriptor.class, new QMediaStoreUriLoader.FileDescriptorFactory(context));
                }
                registry.ColorUtils.append(Uri.class, InputStream.class, new UriLoader.StreamFactory(contentResolver));
                registry.ColorUtils.append(Uri.class, ParcelFileDescriptor.class, new UriLoader.FileDescriptorFactory(contentResolver));
                registry.ColorUtils.append(Uri.class, AssetFileDescriptor.class, new UriLoader.AssetFileDescriptorFactory(contentResolver));
                registry.ColorUtils.append(Uri.class, InputStream.class, new UrlUriLoader.StreamFactory());
                registry.ColorUtils.append(URL.class, InputStream.class, new UrlLoader.StreamFactory());
                registry.ColorUtils.append(Uri.class, File.class, new MediaStoreFileLoader.Factory(context));
                registry.ColorUtils.append(GlideUrl.class, InputStream.class, new HttpGlideUrlLoader.Factory());
                registry.ColorUtils.append(byte[].class, ByteBuffer.class, new ByteArrayLoader.ByteBufferFactory());
                registry.ColorUtils.append(byte[].class, InputStream.class, new ByteArrayLoader.StreamFactory());
                registry.ColorUtils.append(Uri.class, Uri.class, UnitModelLoader.Factory.getInstance());
                registry.ColorUtils.append(Drawable.class, Drawable.class, UnitModelLoader.Factory.getInstance());
                registry.IsEnabledMessage("legacy_append", Drawable.class, Drawable.class, new UnitDrawableDecoder());
                registry.ColorUtilsCompanion(Bitmap.class, BitmapDrawable.class, new BitmapDrawableTranscoder(resources)).ColorUtilsCompanion(Bitmap.class, byte[].class, bitmapBytesTranscoder).ColorUtilsCompanion(Drawable.class, byte[].class, new DrawableBytesTranscoder(bitmapPool, bitmapBytesTranscoder, gifDrawableBytesTranscoder)).ColorUtilsCompanion(GifDrawable.class, byte[].class, gifDrawableBytesTranscoder);
                ResourceDecoder<ByteBuffer, Bitmap> resourceDecoderColorUtilsCompanion = VideoDecoder.ColorUtilsCompanion(bitmapPool);
                registry.IsEnabledMessage("legacy_append", ByteBuffer.class, Bitmap.class, resourceDecoderColorUtilsCompanion);
                registry.IsEnabledMessage("legacy_append", ByteBuffer.class, BitmapDrawable.class, new BitmapDrawableDecoder(resources, resourceDecoderColorUtilsCompanion));
                this.ColorUtilsCompanion = new GlideContext(context, arrayPool, registry, new ImageViewTargetFactory(), requestOptionsFactory, map, list, engine, z, i);
                return;
            }
            throw new Registry.NoImageHeaderParserException();
        }
        throw new Registry.NoImageHeaderParserException();
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static RequestManager ColorUtilsCompanion(View view) {
        Context context = view.getContext();
        Preconditions.IsEnabledMessageCompanion(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        RequestManagerRetriever requestManagerRetriever = IsEnabledMessageCompanion(context).ToggleMessage;
        if (Util.ColorUtils()) {
            return requestManagerRetriever.IsEnabledMessage(view.getContext().getApplicationContext());
        }
        Preconditions.IsEnabledMessage(view);
        Preconditions.IsEnabledMessageCompanion(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityIsEnabledMessageCompanion = RequestManagerRetriever.IsEnabledMessageCompanion(view.getContext());
        if (activityIsEnabledMessageCompanion == null) {
            return requestManagerRetriever.IsEnabledMessage(view.getContext().getApplicationContext());
        }
        Fragment fragment = null;
        androidx.fragment.app.Fragment fragment2 = null;
        if (activityIsEnabledMessageCompanion instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityIsEnabledMessageCompanion;
            requestManagerRetriever.IsEnabledMessage.clear();
            RequestManagerRetriever.ColorUtilsCompanion(fragmentActivity.getSupportFragmentManager().ToggleMessage.ColorUtilsCompanion(), requestManagerRetriever.IsEnabledMessage);
            View viewFindViewById = fragmentActivity.findViewById(android.R.id.content);
            while (!view.equals(viewFindViewById) && (fragment2 = requestManagerRetriever.IsEnabledMessage.get(view)) == null && (view.getParent() instanceof View)) {
                view = (View) view.getParent();
            }
            requestManagerRetriever.IsEnabledMessage.clear();
            if (fragment2 != null) {
                Preconditions.IsEnabledMessageCompanion(fragment2.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
                if (Util.ColorUtils()) {
                    return requestManagerRetriever.IsEnabledMessage(fragment2.getContext().getApplicationContext());
                }
                return requestManagerRetriever.IsEnabledMessageCompanion(fragment2.getContext(), fragment2.getChildFragmentManager(), fragment2, fragment2.isVisible());
            }
            return requestManagerRetriever.FlutterError(fragmentActivity);
        }
        requestManagerRetriever.ColorUtilsCompanion.clear();
        requestManagerRetriever.IsEnabledMessageCompanion(activityIsEnabledMessageCompanion.getFragmentManager(), requestManagerRetriever.ColorUtilsCompanion);
        View viewFindViewById2 = activityIsEnabledMessageCompanion.findViewById(android.R.id.content);
        while (!view.equals(viewFindViewById2) && (fragment = requestManagerRetriever.ColorUtilsCompanion.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        requestManagerRetriever.ColorUtilsCompanion.clear();
        if (fragment == null) {
            return requestManagerRetriever.ColorUtilsCompanion(activityIsEnabledMessageCompanion);
        }
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        }
        if (Util.ColorUtils()) {
            return requestManagerRetriever.IsEnabledMessage(fragment.getActivity().getApplicationContext());
        }
        return requestManagerRetriever.ColorUtils(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    final boolean IsEnabledMessageCompanion(Target<?> target) {
        synchronized (this.FlutterError) {
            Iterator<RequestManager> it = this.FlutterError.iterator();
            while (it.hasNext()) {
                if (it.next().IsEnabledMessage(target)) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        Util.ColorUtilsCompanion();
        this.ArtificialStackFrames.clearMemory();
        this.ColorUtils.ColorUtilsCompanion();
        this.IsEnabledMessage.ColorUtilsCompanion();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        Util.ColorUtilsCompanion();
        Iterator<RequestManager> it = this.FlutterError.iterator();
        while (it.hasNext()) {
            it.next().onTrimMemory(i);
        }
        this.ArtificialStackFrames.IsEnabledMessage(i);
        this.ColorUtils.IsEnabledMessageCompanion(i);
        this.IsEnabledMessage.ColorUtils(i);
    }

    public static RequestManager ColorUtils(Context context) {
        Preconditions.IsEnabledMessageCompanion(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return IsEnabledMessageCompanion(context).ToggleMessage.IsEnabledMessage(context);
    }
}
