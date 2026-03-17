package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes2.dex */
public class ContextThemeWrapper extends ContextWrapper {
    private static Configuration ColorUtilsCompanion;
    private Configuration ColorUtils;
    private LayoutInflater FlutterError;
    public int IsEnabledMessage;
    private Resources IsEnabledMessageCompanion;
    private Resources.Theme Messages_gKt;

    public ContextThemeWrapper() {
        super(null);
    }

    public ContextThemeWrapper(Context context, int i) {
        super(context);
        this.IsEnabledMessage = i;
    }

    public ContextThemeWrapper(Context context, Resources.Theme theme) {
        super(context);
        this.Messages_gKt = theme;
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void IsEnabledMessage(Configuration configuration) {
        if (this.IsEnabledMessageCompanion != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.ColorUtils != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.ColorUtils = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.IsEnabledMessageCompanion == null) {
            if (this.ColorUtils == null) {
                this.IsEnabledMessageCompanion = super.getResources();
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    Configuration configuration = this.ColorUtils;
                    if (configuration != null) {
                        if (ColorUtilsCompanion == null) {
                            Configuration configuration2 = new Configuration();
                            configuration2.fontScale = 0.0f;
                            ColorUtilsCompanion = configuration2;
                        }
                        if (!configuration.equals(ColorUtilsCompanion)) {
                        }
                    }
                    this.IsEnabledMessageCompanion = super.getResources();
                }
                this.IsEnabledMessageCompanion = createConfigurationContext(this.ColorUtils).getResources();
            }
        }
        return this.IsEnabledMessageCompanion;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.IsEnabledMessage != i) {
            this.IsEnabledMessage = i;
            IsEnabledMessage();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.Messages_gKt;
        if (theme != null) {
            return theme;
        }
        if (this.IsEnabledMessage == 0) {
            this.IsEnabledMessage = R.style.WakelockPlusApi;
        }
        IsEnabledMessage();
        return this.Messages_gKt;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.FlutterError == null) {
            this.FlutterError = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.FlutterError;
    }

    private void IsEnabledMessage() {
        if (this.Messages_gKt == null) {
            this.Messages_gKt = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.Messages_gKt.setTo(theme);
            }
        }
        this.Messages_gKt.applyStyle(this.IsEnabledMessage, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }
}
