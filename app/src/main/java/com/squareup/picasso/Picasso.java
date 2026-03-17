package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.squareup.picasso.Action;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class Picasso {
    boolean ArtificialStackFrames;
    final Cache ColorUtils;
    final Bitmap.Config ColorUtilsCompanion;
    private final CleanupThread CoroutineDebuggingKt;
    final Map<ImageView, DeferredRequestCreator> ICustomTabsCallbackDefault;
    final Context IsEnabledMessageCompanion;
    final Listener Messages_gKt;
    final Dispatcher ToggleMessage;
    final ReferenceQueue<Object> ToggleMessageCompanion;
    volatile boolean WakelockPlusApi;
    final List<RequestHandler> WakelockPlusApiCodec;
    boolean WakelockPlusApiCompanion;
    final Map<Object, Action> WakelockPlusApiCompanionExternalSyntheticLambda0;
    final RequestTransformer WakelockPlusApiCompanionExternalSyntheticLambda1;
    final Stats WakelockPlusApiCompanioncodec2;
    static final Handler IsEnabledMessage = new Handler(Looper.getMainLooper()) { // from class: com.squareup.picasso.Picasso.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 3) {
                Action action = (Action) message.obj;
                if (action.Messages_gKt.WakelockPlusApi) {
                    Utils.IsEnabledMessageCompanion("Main", "canceled", action.WakelockPlusApiCompanion.IsEnabledMessage(), "target got garbage collected");
                }
                action.Messages_gKt.IsEnabledMessageCompanion(action.ColorUtils());
                return;
            }
            if (i != 8) {
                if (i == 13) {
                    List list = (List) message.obj;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Action action2 = (Action) list.get(i2);
                        Picasso picasso = action2.Messages_gKt;
                        Bitmap bitmapIsEnabledMessage = MemoryPolicy.ColorUtils(action2.FlutterError) ? picasso.IsEnabledMessage(action2.IsEnabledMessage) : null;
                        if (bitmapIsEnabledMessage != null) {
                            picasso.ColorUtilsCompanion(bitmapIsEnabledMessage, LoadedFrom.MEMORY, action2, null);
                            if (picasso.WakelockPlusApi) {
                                String strIsEnabledMessage = action2.WakelockPlusApiCompanion.IsEnabledMessage();
                                StringBuilder sb = new StringBuilder("from ");
                                sb.append(LoadedFrom.MEMORY);
                                Utils.IsEnabledMessageCompanion("Main", "completed", strIsEnabledMessage, sb.toString());
                            }
                        } else {
                            picasso.IsEnabledMessage(action2);
                            if (picasso.WakelockPlusApi) {
                                Utils.ColorUtils("Main", "resumed", action2.WakelockPlusApiCompanion.IsEnabledMessage());
                            }
                        }
                    }
                    return;
                }
                StringBuilder sb2 = new StringBuilder("Unknown handler message received: ");
                sb2.append(message.what);
                throw new AssertionError(sb2.toString());
            }
            List list2 = (List) message.obj;
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                BitmapHunter bitmapHunter = (BitmapHunter) list2.get(i3);
                Picasso picasso2 = bitmapHunter.WakelockPlusApiCompanioncodec2;
                Action action3 = bitmapHunter.IsEnabledMessage;
                List<Action> list3 = bitmapHunter.FlutterError;
                boolean z = (list3 == null || list3.isEmpty()) ? false : true;
                if (action3 != null || z) {
                    Uri uri = bitmapHunter.IsEnabledMessageCompanion.ICustomTabsCallbackDefault;
                    Exception exc = bitmapHunter.Messages_gKt;
                    Bitmap bitmap = bitmapHunter._CREATION;
                    LoadedFrom loadedFrom = bitmapHunter.ToggleMessage;
                    if (action3 != null) {
                        picasso2.ColorUtilsCompanion(bitmap, loadedFrom, action3, exc);
                    }
                    if (z) {
                        int size3 = list3.size();
                        for (int i4 = 0; i4 < size3; i4++) {
                            picasso2.ColorUtilsCompanion(bitmap, loadedFrom, list3.get(i4), exc);
                        }
                    }
                    Listener listener = picasso2.Messages_gKt;
                }
            }
        }
    };
    static volatile Picasso FlutterError = null;

    public interface Listener {
    }

    public enum Priority {
        LOW,
        NORMAL,
        HIGH
    }

    public interface RequestTransformer {
        public static final RequestTransformer IsEnabledMessage = new RequestTransformer() { // from class: com.squareup.picasso.Picasso.RequestTransformer.1
            @Override // com.squareup.picasso.Picasso.RequestTransformer
            public final Request FlutterError(Request request) {
                return request;
            }
        };

        Request FlutterError(Request request);
    }

    private Picasso(Context context, Dispatcher dispatcher, Cache cache, Listener listener, RequestTransformer requestTransformer, List<RequestHandler> list, Stats stats, Bitmap.Config config, boolean z, boolean z2) {
        this.IsEnabledMessageCompanion = context;
        this.ToggleMessage = dispatcher;
        this.ColorUtils = cache;
        this.Messages_gKt = listener;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = requestTransformer;
        this.ColorUtilsCompanion = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new ResourceRequestHandler(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new ContactsPhotoRequestHandler(context));
        arrayList.add(new MediaStoreRequestHandler(context));
        arrayList.add(new ContentStreamRequestHandler(context));
        arrayList.add(new AssetRequestHandler(context));
        arrayList.add(new FileRequestHandler(context));
        arrayList.add(new NetworkRequestHandler(dispatcher.ToggleMessage, stats));
        this.WakelockPlusApiCodec = Collections.unmodifiableList(arrayList);
        this.WakelockPlusApiCompanioncodec2 = stats;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new WeakHashMap();
        this.ICustomTabsCallbackDefault = new WeakHashMap();
        this.WakelockPlusApiCompanion = z;
        this.WakelockPlusApi = z2;
        ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
        this.ToggleMessageCompanion = referenceQueue;
        CleanupThread cleanupThread = new CleanupThread(referenceQueue, IsEnabledMessage);
        this.CoroutineDebuggingKt = cleanupThread;
        cleanupThread.start();
    }

    public final RequestCreator ColorUtils(String str) {
        if (str == null) {
            return new RequestCreator(this, null);
        }
        if (str.trim().length() == 0) {
            throw new IllegalArgumentException("Path must not be empty.");
        }
        return new RequestCreator(this, Uri.parse(str));
    }

    final void IsEnabledMessage(Action action) {
        Object objColorUtils = action.ColorUtils();
        if (objColorUtils != null && this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(objColorUtils) != action) {
            IsEnabledMessageCompanion(objColorUtils);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.put(objColorUtils, action);
        }
        Handler handler = this.ToggleMessage.ToggleMessageCompanion;
        handler.sendMessage(handler.obtainMessage(1, action));
    }

    final Bitmap IsEnabledMessage(String str) {
        Bitmap bitmapIsEnabledMessage = this.ColorUtils.IsEnabledMessage(str);
        if (bitmapIsEnabledMessage != null) {
            this.WakelockPlusApiCompanioncodec2.ToggleMessage.sendEmptyMessage(0);
        } else {
            this.WakelockPlusApiCompanioncodec2.ToggleMessage.sendEmptyMessage(1);
        }
        return bitmapIsEnabledMessage;
    }

    final void IsEnabledMessageCompanion(Object obj) {
        Utils.ColorUtilsCompanion();
        Action actionRemove = this.WakelockPlusApiCompanionExternalSyntheticLambda0.remove(obj);
        if (actionRemove != null) {
            actionRemove.FlutterError();
            Handler handler = this.ToggleMessage.ToggleMessageCompanion;
            handler.sendMessage(handler.obtainMessage(2, actionRemove));
        }
        if (obj instanceof ImageView) {
            DeferredRequestCreator deferredRequestCreatorRemove = this.ICustomTabsCallbackDefault.remove((ImageView) obj);
            if (deferredRequestCreatorRemove != null) {
                deferredRequestCreatorRemove.ColorUtilsCompanion.IsEnabledMessageCompanion = null;
                deferredRequestCreatorRemove.IsEnabledMessageCompanion = null;
                ImageView imageView = deferredRequestCreatorRemove.FlutterError.get();
                if (imageView != null) {
                    deferredRequestCreatorRemove.FlutterError.clear();
                    imageView.removeOnAttachStateChangeListener(deferredRequestCreatorRemove);
                    ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.removeOnPreDrawListener(deferredRequestCreatorRemove);
                    }
                }
            }
        }
    }

    static class CleanupThread extends Thread {
        private final ReferenceQueue<Object> FlutterError;
        private final Handler IsEnabledMessage;

        CleanupThread(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.FlutterError = referenceQueue;
            this.IsEnabledMessage = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    Action.RequestWeakReference requestWeakReference = (Action.RequestWeakReference) this.FlutterError.remove(1000L);
                    Message messageObtainMessage = this.IsEnabledMessage.obtainMessage();
                    if (requestWeakReference != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = requestWeakReference.IsEnabledMessageCompanion;
                        this.IsEnabledMessage.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    this.IsEnabledMessage.post(new Runnable() { // from class: com.squareup.picasso.Picasso.CleanupThread.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new RuntimeException(e);
                        }
                    });
                    return;
                }
            }
        }
    }

    public static Picasso IsEnabledMessage() {
        if (FlutterError == null) {
            synchronized (Picasso.class) {
                if (FlutterError == null) {
                    if (PicassoProvider.IsEnabledMessage == null) {
                        throw new IllegalStateException("context == null");
                    }
                    Builder builder = new Builder(PicassoProvider.IsEnabledMessage);
                    Context context = builder.ColorUtilsCompanion;
                    if (builder.FlutterError == null) {
                        builder.FlutterError = new OkHttp3Downloader(context);
                    }
                    if (builder.ColorUtils == null) {
                        builder.ColorUtils = new LruCache(context);
                    }
                    if (builder.ToggleMessage == null) {
                        builder.ToggleMessage = new PicassoExecutorService();
                    }
                    if (builder.ToggleMessageCompanion == null) {
                        builder.ToggleMessageCompanion = RequestTransformer.IsEnabledMessage;
                    }
                    Stats stats = new Stats(builder.ColorUtils);
                    FlutterError = new Picasso(context, new Dispatcher(context, builder.ToggleMessage, IsEnabledMessage, builder.FlutterError, builder.ColorUtils, stats), builder.ColorUtils, builder.Messages_gKt, builder.ToggleMessageCompanion, builder.WakelockPlusApiCompanion, stats, builder.IsEnabledMessage, builder.IsEnabledMessageCompanion, builder.WakelockPlusApi);
                }
            }
        }
        return FlutterError;
    }

    public static class Builder {
        Cache ColorUtils;
        final Context ColorUtilsCompanion;
        Downloader FlutterError;
        Bitmap.Config IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        Listener Messages_gKt;
        ExecutorService ToggleMessage;
        RequestTransformer ToggleMessageCompanion;
        boolean WakelockPlusApi;
        List<RequestHandler> WakelockPlusApiCompanion;

        public Builder(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.ColorUtilsCompanion = context.getApplicationContext();
        }
    }

    public enum LoadedFrom {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(-65536);

        final int IsEnabledMessage;

        LoadedFrom(int i) {
            this.IsEnabledMessage = i;
        }
    }

    final void ColorUtilsCompanion(Bitmap bitmap, LoadedFrom loadedFrom, Action action, Exception exc) {
        if (action.IsEnabledMessageCompanion) {
            return;
        }
        if (!action.WakelockPlusApiCompanioncodec2) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.remove(action.ColorUtils());
        }
        if (bitmap == null) {
            action.IsEnabledMessage(exc);
            if (this.WakelockPlusApi) {
                Utils.IsEnabledMessageCompanion("Main", "errored", action.WakelockPlusApiCompanion.IsEnabledMessage(), exc.getMessage());
                return;
            }
            return;
        }
        if (loadedFrom == null) {
            throw new AssertionError("LoadedFrom cannot be null.");
        }
        action.IsEnabledMessage(bitmap, loadedFrom);
        if (this.WakelockPlusApi) {
            String strIsEnabledMessage = action.WakelockPlusApiCompanion.IsEnabledMessage();
            StringBuilder sb = new StringBuilder("from ");
            sb.append(loadedFrom);
            Utils.IsEnabledMessageCompanion("Main", "completed", strIsEnabledMessage, sb.toString());
        }
    }
}
