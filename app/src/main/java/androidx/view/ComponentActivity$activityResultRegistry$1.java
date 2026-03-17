package androidx.view;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import androidx.view.result.ActivityResultRegistry;
import androidx.view.result.IntentSenderRequest;
import androidx.view.result.contract.ActivityResultContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001JI\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\b\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/activity/ComponentActivity$activityResultRegistry$1;", "Landroidx/activity/result/ActivityResultRegistry;", "I", "O", "", "p0", "Landroidx/activity/result/contract/ActivityResultContract;", "p1", "p2", "Landroidx/core/app/ActivityOptionsCompat;", "p3", "", "ColorUtils", "(ILandroidx/activity/result/contract/ActivityResultContract;Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComponentActivity$activityResultRegistry$1 extends ActivityResultRegistry {
    final /* synthetic */ ComponentActivity ColorUtilsCompanion;

    ComponentActivity$activityResultRegistry$1(ComponentActivity componentActivity) {
        this.ColorUtilsCompanion = componentActivity;
    }

    @Override // androidx.view.result.ActivityResultRegistry
    public final <I, O> void ColorUtils(final int p0, ActivityResultContract<I, O> p1, I p2, ActivityOptionsCompat p3) {
        Bundle bundleIsEnabledMessageCompanion;
        Intrinsics.checkNotNullParameter(p1, "");
        ComponentActivity componentActivity = this.ColorUtilsCompanion;
        ComponentActivity componentActivity2 = componentActivity;
        final ActivityResultContract.SynchronousResult<O> synchronousResultIsEnabledMessage = p1.IsEnabledMessage(componentActivity2, p2);
        if (synchronousResultIsEnabledMessage != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.ComponentActivity$activityResultRegistry$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ComponentActivity$activityResultRegistry$1.FlutterError(this.FlutterError, p0, synchronousResultIsEnabledMessage);
                }
            });
            return;
        }
        Intent intentColorUtilsCompanion = p1.ColorUtilsCompanion(componentActivity2, p2);
        if (intentColorUtilsCompanion.getExtras() != null) {
            Bundle extras = intentColorUtilsCompanion.getExtras();
            Intrinsics.checkNotNull(extras);
            if (extras.getClassLoader() == null) {
                intentColorUtilsCompanion.setExtrasClassLoader(componentActivity.getClassLoader());
            }
        }
        if (intentColorUtilsCompanion.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleIsEnabledMessageCompanion = intentColorUtilsCompanion.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentColorUtilsCompanion.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleIsEnabledMessageCompanion = p3 != null ? p3.IsEnabledMessageCompanion() : null;
        }
        Bundle bundle = bundleIsEnabledMessageCompanion;
        if (Intrinsics.areEqual("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentColorUtilsCompanion.getAction())) {
            String[] stringArrayExtra = intentColorUtilsCompanion.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            ActivityCompat.FlutterError(componentActivity, stringArrayExtra, p0);
            return;
        }
        if (Intrinsics.areEqual("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentColorUtilsCompanion.getAction())) {
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentColorUtilsCompanion.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                Intrinsics.checkNotNull(intentSenderRequest);
                ActivityCompat.ColorUtilsCompanion(componentActivity, intentSenderRequest.getIntentSender(), p0, intentSenderRequest.getFillInIntent(), intentSenderRequest.getFlagsMask(), intentSenderRequest.getFlagsValues(), 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.ComponentActivity$activityResultRegistry$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity$activityResultRegistry$1.FlutterError(this.ColorUtilsCompanion, p0, e);
                    }
                });
                return;
            }
        }
        ActivityCompat.IsEnabledMessage(componentActivity, intentColorUtilsCompanion, p0, bundle);
    }

    public static /* synthetic */ void FlutterError(ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$1, int i, IntentSender.SendIntentException sendIntentException) {
        Intrinsics.checkNotNullParameter(componentActivity$activityResultRegistry$1, "");
        Intrinsics.checkNotNullParameter(sendIntentException, "");
        componentActivity$activityResultRegistry$1.IsEnabledMessage(i, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
    }

    public static /* synthetic */ void FlutterError(ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$1, int i, ActivityResultContract.SynchronousResult synchronousResult) {
        Intrinsics.checkNotNullParameter(componentActivity$activityResultRegistry$1, "");
        componentActivity$activityResultRegistry$1.IsEnabledMessage(i, synchronousResult.ColorUtils());
    }
}
