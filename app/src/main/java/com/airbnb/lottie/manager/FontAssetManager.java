package com.airbnb.lottie.manager;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.FontAssetDelegate;
import com.airbnb.lottie.model.MutablePair;
import com.airbnb.lottie.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FontAssetManager {
    public FontAssetDelegate ColorUtils;
    public final AssetManager FlutterError;
    public final MutablePair<String> ToggleMessageCompanion = new MutablePair<>();
    public final Map<MutablePair<String>, Typeface> ColorUtilsCompanion = new HashMap();
    public final Map<String, Typeface> IsEnabledMessage = new HashMap();
    public String IsEnabledMessageCompanion = ".ttf";

    public FontAssetManager(Drawable.Callback callback, FontAssetDelegate fontAssetDelegate) {
        this.ColorUtils = fontAssetDelegate;
        if (!(callback instanceof View)) {
            Logger.IsEnabledMessageCompanion("LottieDrawable must be inside of a view for images to work.");
            this.FlutterError = null;
        } else {
            this.FlutterError = ((View) callback).getContext().getAssets();
        }
    }

    public static Typeface FlutterError(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
