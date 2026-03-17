package com.xpinc.soma.alerts;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.xpinc.soma.alerts.SomaAlert;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lcom/xpinc/soma/alerts/AlertViewFactory;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "p1", "", "p2", "", "p3", "Lcom/xpinc/soma/alerts/SomaAlertView;", "IsEnabledMessage", "(Landroid/content/Context;Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;Ljava/lang/String;Z)Lcom/xpinc/soma/alerts/SomaAlertView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AlertViewFactory {
    public static final AlertViewFactory INSTANCE = new AlertViewFactory();

    private AlertViewFactory() {
    }

    public static SomaAlertView IsEnabledMessage(Context p0, SomaAlert.Mode.Type p1, String p2, boolean p3) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
        if (i2 == 1) {
            i = R.style.IsEnabledMessage;
            str = "info";
        } else if (i2 == 2) {
            i = R.style.ColorUtils;
            str = FirebaseAnalytics.Param.SUCCESS;
        } else if (i2 == 3) {
            i = R.style.FlutterError;
            str = Constants.IPC_BUNDLE_KEY_SEND_ERROR;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.style.ColorUtilsCompanion;
            str = "warning";
        }
        SomaAlertView somaAlertView = new SomaAlertView(p0, null, 0, i);
        somaAlertView.setMessage(p2);
        somaAlertView.setAnalyticsEnabled(p3);
        somaAlertView.setType(str);
        return somaAlertView;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SomaAlert.Mode.Type.values().length];
            try {
                iArr[SomaAlert.Mode.Type.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SomaAlert.Mode.Type.IsEnabledMessageCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SomaAlert.Mode.Type.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SomaAlert.Mode.Type.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
