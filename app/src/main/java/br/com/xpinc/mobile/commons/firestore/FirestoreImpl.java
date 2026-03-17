package br.com.xpinc.mobile.commons.firestore;

import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.util.Executors;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.Cancellable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\f\u0012\b\u0012\u0006*\u00020\n0\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u000b\u0010\u0012J-\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/firestore/FirestoreImpl;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "Lcom/google/firebase/firestore/FirebaseFirestore;", "p0", "Lcom/google/firebase/auth/FirebaseAuth;", "p1", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;Lcom/google/firebase/auth/FirebaseAuth;)V", "", "Lio/reactivex/Flowable;", "Lcom/google/firebase/firestore/DocumentSnapshot;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "Lio/reactivex/Single;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "", "(Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/Single;", "p2", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/Single;", "Lcom/google/firebase/firestore/FirebaseFirestore;", "ColorUtilsCompanion", "Lcom/google/firebase/auth/FirebaseAuth;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FirestoreImpl implements IFirestore {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FirebaseAuth ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FirebaseFirestore ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i5);
        int i9 = ~(i5 | i2);
        int i10 = i7 | (~i5);
        int i11 = i9 | (~(i10 | i));
        int i12 = (~i) | i10;
        int i13 = i5 + i2 + i3 + (1134938392 * i4) + ((-1730424158) * i6);
        int i14 = i13 * i13;
        int i15 = (1345404558 * i5) + 1061748736 + ((-382549644) * i2) + (1727954202 * i8) + ((-1283506547) * i11) + (1283506547 * i12) + ((-1666056192) * i3) + (1924136960 * i4) + (748945408 * i6) + (912850944 * i14);
        int i16 = (i5 * 1914917686) + 639827133 + (i2 * 1914918628) + (i8 * (-942)) + (i11 * (-471)) + (i12 * 471) + (i3 * 1914918157) + (i4 * (-1451741640)) + (i6 * (-1338016710)) + (i14 * (-1605042176));
        switch (i15 + (i16 * i16 * (-230752256))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                FirestoreImpl firestoreImpl = (FirestoreImpl) objArr[0];
                String str = (String) objArr[1];
                Object obj = objArr[2];
                final SingleEmitter singleEmitter = (SingleEmitter) objArr[3];
                int i17 = 2 % 2;
                Intrinsics.checkNotNullParameter(firestoreImpl, "");
                Intrinsics.checkNotNullParameter(str, "");
                Intrinsics.checkNotNullParameter(obj, "");
                Intrinsics.checkNotNullParameter(singleEmitter, "");
                Task<Void> task = firestoreImpl.ColorUtilsCompanion.collection(str).document().set(obj);
                final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda18
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i18 = 2 % 2;
                        int i19 = FlutterError + 69;
                        IsEnabledMessage = i19 % 128;
                        int i20 = i19 % 2;
                        Unit unit = (Unit) FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 1242715083, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -1242715083, PigeonApiWebResourceError.ColorUtils());
                        int i21 = FlutterError + 65;
                        IsEnabledMessage = i21 % 128;
                        int i22 = i21 % 2;
                        return unit;
                    }
                };
                task.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda19
                    private static int FlutterError = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj2) {
                        int i18 = 2 % 2;
                        int i19 = FlutterError + 71;
                        IsEnabledMessageCompanion = i19 % 128;
                        if (i19 % 2 == 0) {
                            FirestoreImpl.IsEnabledMessage(function1, obj2);
                            throw null;
                        }
                        FirestoreImpl.IsEnabledMessage(function1, obj2);
                        int i20 = IsEnabledMessageCompanion + 119;
                        FlutterError = i20 % 128;
                        if (i20 % 2 != 0) {
                            int i21 = 35 / 0;
                        }
                    }
                }).addOnCanceledListener(new OnCanceledListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda20
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;

                    @Override // com.google.android.gms.tasks.OnCanceledListener
                    public final void onCanceled() {
                        int i18 = 2 % 2;
                        int i19 = ColorUtilsCompanion + 113;
                        FlutterError = i19 % 128;
                        Object obj2 = null;
                        if (i19 % 2 == 0) {
                            FirestoreImpl.ColorUtils(singleEmitter);
                            obj2.hashCode();
                            throw null;
                        }
                        FirestoreImpl.ColorUtils(singleEmitter);
                        int i20 = ColorUtilsCompanion + 63;
                        FlutterError = i20 % 128;
                        if (i20 % 2 == 0) {
                            throw null;
                        }
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda21
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        int i18 = 2 % 2;
                        int i19 = ColorUtils + 29;
                        IsEnabledMessage = i19 % 128;
                        if (i19 % 2 != 0) {
                            FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -369275266, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter, exc}, PigeonApiWebResourceError.ColorUtils(), 369275276, PigeonApiWebResourceError.ColorUtils());
                        } else {
                            FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -369275266, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter, exc}, PigeonApiWebResourceError.ColorUtils(), 369275276, PigeonApiWebResourceError.ColorUtils());
                            int i20 = 31 / 0;
                        }
                    }
                });
                int i18 = ColorUtilsCompanion + 3;
                IsEnabledMessageCompanion = i18 % 128;
                int i19 = i18 % 2;
                return null;
            case 4:
                return ColorUtils(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                return Messages_gKt(objArr);
            case 10:
                return ToggleMessage(objArr);
            case 11:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public FirestoreImpl(FirebaseFirestore firebaseFirestore, FirebaseAuth firebaseAuth) {
        Intrinsics.checkNotNullParameter(firebaseFirestore, "");
        Intrinsics.checkNotNullParameter(firebaseAuth, "");
        this.ColorUtilsCompanion = firebaseFirestore;
        this.ColorUtils = firebaseAuth;
    }

    private static final void ColorUtilsCompanion(final FirestoreImpl firestoreImpl, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firestoreImpl, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        firestoreImpl.ColorUtils.signInAnonymously().addOnCompleteListener(Executors.DIRECT_EXECUTOR, new OnCompleteListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda30
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -1986751110, PigeonApiWebResourceError.ColorUtils(), new Object[]{this.ColorUtilsCompanion, singleEmitter, task}, PigeonApiWebResourceError.ColorUtils(), 1986751112, PigeonApiWebResourceError.ColorUtils());
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -1986751110, PigeonApiWebResourceError.ColorUtils(), new Object[]{this.ColorUtilsCompanion, singleEmitter, task}, PigeonApiWebResourceError.ColorUtils(), 1986751112, PigeonApiWebResourceError.ColorUtils());
                int i4 = IsEnabledMessage + 45;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(FirestoreImpl firestoreImpl, SingleEmitter singleEmitter, Task task) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(firestoreImpl, "");
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            Intrinsics.checkNotNullParameter(task, "");
            task.getException();
            throw null;
        }
        Intrinsics.checkNotNullParameter(firestoreImpl, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(task, "");
        Exception exception = task.getException();
        if (exception == null) {
            singleEmitter.onSuccess(Boolean.valueOf(task.isSuccessful()));
            return;
        }
        int i3 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            singleEmitter.onError(exception);
        } else {
            singleEmitter.onError(exception);
            int i4 = 70 / 0;
        }
    }

    private static final void ColorUtils(FlowableEmitter flowableEmitter, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(flowableEmitter, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(flowableEmitter, "");
        if (firebaseFirestoreException != null) {
            flowableEmitter.onError(firebaseFirestoreException);
        }
        if (querySnapshot != null) {
            int i3 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            flowableEmitter.onNext(querySnapshot.getDocumentChanges());
            if (i4 == 0) {
                int i5 = 45 / 0;
            }
        }
    }

    private static final void ColorUtilsCompanion(FirestoreImpl firestoreImpl, String str, final FlowableEmitter flowableEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firestoreImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(flowableEmitter, "");
        final ListenerRegistration listenerRegistrationAddSnapshotListener = firestoreImpl.ColorUtilsCompanion.collection(str).addSnapshotListener(new EventListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // com.google.firebase.firestore.EventListener
            public final void onEvent(Object obj, FirebaseFirestoreException firebaseFirestoreException) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    FirestoreImpl.IsEnabledMessageCompanion(flowableEmitter, (QuerySnapshot) obj, firebaseFirestoreException);
                    int i4 = 0 / 0;
                } else {
                    FirestoreImpl.IsEnabledMessageCompanion(flowableEmitter, (QuerySnapshot) obj, firebaseFirestoreException);
                }
                int i5 = ColorUtils + 41;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "");
        flowableEmitter.setCancellable(new Cancellable() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Cancellable
            public final void ColorUtils() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 15;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.IsEnabledMessageCompanion(listenerRegistrationAddSnapshotListener);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(ListenerRegistration listenerRegistration) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listenerRegistration, "");
        listenerRegistration.remove();
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.firestore.IFirestore
    public final Flowable<DocumentSnapshot> IsEnabledMessage(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Flowable<DocumentSnapshot> flowableCreate = Flowable.create(new FlowableOnSubscribe() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.FlowableOnSubscribe
            public final void subscribe(FlowableEmitter flowableEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -805111340, PigeonApiWebResourceError.ColorUtils(), new Object[]{this.FlutterError, p0, flowableEmitter}, PigeonApiWebResourceError.ColorUtils(), 805111347, PigeonApiWebResourceError.ColorUtils());
                    obj.hashCode();
                    throw null;
                }
                FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -805111340, PigeonApiWebResourceError.ColorUtils(), new Object[]{this.FlutterError, p0, flowableEmitter}, PigeonApiWebResourceError.ColorUtils(), 805111347, PigeonApiWebResourceError.ColorUtils());
                int i4 = ColorUtilsCompanion + 5;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        }, BackpressureStrategy.LATEST);
        Intrinsics.checkNotNullExpressionValue(flowableCreate, "");
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return flowableCreate;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(io.reactivex.FlowableEmitter r4, com.google.firebase.firestore.DocumentSnapshot r5, com.google.firebase.firestore.FirebaseFirestoreException r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.firestore.FirestoreImpl.ColorUtilsCompanion
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.firestore.FirestoreImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 67
            java.lang.String r3 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int r1 = r2 / 0
            if (r6 == 0) goto L2d
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            if (r6 == 0) goto L2d
        L1f:
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r4.onError(r6)
            int r6 = br.com.xpinc.mobile.commons.firestore.FirestoreImpl.IsEnabledMessageCompanion
            int r6 = r6 + 23
            int r1 = r6 % 128
            br.com.xpinc.mobile.commons.firestore.FirestoreImpl.ColorUtilsCompanion = r1
            int r6 = r6 % r0
        L2d:
            if (r5 == 0) goto L3a
            int r6 = br.com.xpinc.mobile.commons.firestore.FirestoreImpl.ColorUtilsCompanion
            int r6 = r6 + r2
            int r1 = r6 % 128
            br.com.xpinc.mobile.commons.firestore.FirestoreImpl.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            r4.onNext(r5)
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.firestore.FirestoreImpl.IsEnabledMessage(io.reactivex.FlowableEmitter, com.google.firebase.firestore.DocumentSnapshot, com.google.firebase.firestore.FirebaseFirestoreException):void");
    }

    private static final void ColorUtils(FirestoreImpl firestoreImpl, String str, final FlowableEmitter flowableEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firestoreImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(flowableEmitter, "");
        final ListenerRegistration listenerRegistrationAddSnapshotListener = firestoreImpl.ColorUtilsCompanion.document(str).addSnapshotListener(new EventListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda11
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // com.google.firebase.firestore.EventListener
            public final void onEvent(Object obj, FirebaseFirestoreException firebaseFirestoreException) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 29;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.ColorUtils(flowableEmitter, (DocumentSnapshot) obj, firebaseFirestoreException);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(listenerRegistrationAddSnapshotListener, "");
        flowableEmitter.setCancellable(new Cancellable() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda22
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Cancellable
            public final void ColorUtils() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 107;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.ColorUtilsCompanion(listenerRegistrationAddSnapshotListener);
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
    }

    private static final void ColorUtils(ListenerRegistration listenerRegistration) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(listenerRegistration, "");
            listenerRegistration.remove();
        } else {
            Intrinsics.checkNotNullParameter(listenerRegistration, "");
            listenerRegistration.remove();
            int i3 = 58 / 0;
        }
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        QuerySnapshot querySnapshot = (QuerySnapshot) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        singleEmitter.onSuccess(querySnapshot.getDocuments());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        FirestoreImpl firestoreImpl = (FirestoreImpl) objArr[0];
        String str = (String) objArr[1];
        final SingleEmitter singleEmitter = (SingleEmitter) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firestoreImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Task<QuerySnapshot> task = firestoreImpl.ColorUtilsCompanion.collection(str).get();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = FirestoreImpl.ColorUtils(singleEmitter, (QuerySnapshot) obj);
                int i5 = ColorUtilsCompanion + 3;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        };
        task.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda16
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.FlutterError(function1, obj);
                int i5 = IsEnabledMessageCompanion + 71;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda17
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.FlutterError(singleEmitter, exc);
                int i5 = IsEnabledMessageCompanion + 3;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 29 / 0;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final void ToggleMessageCompanion(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        singleEmitter.onError(exc);
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(SingleEmitter singleEmitter, QuerySnapshot querySnapshot) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        singleEmitter.onSuccess(querySnapshot.getDocuments());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FirestoreImpl firestoreImpl = (FirestoreImpl) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        Query.Direction direction = (Query.Direction) objArr[3];
        final SingleEmitter singleEmitter = (SingleEmitter) objArr[4];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firestoreImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(direction, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Task<QuerySnapshot> task = firestoreImpl.ColorUtilsCompanion.collection(str).orderBy(str2, direction).get();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 416360815, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter, (QuerySnapshot) obj}, PigeonApiWebResourceError.ColorUtils(), -416360806, PigeonApiWebResourceError.ColorUtils());
                }
                int i4 = 81 / 0;
                return (Unit) FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 416360815, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter, (QuerySnapshot) obj}, PigeonApiWebResourceError.ColorUtils(), -416360806, PigeonApiWebResourceError.ColorUtils());
            }
        };
        task.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 876443344, PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -876443338, PigeonApiWebResourceError.ColorUtils());
                    throw null;
                }
                FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 876443344, PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -876443338, PigeonApiWebResourceError.ColorUtils());
                int i4 = ColorUtils + 109;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.IsEnabledMessage(singleEmitter, exc);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanion(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        singleEmitter.onError(exc);
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.firestore.IFirestore
    public final Single<DocumentSnapshot> ColorUtils(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<DocumentSnapshot> singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.ColorUtilsCompanion(this.ColorUtilsCompanion, p0, singleEmitter);
                int i5 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleCreate;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError(SingleEmitter singleEmitter, DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        singleEmitter.onSuccess(documentSnapshot);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(FirestoreImpl firestoreImpl, String str, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firestoreImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Task<DocumentSnapshot> task = firestoreImpl.ColorUtilsCompanion.document(str).get();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda32
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 89;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FirestoreImpl.IsEnabledMessageCompanion(singleEmitter, (DocumentSnapshot) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = FirestoreImpl.IsEnabledMessageCompanion(singleEmitter, (DocumentSnapshot) obj);
                int i4 = FlutterError + 9;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessageCompanion;
            }
        };
        task.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda33
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 47;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.ColorUtils(function1, obj);
                int i5 = ColorUtilsCompanion + 87;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda34
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 81;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    FirestoreImpl.Messages_gKt(singleEmitter, exc);
                    int i4 = 57 / 0;
                } else {
                    FirestoreImpl.Messages_gKt(singleEmitter, exc);
                }
                int i5 = ColorUtilsCompanion + 53;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApi(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        if (!singleEmitter.isDisposed()) {
            int i2 = IsEnabledMessageCompanion + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            singleEmitter.onError(exc);
        }
        int i4 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.firestore.IFirestore
    public final Single<Boolean> IsEnabledMessage(final String p0, final Object p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Boolean> singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda31
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.IsEnabledMessage(this.ColorUtils, p0, p1, singleEmitter);
                int i5 = ColorUtilsCompanion + 21;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleCreate;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit WakelockPlusApi(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            singleEmitter.onSuccess(Boolean.TRUE);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        singleEmitter.onSuccess(Boolean.TRUE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void Messages_gKt(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            singleEmitter.onSuccess(Boolean.FALSE);
        } else {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            singleEmitter.onSuccess(Boolean.FALSE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        Exception exc = (Exception) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            Intrinsics.checkNotNullParameter(exc, "");
            singleEmitter.onError(exc);
            return null;
        }
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        singleEmitter.onError(exc);
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.firestore.IFirestore
    public final Single<Boolean> FlutterError(final String p0, final String p1, final Object p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Single<Boolean> singleCreate = Single.create(new SingleOnSubscribe() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda29
            private static int FlutterError = 0;
            private static int Messages_gKt = 1;

            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.ColorUtilsCompanion(this.IsEnabledMessage, p0, p1, p2, singleEmitter);
                int i5 = Messages_gKt + 105;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "");
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleCreate;
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApiCompanion(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            singleEmitter.onSuccess(Boolean.TRUE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        singleEmitter.onSuccess(Boolean.TRUE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void ToggleMessage(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        singleEmitter.onSuccess(Boolean.FALSE);
        int i4 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
    }

    private static final void IsEnabledMessageCompanion(FirestoreImpl firestoreImpl, String str, String str2, Object obj, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firestoreImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Task<Void> task = firestoreImpl.ColorUtilsCompanion.collection(str).document(str2).set(obj);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda23
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = FirestoreImpl.IsEnabledMessage(singleEmitter);
                int i5 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 55 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        task.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda24
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 17;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.ColorUtilsCompanion(function1, obj2);
                int i5 = FlutterError + 5;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda25
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    FirestoreImpl.FlutterError(singleEmitter);
                    int i4 = 45 / 0;
                } else {
                    FirestoreImpl.FlutterError(singleEmitter);
                }
                int i5 = IsEnabledMessageCompanion + 85;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda26
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -397330133, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter, exc}, PigeonApiWebResourceError.ColorUtils(), 397330138, PigeonApiWebResourceError.ColorUtils());
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -397330133, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter, exc}, PigeonApiWebResourceError.ColorUtils(), 397330138, PigeonApiWebResourceError.ColorUtils());
                int i4 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            Intrinsics.checkNotNullParameter(exc, "");
            singleEmitter.onError(exc);
        } else {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            Intrinsics.checkNotNullParameter(exc, "");
            singleEmitter.onError(exc);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        obj2.hashCode();
        throw null;
    }

    private static final Unit ArtificialStackFrames(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        singleEmitter.onSuccess(Boolean.TRUE);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            singleEmitter.onSuccess(Boolean.FALSE);
        } else {
            Intrinsics.checkNotNullParameter(singleEmitter, "");
            singleEmitter.onSuccess(Boolean.FALSE);
            throw null;
        }
    }

    private static final void ColorUtils(FirestoreImpl firestoreImpl, String str, String str2, String str3, Object obj, final SingleEmitter singleEmitter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(firestoreImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Task<Void> taskUpdate = firestoreImpl.ColorUtilsCompanion.collection(str).document(str2).update(str3, obj, new Object[0]);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                Unit unit = (Unit) FirestoreImpl.IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 44606133, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -44606125, PigeonApiWebResourceError.ColorUtils());
                int i4 = ColorUtils + 85;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        taskUpdate.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.ToggleMessage(function1, obj2);
                if (i4 != 0) {
                    int i5 = 26 / 0;
                }
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FirestoreImpl.ToggleMessageCompanion(singleEmitter);
                int i5 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.mobile.commons.firestore.FirestoreImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 125;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    FirestoreImpl.IsEnabledMessageCompanion(singleEmitter, exc);
                    throw null;
                }
                FirestoreImpl.IsEnabledMessageCompanion(singleEmitter, exc);
                int i4 = ColorUtils + 7;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCodec(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(singleEmitter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        singleEmitter.onError(exc);
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        Exception exc = (Exception) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr2 = new Object[2];
        if (i2 % 2 == 0) {
            objArr2[0] = singleEmitter;
            objArr2[1] = exc;
            IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -1471910327, PigeonApiWebResourceError.ColorUtils(), objArr2, PigeonApiWebResourceError.ColorUtils(), 1471910340, PigeonApiWebResourceError.ColorUtils());
            obj.hashCode();
            throw null;
        }
        objArr2[0] = singleEmitter;
        objArr2[1] = exc;
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -1471910327, PigeonApiWebResourceError.ColorUtils(), objArr2, PigeonApiWebResourceError.ColorUtils(), 1471910340, PigeonApiWebResourceError.ColorUtils());
        int i3 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        QuerySnapshot querySnapshot = (QuerySnapshot) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(singleEmitter, querySnapshot);
        }
        ColorUtilsCompanion(singleEmitter, querySnapshot);
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(singleEmitter);
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        int i5 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitArtificialStackFrames;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        FirestoreImpl firestoreImpl = (FirestoreImpl) objArr[0];
        String str = (String) objArr[1];
        FlowableEmitter flowableEmitter = (FlowableEmitter) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(firestoreImpl, str, flowableEmitter);
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        Exception exc = (Exception) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        WakelockPlusApiCompanionExternalSyntheticLambda0(singleEmitter, exc);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FirestoreImpl firestoreImpl = (FirestoreImpl) objArr[0];
        SingleEmitter singleEmitter = (SingleEmitter) objArr[1];
        Task task = (Task) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtils(firestoreImpl, singleEmitter, task);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SingleEmitter singleEmitter = (SingleEmitter) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(singleEmitter);
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return unitWakelockPlusApi;
    }

    private static final void WakelockPlusApiCodec(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 2117368720, PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -2117368708, PigeonApiWebResourceError.ColorUtils());
    }

    private static final void ToggleMessage(SingleEmitter singleEmitter, Exception exc) {
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), -1471910327, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter, exc}, PigeonApiWebResourceError.ColorUtils(), 1471910340, PigeonApiWebResourceError.ColorUtils());
    }

    private static final void FlutterError(FirestoreImpl firestoreImpl, String str, Object obj, SingleEmitter singleEmitter) {
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 1581745537, PigeonApiWebResourceError.ColorUtils(), new Object[]{firestoreImpl, str, obj, singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -1581745534, PigeonApiWebResourceError.ColorUtils());
    }

    private static final void IsEnabledMessageCompanion(FirestoreImpl firestoreImpl, String str, String str2, Query.Direction direction, SingleEmitter singleEmitter) {
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 1278248266, PigeonApiWebResourceError.ColorUtils(), new Object[]{firestoreImpl, str, str2, direction, singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -1278248262, PigeonApiWebResourceError.ColorUtils());
    }

    private static final Unit IsEnabledMessageCompanion(SingleEmitter singleEmitter, QuerySnapshot querySnapshot) {
        return (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 967168586, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter, querySnapshot}, PigeonApiWebResourceError.ColorUtils(), -967168585, PigeonApiWebResourceError.ColorUtils());
    }

    private static final void FlutterError(FirestoreImpl firestoreImpl, String str, SingleEmitter singleEmitter) {
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 1211699279, PigeonApiWebResourceError.ColorUtils(), new Object[]{firestoreImpl, str, singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -1211699268, PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ void Messages_gKt(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(singleEmitter, exc);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 2117368720, PigeonApiWebResourceError.ColorUtils(), new Object[]{function1, obj}, PigeonApiWebResourceError.ColorUtils(), -2117368708, PigeonApiWebResourceError.ColorUtils());
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(FirestoreImpl firestoreImpl, String str, String str2, Object obj, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(firestoreImpl, str, str2, obj, singleEmitter);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(ListenerRegistration listenerRegistration) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(listenerRegistration);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ListenerRegistration listenerRegistration) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(listenerRegistration);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(FirestoreImpl firestoreImpl, String str, String str2, Query.Direction direction, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 1278248266, PigeonApiWebResourceError.ColorUtils(), new Object[]{firestoreImpl, str, str2, direction, singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -1278248262, PigeonApiWebResourceError.ColorUtils());
            throw null;
        }
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 1278248266, PigeonApiWebResourceError.ColorUtils(), new Object[]{firestoreImpl, str, str2, direction, singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -1278248262, PigeonApiWebResourceError.ColorUtils());
        int i3 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ Unit FlutterError(SingleEmitter singleEmitter, QuerySnapshot querySnapshot) {
        return (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 416360815, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter, querySnapshot}, PigeonApiWebResourceError.ColorUtils(), -416360806, PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ void ColorUtilsCompanion(FirestoreImpl firestoreImpl, String str, String str2, String str3, Object obj, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(firestoreImpl, str, str2, str3, obj, singleEmitter);
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(SingleEmitter singleEmitter, QuerySnapshot querySnapshot) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = singleEmitter;
            objArr[1] = querySnapshot;
            obj.hashCode();
            throw null;
        }
        objArr[0] = singleEmitter;
        objArr[1] = querySnapshot;
        Unit unit = (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 967168586, PigeonApiWebResourceError.ColorUtils(), objArr, PigeonApiWebResourceError.ColorUtils(), -967168585, PigeonApiWebResourceError.ColorUtils());
        int i3 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ToggleMessageCompanion(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(singleEmitter);
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCodec(singleEmitter, exc);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
    }

    public static /* synthetic */ void FlutterError(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(singleEmitter, exc);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(FirestoreImpl firestoreImpl, String str, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(firestoreImpl, str, singleEmitter);
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(FirestoreImpl firestoreImpl, String str, FlowableEmitter flowableEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(firestoreImpl, str, flowableEmitter);
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(singleEmitter);
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ void FlutterError(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(singleEmitter);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SingleEmitter singleEmitter) {
        return (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 44606133, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -44606125, PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ void ColorUtils(FirestoreImpl firestoreImpl, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(firestoreImpl, singleEmitter);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SingleEmitter singleEmitter, DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(singleEmitter, documentSnapshot);
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 10 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(FlowableEmitter flowableEmitter, QuerySnapshot querySnapshot, FirebaseFirestoreException firebaseFirestoreException) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(flowableEmitter, querySnapshot, firebaseFirestoreException);
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SingleEmitter singleEmitter) {
        return (Unit) IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 1242715083, PigeonApiWebResourceError.ColorUtils(), new Object[]{singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -1242715083, PigeonApiWebResourceError.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(FirestoreImpl firestoreImpl, String str, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 1211699279, PigeonApiWebResourceError.ColorUtils(), new Object[]{firestoreImpl, str, singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -1211699268, PigeonApiWebResourceError.ColorUtils());
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(FirestoreImpl firestoreImpl, String str, Object obj, SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(PigeonApiWebResourceError.ColorUtils(), 1581745537, PigeonApiWebResourceError.ColorUtils(), new Object[]{firestoreImpl, str, obj, singleEmitter}, PigeonApiWebResourceError.ColorUtils(), -1581745534, PigeonApiWebResourceError.ColorUtils());
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(SingleEmitter singleEmitter, Exception exc) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(singleEmitter, exc);
        int i4 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(FlowableEmitter flowableEmitter, DocumentSnapshot documentSnapshot, FirebaseFirestoreException firebaseFirestoreException) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(flowableEmitter, documentSnapshot, firebaseFirestoreException);
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(singleEmitter);
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanioncodec2(function1, obj);
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        int i5 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
    }
}
