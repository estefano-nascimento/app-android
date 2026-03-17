package com.android.volley.toolbox;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageLoader;
import com.android.volley.toolbox.ImageLoader.ImageContainer;

/* JADX INFO: loaded from: classes9.dex */
public class NetworkImageView extends ImageView {
    private Bitmap ColorUtils;
    private Drawable ColorUtilsCompanion;
    private Drawable FlutterError;
    private Bitmap IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private ImageLoader Messages_gKt;
    private int ToggleMessage;
    private ImageLoader.ImageContainer ToggleMessageCompanion;
    private String WakelockPlusApi;

    public NetworkImageView(Context context) {
        this(context, null);
    }

    public NetworkImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NetworkImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setImageUrl(String str, ImageLoader imageLoader) {
        Threads.FlutterError();
        this.WakelockPlusApi = str;
        this.Messages_gKt = imageLoader;
        IsEnabledMessage(false);
    }

    private void IsEnabledMessage(boolean z) {
        boolean z2;
        boolean z3;
        ImageLoader.ImageContainer imageContainer;
        ImageLoader.ImageContainer imageContainer2;
        int width = getWidth();
        int height = getHeight();
        ImageView.ScaleType scaleType = getScaleType();
        if (getLayoutParams() != null) {
            z2 = getLayoutParams().width == -2;
            z3 = getLayoutParams().height == -2;
        } else {
            z2 = false;
            z3 = false;
        }
        boolean z4 = z2 && z3;
        if (width == 0 && height == 0 && !z4) {
            return;
        }
        if (TextUtils.isEmpty(this.WakelockPlusApi)) {
            ImageLoader.ImageContainer imageContainer3 = this.ToggleMessageCompanion;
            if (imageContainer3 != null) {
                imageContainer3.FlutterError();
                this.ToggleMessageCompanion = null;
            }
            IsEnabledMessage();
            return;
        }
        ImageLoader.ImageContainer imageContainer4 = this.ToggleMessageCompanion;
        if (imageContainer4 != null && imageContainer4.IsEnabledMessage != null) {
            if (this.ToggleMessageCompanion.IsEnabledMessage.equals(this.WakelockPlusApi)) {
                return;
            }
            this.ToggleMessageCompanion.FlutterError();
            IsEnabledMessage();
        }
        if (z2) {
            width = 0;
        }
        int i = z3 ? 0 : height;
        ImageLoader imageLoader = this.Messages_gKt;
        String str = this.WakelockPlusApi;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(z);
        Threads.FlutterError();
        StringBuilder sb = new StringBuilder(str.length() + 12);
        sb.append("#W");
        sb.append(width);
        sb.append("#H");
        sb.append(i);
        sb.append("#S");
        sb.append(scaleType.ordinal());
        sb.append(str);
        String string = sb.toString();
        Bitmap bitmapColorUtilsCompanion = imageLoader.FlutterError.ColorUtilsCompanion();
        if (bitmapColorUtilsCompanion != null) {
            imageContainer2 = imageLoader.new ImageContainer(bitmapColorUtilsCompanion, str, null, null);
            anonymousClass1.ColorUtilsCompanion(imageContainer2, true);
        } else {
            ImageLoader.ImageContainer imageContainer5 = imageLoader.new ImageContainer(null, str, string, anonymousClass1);
            anonymousClass1.ColorUtilsCompanion(imageContainer5, true);
            ImageLoader.BatchedImageRequest batchedImageRequest = imageLoader.ColorUtilsCompanion.get(string);
            if (batchedImageRequest == null) {
                batchedImageRequest = imageLoader.IsEnabledMessage.get(string);
            }
            if (batchedImageRequest != null) {
                batchedImageRequest.ColorUtilsCompanion.add(imageContainer5);
                imageContainer = imageContainer5;
            } else {
                imageContainer = imageContainer5;
                ImageRequest imageRequest = new ImageRequest(str, new Response.Listener<Bitmap>() { // from class: com.android.volley.toolbox.ImageLoader.2
                    final /* synthetic */ String IsEnabledMessageCompanion;

                    AnonymousClass2(String string2) {
                        str = string2;
                    }

                    @Override // com.android.volley.Response.Listener
                    public /* synthetic */ void onResponse(Bitmap bitmap) {
                        Bitmap bitmap2 = bitmap;
                        ImageLoader imageLoader2 = ImageLoader.this;
                        String str2 = str;
                        ImageCache imageCache = imageLoader2.FlutterError;
                        BatchedImageRequest batchedImageRequestRemove = imageLoader2.ColorUtilsCompanion.remove(str2);
                        if (batchedImageRequestRemove != null) {
                            batchedImageRequestRemove.FlutterError = bitmap2;
                            imageLoader2.FlutterError(str2, batchedImageRequestRemove);
                        }
                    }
                }, width, i, scaleType, Bitmap.Config.RGB_565, new Response.ErrorListener() { // from class: com.android.volley.toolbox.ImageLoader.3
                    final /* synthetic */ String FlutterError;

                    AnonymousClass3(String string2) {
                        str = string2;
                    }

                    @Override // com.android.volley.Response.ErrorListener
                    public void onErrorResponse(VolleyError volleyError) {
                        ImageLoader imageLoader2 = ImageLoader.this;
                        String str2 = str;
                        BatchedImageRequest batchedImageRequestRemove = imageLoader2.ColorUtilsCompanion.remove(str2);
                        if (batchedImageRequestRemove != null) {
                            batchedImageRequestRemove.IsEnabledMessage = volleyError;
                            imageLoader2.FlutterError(str2, batchedImageRequestRemove);
                        }
                    }
                });
                imageLoader.IsEnabledMessageCompanion.add(imageRequest);
                imageLoader.ColorUtilsCompanion.put(string2, new ImageLoader.BatchedImageRequest(imageRequest, imageContainer));
            }
            imageContainer2 = imageContainer;
        }
        this.ToggleMessageCompanion = imageContainer2;
    }

    /* JADX INFO: renamed from: com.android.volley.toolbox.NetworkImageView$1, reason: invalid class name */
    class AnonymousClass1 implements ImageLoader.ImageListener {
        final /* synthetic */ boolean IsEnabledMessage;

        AnonymousClass1(boolean z) {
            this.IsEnabledMessage = z;
        }

        @Override // com.android.volley.Response.ErrorListener
        public void onErrorResponse(VolleyError volleyError) {
            if (NetworkImageView.this.ToggleMessage != 0) {
                NetworkImageView networkImageView = NetworkImageView.this;
                networkImageView.setImageResource(networkImageView.ToggleMessage);
            } else if (NetworkImageView.this.ColorUtilsCompanion != null) {
                NetworkImageView networkImageView2 = NetworkImageView.this;
                networkImageView2.setImageDrawable(networkImageView2.ColorUtilsCompanion);
            } else if (NetworkImageView.this.IsEnabledMessage != null) {
                NetworkImageView networkImageView3 = NetworkImageView.this;
                networkImageView3.setImageBitmap(networkImageView3.IsEnabledMessage);
            }
        }

        @Override // com.android.volley.toolbox.ImageLoader.ImageListener
        public final void ColorUtilsCompanion(final ImageLoader.ImageContainer imageContainer, boolean z) {
            if (z && this.IsEnabledMessage) {
                NetworkImageView.this.post(new Runnable() { // from class: com.android.volley.toolbox.NetworkImageView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1.this.ColorUtilsCompanion(imageContainer, false);
                    }
                });
                return;
            }
            if (imageContainer.ColorUtilsCompanion == null) {
                if (NetworkImageView.this.IsEnabledMessageCompanion != 0) {
                    NetworkImageView networkImageView = NetworkImageView.this;
                    networkImageView.setImageResource(networkImageView.IsEnabledMessageCompanion);
                    return;
                } else if (NetworkImageView.this.FlutterError != null) {
                    NetworkImageView networkImageView2 = NetworkImageView.this;
                    networkImageView2.setImageDrawable(networkImageView2.FlutterError);
                    return;
                } else {
                    if (NetworkImageView.this.ColorUtils != null) {
                        NetworkImageView networkImageView3 = NetworkImageView.this;
                        networkImageView3.setImageBitmap(networkImageView3.ColorUtils);
                        return;
                    }
                    return;
                }
            }
            NetworkImageView.this.setImageBitmap(imageContainer.ColorUtilsCompanion);
        }
    }

    private void IsEnabledMessage() {
        int i = this.IsEnabledMessageCompanion;
        if (i != 0) {
            setImageResource(i);
            return;
        }
        Drawable drawable = this.FlutterError;
        if (drawable != null) {
            setImageDrawable(drawable);
            return;
        }
        Bitmap bitmap = this.ColorUtils;
        if (bitmap != null) {
            setImageBitmap(bitmap);
        } else {
            setImageBitmap(null);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        IsEnabledMessage(true);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        ImageLoader.ImageContainer imageContainer = this.ToggleMessageCompanion;
        if (imageContainer != null) {
            imageContainer.FlutterError();
            setImageBitmap(null);
            this.ToggleMessageCompanion = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public void setErrorImageResId(int i) {
        this.IsEnabledMessage = null;
        this.ColorUtilsCompanion = null;
        this.ToggleMessage = i;
    }

    public void setErrorImageDrawable(Drawable drawable) {
        this.ToggleMessage = 0;
        this.IsEnabledMessage = null;
        this.ColorUtilsCompanion = drawable;
    }

    public void setErrorImageBitmap(Bitmap bitmap) {
        this.ToggleMessage = 0;
        this.ColorUtilsCompanion = null;
        this.IsEnabledMessage = bitmap;
    }

    public void setDefaultImageResId(int i) {
        this.ColorUtils = null;
        this.FlutterError = null;
        this.IsEnabledMessageCompanion = i;
    }

    public void setDefaultImageDrawable(Drawable drawable) {
        this.IsEnabledMessageCompanion = 0;
        this.ColorUtils = null;
        this.FlutterError = drawable;
    }

    public void setDefaultImageBitmap(Bitmap bitmap) {
        this.IsEnabledMessageCompanion = 0;
        this.FlutterError = null;
        this.ColorUtils = bitmap;
    }
}
