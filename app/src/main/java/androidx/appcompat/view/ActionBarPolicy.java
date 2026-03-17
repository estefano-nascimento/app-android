package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes2.dex */
public class ActionBarPolicy {
    public Context ColorUtilsCompanion;

    public static boolean IsEnabledMessage() {
        return true;
    }

    public static ActionBarPolicy FlutterError(Context context) {
        return new ActionBarPolicy(context);
    }

    private ActionBarPolicy(Context context) {
        this.ColorUtilsCompanion = context;
    }

    public final int ColorUtilsCompanion() {
        Configuration configuration = this.ColorUtilsCompanion.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i > 600) {
            return 5;
        }
        if (i > 960 && i2 > 720) {
            return 5;
        }
        if (i > 720 && i2 > 960) {
            return 5;
        }
        if (i >= 500) {
            return 4;
        }
        if (i > 640 && i2 > 480) {
            return 4;
        }
        if (i <= 480 || i2 <= 640) {
            return i >= 360 ? 3 : 2;
        }
        return 4;
    }

    public final int ColorUtils() {
        TypedArray typedArrayObtainStyledAttributes = this.ColorUtilsCompanion.obtainStyledAttributes(null, R.styleable.ColorUtils, R.attr.ColorUtils, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.ArtificialStackFrames, 0);
        Resources resources = this.ColorUtilsCompanion.getResources();
        if (!this.ColorUtilsCompanion.getResources().getBoolean(R.bool.ColorUtilsCompanion)) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(R.dimen.ColorUtils));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }
}
