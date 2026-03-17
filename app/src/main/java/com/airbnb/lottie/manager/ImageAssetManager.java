package com.airbnb.lottie.manager;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.fasterxml.jackson.core.JsonPointer;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ImageAssetManager {
    private static final Object IsEnabledMessage = new Object();
    private String ColorUtils;
    public ImageAssetDelegate ColorUtilsCompanion;
    public final Context FlutterError;
    private final Map<String, LottieImageAsset> IsEnabledMessageCompanion;

    public ImageAssetManager(Drawable.Callback callback, String str, ImageAssetDelegate imageAssetDelegate, Map<String, LottieImageAsset> map) {
        this.ColorUtils = str;
        if (!TextUtils.isEmpty(str)) {
            if (this.ColorUtils.charAt(r4.length() - 1) != '/') {
                StringBuilder sb = new StringBuilder();
                sb.append(this.ColorUtils);
                sb.append(JsonPointer.SEPARATOR);
                this.ColorUtils = sb.toString();
            }
        }
        if (!(callback instanceof View)) {
            Logger.IsEnabledMessageCompanion("LottieDrawable must be inside of a view for images to work.");
            this.IsEnabledMessageCompanion = new HashMap();
            this.FlutterError = null;
        } else {
            this.FlutterError = ((View) callback).getContext();
            this.IsEnabledMessageCompanion = map;
            this.ColorUtilsCompanion = imageAssetDelegate;
        }
    }

    public final Bitmap FlutterError(String str) {
        LottieImageAsset lottieImageAsset = this.IsEnabledMessageCompanion.get(str);
        if (lottieImageAsset == null) {
            return null;
        }
        Bitmap bitmap = lottieImageAsset.ColorUtils;
        if (bitmap != null) {
            return bitmap;
        }
        ImageAssetDelegate imageAssetDelegate = this.ColorUtilsCompanion;
        if (imageAssetDelegate != null) {
            Bitmap bitmapIsEnabledMessage = imageAssetDelegate.IsEnabledMessage();
            if (bitmapIsEnabledMessage != null) {
                ColorUtils(str, bitmapIsEnabledMessage);
            }
            return bitmapIsEnabledMessage;
        }
        String str2 = lottieImageAsset.ColorUtilsCompanion;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (str2.startsWith("data:") && str2.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(str2.substring(str2.indexOf(44) + 1), 0);
                return ColorUtils(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e) {
                Logger.FlutterError("data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.ColorUtils)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            AssetManager assets = this.FlutterError.getAssets();
            StringBuilder sb = new StringBuilder();
            sb.append(this.ColorUtils);
            sb.append(str2);
            return ColorUtils(str, Utils.IsEnabledMessage(BitmapFactory.decodeStream(assets.open(sb.toString()), null, options), lottieImageAsset.FlutterError, lottieImageAsset.IsEnabledMessage));
        } catch (IOException e2) {
            Logger.FlutterError("Unable to open asset.", e2);
            return null;
        }
    }

    private Bitmap ColorUtils(String str, Bitmap bitmap) {
        synchronized (IsEnabledMessage) {
            this.IsEnabledMessageCompanion.get(str).ColorUtils = bitmap;
        }
        return bitmap;
    }
}
