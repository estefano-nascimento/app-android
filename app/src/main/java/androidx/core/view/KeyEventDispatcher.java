package androidx.core.view;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class KeyEventDispatcher {
    private static boolean ColorUtils = false;
    private static Field ColorUtilsCompanion = null;
    private static Method FlutterError = null;
    private static boolean IsEnabledMessage = false;

    public interface Component {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    private KeyEventDispatcher() {
    }

    public static boolean ColorUtils(View view, KeyEvent keyEvent) {
        return ViewCompat.FlutterError(view, keyEvent);
    }

    public static boolean IsEnabledMessage(Component component, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (component == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return component.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            Activity activity = (Activity) callback;
            activity.onUserInteraction();
            Window window = activity.getWindow();
            if (window.hasFeature(8)) {
                ActionBar actionBar = activity.getActionBar();
                if (keyEvent.getKeyCode() == 82 && actionBar != null && ColorUtilsCompanion(actionBar, keyEvent)) {
                    return true;
                }
            }
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (ViewCompat.IsEnabledMessageCompanion(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
        }
        if (!(callback instanceof Dialog)) {
            return (view != null && ViewCompat.IsEnabledMessageCompanion(view, keyEvent)) || component.superDispatchKeyEvent(keyEvent);
        }
        Dialog dialog = (Dialog) callback;
        DialogInterface.OnKeyListener onKeyListenerFlutterError = FlutterError(dialog);
        if (onKeyListenerFlutterError != null && onKeyListenerFlutterError.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window2 = dialog.getWindow();
        if (window2.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window2.getDecorView();
        if (ViewCompat.IsEnabledMessageCompanion(decorView2, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
    }

    private static boolean ColorUtilsCompanion(ActionBar actionBar, KeyEvent keyEvent) {
        if (!ColorUtils) {
            try {
                FlutterError = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            ColorUtils = true;
        }
        Method method = FlutterError;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(actionBar, keyEvent);
                if (objInvoke == null) {
                    return false;
                }
                return ((Boolean) objInvoke).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    private static DialogInterface.OnKeyListener FlutterError(Dialog dialog) {
        if (!IsEnabledMessage) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                ColorUtilsCompanion = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            IsEnabledMessage = true;
        }
        Field field = ColorUtilsCompanion;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }
}
