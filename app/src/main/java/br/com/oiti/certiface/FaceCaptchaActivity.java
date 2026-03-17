package br.com.oiti.certiface;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import br.com.oiti.certiface.DebugHelper;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\u0004R\u0015\u0010\u000f\u001a\u00020\f8CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00108CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0015\u0010\u0016\u001a\u00020\u00148CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0015\u0010\u0015\u001a\u00020\u00178CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0016\u0010\u000e"}, d2 = {"Lbr/com/oiti/certiface/FaceCaptchaActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Landroidx/core/app/ActivityCompat$OnRequestPermissionsResultCallback;", "<init>", "()V", "", "onBackPressed", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "ColorUtilsCompanion", "", "ColorUtils", "Lbr/com/oiti/certiface/FaceCaptchaFragment;", "Lbr/com/oiti/certiface/FaceCaptchaFragment;", "", "FlutterError", "IsEnabledMessage", "Lbr/com/oiti/certiface/UserData;", "Companion_"}, k = 1, mv = {1, 4, 2})
public final class FaceCaptchaActivity extends AppCompatActivity implements ActivityCompat.OnRequestPermissionsResultCallback {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public FaceCaptchaFragment IsEnabledMessageCompanion;
    private final Lazy ColorUtils = LazyKt.lazy(new Function0<String>() { // from class: br.com.oiti.certiface.FaceCaptchaActivity$endpoint$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return this.IsEnabledMessageCompanion.getIntent().getStringExtra("endpoint");
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0<UserData>() { // from class: br.com.oiti.certiface.FaceCaptchaActivity$userData$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final UserData invoke() {
            Serializable serializableExtra = this.ColorUtilsCompanion.getIntent().getSerializableExtra("user_data");
            if (serializableExtra != null) {
                return (UserData) serializableExtra;
            }
            throw new NullPointerException("null cannot be cast to non-null type br.com.oiti.certiface.UserData");
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0<Integer>() { // from class: br.com.oiti.certiface.FaceCaptchaActivity$overlayImageResource$2
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Integer invoke() {
            return Integer.valueOf(ColorUtilsCompanion());
        }

        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion.getIntent().getIntExtra("overlay_image", 0);
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0<Boolean>() { // from class: br.com.oiti.certiface.FaceCaptchaActivity$debugOn$2
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(IsEnabledMessage());
        }

        public final boolean IsEnabledMessage() {
            return this.FlutterError.getIntent().getBooleanExtra("debug_on", false);
        }

        {
            super(0);
        }
    });

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r10) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.oiti.certiface.FaceCaptchaActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        DebugHelper.Companion companion = DebugHelper.INSTANCE;
        DebugHelper debugHelperFlutterError = DebugHelper.Companion.FlutterError();
        debugHelperFlutterError.ColorUtilsCompanion = null;
        debugHelperFlutterError.IsEnabledMessageCompanion = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }
}
