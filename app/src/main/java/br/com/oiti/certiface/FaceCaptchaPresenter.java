package br.com.oiti.certiface;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Base64;
import br.com.oiti.certiface.DebugHelper;
import br.com.oiti.certiface.FaceCaptchaContract;
import br.com.oiti.certiface.data.model.challenge.CaptchaResponse;
import br.com.oiti.certiface.data.model.challenge.ChallengeDataResponse;
import br.com.oiti.certiface.data.model.challenge.ChallengeResponse;
import br.com.oiti.certiface.data.source.FaceCaptchaRepository;
import br.com.oiti.certiface.data.source.FaceCaptchaRepository$captcha$1;
import br.com.oiti.certiface.data.source.FaceCaptchaRepository$generateAppKey$1;
import br.com.oiti.certiface.data.source.FaceCaptchaRepository$post$1;
import br.com.oiti.certiface.data.source.remote.FaceCaptchaDataSource;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R6\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0017j\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/oiti/certiface/FaceCaptchaPresenter;", "Lbr/com/oiti/certiface/FaceCaptchaContract$Presenter;", "Landroid/os/Handler;", "p0", "p1", "Lbr/com/oiti/certiface/FaceCaptchaContract$View;", "p2", "", "p3", "Lbr/com/oiti/certiface/UserData;", "p4", "<init>", "(Landroid/os/Handler;Landroid/os/Handler;Lbr/com/oiti/certiface/FaceCaptchaContract$View;Ljava/lang/String;Lbr/com/oiti/certiface/UserData;)V", "Lkotlin/Function1;", "", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "()V", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessage", "Landroid/os/Handler;", "Ljava/util/HashMap;", "", "Lkotlin/collections/IsEnabledMessage;", "Ljava/util/HashMap;", "Lbr/com/oiti/certiface/data/source/FaceCaptchaRepository;", "Lbr/com/oiti/certiface/data/source/FaceCaptchaRepository;", "Lbr/com/oiti/certiface/UserData;", "ToggleMessageCompanion", "Lbr/com/oiti/certiface/FaceCaptchaContract$View;", "WakelockPlusApi"}, k = 1, mv = {1, 4, 2})
public final class FaceCaptchaPresenter implements FaceCaptchaContract.Presenter {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Handler IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private HashMap<byte[], String> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final UserData IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Handler ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FaceCaptchaRepository FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private FaceCaptchaContract.View WakelockPlusApi;

    public FaceCaptchaPresenter(Handler handler, Handler handler2, FaceCaptchaContract.View view, String str, UserData userData) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(userData, "");
        this.ColorUtilsCompanion = handler;
        this.IsEnabledMessage = handler2;
        this.WakelockPlusApi = view;
        this.IsEnabledMessageCompanion = userData;
        this.FlutterError = new FaceCaptchaRepository(handler, str, userData);
    }

    public static final /* synthetic */ void ColorUtils(final FaceCaptchaPresenter faceCaptchaPresenter, ChallengeResponse challengeResponse) {
        FaceCaptchaContract.View view = faceCaptchaPresenter.WakelockPlusApi;
        if (view != null) {
            view.ColorUtilsCompanion();
        }
        final String chkey = challengeResponse.getChkey();
        final int snapFrequenceInMillis = challengeResponse.getSnapFrequenceInMillis();
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = 0L;
        int snapFrequenceInMillis2 = challengeResponse.getSnapFrequenceInMillis();
        Iterator<T> it = challengeResponse.getChallenges().iterator();
        int tempoEmSegundos = 0;
        while (it.hasNext()) {
            tempoEmSegundos += (((ChallengeDataResponse) it.next()).getTempoEmSegundos() * 1000) / snapFrequenceInMillis2;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        faceCaptchaPresenter.ColorUtils = new HashMap<>(tempoEmSegundos);
        DebugHelper.Companion companion = DebugHelper.INSTANCE;
        DebugHelper debugHelperFlutterError = DebugHelper.Companion.FlutterError();
        StringBuilder sb = new StringBuilder("Starting ");
        sb.append(challengeResponse.getChallenges().size());
        sb.append(" challenges, with total of ");
        sb.append(tempoEmSegundos);
        sb.append(" pictures.");
        String string = sb.toString();
        String str = "";
        Intrinsics.checkNotNullParameter(string, "");
        debugHelperFlutterError.IsEnabledMessage(string);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        WeakReference weakReference = new WeakReference(faceCaptchaPresenter);
        for (final ChallengeDataResponse challengeDataResponse : challengeResponse.getChallenges()) {
            int tempoEmSegundos2 = challengeDataResponse.getTempoEmSegundos();
            final String codigo = challengeDataResponse.getTipoFace().getCodigo();
            final long j = longRef.element;
            final Ref.IntRef intRef2 = intRef;
            final WeakReference weakReference2 = weakReference;
            final Ref.BooleanRef booleanRef2 = booleanRef;
            Ref.BooleanRef booleanRef3 = booleanRef;
            final int i = tempoEmSegundos;
            int i2 = tempoEmSegundos;
            String str2 = str;
            Ref.IntRef intRef3 = intRef;
            final Function2<byte[], Exception, Unit> function2 = new Function2<byte[], Exception, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$startChallenges$$inlined$forEach$lambda$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(byte[] bArr, Exception exc) {
                    IsEnabledMessage(bArr, exc);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(final byte[] bArr, Exception exc) {
                    Handler handler;
                    FaceCaptchaPresenter faceCaptchaPresenter2;
                    FaceCaptchaContract.View view2;
                    intRef2.element++;
                    if (bArr != null) {
                        DebugHelper.Companion companion2 = DebugHelper.INSTANCE;
                        DebugHelper debugHelperFlutterError2 = DebugHelper.Companion.FlutterError();
                        StringBuilder sb2 = new StringBuilder("Picture ");
                        sb2.append(intRef2.element);
                        sb2.append(" captured.");
                        String string2 = sb2.toString();
                        Intrinsics.checkNotNullParameter(string2, "");
                        debugHelperFlutterError2.IsEnabledMessage(string2);
                    } else {
                        booleanRef2.element = true;
                        DebugHelper.Companion companion3 = DebugHelper.INSTANCE;
                        DebugHelper debugHelperFlutterError3 = DebugHelper.Companion.FlutterError();
                        StringBuilder sb3 = new StringBuilder("Picture ");
                        sb3.append(intRef2.element);
                        sb3.append(" error: ");
                        sb3.append(exc);
                        String string3 = sb3.toString();
                        Intrinsics.checkNotNullParameter(string3, "");
                        debugHelperFlutterError3.IsEnabledMessage(string3);
                    }
                    if (i == intRef2.element && !booleanRef2.element && (faceCaptchaPresenter2 = (FaceCaptchaPresenter) weakReference2.get()) != null && (view2 = faceCaptchaPresenter2.WakelockPlusApi) != null) {
                        view2.IsEnabledMessageCompanion();
                    }
                    FaceCaptchaPresenter faceCaptchaPresenter3 = (FaceCaptchaPresenter) weakReference2.get();
                    if (faceCaptchaPresenter3 == null || (handler = faceCaptchaPresenter3.IsEnabledMessage) == null) {
                        return;
                    }
                    handler.post(new Runnable() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$startChallenges$$inlined$forEach$lambda$1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            HashMap map;
                            FaceCaptchaContract.View view3;
                            FaceCaptchaContract.View view4;
                            FaceCaptchaPresenter faceCaptchaPresenter4 = (FaceCaptchaPresenter) weakReference2.get();
                            if (faceCaptchaPresenter4 == null || (map = faceCaptchaPresenter4.ColorUtils) == null) {
                                return;
                            }
                            try {
                                if (bArr != null) {
                                    map.put(FaceCaptchaPresenter.ColorUtilsCompanion(faceCaptchaPresenter, bArr, challengeDataResponse.getGrayscale()), codigo);
                                    DebugHelper.Companion companion4 = DebugHelper.INSTANCE;
                                    DebugHelper debugHelperFlutterError4 = DebugHelper.Companion.FlutterError();
                                    StringBuilder sb4 = new StringBuilder("Picture ");
                                    sb4.append(intRef2.element);
                                    sb4.append(" processed.");
                                    String string4 = sb4.toString();
                                    Intrinsics.checkNotNullParameter(string4, "");
                                    debugHelperFlutterError4.IsEnabledMessage(string4);
                                }
                                if (i == intRef2.element) {
                                    if (booleanRef2.element) {
                                        FaceCaptchaPresenter faceCaptchaPresenter5 = (FaceCaptchaPresenter) weakReference2.get();
                                        if (faceCaptchaPresenter5 == null || (view4 = faceCaptchaPresenter5.WakelockPlusApi) == null) {
                                            return;
                                        }
                                        view4.WakelockPlusApiCompanion();
                                        return;
                                    }
                                    FaceCaptchaPresenter faceCaptchaPresenter6 = (FaceCaptchaPresenter) weakReference2.get();
                                    if (faceCaptchaPresenter6 != null) {
                                        FaceCaptchaPresenter.FlutterError(faceCaptchaPresenter6, chkey, map);
                                    }
                                }
                            } catch (OutOfMemoryError unused) {
                                FaceCaptchaPresenter faceCaptchaPresenter7 = (FaceCaptchaPresenter) weakReference2.get();
                                if (faceCaptchaPresenter7 == null || (view3 = faceCaptchaPresenter7.WakelockPlusApi) == null) {
                                    return;
                                }
                                view3.ColorUtils();
                            }
                        }
                    });
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            };
            if (faceCaptchaPresenter.ColorUtils != null && faceCaptchaPresenter.WakelockPlusApi != null) {
                int tempoEmSegundos3 = (challengeDataResponse.getTempoEmSegundos() * 1000) / snapFrequenceInMillis;
                Handler handler = faceCaptchaPresenter.ColorUtilsCompanion;
                if (handler != null) {
                    handler.postAtTime(new Runnable() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$scheduleChallenge$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            FaceCaptchaPresenter.FlutterError(this.IsEnabledMessageCompanion, challengeDataResponse);
                        }
                    }, SystemClock.uptimeMillis() + j);
                }
                Iterator<Integer> it2 = new IntRange(1, tempoEmSegundos3).iterator();
                while (it2.hasNext()) {
                    final long jUptimeMillis = SystemClock.uptimeMillis() + ((long) (((IntIterator) it2).nextInt() * snapFrequenceInMillis)) + j;
                    DebugHelper.Companion companion2 = DebugHelper.INSTANCE;
                    DebugHelper debugHelperFlutterError2 = DebugHelper.Companion.FlutterError();
                    StringBuilder sb2 = new StringBuilder("Scheduling challenge to time ");
                    sb2.append(jUptimeMillis);
                    sb2.append('.');
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullParameter(string2, str2);
                    debugHelperFlutterError2.IsEnabledMessage(string2);
                    Handler handler2 = faceCaptchaPresenter.ColorUtilsCompanion;
                    if (handler2 != null) {
                        handler2.postAtTime(new Runnable() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$scheduleChallenge$$inlined$forEach$lambda$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                DebugHelper.Companion companion3 = DebugHelper.INSTANCE;
                                DebugHelper debugHelperFlutterError3 = DebugHelper.Companion.FlutterError();
                                StringBuilder sb3 = new StringBuilder("Fired challenge scheduled to time ");
                                sb3.append(jUptimeMillis);
                                sb3.append('.');
                                String string3 = sb3.toString();
                                Intrinsics.checkNotNullParameter(string3, "");
                                debugHelperFlutterError3.IsEnabledMessage(string3);
                                FaceCaptchaContract.View view2 = faceCaptchaPresenter.WakelockPlusApi;
                                if (view2 != null) {
                                    view2.IsEnabledMessage((Function1) new Function1<byte[], Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$scheduleChallenge$$inlined$forEach$lambda$1.1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* synthetic */ Unit invoke(byte[] bArr) {
                                            IsEnabledMessageCompanion(bArr);
                                            return Unit.INSTANCE;
                                        }

                                        public final void IsEnabledMessageCompanion(byte[] bArr) {
                                            Intrinsics.checkNotNullParameter(bArr, "");
                                            function2.invoke(bArr, null);
                                        }

                                        {
                                            super(1);
                                        }
                                    }, new Function1<Exception, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$scheduleChallenge$$inlined$forEach$lambda$1.2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* synthetic */ Unit invoke(Exception exc) {
                                            FlutterError(exc);
                                            return Unit.INSTANCE;
                                        }

                                        public final void FlutterError(Exception exc) {
                                            Intrinsics.checkNotNullParameter(exc, "");
                                            function2.invoke(null, exc);
                                        }

                                        {
                                            super(1);
                                        }
                                    });
                                }
                            }
                        }, jUptimeMillis);
                        it2 = it2;
                    }
                }
            }
            longRef.element += (long) (tempoEmSegundos2 * 1000);
            str = str2;
            weakReference = weakReference2;
            booleanRef = booleanRef3;
            tempoEmSegundos = i2;
            intRef = intRef3;
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.Presenter
    public final void ColorUtilsCompanion() {
        FaceCaptchaContract.View view = this.WakelockPlusApi;
        if (view != null) {
            view.IsEnabledMessageCompanion();
        }
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.Presenter
    public final void IsEnabledMessage() {
        FaceCaptchaContract.View view = this.WakelockPlusApi;
        if (view != null) {
            view.FlutterError();
        }
        if (StringsKt.isBlank(this.IsEnabledMessageCompanion.IsEnabledMessage)) {
            FaceCaptchaRepository faceCaptchaRepository = this.FlutterError;
            if (faceCaptchaRepository != null) {
                UserData userData = this.IsEnabledMessageCompanion;
                Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$generateAppKey$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(String str) {
                        IsEnabledMessage(str);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(String str) {
                        Intrinsics.checkNotNullParameter(str, "");
                        this.FlutterError.FlutterError();
                    }

                    {
                        super(1);
                    }
                };
                Function0<Unit> function0 = new Function0<Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$generateAppKey$2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtilsCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion() {
                        FaceCaptchaContract.View view2 = this.IsEnabledMessage.WakelockPlusApi;
                        if (view2 != null) {
                            view2.ColorUtils(Integer.valueOf(R.string.IsEnabledMessageCompanion));
                        }
                    }

                    {
                        super(0);
                    }
                };
                Intrinsics.checkNotNullParameter(userData, "");
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(function0, "");
                FaceCaptchaRepository$generateAppKey$1 faceCaptchaRepository$generateAppKey$1 = new FaceCaptchaRepository$generateAppKey$1(faceCaptchaRepository, userData, function1, function0);
                Handler handler = faceCaptchaRepository.IsEnabledMessageCompanion;
                if (handler != null) {
                    handler.post(new FaceCaptchaRepository$post$1(faceCaptchaRepository$generateAppKey$1));
                    return;
                }
                return;
            }
            return;
        }
        FlutterError();
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.Presenter
    public final void ColorUtils() {
        Handler handler = this.ColorUtilsCompanion;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.ColorUtilsCompanion = null;
        Handler handler2 = this.IsEnabledMessage;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        this.IsEnabledMessage = null;
        FaceCaptchaRepository faceCaptchaRepository = this.FlutterError;
        if (faceCaptchaRepository != null) {
            FaceCaptchaDataSource faceCaptchaDataSource = faceCaptchaRepository.ColorUtils;
            if (faceCaptchaDataSource != null) {
                faceCaptchaDataSource.IsEnabledMessage = null;
                faceCaptchaDataSource.IsEnabledMessageCompanion = null;
                faceCaptchaDataSource.ColorUtils = null;
            }
            faceCaptchaRepository.ColorUtils = null;
            faceCaptchaRepository.IsEnabledMessageCompanion = null;
        }
        this.FlutterError = null;
        this.WakelockPlusApi = null;
        this.ColorUtils = null;
    }

    @Override // br.com.oiti.certiface.FaceCaptchaContract.Presenter
    public final void IsEnabledMessageCompanion(final Function1<? super String, Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        FaceCaptchaContract.View view = this.WakelockPlusApi;
        if (view != null) {
            view.IsEnabledMessage((Function1) new Function1<byte[], Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$captureImage$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(byte[] bArr) {
                    IsEnabledMessageCompanion(bArr);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(byte[] bArr) {
                    Intrinsics.checkNotNullParameter(bArr, "");
                    try {
                        Function1 function1 = p0;
                        String strEncodeToString = Base64.encodeToString(FaceCaptchaPresenter.ColorUtilsCompanion(this.ColorUtilsCompanion, bArr, false), 2);
                        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "");
                        function1.invoke(strEncodeToString);
                    } catch (OutOfMemoryError unused) {
                        FaceCaptchaContract.View view2 = this.ColorUtilsCompanion.WakelockPlusApi;
                        if (view2 != null) {
                            view2.ColorUtils();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            }, new Function1<Exception, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$captureImage$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Exception exc) {
                    IsEnabledMessageCompanion(exc);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Exception exc) {
                    Intrinsics.checkNotNullParameter(exc, "");
                    p0.invoke("");
                }

                {
                    super(1);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FlutterError() {
        DebugHelper.Companion companion = DebugHelper.INSTANCE;
        DebugHelper debugHelperFlutterError = DebugHelper.Companion.FlutterError();
        Intrinsics.checkNotNullParameter("Loading challenges…", "");
        debugHelperFlutterError.IsEnabledMessage("Loading challenges…");
        FaceCaptchaRepository faceCaptchaRepository = this.FlutterError;
        if (faceCaptchaRepository != null) {
            faceCaptchaRepository.FlutterError(this.IsEnabledMessageCompanion, new Function1<ChallengeResponse, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$generateChallenge$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(ChallengeResponse challengeResponse) {
                    IsEnabledMessageCompanion(challengeResponse);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(ChallengeResponse challengeResponse) {
                    Intrinsics.checkNotNullParameter(challengeResponse, "");
                    FaceCaptchaPresenter.ColorUtils(this.IsEnabledMessage, challengeResponse);
                }

                {
                    super(1);
                }
            }, new FaceCaptchaPresenter$generateChallenge$2(this));
        }
    }

    public static final /* synthetic */ void FlutterError(FaceCaptchaPresenter faceCaptchaPresenter, ChallengeDataResponse challengeDataResponse) {
        Bitmap decodedMessage = challengeDataResponse.getDecodedMessage();
        FaceCaptchaContract.View view = faceCaptchaPresenter.WakelockPlusApi;
        if (view != null) {
            view.IsEnabledMessageCompanion(decodedMessage);
        }
        Bitmap decodedIcon = challengeDataResponse.getDecodedIcon();
        FaceCaptchaContract.View view2 = faceCaptchaPresenter.WakelockPlusApi;
        if (view2 != null) {
            view2.IsEnabledMessage(decodedIcon);
        }
    }

    public static final /* synthetic */ byte[] ColorUtilsCompanion(FaceCaptchaPresenter faceCaptchaPresenter, byte[] bArr, boolean z) {
        Bitmap bitmapCreateScaledBitmap;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        FaceCaptchaContract.View view = faceCaptchaPresenter.WakelockPlusApi;
        int iIsEnabledMessage = view != null ? view.IsEnabledMessage() : 0;
        if (iIsEnabledMessage != 0) {
            Matrix matrix = new Matrix();
            matrix.preRotate(iIsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "");
            bitmapDecodeByteArray = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
        }
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "");
        if (((double) bitmapDecodeByteArray.getHeight()) / ((double) bitmapDecodeByteArray.getWidth()) > 1.5d) {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, 320, (int) ((((double) bitmapDecodeByteArray.getHeight()) / ((double) bitmapDecodeByteArray.getWidth())) * 320.0d), false);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "");
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, (int) (480.0d / (((double) bitmapDecodeByteArray.getHeight()) / ((double) bitmapDecodeByteArray.getWidth()))), 480, false);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "");
        }
        int width = bitmapCreateScaledBitmap.getWidth();
        int height = bitmapCreateScaledBitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap, width > 320 ? (width - 320) / 2 : 0, height > 480 ? (height - 480) / 2 : 0, 320, 480);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "");
        if (z) {
            Paint paint = new Paint();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), Bitmap.Config.RGB_565);
            new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "");
            bitmapCreateBitmap = bitmapCreateBitmap2;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 95, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "");
        return byteArray;
    }

    public static final /* synthetic */ void FlutterError(final FaceCaptchaPresenter faceCaptchaPresenter, String str, Map map) {
        DebugHelper.Companion companion = DebugHelper.INSTANCE;
        DebugHelper debugHelperFlutterError = DebugHelper.Companion.FlutterError();
        Intrinsics.checkNotNullParameter("Sending pictures to validation…", "");
        debugHelperFlutterError.IsEnabledMessage("Sending pictures to validation…");
        FaceCaptchaContract.View view = faceCaptchaPresenter.WakelockPlusApi;
        if (view != null) {
            view.IsEnabledMessageCompanion();
        }
        FaceCaptchaRepository faceCaptchaRepository = faceCaptchaPresenter.FlutterError;
        if (faceCaptchaRepository != null) {
            Function1<CaptchaResponse, Unit> function1 = new Function1<CaptchaResponse, Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$sendChallenge$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(CaptchaResponse captchaResponse) {
                    IsEnabledMessageCompanion(captchaResponse);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(CaptchaResponse captchaResponse) {
                    Intrinsics.checkNotNullParameter(captchaResponse, "");
                    DebugHelper.Companion companion2 = DebugHelper.INSTANCE;
                    DebugHelper debugHelperFlutterError2 = DebugHelper.Companion.FlutterError();
                    Intrinsics.checkNotNullParameter("Validation finished.", "");
                    debugHelperFlutterError2.IsEnabledMessage("Validation finished.");
                    FaceCaptchaContract.View view2 = this.ColorUtilsCompanion.WakelockPlusApi;
                    if (view2 != null) {
                        view2.IsEnabledMessage(captchaResponse);
                    }
                }

                {
                    super(1);
                }
            };
            Function0<Unit> function0 = new Function0<Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$sendChallenge$2
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessageCompanion();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion() {
                    FaceCaptchaContract.View view2 = this.ColorUtils.WakelockPlusApi;
                    if (view2 != null) {
                        view2.ColorUtils(Integer.valueOf(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0));
                    }
                }

                {
                    super(0);
                }
            };
            Function0<Unit> function02 = new Function0<Unit>() { // from class: br.com.oiti.certiface.FaceCaptchaPresenter$sendChallenge$3
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessage();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage() {
                    FaceCaptchaContract.View view2 = this.ColorUtilsCompanion.WakelockPlusApi;
                    if (view2 != null) {
                        view2.ColorUtils();
                    }
                }

                {
                    super(0);
                }
            };
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(map, "");
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(function0, "");
            Intrinsics.checkNotNullParameter(function02, "");
            FaceCaptchaRepository$captcha$1 faceCaptchaRepository$captcha$1 = new FaceCaptchaRepository$captcha$1(faceCaptchaRepository, str, map, function1, function0, function02);
            Handler handler = faceCaptchaRepository.IsEnabledMessageCompanion;
            if (handler != null) {
                handler.post(new FaceCaptchaRepository$post$1(faceCaptchaRepository$captcha$1));
            }
        }
    }
}
