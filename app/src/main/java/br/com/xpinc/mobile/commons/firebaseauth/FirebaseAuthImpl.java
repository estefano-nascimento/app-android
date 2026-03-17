package br.com.xpinc.mobile.commons.firebaseauth;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.CompletableSource;
import io.reactivex.SingleEmitter;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.rx2.RxSingleKt$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/firebaseauth/FirebaseAuthImpl;", "Lbr/com/xpinc/mobile/commons/firebaseauth/IFirebaseAuth;", "Lcom/google/firebase/auth/FirebaseAuth;", "p0", "<init>", "(Lcom/google/firebase/auth/FirebaseAuth;)V", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "", "p1", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "ColorUtilsCompanion", "Lcom/google/firebase/auth/FirebaseAuth;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FirebaseAuthImpl implements IFirebaseAuth {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FirebaseAuth ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = i9 | (~(i10 | i4));
        int i12 = (~(i4 | i7)) | (~(i8 | i10));
        int i13 = ~(i | i5);
        int i14 = i12 | i13;
        int i15 = i13 | i11;
        int i16 = i + i5 + i3 + ((-1585779005) * i2) + (640148872 * i6);
        int i17 = i16 * i16;
        int i18 = (i * 308833806) + 153878528 + (308833806 * i5) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i3) + (1159200768 * i2) + ((-734003200) * i6) + (2089549824 * i17);
        int i19 = (i * (-1291220770)) + 263398195 + (i5 * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i3 * (-1291221671)) + (i2 * (-1079815989)) + (i6 * 669414472) + (i17 * 145489920);
        int i20 = i18 + (i19 * i19 * (-1699479552));
        return i20 != 1 ? i20 != 2 ? i20 != 3 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public FirebaseAuthImpl(FirebaseAuth firebaseAuth) {
        Intrinsics.checkNotNullParameter(firebaseAuth, "");
        this.ColorUtilsCompanion = firebaseAuth;
    }

    private Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter completableEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 119;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirebaseAuthImpl.ColorUtils(this.IsEnabledMessage, completableEmitter);
                if (i4 == 0) {
                    int i5 = 23 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "");
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 87 / 0;
        }
        return completableCreate;
    }

    private static final void ColorUtilsCompanion(final FirebaseAuthImpl firebaseAuthImpl, final CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firebaseAuthImpl, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        firebaseAuthImpl.ColorUtilsCompanion.signInAnonymously().addOnCompleteListener(new OnCompleteListener() { // from class: br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirebaseAuthImpl.FlutterError(this.ColorUtilsCompanion, completableEmitter, task);
                int i5 = ColorUtils + 79;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 51 / 0;
        }
    }

    private static final void IsEnabledMessageCompanion(FirebaseAuthImpl firebaseAuthImpl, CompletableEmitter completableEmitter, Task task) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firebaseAuthImpl, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        Intrinsics.checkNotNullParameter(task, "");
        Exception exception = task.getException();
        if (exception == null) {
            completableEmitter.onComplete();
            int i2 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 69 / 0;
                return;
            }
            return;
        }
        int i4 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            completableEmitter.onError(exception);
            return;
        }
        completableEmitter.onError(exception);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CompletableSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return completableSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.CompletableSource IsEnabledMessage(br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl r5, java.lang.String r6, java.lang.String r7, br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthResult r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            boolean r1 = r8 instanceof br.com.xpinc.mobile.commons.firebaseauth.AuthResultFailure
            if (r1 == 0) goto L80
            br.com.xpinc.mobile.commons.firebaseauth.AuthResultFailure r8 = (br.com.xpinc.mobile.commons.firebaseauth.AuthResultFailure) r8
            java.lang.Exception r1 = r8.ColorUtilsCompanion()
            boolean r2 = r1 instanceof br.com.xpinc.mobile.commons.firebaseauth.UnknownFirebaseAuthException
            if (r2 != 0) goto L70
            int r2 = br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl.IsEnabledMessageCompanion
            int r2 = r2 + 99
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl.IsEnabledMessage = r3
            int r2 = r2 % r0
            boolean r2 = r1 instanceof com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
            r4 = 1
            r2 = r2 ^ r4
            if (r2 == r4) goto L2f
            goto L70
        L2f:
            boolean r1 = r1 instanceof com.google.firebase.auth.FirebaseAuthInvalidUserException
            if (r1 == 0) goto L70
            int r3 = r3 + 27
            int r1 = r3 % 128
            br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl.IsEnabledMessageCompanion = r1
            int r3 = r3 % r0
            if (r3 == 0) goto L61
            java.lang.Exception r8 = r8.ColorUtilsCompanion()
            com.google.firebase.auth.FirebaseAuthInvalidUserException r8 = (com.google.firebase.auth.FirebaseAuthInvalidUserException) r8
            java.lang.String r8 = r8.getErrorCode()
            int r0 = r8.hashCode()
            r1 = -1090616679(0xffffffffbefe8299, float:-0.49709013)
            if (r0 != r1) goto L5c
            java.lang.String r0 = "ERROR_USER_NOT_FOUND"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L5c
            io.reactivex.Completable r5 = r5.ColorUtils(r6, r7)
            goto L7d
        L5c:
            io.reactivex.Completable r5 = r5.IsEnabledMessageCompanion()
            goto L7d
        L61:
            java.lang.Exception r5 = r8.ColorUtilsCompanion()
            com.google.firebase.auth.FirebaseAuthInvalidUserException r5 = (com.google.firebase.auth.FirebaseAuthInvalidUserException) r5
            java.lang.String r5 = r5.getErrorCode()
            r5.hashCode()
            r5 = 0
            throw r5
        L70:
            io.reactivex.Completable r5 = r5.IsEnabledMessageCompanion()
            int r6 = br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl.IsEnabledMessageCompanion
            int r6 = r6 + 101
            int r7 = r6 % 128
            br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl.IsEnabledMessage = r7
            int r6 = r6 % r0
        L7d:
            io.reactivex.CompletableSource r5 = (io.reactivex.CompletableSource) r5
            goto L86
        L80:
            io.reactivex.Completable r5 = io.reactivex.Completable.complete()
            io.reactivex.CompletableSource r5 = (io.reactivex.CompletableSource) r5
        L86:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl.IsEnabledMessage(br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl, java.lang.String, java.lang.String, br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthResult):io.reactivex.CompletableSource");
    }

    private static final void ColorUtilsCompanion(FirebaseAuthImpl firebaseAuthImpl, String str, String str2, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firebaseAuthImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        firebaseAuthImpl.ColorUtilsCompanion.signInWithEmailAndPassword(str, str2).addOnCompleteListener(new OnCompleteListener() { // from class: br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirebaseAuthImpl.FlutterError(862202676, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{singleEmitter, task}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -862202673, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
                int i5 = FlutterError + 125;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        Task task = (Task) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(task, "");
        Object obj = null;
        if (!(true ^ task.isSuccessful())) {
            int i2 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            singleEmitter.onSuccess(AuthResultSuccess.INSTANCE);
            return null;
        }
        Exception exception = task.getException();
        if (exception != null) {
            singleEmitter.onSuccess(new AuthResultFailure(exception));
            return null;
        }
        singleEmitter.onError(new UnknownFirebaseAuthException());
        int i4 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Throwable th = (Throwable) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        AuthResultFailure authResultFailure = new AuthResultFailure((Exception) th);
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return authResultFailure;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(FirebaseAuthImpl firebaseAuthImpl, String str, String str2, final CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firebaseAuthImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        firebaseAuthImpl.ColorUtilsCompanion.createUserWithEmailAndPassword(str, str2).addOnCompleteListener(new OnCompleteListener() { // from class: br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirebaseAuthImpl.IsEnabledMessage(completableEmitter, task);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CompletableEmitter completableEmitter = (CompletableEmitter) objArr[0];
        Task task = (Task) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        Intrinsics.checkNotNullParameter(task, "");
        if (task.isSuccessful()) {
            completableEmitter.onComplete();
            int i4 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }
        Exception exception = task.getException();
        if (exception != null) {
            completableEmitter.onError(exception);
            return null;
        }
        completableEmitter.onError(new UnknownFirebaseAuthException());
        return null;
    }

    private Completable ColorUtils(final String p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter completableEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FirebaseAuthImpl.FlutterError(this.IsEnabledMessage, p0, p1, completableEmitter);
                int i5 = IsEnabledMessageCompanion + 57;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    FirebaseAuthImpl.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                    throw null;
                }
                CompletableSource completableSourceIsEnabledMessage = FirebaseAuthImpl.IsEnabledMessage(this.ColorUtils, (Throwable) obj);
                int i4 = FlutterError + 15;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return completableSourceIsEnabledMessage;
            }
        };
        Completable completableOnErrorResumeNext = completableCreate.onErrorResumeNext(new Function() { // from class: br.com.xpinc.mobile.commons.firebaseauth.FirebaseAuthImpl$$ExternalSyntheticLambda8
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return FirebaseAuthImpl.IsEnabledMessage(function12, obj);
                }
                FirebaseAuthImpl.IsEnabledMessage(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableOnErrorResumeNext, "");
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return completableOnErrorResumeNext;
    }

    private static final CompletableSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (CompletableSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final CompletableSource ColorUtils(FirebaseAuthImpl firebaseAuthImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(firebaseAuthImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        Completable completableIsEnabledMessageCompanion = firebaseAuthImpl.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 30 / 0;
        }
        return completableIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        Task task = (Task) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(2045113048, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{singleEmitter, task}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -2045113046, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
            return null;
        }
        FlutterError(2045113048, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{singleEmitter, task}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -2045113046, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
        throw null;
    }

    private static final FirebaseAuthResult ColorUtils(Throwable th) {
        return (FirebaseAuthResult) FlutterError(-1967505719, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{th}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1967505720, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    private static final void IsEnabledMessageCompanion(SingleEmitter singleEmitter, Task task) {
        FlutterError(2045113048, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{singleEmitter, task}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -2045113046, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    private static final void ColorUtilsCompanion(CompletableEmitter completableEmitter, Task task) {
        FlutterError(929315940, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{completableEmitter, task}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -929315940, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    public static /* synthetic */ CompletableSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(function1, obj);
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        return completableSourceColorUtils;
    }

    public static /* synthetic */ void IsEnabledMessage(CompletableEmitter completableEmitter, Task task) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(929315940, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{completableEmitter, task}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -929315940, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
        } else {
            FlutterError(929315940, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{completableEmitter, task}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -929315940, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(FirebaseAuthImpl firebaseAuthImpl, String str, String str2, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(firebaseAuthImpl, str, str2, completableEmitter);
        int i4 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ CompletableSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceColorUtilsCompanion;
    }

    public static /* synthetic */ CompletableSource IsEnabledMessage(FirebaseAuthImpl firebaseAuthImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ColorUtils(firebaseAuthImpl, th);
        int i4 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceColorUtils;
    }

    public static /* synthetic */ void FlutterError(FirebaseAuthImpl firebaseAuthImpl, CompletableEmitter completableEmitter, Task task) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(firebaseAuthImpl, completableEmitter, task);
        int i4 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(FirebaseAuthImpl firebaseAuthImpl, String str, String str2, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(firebaseAuthImpl, str, str2, singleEmitter);
        int i4 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ FirebaseAuthResult FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FirebaseAuthResult firebaseAuthResult = (FirebaseAuthResult) FlutterError(-1967505719, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{th}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1967505720, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage());
        int i3 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return firebaseAuthResult;
    }

    public static /* synthetic */ CompletableSource FlutterError(FirebaseAuthImpl firebaseAuthImpl, String str, String str2, FirebaseAuthResult firebaseAuthResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessage = IsEnabledMessage(firebaseAuthImpl, str, str2, firebaseAuthResult);
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceIsEnabledMessage;
    }

    public static /* synthetic */ void ColorUtils(FirebaseAuthImpl firebaseAuthImpl, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(firebaseAuthImpl, completableEmitter);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
