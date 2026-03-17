package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.core.view.ActionProvider;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes6.dex */
public class ShareActionProvider extends ActionProvider {
    String ColorUtils;
    private int ColorUtilsCompanion;
    final Context IsEnabledMessageCompanion;
    private final ShareMenuItemOnMenuItemClickListener ToggleMessageCompanion;

    public interface OnShareTargetSelectedListener {
    }

    class ShareActivityChooserModelPolicy implements ActivityChooserModel.OnChooseActivityListener {
    }

    @Override // androidx.core.view.ActionProvider
    public final boolean FlutterError() {
        return true;
    }

    public ShareActionProvider(Context context) {
        super(context);
        this.ColorUtilsCompanion = 4;
        this.ToggleMessageCompanion = new ShareMenuItemOnMenuItemClickListener();
        this.ColorUtils = "share_history.xml";
        this.IsEnabledMessageCompanion = context;
    }

    @Override // androidx.core.view.ActionProvider
    public final View IsEnabledMessageCompanion() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.IsEnabledMessageCompanion);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(ActivityChooserModel.IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils));
        }
        TypedValue typedValue = new TypedValue();
        this.IsEnabledMessageCompanion.getTheme().resolveAttribute(R.attr.WakelockPlusApiCompanioncodec2, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(AppCompatResources.ColorUtilsCompanion(this.IsEnabledMessageCompanion, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(R.string._BOUNDARY);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(R.string._CREATION);
        return activityChooserView;
    }

    @Override // androidx.core.view.ActionProvider
    public final void IsEnabledMessageCompanion(SubMenu subMenu) {
        subMenu.clear();
        ActivityChooserModel activityChooserModelIsEnabledMessage = ActivityChooserModel.IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils);
        PackageManager packageManager = this.IsEnabledMessageCompanion.getPackageManager();
        int iColorUtilsCompanion = activityChooserModelIsEnabledMessage.ColorUtilsCompanion();
        int iMin = Math.min(iColorUtilsCompanion, this.ColorUtilsCompanion);
        for (int i = 0; i < iMin; i++) {
            ResolveInfo resolveInfoIsEnabledMessageCompanion = activityChooserModelIsEnabledMessage.IsEnabledMessageCompanion(i);
            subMenu.add(0, i, i, resolveInfoIsEnabledMessageCompanion.loadLabel(packageManager)).setIcon(resolveInfoIsEnabledMessageCompanion.loadIcon(packageManager)).setOnMenuItemClickListener(this.ToggleMessageCompanion);
        }
        if (iMin < iColorUtilsCompanion) {
            SubMenu subMenuAddSubMenu = subMenu.addSubMenu(0, iMin, iMin, this.IsEnabledMessageCompanion.getString(R.string.IsEnabledMessageCompanion));
            for (int i2 = 0; i2 < iColorUtilsCompanion; i2++) {
                ResolveInfo resolveInfoIsEnabledMessageCompanion2 = activityChooserModelIsEnabledMessage.IsEnabledMessageCompanion(i2);
                subMenuAddSubMenu.add(0, i2, i2, resolveInfoIsEnabledMessageCompanion2.loadLabel(packageManager)).setIcon(resolveInfoIsEnabledMessageCompanion2.loadIcon(packageManager)).setOnMenuItemClickListener(this.ToggleMessageCompanion);
            }
        }
    }

    class ShareMenuItemOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {
        ShareMenuItemOnMenuItemClickListener() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            Callback.onMenuItemClick_enter(menuItem);
            try {
                Intent intentColorUtils = ActivityChooserModel.IsEnabledMessage(ShareActionProvider.this.IsEnabledMessageCompanion, ShareActionProvider.this.ColorUtils).ColorUtils(menuItem.getItemId());
                if (intentColorUtils != null) {
                    String action = intentColorUtils.getAction();
                    if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                        ShareActionProvider.ColorUtils(intentColorUtils);
                    }
                    ShareActionProvider.this.IsEnabledMessageCompanion.startActivity(intentColorUtils);
                }
                return true;
            } finally {
                Callback.onMenuItemClick_exit();
            }
        }
    }

    static void ColorUtils(Intent intent) {
        intent.addFlags(134742016);
    }
}
