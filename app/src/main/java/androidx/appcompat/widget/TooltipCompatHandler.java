package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewConfigurationCompat;

/* JADX INFO: loaded from: classes2.dex */
class TooltipCompatHandler implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    private static TooltipCompatHandler FlutterError;
    private static TooltipCompatHandler IsEnabledMessage;
    private final CharSequence ArtificialStackFrames;
    private int ColorUtils;
    private int ColorUtilsCompanion;
    private final View IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private boolean ToggleMessage;
    private TooltipPopup WakelockPlusApi;
    private final int WakelockPlusApiCompanion;
    private final Runnable WakelockPlusApiCompanioncodec2 = new Runnable() { // from class: androidx.appcompat.widget.TooltipCompatHandler$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.ColorUtils.FlutterError();
        }
    };
    private final Runnable ToggleMessageCompanion = new Runnable() { // from class: androidx.appcompat.widget.TooltipCompatHandler$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessage.ColorUtils();
        }
    };

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    /* synthetic */ void FlutterError() {
        IsEnabledMessage(false);
    }

    public static void FlutterError(View view, CharSequence charSequence) {
        TooltipCompatHandler tooltipCompatHandler = IsEnabledMessage;
        if (tooltipCompatHandler != null && tooltipCompatHandler.IsEnabledMessageCompanion == view) {
            ColorUtils(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            TooltipCompatHandler tooltipCompatHandler2 = FlutterError;
            if (tooltipCompatHandler2 != null && tooltipCompatHandler2.IsEnabledMessageCompanion == view) {
                tooltipCompatHandler2.ColorUtils();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new TooltipCompatHandler(view, charSequence);
    }

    private TooltipCompatHandler(View view, CharSequence charSequence) {
        this.IsEnabledMessageCompanion = view;
        this.ArtificialStackFrames = charSequence;
        this.WakelockPlusApiCompanion = ViewConfigurationCompat.FlutterError(ViewConfiguration.get(view.getContext()));
        IsEnabledMessageCompanion();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.ColorUtils = view.getWidth() / 2;
        this.ColorUtilsCompanion = view.getHeight() / 2;
        IsEnabledMessage(true);
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.WakelockPlusApi != null && this.Messages_gKt) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.IsEnabledMessageCompanion.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                IsEnabledMessageCompanion();
                ColorUtils();
            }
        } else if (this.IsEnabledMessageCompanion.isEnabled() && this.WakelockPlusApi == null && IsEnabledMessage(motionEvent)) {
            ColorUtils(this);
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ColorUtils();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void IsEnabledMessage(boolean r15) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.TooltipCompatHandler.IsEnabledMessage(boolean):void");
    }

    void ColorUtils() {
        if (FlutterError == this) {
            FlutterError = null;
            TooltipPopup tooltipPopup = this.WakelockPlusApi;
            if (tooltipPopup != null) {
                tooltipPopup.ColorUtilsCompanion();
                this.WakelockPlusApi = null;
                IsEnabledMessageCompanion();
                this.IsEnabledMessageCompanion.removeOnAttachStateChangeListener(this);
            }
        }
        if (IsEnabledMessage == this) {
            ColorUtils(null);
        }
        this.IsEnabledMessageCompanion.removeCallbacks(this.ToggleMessageCompanion);
    }

    private static void ColorUtils(TooltipCompatHandler tooltipCompatHandler) {
        TooltipCompatHandler tooltipCompatHandler2 = IsEnabledMessage;
        if (tooltipCompatHandler2 != null) {
            tooltipCompatHandler2.ColorUtilsCompanion();
        }
        IsEnabledMessage = tooltipCompatHandler;
        if (tooltipCompatHandler != null) {
            tooltipCompatHandler.IsEnabledMessage();
        }
    }

    private void IsEnabledMessage() {
        this.IsEnabledMessageCompanion.postDelayed(this.WakelockPlusApiCompanioncodec2, ViewConfiguration.getLongPressTimeout());
    }

    private void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion.removeCallbacks(this.WakelockPlusApiCompanioncodec2);
    }

    private boolean IsEnabledMessage(MotionEvent motionEvent) {
        int x2 = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (!this.ToggleMessage && Math.abs(x2 - this.ColorUtils) <= this.WakelockPlusApiCompanion && Math.abs(y - this.ColorUtilsCompanion) <= this.WakelockPlusApiCompanion) {
            return false;
        }
        this.ColorUtils = x2;
        this.ColorUtilsCompanion = y;
        this.ToggleMessage = false;
        return true;
    }

    private void IsEnabledMessageCompanion() {
        this.ToggleMessage = true;
    }
}
