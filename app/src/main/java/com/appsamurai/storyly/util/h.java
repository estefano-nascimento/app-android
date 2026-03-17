package com.appsamurai.storyly.util;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.accessibility.AccessibilityManager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static final Activity a(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "");
        return a(baseContext);
    }

    public static final boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("accessibility");
        Object obj = null;
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        if (enabledAccessibilityServiceList != null) {
            Iterator<T> it = enabledAccessibilityServiceList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                AccessibilityServiceInfo accessibilityServiceInfo = (AccessibilityServiceInfo) next;
                String settingsActivityName = accessibilityServiceInfo.getSettingsActivityName();
                if (settingsActivityName != null && settingsActivityName.length() != 0) {
                    String settingsActivityName2 = accessibilityServiceInfo.getSettingsActivityName();
                    Intrinsics.checkNotNullExpressionValue(settingsActivityName2, "");
                    if (StringsKt.contains$default((CharSequence) settingsActivityName2, (CharSequence) "TalkBackPreferencesActivity", false, 2, (Object) null)) {
                        obj = next;
                        break;
                    }
                }
            }
            obj = (AccessibilityServiceInfo) obj;
        }
        return obj != null;
    }

    public static final void a(Context context, String str, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        Object systemService = context.getSystemService("clipboard");
        if (systemService != null) {
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str, charSequence));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.content.ClipboardManager");
    }
}
