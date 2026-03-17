package com.android.volley.toolbox;

import android.graphics.Bitmap;
import android.os.Handler;
import android.widget.ImageView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class ImageLoader {
    private int ColorUtils;
    final HashMap<String, BatchedImageRequest> ColorUtilsCompanion;
    final ImageCache FlutterError;
    final HashMap<String, BatchedImageRequest> IsEnabledMessage;
    final RequestQueue IsEnabledMessageCompanion;
    private Runnable Messages_gKt;
    private final Handler ToggleMessage;

    public interface ImageCache {
        Bitmap ColorUtilsCompanion();
    }

    public interface ImageListener extends Response.ErrorListener {
        void ColorUtilsCompanion(ImageContainer imageContainer, boolean z);
    }

    static /* synthetic */ Runnable FlutterError(ImageLoader imageLoader) {
        imageLoader.Messages_gKt = null;
        return null;
    }

    /* JADX INFO: renamed from: com.android.volley.toolbox.ImageLoader$1, reason: invalid class name */
    class AnonymousClass1 implements ImageListener {
        final /* synthetic */ ImageView ColorUtilsCompanion;
        final /* synthetic */ int FlutterError;
        final /* synthetic */ int IsEnabledMessage;

        @Override // com.android.volley.Response.ErrorListener
        public void onErrorResponse(VolleyError volleyError) {
            int i = this.FlutterError;
            if (i != 0) {
                this.ColorUtilsCompanion.setImageResource(i);
            }
        }

        @Override // com.android.volley.toolbox.ImageLoader.ImageListener
        public final void ColorUtilsCompanion(ImageContainer imageContainer, boolean z) {
            if (imageContainer.ColorUtilsCompanion != null) {
                this.ColorUtilsCompanion.setImageBitmap(imageContainer.ColorUtilsCompanion);
                return;
            }
            int i = this.IsEnabledMessage;
            if (i != 0) {
                this.ColorUtilsCompanion.setImageResource(i);
            }
        }
    }

    public class ImageContainer {
        Bitmap ColorUtilsCompanion;
        private final String FlutterError;
        final String IsEnabledMessage;
        private final ImageListener IsEnabledMessageCompanion;

        public ImageContainer(Bitmap bitmap, String str, String str2, ImageListener imageListener) {
            this.ColorUtilsCompanion = bitmap;
            this.IsEnabledMessage = str;
            this.FlutterError = str2;
            this.IsEnabledMessageCompanion = imageListener;
        }

        public final void FlutterError() {
            Threads.FlutterError();
            if (this.IsEnabledMessageCompanion == null) {
                return;
            }
            BatchedImageRequest batchedImageRequest = (BatchedImageRequest) ImageLoader.this.ColorUtilsCompanion.get(this.FlutterError);
            if (batchedImageRequest == null) {
                BatchedImageRequest batchedImageRequest2 = (BatchedImageRequest) ImageLoader.this.IsEnabledMessage.get(this.FlutterError);
                if (batchedImageRequest2 != null) {
                    batchedImageRequest2.IsEnabledMessageCompanion(this);
                    if (batchedImageRequest2.ColorUtilsCompanion.size() == 0) {
                        ImageLoader.this.IsEnabledMessage.remove(this.FlutterError);
                        return;
                    }
                    return;
                }
                return;
            }
            if (batchedImageRequest.IsEnabledMessageCompanion(this)) {
                ImageLoader.this.ColorUtilsCompanion.remove(this.FlutterError);
            }
        }
    }

    static class BatchedImageRequest {
        private final Request<?> ColorUtils;
        final List<ImageContainer> ColorUtilsCompanion;
        private Bitmap FlutterError;
        VolleyError IsEnabledMessage;

        public BatchedImageRequest(Request<?> request, ImageContainer imageContainer) {
            ArrayList arrayList = new ArrayList();
            this.ColorUtilsCompanion = arrayList;
            this.ColorUtils = request;
            arrayList.add(imageContainer);
        }

        public final boolean IsEnabledMessageCompanion(ImageContainer imageContainer) {
            this.ColorUtilsCompanion.remove(imageContainer);
            if (this.ColorUtilsCompanion.size() != 0) {
                return false;
            }
            this.ColorUtils.cancel();
            return true;
        }
    }

    final void FlutterError(String str, BatchedImageRequest batchedImageRequest) {
        this.IsEnabledMessage.put(str, batchedImageRequest);
        if (this.Messages_gKt == null) {
            Runnable runnable = new Runnable() { // from class: com.android.volley.toolbox.ImageLoader.4
                @Override // java.lang.Runnable
                public void run() {
                    for (BatchedImageRequest batchedImageRequest2 : ImageLoader.this.IsEnabledMessage.values()) {
                        for (ImageContainer imageContainer : batchedImageRequest2.ColorUtilsCompanion) {
                            if (imageContainer.IsEnabledMessageCompanion != null) {
                                if (batchedImageRequest2.IsEnabledMessage == null) {
                                    imageContainer.ColorUtilsCompanion = batchedImageRequest2.FlutterError;
                                    imageContainer.IsEnabledMessageCompanion.ColorUtilsCompanion(imageContainer, false);
                                } else {
                                    imageContainer.IsEnabledMessageCompanion.onErrorResponse(batchedImageRequest2.IsEnabledMessage);
                                }
                            }
                        }
                    }
                    ImageLoader.this.IsEnabledMessage.clear();
                    ImageLoader.FlutterError(ImageLoader.this);
                }
            };
            this.Messages_gKt = runnable;
            this.ToggleMessage.postDelayed(runnable, this.ColorUtils);
        }
    }
}
