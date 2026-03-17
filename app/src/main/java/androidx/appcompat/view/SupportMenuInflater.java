package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.MenuItemCompat;
import com.dynatrace.android.callback.Callback;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class SupportMenuInflater extends MenuInflater {
    static final Class<?>[] ColorUtilsCompanion;
    static final Class<?>[] IsEnabledMessage;
    final Object[] ColorUtils;
    final Object[] FlutterError;
    Context IsEnabledMessageCompanion;
    private Object WakelockPlusApiCompanion;

    static {
        Class<?>[] clsArr = {Context.class};
        ColorUtilsCompanion = clsArr;
        IsEnabledMessage = clsArr;
    }

    public SupportMenuInflater(Context context) {
        super(context);
        this.IsEnabledMessageCompanion = context;
        Object[] objArr = {context};
        this.ColorUtils = objArr;
        this.FlutterError = objArr;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof SupportMenu)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.IsEnabledMessageCompanion.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof MenuBuilder) {
                    MenuBuilder menuBuilder = (MenuBuilder) menu;
                    if (menuBuilder.isDispatchingItemsChanged()) {
                        menuBuilder.stopDispatchingItemsChanged();
                        z = true;
                    }
                }
                ColorUtilsCompanion(layout, attributeSetAsAttributeSet, menu);
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } finally {
            if (z) {
                ((MenuBuilder) menu).startDispatchingItemsChanged();
            }
            if (layout != null) {
                layout.close();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(org.xmlpull.v1.XmlPullParser r17, android.util.AttributeSet r18, android.view.Menu r19) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.SupportMenuInflater.ColorUtilsCompanion(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.Menu):void");
    }

    private Object IsEnabledMessage(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? IsEnabledMessage(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    static class InflatedOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {
        private static final Class<?>[] ColorUtilsCompanion = {MenuItem.class};
        private Object ColorUtils;
        private Method FlutterError;

        public InflatedOnMenuItemClickListener(Object obj, String str) {
            this.ColorUtils = obj;
            Class<?> cls = obj.getClass();
            try {
                this.FlutterError = cls.getMethod(str, ColorUtilsCompanion);
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("Couldn't resolve menu item onClick handler ");
                sb.append(str);
                sb.append(" in class ");
                sb.append(cls.getName());
                InflateException inflateException = new InflateException(sb.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            Callback.onMenuItemClick_enter(menuItem);
            try {
                try {
                    if (this.FlutterError.getReturnType() == Boolean.TYPE) {
                        boolean zBooleanValue = ((Boolean) this.FlutterError.invoke(this.ColorUtils, menuItem)).booleanValue();
                        Callback.onMenuItemClick_exit();
                        return zBooleanValue;
                    }
                    this.FlutterError.invoke(this.ColorUtils, menuItem);
                    Callback.onMenuItemClick_exit();
                    return true;
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                Callback.onMenuItemClick_exit();
                throw th;
            }
        }
    }

    class MenuState {
        boolean ArtificialStackFrames;
        int CoroutineDebuggingKt;
        boolean ICustomTabsCallbackDefault;
        int ICustomTabsCallbackStub;
        char ICustomTabsCallback_Parcel;
        String ICustomTabsService;
        int ICustomTabsServiceDefault;
        int ICustomTabsServiceStub;
        CharSequence ICustomTabsServiceStubProxy;
        CharSequence ICustomTabsService_Parcel;
        boolean IEngagementSignalsCallback;
        CharSequence IEngagementSignalsCallbackDefault;
        Menu IPostMessageService;
        String Messages_gKt;
        String ToggleMessage;
        ActionProvider ToggleMessageCompanion;
        int WakelockPlusApi;
        char WakelockPlusApiCodec;
        int WakelockPlusApiCompanionExternalSyntheticLambda0;
        int WakelockPlusApiCompanionExternalSyntheticLambda1;
        int WakelockPlusApiCompanioncodec2;
        boolean _BOUNDARY;
        CharSequence _CREATION;
        ColorStateList ICustomTabsCallback = null;
        PorterDuff.Mode ICustomTabsCallbackStubProxy = null;
        int ColorUtilsCompanion = 0;
        int ColorUtils = 0;
        int IsEnabledMessage = 0;
        int FlutterError = 0;
        boolean WakelockPlusApiCompanion = true;
        boolean IsEnabledMessageCompanion = true;

        public MenuState(Menu menu) {
            this.IPostMessageService = menu;
        }

        static char ColorUtils(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        final void ColorUtilsCompanion(MenuItem menuItem) {
            boolean z = true;
            menuItem.setChecked(this.ICustomTabsCallbackDefault).setVisible(this.IEngagementSignalsCallback).setEnabled(this._BOUNDARY).setCheckable(this.WakelockPlusApiCompanionExternalSyntheticLambda0 > 0).setTitleCondensed(this.IEngagementSignalsCallbackDefault).setIcon(this.CoroutineDebuggingKt);
            int i = this.ICustomTabsServiceStub;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.ICustomTabsService != null) {
                if (SupportMenuInflater.this.IsEnabledMessageCompanion.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new InflatedOnMenuItemClickListener(SupportMenuInflater.this.ColorUtilsCompanion(), this.ICustomTabsService));
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 >= 2) {
                if (menuItem instanceof MenuItemImpl) {
                    MenuItemImpl menuItemImpl = (MenuItemImpl) menuItem;
                    menuItemImpl.FlutterError = (menuItemImpl.FlutterError & (-5)) | 4;
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).IsEnabledMessageCompanion();
                }
            }
            String str = this.ToggleMessage;
            if (str != null) {
                menuItem.setActionView((View) ColorUtils(str, SupportMenuInflater.ColorUtilsCompanion, SupportMenuInflater.this.ColorUtils));
            } else {
                z = false;
            }
            int i2 = this.WakelockPlusApi;
            if (i2 > 0 && !z) {
                menuItem.setActionView(i2);
            }
            ActionProvider actionProvider = this.ToggleMessageCompanion;
            if (actionProvider != null) {
                MenuItemCompat.IsEnabledMessage(menuItem, actionProvider);
            }
            MenuItemCompat.FlutterError(menuItem, this._CREATION);
            MenuItemCompat.IsEnabledMessageCompanion(menuItem, this.ICustomTabsService_Parcel);
            MenuItemCompat.ColorUtils(menuItem, this.WakelockPlusApiCodec, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            MenuItemCompat.FlutterError(menuItem, this.ICustomTabsCallback_Parcel, this.ICustomTabsCallbackStub);
            PorterDuff.Mode mode = this.ICustomTabsCallbackStubProxy;
            if (mode != null) {
                MenuItemCompat.ColorUtils(menuItem, mode);
            }
            ColorStateList colorStateList = this.ICustomTabsCallback;
            if (colorStateList != null) {
                MenuItemCompat.ColorUtilsCompanion(menuItem, colorStateList);
            }
        }

        public final SubMenu IsEnabledMessage() {
            this.ArtificialStackFrames = true;
            SubMenu subMenuAddSubMenu = this.IPostMessageService.addSubMenu(this.ColorUtilsCompanion, this.ICustomTabsServiceDefault, this.WakelockPlusApiCompanioncodec2, this.ICustomTabsServiceStubProxy);
            ColorUtilsCompanion(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        final <T> T ColorUtils(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, SupportMenuInflater.this.IsEnabledMessageCompanion.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    final Object ColorUtilsCompanion() {
        if (this.WakelockPlusApiCompanion == null) {
            Object baseContext = this.IsEnabledMessageCompanion;
            if (!(baseContext instanceof Activity) && (baseContext instanceof ContextWrapper)) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                if (!(baseContext instanceof Activity) && (baseContext instanceof ContextWrapper)) {
                    baseContext = IsEnabledMessage(((ContextWrapper) baseContext).getBaseContext());
                }
            }
            this.WakelockPlusApiCompanion = baseContext;
        }
        return this.WakelockPlusApiCompanion;
    }
}
