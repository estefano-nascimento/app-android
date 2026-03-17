package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPropertyAnimatorCompatSet {
    ViewPropertyAnimatorListener ColorUtils;
    private Interpolator ColorUtilsCompanion;
    private boolean FlutterError;
    private long IsEnabledMessage = -1;
    private final ViewPropertyAnimatorListenerAdapter ToggleMessageCompanion = new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.view.ViewPropertyAnimatorCompatSet.1
        private boolean IsEnabledMessage = false;
        private int FlutterError = 0;

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void ColorUtils(View view) {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            if (ViewPropertyAnimatorCompatSet.this.ColorUtils != null) {
                ViewPropertyAnimatorCompatSet.this.ColorUtils.ColorUtils(null);
            }
        }

        void FlutterError() {
            this.FlutterError = 0;
            this.IsEnabledMessage = false;
            ViewPropertyAnimatorCompatSet.this.ColorUtils();
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public void ColorUtilsCompanion(View view) {
            int i = this.FlutterError + 1;
            this.FlutterError = i;
            if (i == ViewPropertyAnimatorCompatSet.this.IsEnabledMessageCompanion.size()) {
                if (ViewPropertyAnimatorCompatSet.this.ColorUtils != null) {
                    ViewPropertyAnimatorCompatSet.this.ColorUtils.ColorUtilsCompanion(null);
                }
                FlutterError();
            }
        }
    };
    final ArrayList<ViewPropertyAnimatorCompat> IsEnabledMessageCompanion = new ArrayList<>();

    public ViewPropertyAnimatorCompatSet ColorUtilsCompanion(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat) {
        if (!this.FlutterError) {
            this.IsEnabledMessageCompanion.add(viewPropertyAnimatorCompat);
        }
        return this;
    }

    public ViewPropertyAnimatorCompatSet FlutterError(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, ViewPropertyAnimatorCompat viewPropertyAnimatorCompat2) {
        this.IsEnabledMessageCompanion.add(viewPropertyAnimatorCompat);
        viewPropertyAnimatorCompat2.ColorUtilsCompanion(viewPropertyAnimatorCompat.ColorUtils());
        this.IsEnabledMessageCompanion.add(viewPropertyAnimatorCompat2);
        return this;
    }

    public void ColorUtilsCompanion() {
        if (this.FlutterError) {
            return;
        }
        for (ViewPropertyAnimatorCompat viewPropertyAnimatorCompat : this.IsEnabledMessageCompanion) {
            long j = this.IsEnabledMessage;
            if (j >= 0) {
                viewPropertyAnimatorCompat.ColorUtils(j);
            }
            Interpolator interpolator = this.ColorUtilsCompanion;
            if (interpolator != null) {
                viewPropertyAnimatorCompat.ColorUtilsCompanion(interpolator);
            }
            if (this.ColorUtils != null) {
                viewPropertyAnimatorCompat.IsEnabledMessageCompanion(this.ToggleMessageCompanion);
            }
            viewPropertyAnimatorCompat.FlutterError();
        }
        this.FlutterError = true;
    }

    public void IsEnabledMessageCompanion() {
        if (this.FlutterError) {
            Iterator<ViewPropertyAnimatorCompat> it = this.IsEnabledMessageCompanion.iterator();
            while (it.hasNext()) {
                it.next().ColorUtilsCompanion();
            }
            this.FlutterError = false;
        }
    }

    public ViewPropertyAnimatorCompatSet FlutterError(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (!this.FlutterError) {
            this.ColorUtils = viewPropertyAnimatorListener;
        }
        return this;
    }

    public ViewPropertyAnimatorCompatSet ColorUtilsCompanion(Interpolator interpolator) {
        if (!this.FlutterError) {
            this.ColorUtilsCompanion = interpolator;
        }
        return this;
    }

    public ViewPropertyAnimatorCompatSet IsEnabledMessage(long j) {
        if (!this.FlutterError) {
            this.IsEnabledMessage = j;
        }
        return this;
    }

    void ColorUtils() {
        this.FlutterError = false;
    }
}
