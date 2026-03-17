package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import com.squareup.picasso.Picasso;
import java.io.IOException;
import okio.Source;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RequestHandler {
    boolean ColorUtils() {
        return false;
    }

    public abstract boolean ColorUtilsCompanion(Request request);

    boolean FlutterError(NetworkInfo networkInfo) {
        return false;
    }

    int IsEnabledMessage() {
        return 0;
    }

    public abstract Result IsEnabledMessageCompanion(Request request, int i) throws IOException;

    public static final class Result {
        final Bitmap ColorUtils;
        final Source ColorUtilsCompanion;
        final int IsEnabledMessage;
        final Picasso.LoadedFrom IsEnabledMessageCompanion;

        public Result(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
            this((Bitmap) Utils.ColorUtils(bitmap, "bitmap == null"), null, loadedFrom, 0);
        }

        public Result(Source source, Picasso.LoadedFrom loadedFrom) {
            this(null, (Source) Utils.ColorUtils(source, "source == null"), loadedFrom, 0);
        }

        Result(Bitmap bitmap, Source source, Picasso.LoadedFrom loadedFrom, int i) {
            if ((bitmap != null) == (source != null)) {
                throw new AssertionError();
            }
            this.ColorUtils = bitmap;
            this.ColorUtilsCompanion = source;
            this.IsEnabledMessageCompanion = (Picasso.LoadedFrom) Utils.ColorUtils(loadedFrom, "loadedFrom == null");
            this.IsEnabledMessage = i;
        }
    }

    static boolean ColorUtilsCompanion(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    static void IsEnabledMessage(int i, int i2, BitmapFactory.Options options, Request request) {
        ColorUtilsCompanion(i, i2, options.outWidth, options.outHeight, options, request);
    }

    static void ColorUtilsCompanion(int i, int i2, int i3, int i4, BitmapFactory.Options options, Request request) {
        int iMin;
        double dFloor;
        if (i4 > i2 || i3 > i) {
            if (i2 == 0) {
                dFloor = Math.floor(i3 / i);
            } else if (i == 0) {
                dFloor = Math.floor(i4 / i2);
            } else {
                int iFloor = (int) Math.floor(i4 / i2);
                int iFloor2 = (int) Math.floor(i3 / i);
                if (request.IsEnabledMessage) {
                    iMin = Math.max(iFloor, iFloor2);
                } else {
                    iMin = Math.min(iFloor, iFloor2);
                }
            }
            iMin = (int) dFloor;
        } else {
            iMin = 1;
        }
        options.inSampleSize = iMin;
        options.inJustDecodeBounds = false;
    }

    static BitmapFactory.Options FlutterError(Request request) {
        boolean z = (request.ICustomTabsCallback == 0 && request._BOUNDARY == 0) ? false : true;
        boolean z2 = request.ColorUtils != null;
        if (!z && !z2 && !request.Messages_gKt) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = z;
        options.inInputShareable = request.Messages_gKt;
        options.inPurgeable = request.Messages_gKt;
        if (z2) {
            options.inPreferredConfig = request.ColorUtils;
        }
        return options;
    }
}
