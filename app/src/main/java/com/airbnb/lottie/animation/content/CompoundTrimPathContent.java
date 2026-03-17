package com.airbnb.lottie.animation.content;

import android.graphics.Path;
import com.airbnb.lottie.utils.Utils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CompoundTrimPathContent {
    List<TrimPathContent> ColorUtilsCompanion = new ArrayList();

    public final void IsEnabledMessage(Path path) {
        for (int size = this.ColorUtilsCompanion.size() - 1; size >= 0; size--) {
            Utils.FlutterError(path, this.ColorUtilsCompanion.get(size));
        }
    }
}
