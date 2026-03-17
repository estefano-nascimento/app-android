package br.com.oiti.certiface;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import br.com.oiti.certiface.DebugHelper;
import br.com.oiti.certiface.FaceCaptchaContract;
import br.com.oiti.certiface.data.FaceCaptchaErrorCode;
import br.com.oiti.certiface.data.model.challenge.CaptchaResponse;
import br.com.oiti.certiface.data.source.remote.FaceCaptchaDataSource;
import br.com.oiti.certiface.data.source.remote.api.FaceCaptchaApi;
import br.com.oiti.certiface.data.util.SnackbarExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.snackbar.Snackbar;
import java.io.Serializable;
import java.net.UnknownHostException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001CB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\f\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0007\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0007\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0018H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u0007\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u0007\u0010 J-\u0010%\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020!2\b\u0010\u0010\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J/\u0010+\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u001c2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0)2\u0006\u0010$\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J!\u00100\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0005H&¢\u0006\u0004\b2\u0010\u0004J\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b\f\u00104J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b\u0006\u00104J\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u00105R\u0018\u0010\u001d\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00107R\u0018\u0010\u0006\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00109R\u0016\u0010\f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010:R\u0016\u0010\b\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0018\u0010\u0007\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00107R\u0018\u0010\u0013\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00109R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010:R\u0016\u0010(\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010<\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010?R\u0016\u0010\u0016\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010B"}, d2 = {"Lbr/com/oiti/certiface/FaceCaptchaFragment;", "Landroidx/fragment/app/Fragment;", "Lbr/com/oiti/certiface/FaceCaptchaContract$View;", "<init>", "()V", "", "IsEnabledMessageCompanion", "FlutterError", "ColorUtilsCompanion", "ArtificialStackFrames", "Lbr/com/oiti/certiface/data/model/challenge/CaptchaResponse;", "p0", "IsEnabledMessage", "(Lbr/com/oiti/certiface/data/model/challenge/CaptchaResponse;)V", "Lbr/com/oiti/certiface/data/FaceCaptchaErrorCode;", "", "p1", "(Lbr/com/oiti/certiface/data/FaceCaptchaErrorCode;Ljava/lang/String;)V", "Landroid/view/View;", "Messages_gKt", "()Landroid/view/View;", "Landroid/graphics/Point;", "ToggleMessageCompanion", "()Landroid/graphics/Point;", "", "(Z)Z", "ToggleMessage", "()Z", "", "ColorUtils", "(Ljava/lang/Integer;)V", "", "(D)Z", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "Landroid/os/Bundle;", "p2", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onPause", "WakelockPlusApiCompanion", "", "", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onResume", "onStart", "onStop", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "(I)V", "Landroid/os/Handler;", "Landroid/os/Handler;", "Landroid/os/HandlerThread;", "Landroid/os/HandlerThread;", "Z", "Ljava/lang/String;", "WakelockPlusApi", "I", "Lbr/com/oiti/certiface/FaceCaptchaContract$Presenter;", "Lbr/com/oiti/certiface/FaceCaptchaContract$Presenter;", "Lbr/com/oiti/certiface/UserData;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/oiti/certiface/UserData;", "Companion"}, k = 1, mv = {1, 4, 2})
public abstract class FaceCaptchaFragment extends Fragment implements FaceCaptchaContract.View {
    private HashMap ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Handler ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private HandlerThread IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Handler FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private HandlerThread Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private FaceCaptchaContract.Presenter WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private UserData ToggleMessageCompanion;

    public static boolean FlutterError(double p0) {
        return p0 == 1.3333333333333333d;
    }

    public abstract View Messages_gKt();

    public abstract void WakelockPlusApiCompanionExternalSyntheticLambda1();

    public static final /* synthetic */ void ColorUtils(final FaceCaptchaFragment faceCaptchaFragment) {
        FaceCaptchaContract.Presenter presenter = faceCaptchaFragment.WakelockPlusApi;
        if (presenter != null) {
            presenter.IsEnabledMessageCompanion(new Function1<String, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment$finishWithServerUnavailableError$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(String str) {
                    IsEnabledMessageCompanion(str);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(String str) {
                    Intrinsics.checkNotNullParameter(str, "");
                    Intent intent = new Intent();
                    intent.putExtra("certiface_result_error_code", FaceCaptchaErrorCode.CERTIFACE_OFF);
                    intent.putExtra("certiface_result_error", this.FlutterError.getString(R.string.WakelockPlusApiCodec));
                    intent.putExtra("certiface_result_error_image", str);
                    this.FlutterError.IsEnabledMessage = true;
                    FragmentActivity activity = this.FlutterError.getActivity();
                    if (activity != null) {
                        activity.setResult(0, intent);
                    }
                    FragmentActivity activity2 = this.FlutterError.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                }

                {
                    super(1);
                }
            });
        }
    }

    public static final /* synthetic */ UserData ColorUtilsCompanion(FaceCaptchaFragment faceCaptchaFragment) {
        UserData userData = faceCaptchaFragment.ToggleMessageCompanion;
        if (userData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        return userData;
    }

    public static final /* synthetic */ void WakelockPlusApi(FaceCaptchaFragment faceCaptchaFragment) {
        HandlerThread handlerThread = faceCaptchaFragment.IsEnabledMessageCompanion;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        HandlerThread handlerThread2 = faceCaptchaFragment.Messages_gKt;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
        }
        try {
            HandlerThread handlerThread3 = faceCaptchaFragment.IsEnabledMessageCompanion;
            if (handlerThread3 != null) {
                handlerThread3.join();
            }
            faceCaptchaFragment.IsEnabledMessageCompanion = null;
            faceCaptchaFragment.ColorUtils = null;
            HandlerThread handlerThread4 = faceCaptchaFragment.Messages_gKt;
            if (handlerThread4 != null) {
                handlerThread4.join();
            }
            faceCaptchaFragment.Messages_gKt = null;
            faceCaptchaFragment.FlutterError = null;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        String string;
        String str = "";
        Intrinsics.checkNotNullParameter(p0, "");
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("endpoint")) != null) {
            str = string;
        }
        this.ColorUtilsCompanion = str;
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable("user_data") : null;
        if (serializable == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.oiti.certiface.UserData");
        }
        this.ToggleMessageCompanion = (UserData) serializable;
        Bundle arguments3 = getArguments();
        this.WakelockPlusApiCompanion = arguments3 != null ? arguments3.getInt("overlay_image") : 0;
        return p0.inflate(R.layout.FlutterError, p1, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View p0, Bundle p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ((Button) FlutterError(R.id.IsEnabledMessageCompanion)).setOnClickListener(new ViewOnClickListenerC03421());
        ((ImageButton) FlutterError(R.id.FlutterError)).setOnClickListener(new View.OnClickListener() { // from class: br.com.oiti.certiface.FaceCaptchaFragment.onViewCreated.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    FaceCaptchaFragment.this.ColorUtils((Integer) null);
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
        if (this.WakelockPlusApiCompanion != 0) {
            ((ImageView) FlutterError(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0)).setImageResource(this.WakelockPlusApiCompanion);
        }
    }

    /* JADX INFO: renamed from: br.com.oiti.certiface.FaceCaptchaFragment$onViewCreated$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006*\u00020\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "p0", "", "onClick", "(Landroid/view/View;)V"}, k = 3, mv = {1, 4, 2})
    static final class ViewOnClickListenerC03421 implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                FaceCaptchaContract.Presenter presenter = FaceCaptchaFragment.this.WakelockPlusApi;
                if (presenter != null) {
                    presenter.ColorUtilsCompanion();
                }
                DebugHelper.Companion companion = DebugHelper.INSTANCE;
                DebugHelper debugHelperFlutterError = DebugHelper.Companion.FlutterError();
                Intrinsics.checkNotNullParameter("Checking server availability…", "");
                debugHelperFlutterError.IsEnabledMessage("Checking server availability…");
                FaceCaptchaFragment.IsEnabledMessageCompanion(FaceCaptchaFragment.this, new Function1<Boolean, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment.onViewCreated.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Boolean bool) {
                        IsEnabledMessage(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(boolean z) {
                        DebugHelper.Companion companion2 = DebugHelper.INSTANCE;
                        DebugHelper debugHelperFlutterError2 = DebugHelper.Companion.FlutterError();
                        Intrinsics.checkNotNullParameter("Server available. Checking app key validity…", "");
                        debugHelperFlutterError2.IsEnabledMessage("Server available. Checking app key validity…");
                        if (z) {
                            FaceCaptchaFragment.IsEnabledMessage(FaceCaptchaFragment.this, FaceCaptchaFragment.ColorUtilsCompanion(FaceCaptchaFragment.this).IsEnabledMessage, new Function1<Boolean, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment.onViewCreated.1.1.1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(Boolean bool) {
                                    FlutterError(bool.booleanValue());
                                    return Unit.INSTANCE;
                                }

                                public final void FlutterError(boolean z2) {
                                    if (z2) {
                                        DebugHelper.Companion companion3 = DebugHelper.INSTANCE;
                                        DebugHelper debugHelperFlutterError3 = DebugHelper.Companion.FlutterError();
                                        Intrinsics.checkNotNullParameter("App key valid.", "");
                                        debugHelperFlutterError3.IsEnabledMessage("App key valid.");
                                        FaceCaptchaContract.Presenter presenter2 = FaceCaptchaFragment.this.WakelockPlusApi;
                                        if (presenter2 != null) {
                                            presenter2.IsEnabledMessage();
                                            return;
                                        }
                                        return;
                                    }
                                    DebugHelper.Companion companion4 = DebugHelper.INSTANCE;
                                    DebugHelper debugHelperFlutterError4 = DebugHelper.Companion.FlutterError();
                                    Intrinsics.checkNotNullParameter("App key invalid.", "");
                                    debugHelperFlutterError4.IsEnabledMessage("App key invalid.");
                                    FaceCaptchaFragment.IsEnabledMessage(FaceCaptchaFragment.this);
                                }

                                {
                                    super(1);
                                }
                            });
                            return;
                        }
                        DebugHelper.Companion companion3 = DebugHelper.INSTANCE;
                        DebugHelper debugHelperFlutterError3 = DebugHelper.Companion.FlutterError();
                        Intrinsics.checkNotNullParameter("Certiface server unavailable.", "");
                        debugHelperFlutterError3.IsEnabledMessage("Certiface server unavailable.");
                        FaceCaptchaFragment.ColorUtils(FaceCaptchaFragment.this);
                    }

                    {
                        super(1);
                    }
                });
            } finally {
                Callback.onClick_exit();
            }
        }

        ViewOnClickListenerC03421() {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Handler handler = this.ColorUtils;
        Handler handler2 = this.FlutterError;
        FaceCaptchaFragment faceCaptchaFragment = this;
        String str = this.ColorUtilsCompanion;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        UserData userData = this.ToggleMessageCompanion;
        if (userData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        this.WakelockPlusApi = new FaceCaptchaPresenter(handler, handler2, faceCaptchaFragment, str, userData);
        if (FlutterError(true)) {
            ArtificialStackFrames();
        }
        this.ToggleMessage = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        HandlerThread handlerThread = new HandlerThread(getClass().getSimpleName());
        this.IsEnabledMessageCompanion = handlerThread;
        handlerThread.start();
        this.ColorUtils = new Handler(handlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread(getClass().getSimpleName());
        this.Messages_gKt = handlerThread2;
        handlerThread2.start();
        this.FlutterError = new Handler(handlerThread2.getLooper());
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        new Thread(new Runnable() { // from class: br.com.oiti.certiface.FaceCaptchaFragment.onPause.1
            @Override // java.lang.Runnable
            public final void run() {
                FaceCaptchaFragment.this.WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
        }).start();
        FaceCaptchaContract.Presenter presenter = this.WakelockPlusApi;
        if (presenter != null) {
            presenter.ColorUtils();
        }
        this.WakelockPlusApi = null;
        if (this.IsEnabledMessage || this.ToggleMessage) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("certiface_result_error_code", FaceCaptchaErrorCode.CHALLENGE_INTERRUPTED);
        intent.putExtra("certiface_result_error", getString(R.string.FlutterError));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(0, intent);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ((FrameLayout) FlutterError(R.id.ColorUtils)).removeView(Messages_gKt());
        new Thread(new Runnable() { // from class: br.com.oiti.certiface.FaceCaptchaFragment.onStop.1
            @Override // java.lang.Runnable
            public final void run() {
                FaceCaptchaFragment.WakelockPlusApi(FaceCaptchaFragment.this);
            }
        }).start();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p0 == 200) {
            int i = p2[0];
            if (i != -1) {
                if (i == 0) {
                    ArtificialStackFrames();
                }
            } else {
                FaceCaptchaErrorCode faceCaptchaErrorCode = FaceCaptchaErrorCode.NO_CAMERA_PERMISSION;
                String string = getString(R.string.Messages_gKt);
                Intrinsics.checkNotNullExpressionValue(string, "");
                IsEnabledMessage(faceCaptchaErrorCode, string);
            }
        }
    }

    private void ArtificialStackFrames() {
        Function0<Unit> function0 = new Function0<Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment$displayInitialView$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtilsCompanion();
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion() {
                FaceCaptchaFragment.FlutterError(this.ColorUtilsCompanion);
                RelativeLayout relativeLayout = (RelativeLayout) this.ColorUtilsCompanion.FlutterError(R.id.WakelockPlusApi);
                Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
                relativeLayout.setVisibility(0);
                RelativeLayout relativeLayout2 = (RelativeLayout) this.ColorUtilsCompanion.FlutterError(R.id.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(relativeLayout2, "");
                relativeLayout2.setVisibility(0);
                ImageButton imageButton = (ImageButton) this.ColorUtilsCompanion.FlutterError(R.id.FlutterError);
                Intrinsics.checkNotNullExpressionValue(imageButton, "");
                imageButton.setVisibility(0);
            }

            {
                super(0);
            }
        };
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new FaceCaptchaFragment$sam$java_lang_Runnable$0(function0));
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void ColorUtilsCompanion() {
        Function0<Unit> function0 = new Function0<Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment$displayChallengeView$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                FaceCaptchaFragment.FlutterError(this.IsEnabledMessage);
                this.IsEnabledMessage.ColorUtils(0);
            }

            {
                super(0);
            }
        };
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new FaceCaptchaFragment$sam$java_lang_Runnable$0(function0));
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void FlutterError() {
        Function0<Unit> function0 = new Function0<Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment$displayChallengeLoadingView$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage() {
                FaceCaptchaFragment.FlutterError(this.IsEnabledMessageCompanion);
                RelativeLayout relativeLayout = (RelativeLayout) this.IsEnabledMessageCompanion.FlutterError(R.id.Messages_gKt);
                Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
                relativeLayout.setVisibility(0);
            }

            {
                super(0);
            }
        };
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new FaceCaptchaFragment$sam$java_lang_Runnable$0(function0));
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void IsEnabledMessageCompanion() {
        Function0<Unit> function0 = new Function0<Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment$displayCaptchaLoadingView$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                FaceCaptchaFragment.FlutterError(this.IsEnabledMessage);
                RelativeLayout relativeLayout = (RelativeLayout) this.IsEnabledMessage.FlutterError(R.id.Messages_gKt);
                Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
                relativeLayout.setVisibility(0);
            }

            {
                super(0);
            }
        };
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new FaceCaptchaFragment$sam$java_lang_Runnable$0(function0));
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void IsEnabledMessage(final Bitmap p0) {
        Function0<Unit> function0 = new Function0<Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment$setChallengeIcon$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessageCompanion();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion() {
                ((ImageView) this.ColorUtils.FlutterError(R.id.ToggleMessage)).setImageBitmap(p0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new FaceCaptchaFragment$sam$java_lang_Runnable$0(function0));
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void IsEnabledMessageCompanion(final Bitmap p0) {
        Function0<Unit> function0 = new Function0<Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment$setChallengeMessage$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage() {
                ((ImageView) this.FlutterError.FlutterError(R.id.ToggleMessageCompanion)).setImageBitmap(p0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new FaceCaptchaFragment$sam$java_lang_Runnable$0(function0));
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void IsEnabledMessage(CaptchaResponse p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intent intent = new Intent();
        intent.putExtra("certiface_result", p0.getValid());
        intent.putExtra("certiface_result_protocol", p0.getProtocol());
        intent.putExtra("certiface_result_cause", p0.getCause());
        intent.putExtra("certiface_result_cod_id", p0.getCodID());
        this.IsEnabledMessage = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(-1, intent);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void ColorUtils(Integer p0) {
        this.IsEnabledMessage = true;
        if (p0 != null) {
            Intent intent = new Intent();
            intent.putExtra("certiface_result_error_code", FaceCaptchaErrorCode.REQUEST_ERROR);
            intent.putExtra("certiface_result_error", getString(p0.intValue()));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setResult(0, intent);
            }
        } else {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.setResult(0);
            }
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            activity3.finish();
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void ColorUtils() {
        FaceCaptchaErrorCode faceCaptchaErrorCode = FaceCaptchaErrorCode.LOW_MEMORY;
        String string = getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        IsEnabledMessage(faceCaptchaErrorCode, string);
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.View
    public final void WakelockPlusApiCompanion() {
        FaceCaptchaErrorCode faceCaptchaErrorCode = FaceCaptchaErrorCode.ERROR_CAPTURE_PICTURE;
        String string = getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        IsEnabledMessage(faceCaptchaErrorCode, string);
    }

    public final Point ToggleMessageCompanion() {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("window") : null;
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point;
    }

    protected final boolean ToggleMessage() {
        return FlutterError(false);
    }

    private final boolean FlutterError(boolean p0) {
        if (getContext() == null || ActivityCompat.checkSelfPermission(requireContext(), "android.permission.CAMERA") == 0) {
            return true;
        }
        if (!p0) {
            return false;
        }
        FrameLayout frameLayout = (FrameLayout) FlutterError(R.id.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(frameLayout, "");
        String string = getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        Snackbar snackbarMake = Snackbar.make(frameLayout, string, -2);
        Intrinsics.checkNotNullExpressionValue(snackbarMake, "");
        String string2 = getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        SnackbarExtensionsKt.IsEnabledMessage(snackbarMake, string2, -1, new Function1<View, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaFragment$hasCameraPermissions$$inlined$snack$lambda$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(View view) {
                ColorUtils(view);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(View view) {
                Intrinsics.checkNotNullParameter(view, "");
                if (this.ColorUtilsCompanion.getActivity() != null) {
                    this.ColorUtilsCompanion.ToggleMessage = true;
                    ActivityCompat.FlutterError(this.ColorUtilsCompanion.requireActivity(), new String[]{"android.permission.CAMERA"}, 200);
                }
            }

            {
                super(1);
            }
        });
        snackbarMake.show();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(int p0) {
        RelativeLayout relativeLayout = (RelativeLayout) FlutterError(R.id.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
        relativeLayout.setVisibility(p0);
        ((ImageView) FlutterError(R.id.ToggleMessage)).setImageBitmap(null);
        ImageView imageView = (ImageView) FlutterError(R.id.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        imageView.setVisibility(p0);
        ((ImageView) FlutterError(R.id.ToggleMessageCompanion)).setImageBitmap(null);
        ImageView imageView2 = (ImageView) FlutterError(R.id.ToggleMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(imageView2, "");
        imageView2.setVisibility(p0);
    }

    public final void IsEnabledMessage(FaceCaptchaErrorCode p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessage = true;
        Intent intent = new Intent();
        intent.putExtra("certiface_result_error_code", p0);
        intent.putExtra("certiface_result_error", p1);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(0, intent);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(FaceCaptchaFragment faceCaptchaFragment, final String str, final Function1 function1) {
        String str2 = faceCaptchaFragment.ColorUtilsCompanion;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        UserData userData = faceCaptchaFragment.ToggleMessageCompanion;
        if (userData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        final FaceCaptchaDataSource faceCaptchaDataSource = new FaceCaptchaDataSource(str2, userData.IsEnabledMessage);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function1, "");
        new Thread(new Runnable() { // from class: br.com.oiti.certiface.data.source.remote.FaceCaptchaDataSource$validateAppKey$1
            @Override // java.lang.Runnable
            public final void run() {
                boolean z = false;
                try {
                    try {
                        FaceCaptchaApi faceCaptchaApi = faceCaptchaDataSource.IsEnabledMessage;
                        Call<ResponseBody> callColorUtils = faceCaptchaApi != null ? faceCaptchaApi.ColorUtils(str) : null;
                        Response<ResponseBody> responseIsEnabledMessageCompanion = callColorUtils != null ? callColorUtils.IsEnabledMessageCompanion() : null;
                        if (responseIsEnabledMessageCompanion != null) {
                            if (responseIsEnabledMessageCompanion.rawResponse.code() == 200) {
                                z = true;
                            }
                        }
                    } catch (UnknownHostException e) {
                        e.printStackTrace();
                        function1.invoke(Boolean.FALSE);
                    }
                    function1.invoke(Boolean.valueOf(z));
                } catch (Throwable th) {
                    function1.invoke(Boolean.FALSE);
                    throw th;
                }
            }
        }).start();
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(FaceCaptchaFragment faceCaptchaFragment, final Function1 function1) {
        String str = faceCaptchaFragment.ColorUtilsCompanion;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        UserData userData = faceCaptchaFragment.ToggleMessageCompanion;
        if (userData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        final FaceCaptchaDataSource faceCaptchaDataSource = new FaceCaptchaDataSource(str, userData.IsEnabledMessage);
        Intrinsics.checkNotNullParameter(function1, "");
        new Thread(new Runnable() { // from class: br.com.oiti.certiface.data.source.remote.FaceCaptchaDataSource$validadeCertiface$1
            @Override // java.lang.Runnable
            public final void run() {
                boolean z = false;
                try {
                    try {
                        FaceCaptchaApi faceCaptchaApi = faceCaptchaDataSource.IsEnabledMessage;
                        Call<ResponseBody> callIsEnabledMessageCompanion = faceCaptchaApi != null ? faceCaptchaApi.IsEnabledMessageCompanion() : null;
                        Response<ResponseBody> responseIsEnabledMessageCompanion = callIsEnabledMessageCompanion != null ? callIsEnabledMessageCompanion.IsEnabledMessageCompanion() : null;
                        if (responseIsEnabledMessageCompanion != null) {
                            if (responseIsEnabledMessageCompanion.rawResponse.code() == 200) {
                                z = true;
                            }
                        }
                    } catch (UnknownHostException e) {
                        e.printStackTrace();
                        function1.invoke(Boolean.FALSE);
                    }
                    function1.invoke(Boolean.valueOf(z));
                } catch (Throwable th) {
                    function1.invoke(Boolean.FALSE);
                    throw th;
                }
            }
        }).start();
    }

    public static final /* synthetic */ void IsEnabledMessage(FaceCaptchaFragment faceCaptchaFragment) {
        Intent intent = new Intent();
        intent.putExtra("certiface_result_error_code", FaceCaptchaErrorCode.INVALID_APP_KEY);
        intent.putExtra("certiface_result_error", faceCaptchaFragment.getString(R.string.ColorUtils));
        intent.putExtra("certiface_result_error_appkey", "appkeyinvalid");
        faceCaptchaFragment.IsEnabledMessage = true;
        FragmentActivity activity = faceCaptchaFragment.getActivity();
        if (activity != null) {
            activity.setResult(0, intent);
        }
        FragmentActivity activity2 = faceCaptchaFragment.getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public static final /* synthetic */ void FlutterError(FaceCaptchaFragment faceCaptchaFragment) {
        RelativeLayout relativeLayout = (RelativeLayout) faceCaptchaFragment.FlutterError(R.id.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "");
        relativeLayout.setVisibility(8);
        RelativeLayout relativeLayout2 = (RelativeLayout) faceCaptchaFragment.FlutterError(R.id.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(relativeLayout2, "");
        relativeLayout2.setVisibility(8);
        RelativeLayout relativeLayout3 = (RelativeLayout) faceCaptchaFragment.FlutterError(R.id.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(relativeLayout3, "");
        relativeLayout3.setVisibility(8);
        ImageButton imageButton = (ImageButton) faceCaptchaFragment.FlutterError(R.id.FlutterError);
        Intrinsics.checkNotNullExpressionValue(imageButton, "");
        imageButton.setVisibility(8);
        faceCaptchaFragment.ColorUtils(8);
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        WakelockPlusApi();
    }

    public View FlutterError(int i) {
        if (this.ColorUtils == null) {
            this.ColorUtils = new HashMap();
        }
        View view = (View) this.ColorUtils.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View viewFindViewById = view2.findViewById(i);
        this.ColorUtils.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public void WakelockPlusApi() {
        HashMap map = this.ColorUtils;
        if (map != null) {
            map.clear();
        }
    }
}
