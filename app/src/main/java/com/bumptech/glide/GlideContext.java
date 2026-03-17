package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class GlideContext extends ContextWrapper {
    static final TransitionOptions<?, ?> ColorUtilsCompanion = new GenericTransitionOptions();
    private final Glide.RequestOptionsFactory ArtificialStackFrames;
    final Engine ColorUtils;
    final Map<Class<?>, TransitionOptions<?, ?>> FlutterError;
    final List<RequestListener<Object>> IsEnabledMessage;
    public final ArrayPool IsEnabledMessageCompanion;
    final ImageViewTargetFactory Messages_gKt;
    public final Registry ToggleMessage;
    public final int ToggleMessageCompanion;
    private RequestOptions WakelockPlusApi;
    public final boolean WakelockPlusApiCompanion;

    public GlideContext(Context context, ArrayPool arrayPool, Registry registry, ImageViewTargetFactory imageViewTargetFactory, Glide.RequestOptionsFactory requestOptionsFactory, Map<Class<?>, TransitionOptions<?, ?>> map, List<RequestListener<Object>> list, Engine engine, boolean z, int i) {
        super(context.getApplicationContext());
        this.IsEnabledMessageCompanion = arrayPool;
        this.ToggleMessage = registry;
        this.Messages_gKt = imageViewTargetFactory;
        this.ArtificialStackFrames = requestOptionsFactory;
        this.IsEnabledMessage = list;
        this.FlutterError = map;
        this.ColorUtils = engine;
        this.WakelockPlusApiCompanion = z;
        this.ToggleMessageCompanion = i;
    }

    public final RequestOptions ColorUtilsCompanion() {
        RequestOptions requestOptions;
        synchronized (this) {
            if (this.WakelockPlusApi == null) {
                RequestOptions requestOptionsColorUtilsCompanion = this.ArtificialStackFrames.ColorUtilsCompanion();
                requestOptionsColorUtilsCompanion.WakelockPlusApiCodec = true;
                RequestOptions requestOptions2 = requestOptionsColorUtilsCompanion;
                this.WakelockPlusApi = requestOptionsColorUtilsCompanion;
            }
            requestOptions = this.WakelockPlusApi;
        }
        return requestOptions;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
