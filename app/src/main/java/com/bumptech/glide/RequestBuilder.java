package com.bumptech.glide;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.ErrorRequestCoordinator;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class RequestBuilder<TranscodeType> extends BaseRequestOptions<RequestBuilder<TranscodeType>> implements Cloneable, ModelTypes<RequestBuilder<TranscodeType>> {
    protected static final RequestOptions FlutterError = new RequestOptions().ColorUtils(DiskCacheStrategy.IsEnabledMessageCompanion).ColorUtils(Priority.LOW).WakelockPlusApiCompanioncodec2();
    public boolean ColorUtils;
    public Object ColorUtilsCompanion;
    private RequestBuilder<TranscodeType> ICustomTabsServiceStub;
    private final Context ICustomTabsServiceStubProxy;
    private final GlideContext IEngagementSignalsCallbackStub;
    private Float IEngagementSignalsCallbackStubProxy;
    private RequestBuilder<TranscodeType> IEngagementSignalsCallback_Parcel;
    private boolean IPostMessageService;
    private final Glide IPostMessageServiceDefault;
    private final Class<TranscodeType> ITrustedWebActivityCallback;
    public List<RequestListener<TranscodeType>> IsEnabledMessage;
    public boolean IsEnabledMessageCompanion = true;
    public final RequestManager ToggleMessage;
    public TransitionOptions<?, ? super TranscodeType> WakelockPlusApi;

    protected RequestBuilder(Glide glide, RequestManager requestManager, Class<TranscodeType> cls, Context context) {
        this.IPostMessageServiceDefault = glide;
        this.ToggleMessage = requestManager;
        this.ITrustedWebActivityCallback = cls;
        this.ICustomTabsServiceStubProxy = context;
        this.WakelockPlusApi = requestManager.ColorUtilsCompanion(cls);
        this.IEngagementSignalsCallbackStub = glide.ColorUtilsCompanion;
        Iterator<RequestListener<Object>> it = requestManager.ColorUtils.iterator();
        while (it.hasNext()) {
            IsEnabledMessage((RequestListener) it.next());
        }
        RequestOptions requestOptionsIsEnabledMessageCompanion = requestManager.IsEnabledMessageCompanion();
        Preconditions.IsEnabledMessage(requestOptionsIsEnabledMessageCompanion);
    }

    public final RequestBuilder<TranscodeType> IsEnabledMessageCompanion(BaseRequestOptions<?> baseRequestOptions) {
        Preconditions.IsEnabledMessage(baseRequestOptions);
        return (RequestBuilder) super.ColorUtils(baseRequestOptions);
    }

    public final RequestBuilder<TranscodeType> IsEnabledMessage(RequestListener<TranscodeType> requestListener) {
        if (requestListener != null) {
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = new ArrayList();
            }
            this.IsEnabledMessage.add(requestListener);
        }
        return this;
    }

    public final <Y extends Target<TranscodeType>> Y ColorUtilsCompanion(Y y, RequestListener<TranscodeType> requestListener, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        Preconditions.IsEnabledMessage(y);
        if (!this.ColorUtils) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        Request requestIsEnabledMessage = IsEnabledMessage(new Object(), y, null, null, this.WakelockPlusApi, baseRequestOptions.FlutterError(), baseRequestOptions.ColorUtils(), baseRequestOptions.ColorUtilsCompanion(), baseRequestOptions, executor);
        Request requestColorUtilsCompanion = y.ColorUtilsCompanion();
        if (requestIsEnabledMessage.ColorUtilsCompanion(requestColorUtilsCompanion) && (baseRequestOptions.ArtificialStackFrames || !requestColorUtilsCompanion.WakelockPlusApi())) {
            if (!((Request) Preconditions.IsEnabledMessage(requestColorUtilsCompanion)).Messages_gKt()) {
                requestColorUtilsCompanion.FlutterError();
            }
            return y;
        }
        this.ToggleMessage.ColorUtils(y);
        y.IsEnabledMessageCompanion(requestIsEnabledMessage);
        RequestManager requestManager = this.ToggleMessage;
        synchronized (requestManager) {
            requestManager.Messages_gKt.IsEnabledMessageCompanion.add(y);
            RequestTracker requestTracker = requestManager.FlutterError;
            requestTracker.IsEnabledMessageCompanion.add(requestIsEnabledMessage);
            if (!requestTracker.ColorUtils) {
                requestIsEnabledMessage.FlutterError();
            } else {
                requestIsEnabledMessage.ColorUtils();
                requestTracker.IsEnabledMessage.add(requestIsEnabledMessage);
            }
        }
        return y;
    }

    public final ViewTarget<ImageView, TranscodeType> ColorUtils(ImageView imageView) {
        BaseRequestOptions baseRequestOptionsWakelockPlusApi;
        Util.ColorUtilsCompanion();
        Preconditions.IsEnabledMessage(imageView);
        if (!WakelockPlusApiCompanion() && ToggleMessage() && imageView.getScaleType() != null) {
            switch (AnonymousClass1.FlutterError[imageView.getScaleType().ordinal()]) {
                case 1:
                    baseRequestOptionsWakelockPlusApi = clone().WakelockPlusApi();
                    break;
                case 2:
                    baseRequestOptionsWakelockPlusApi = clone().Messages_gKt();
                    break;
                case 3:
                case 4:
                case 5:
                    baseRequestOptionsWakelockPlusApi = clone().ArtificialStackFrames();
                    break;
                case 6:
                    baseRequestOptionsWakelockPlusApi = clone().Messages_gKt();
                    break;
                default:
                    baseRequestOptionsWakelockPlusApi = this;
                    break;
            }
        } else {
            baseRequestOptionsWakelockPlusApi = this;
        }
        GlideContext glideContext = this.IEngagementSignalsCallbackStub;
        Class<TranscodeType> cls = this.ITrustedWebActivityCallback;
        ImageViewTargetFactory imageViewTargetFactory = glideContext.Messages_gKt;
        return (ViewTarget) ColorUtilsCompanion(ImageViewTargetFactory.ColorUtils(imageView, cls), null, baseRequestOptionsWakelockPlusApi, Executors.FlutterError());
    }

    /* JADX INFO: renamed from: com.bumptech.glide.RequestBuilder$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[Priority.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessage[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            FlutterError = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                FlutterError[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                FlutterError[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                FlutterError[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                FlutterError[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                FlutterError[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                FlutterError[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                FlutterError[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private Priority ColorUtilsCompanion(Priority priority) {
        int i = AnonymousClass1.IsEnabledMessage[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i == 3 || i == 4) {
            return Priority.IMMEDIATE;
        }
        StringBuilder sb = new StringBuilder("unknown priority: ");
        sb.append(FlutterError());
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Request IsEnabledMessage(Object obj, Target<TranscodeType> target, RequestListener<TranscodeType> requestListener, RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> transitionOptions, Priority priority, int i, int i2, BaseRequestOptions<?> baseRequestOptions, Executor executor) {
        ErrorRequestCoordinator errorRequestCoordinator;
        RequestCoordinator errorRequestCoordinator2;
        Request requestIsEnabledMessageCompanion;
        Priority priorityColorUtilsCompanion;
        if (this.ICustomTabsServiceStub != null) {
            errorRequestCoordinator2 = new ErrorRequestCoordinator(obj, requestCoordinator);
            errorRequestCoordinator = errorRequestCoordinator2;
        } else {
            errorRequestCoordinator = 0;
            errorRequestCoordinator2 = requestCoordinator;
        }
        RequestBuilder<TranscodeType> requestBuilder = this.IEngagementSignalsCallback_Parcel;
        if (requestBuilder != null) {
            if (this.IPostMessageService) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            TransitionOptions<?, ? super TranscodeType> transitionOptions2 = requestBuilder.IsEnabledMessageCompanion ? transitionOptions : requestBuilder.WakelockPlusApi;
            if (requestBuilder.IsEnabledMessageCompanion()) {
                priorityColorUtilsCompanion = this.IEngagementSignalsCallback_Parcel.FlutterError();
            } else {
                priorityColorUtilsCompanion = ColorUtilsCompanion(priority);
            }
            Priority priority2 = priorityColorUtilsCompanion;
            int iColorUtils = this.IEngagementSignalsCallback_Parcel.ColorUtils();
            int iColorUtilsCompanion = this.IEngagementSignalsCallback_Parcel.ColorUtilsCompanion();
            if (Util.IsEnabledMessageCompanion(i, i2) && !this.IEngagementSignalsCallback_Parcel.ToggleMessageCompanion()) {
                iColorUtils = baseRequestOptions.ColorUtils();
                iColorUtilsCompanion = baseRequestOptions.ColorUtilsCompanion();
            }
            ThumbnailRequestCoordinator thumbnailRequestCoordinator = new ThumbnailRequestCoordinator(obj, errorRequestCoordinator2);
            ThumbnailRequestCoordinator thumbnailRequestCoordinator2 = thumbnailRequestCoordinator;
            Request requestIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(obj, target, requestListener, baseRequestOptions, thumbnailRequestCoordinator, transitionOptions, priority, i, i2, executor);
            this.IPostMessageService = true;
            RequestBuilder<TranscodeType> requestBuilder2 = this.IEngagementSignalsCallback_Parcel;
            Request requestIsEnabledMessage = requestBuilder2.IsEnabledMessage(obj, target, requestListener, thumbnailRequestCoordinator2, transitionOptions2, priority2, iColorUtils, iColorUtilsCompanion, requestBuilder2, executor);
            this.IPostMessageService = false;
            thumbnailRequestCoordinator2.ColorUtils = requestIsEnabledMessageCompanion2;
            thumbnailRequestCoordinator2.IsEnabledMessageCompanion = requestIsEnabledMessage;
            requestIsEnabledMessageCompanion = thumbnailRequestCoordinator2;
        } else if (this.IEngagementSignalsCallbackStubProxy != null) {
            ThumbnailRequestCoordinator thumbnailRequestCoordinator3 = new ThumbnailRequestCoordinator(obj, errorRequestCoordinator2);
            Request requestIsEnabledMessageCompanion3 = IsEnabledMessageCompanion(obj, target, requestListener, baseRequestOptions, thumbnailRequestCoordinator3, transitionOptions, priority, i, i2, executor);
            Request requestIsEnabledMessageCompanion4 = IsEnabledMessageCompanion(obj, target, requestListener, baseRequestOptions.clone().IsEnabledMessageCompanion(this.IEngagementSignalsCallbackStubProxy.floatValue()), thumbnailRequestCoordinator3, transitionOptions, ColorUtilsCompanion(priority), i, i2, executor);
            thumbnailRequestCoordinator3.ColorUtils = requestIsEnabledMessageCompanion3;
            thumbnailRequestCoordinator3.IsEnabledMessageCompanion = requestIsEnabledMessageCompanion4;
            requestIsEnabledMessageCompanion = thumbnailRequestCoordinator3;
        } else {
            requestIsEnabledMessageCompanion = IsEnabledMessageCompanion(obj, target, requestListener, baseRequestOptions, errorRequestCoordinator2, transitionOptions, priority, i, i2, executor);
        }
        if (errorRequestCoordinator == 0) {
            return requestIsEnabledMessageCompanion;
        }
        int iColorUtils2 = this.ICustomTabsServiceStub.ColorUtils();
        int iColorUtilsCompanion2 = this.ICustomTabsServiceStub.ColorUtilsCompanion();
        if (Util.IsEnabledMessageCompanion(i, i2) && !this.ICustomTabsServiceStub.ToggleMessageCompanion()) {
            iColorUtils2 = baseRequestOptions.ColorUtils();
            iColorUtilsCompanion2 = baseRequestOptions.ColorUtilsCompanion();
        }
        RequestBuilder<TranscodeType> requestBuilder3 = this.ICustomTabsServiceStub;
        Request requestIsEnabledMessage2 = requestBuilder3.IsEnabledMessage(obj, target, requestListener, errorRequestCoordinator, requestBuilder3.WakelockPlusApi, requestBuilder3.FlutterError(), iColorUtils2, iColorUtilsCompanion2, this.ICustomTabsServiceStub, executor);
        errorRequestCoordinator.IsEnabledMessage = requestIsEnabledMessageCompanion;
        errorRequestCoordinator.FlutterError = requestIsEnabledMessage2;
        return errorRequestCoordinator;
    }

    private Request IsEnabledMessageCompanion(Object obj, Target<TranscodeType> target, RequestListener<TranscodeType> requestListener, BaseRequestOptions<?> baseRequestOptions, RequestCoordinator requestCoordinator, TransitionOptions<?, ? super TranscodeType> transitionOptions, Priority priority, int i, int i2, Executor executor) {
        Context context = this.ICustomTabsServiceStubProxy;
        GlideContext glideContext = this.IEngagementSignalsCallbackStub;
        return SingleRequest.ColorUtils(context, glideContext, obj, this.ColorUtilsCompanion, this.ITrustedWebActivityCallback, baseRequestOptions, i, i2, priority, target, requestListener, this.IsEnabledMessage, requestCoordinator, glideContext.ColorUtils, transitionOptions.IsEnabledMessageCompanion, executor);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    public final /* synthetic */ BaseRequestOptions ColorUtils(BaseRequestOptions baseRequestOptions) {
        Preconditions.IsEnabledMessage(baseRequestOptions);
        return (RequestBuilder) super.ColorUtils((BaseRequestOptions<?>) baseRequestOptions);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final /* bridge */ /* synthetic */ BaseRequestOptions clone() {
        RequestBuilder requestBuilder = (RequestBuilder) super.clone();
        requestBuilder.WakelockPlusApi = requestBuilder.WakelockPlusApi.clone();
        return requestBuilder;
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        RequestBuilder requestBuilder = (RequestBuilder) super.clone();
        requestBuilder.WakelockPlusApi = requestBuilder.WakelockPlusApi.clone();
        return requestBuilder;
    }
}
