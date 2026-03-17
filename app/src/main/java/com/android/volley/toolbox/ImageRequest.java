package com.android.volley.toolbox;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyLog;

/* JADX INFO: loaded from: classes9.dex */
public class ImageRequest extends Request<Bitmap> {
    private static final Object IsEnabledMessageCompanion = new Object();
    private final Bitmap.Config ColorUtils;
    private Response.Listener<Bitmap> ColorUtilsCompanion;
    private final Object FlutterError;
    private final int IsEnabledMessage;
    private final int ToggleMessage;
    private final ImageView.ScaleType WakelockPlusApi;

    @Override // com.android.volley.Request
    public /* synthetic */ void deliverResponse(Bitmap bitmap) {
        Response.Listener<Bitmap> listener;
        Bitmap bitmap2 = bitmap;
        synchronized (this.FlutterError) {
            listener = this.ColorUtilsCompanion;
        }
        if (listener != null) {
            listener.onResponse(bitmap2);
        }
    }

    public ImageRequest(String str, Response.Listener<Bitmap> listener, int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, Response.ErrorListener errorListener) {
        super(0, str, errorListener);
        this.FlutterError = new Object();
        setRetryPolicy(new DefaultRetryPolicy(1000, 2, 2.0f));
        this.ColorUtilsCompanion = listener;
        this.ColorUtils = config;
        this.ToggleMessage = i;
        this.IsEnabledMessage = i2;
        this.WakelockPlusApi = scaleType;
    }

    @Override // com.android.volley.Request
    public Request.Priority getPriority() {
        return Request.Priority.LOW;
    }

    private static int ColorUtilsCompanion(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i == 0 ? i3 : i;
        }
        if (i == 0) {
            return (int) (((double) i3) * (((double) i2) / ((double) i4)));
        }
        if (i2 == 0) {
            return i;
        }
        double d = ((double) i4) / ((double) i3);
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d2 = i2;
            return ((double) i) * d < d2 ? (int) (d2 / d) : i;
        }
        double d3 = i2;
        return ((double) i) * d > d3 ? (int) (d3 / d) : i;
    }

    @Override // com.android.volley.Request
    public Response<Bitmap> parseNetworkResponse(NetworkResponse networkResponse) {
        Bitmap bitmapDecodeByteArray;
        Response<Bitmap> responseSuccess;
        synchronized (IsEnabledMessageCompanion) {
            try {
                byte[] bArr = networkResponse.data;
                BitmapFactory.Options options = new BitmapFactory.Options();
                if (this.ToggleMessage == 0 && this.IsEnabledMessage == 0) {
                    options.inPreferredConfig = this.ColorUtils;
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                } else {
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    int i = options.outWidth;
                    int i2 = options.outHeight;
                    int iColorUtilsCompanion = ColorUtilsCompanion(this.ToggleMessage, this.IsEnabledMessage, i, i2, this.WakelockPlusApi);
                    int iColorUtilsCompanion2 = ColorUtilsCompanion(this.IsEnabledMessage, this.ToggleMessage, i2, i, this.WakelockPlusApi);
                    options.inJustDecodeBounds = false;
                    float f = 1.0f;
                    while (true) {
                        float f2 = 2.0f * f;
                        if (f2 > Math.min(((double) i) / ((double) iColorUtilsCompanion), ((double) i2) / ((double) iColorUtilsCompanion2))) {
                            break;
                        }
                        f = f2;
                    }
                    options.inSampleSize = (int) f;
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iColorUtilsCompanion || bitmapDecodeByteArray.getHeight() > iColorUtilsCompanion2)) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iColorUtilsCompanion, iColorUtilsCompanion2, true);
                        bitmapDecodeByteArray.recycle();
                        bitmapDecodeByteArray = bitmapCreateScaledBitmap;
                    }
                }
                if (bitmapDecodeByteArray == null) {
                    responseSuccess = Response.error(new ParseError(networkResponse));
                } else {
                    responseSuccess = Response.success(bitmapDecodeByteArray, HttpHeaderParser.IsEnabledMessageCompanion(networkResponse));
                }
            } catch (OutOfMemoryError e) {
                VolleyLog.e("Caught OOM for %d byte image, url=%s", Integer.valueOf(networkResponse.data.length), getUrl());
                return Response.error(new ParseError(e));
            }
        }
        return responseSuccess;
    }

    @Override // com.android.volley.Request
    public void cancel() {
        super.cancel();
        synchronized (this.FlutterError) {
            this.ColorUtilsCompanion = null;
        }
    }
}
