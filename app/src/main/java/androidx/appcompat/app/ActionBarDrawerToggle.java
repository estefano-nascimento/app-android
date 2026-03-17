package androidx.appcompat.app;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes6.dex */
public class ActionBarDrawerToggle implements DrawerLayout.DrawerListener {
    boolean ColorUtils;
    final DrawerLayout ColorUtilsCompanion;
    private final int FlutterError;
    View.OnClickListener IsEnabledMessage;
    private final Delegate IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private DrawerArrowDrawable ToggleMessage;
    private final int WakelockPlusApi;

    public interface Delegate {
        void IsEnabledMessage(int i);

        void IsEnabledMessageCompanion(Drawable drawable, int i);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface DelegateProvider {
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.ActionBarDrawerToggle$1 */
    class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ ActionBarDrawerToggle IsEnabledMessage;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                if (!this.IsEnabledMessage.ColorUtils) {
                    if (this.IsEnabledMessage.IsEnabledMessage != null) {
                        this.IsEnabledMessage.IsEnabledMessage.onClick(view);
                    }
                } else {
                    ActionBarDrawerToggle actionBarDrawerToggle = this.IsEnabledMessage;
                    int iIsEnabledMessage = actionBarDrawerToggle.ColorUtilsCompanion.IsEnabledMessage(8388611);
                    View viewFlutterError = actionBarDrawerToggle.ColorUtilsCompanion.FlutterError(8388611);
                    if (viewFlutterError != null && DrawerLayout.ToggleMessage(viewFlutterError) && iIsEnabledMessage != 2) {
                        actionBarDrawerToggle.ColorUtilsCompanion.IsEnabledMessageCompanion(8388611);
                    } else if (iIsEnabledMessage != 1) {
                        actionBarDrawerToggle.ColorUtilsCompanion.ColorUtils(8388611);
                    }
                }
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public final void IsEnabledMessage(float f) {
        if (this.Messages_gKt) {
            ColorUtilsCompanion(Math.min(1.0f, Math.max(0.0f, f)));
        } else {
            ColorUtilsCompanion(0.0f);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public final void ColorUtils(View view) {
        ColorUtilsCompanion(1.0f);
        if (this.ColorUtils) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.FlutterError);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public final void ColorUtilsCompanion(View view) {
        ColorUtilsCompanion(0.0f);
        if (this.ColorUtils) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.WakelockPlusApi);
        }
    }

    private void ColorUtilsCompanion(float f) {
        if (f == 1.0f) {
            DrawerArrowDrawable drawerArrowDrawable = this.ToggleMessage;
            if (!drawerArrowDrawable.FlutterError) {
                drawerArrowDrawable.FlutterError = true;
                drawerArrowDrawable.invalidateSelf();
            }
        } else if (f == 0.0f) {
            DrawerArrowDrawable drawerArrowDrawable2 = this.ToggleMessage;
            if (drawerArrowDrawable2.FlutterError) {
                drawerArrowDrawable2.FlutterError = false;
                drawerArrowDrawable2.invalidateSelf();
            }
        }
        this.ToggleMessage.setProgress(f);
    }

    static class FrameworkActionBarDelegate implements Delegate {
        private final Activity IsEnabledMessageCompanion;

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        public void IsEnabledMessageCompanion(Drawable drawable, int i) {
            android.app.ActionBar actionBar = this.IsEnabledMessageCompanion.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeAsUpIndicator(drawable);
                actionBar.setHomeActionContentDescription(i);
            }
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        public void IsEnabledMessage(int i) {
            android.app.ActionBar actionBar = this.IsEnabledMessageCompanion.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeActionContentDescription(i);
            }
        }
    }

    static class ToolbarCompatDelegate implements Delegate {
        final CharSequence ColorUtilsCompanion;
        final Toolbar IsEnabledMessage;

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        public void IsEnabledMessageCompanion(Drawable drawable, int i) {
            this.IsEnabledMessage.setNavigationIcon(drawable);
            IsEnabledMessage(i);
        }

        @Override // androidx.appcompat.app.ActionBarDrawerToggle.Delegate
        public void IsEnabledMessage(int i) {
            if (i == 0) {
                this.IsEnabledMessage.setNavigationContentDescription(this.ColorUtilsCompanion);
            } else {
                this.IsEnabledMessage.setNavigationContentDescription(i);
            }
        }
    }
}
