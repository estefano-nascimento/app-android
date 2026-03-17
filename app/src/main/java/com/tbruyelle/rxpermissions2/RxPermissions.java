package com.tbruyelle.rxpermissions2;

import android.text.TextUtils;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Function;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class RxPermissions {
    static final String ColorUtilsCompanion = "RxPermissions";
    static final Object IsEnabledMessageCompanion = new Object();
    Lazy<RxPermissionsFragment> FlutterError;

    @FunctionalInterface
    public interface Lazy<V> {
        V IsEnabledMessage();
    }

    public RxPermissions(FragmentActivity fragmentActivity) {
        this.FlutterError = new Lazy<RxPermissionsFragment>() { // from class: com.tbruyelle.rxpermissions2.RxPermissions.1
            private RxPermissionsFragment ColorUtils;
            final /* synthetic */ FragmentManager IsEnabledMessageCompanion;

            AnonymousClass1(FragmentManager fragmentManager) {
                fragmentManager = fragmentManager;
            }

            @Override // com.tbruyelle.rxpermissions2.RxPermissions.Lazy
            /* JADX INFO: renamed from: FlutterError */
            public RxPermissionsFragment IsEnabledMessage() {
                RxPermissionsFragment rxPermissionsFragment;
                synchronized (this) {
                    if (this.ColorUtils == null) {
                        this.ColorUtils = RxPermissions.ColorUtils(RxPermissions.this, fragmentManager);
                    }
                    rxPermissionsFragment = this.ColorUtils;
                }
                return rxPermissionsFragment;
            }
        };
    }

    /* JADX INFO: renamed from: com.tbruyelle.rxpermissions2.RxPermissions$1 */
    class AnonymousClass1 implements Lazy<RxPermissionsFragment> {
        private RxPermissionsFragment ColorUtils;
        final /* synthetic */ FragmentManager IsEnabledMessageCompanion;

        AnonymousClass1(FragmentManager fragmentManager) {
            fragmentManager = fragmentManager;
        }

        @Override // com.tbruyelle.rxpermissions2.RxPermissions.Lazy
        /* JADX INFO: renamed from: FlutterError */
        public RxPermissionsFragment IsEnabledMessage() {
            RxPermissionsFragment rxPermissionsFragment;
            synchronized (this) {
                if (this.ColorUtils == null) {
                    this.ColorUtils = RxPermissions.ColorUtils(RxPermissions.this, fragmentManager);
                }
                rxPermissionsFragment = this.ColorUtils;
            }
            return rxPermissionsFragment;
        }
    }

    /* JADX INFO: renamed from: com.tbruyelle.rxpermissions2.RxPermissions$2 */
    class AnonymousClass2<T> implements ObservableTransformer<T, Boolean> {
        final /* synthetic */ String[] ColorUtilsCompanion;
        final /* synthetic */ RxPermissions FlutterError;

        @Override // io.reactivex.ObservableTransformer
        public ObservableSource<Boolean> apply(Observable<T> observable) {
            return RxPermissions.IsEnabledMessage(this.FlutterError, observable, this.ColorUtilsCompanion).buffer(this.ColorUtilsCompanion.length).flatMap(new Function<List<Permission>, ObservableSource<Boolean>>() { // from class: com.tbruyelle.rxpermissions2.RxPermissions.2.1
                AnonymousClass1() {
                }

                @Override // io.reactivex.functions.Function
                public /* synthetic */ ObservableSource<Boolean> apply(List<Permission> list) throws Exception {
                    List<Permission> list2 = list;
                    if (list2.isEmpty()) {
                        return Observable.empty();
                    }
                    Iterator<Permission> it = list2.iterator();
                    while (it.hasNext()) {
                        if (!it.next().ColorUtils) {
                            return Observable.just(Boolean.FALSE);
                        }
                    }
                    return Observable.just(Boolean.TRUE);
                }
            });
        }

        /* JADX INFO: renamed from: com.tbruyelle.rxpermissions2.RxPermissions$2$1 */
        class AnonymousClass1 implements Function<List<Permission>, ObservableSource<Boolean>> {
            AnonymousClass1() {
            }

            @Override // io.reactivex.functions.Function
            public /* synthetic */ ObservableSource<Boolean> apply(List<Permission> list) throws Exception {
                List<Permission> list2 = list;
                if (list2.isEmpty()) {
                    return Observable.empty();
                }
                Iterator<Permission> it = list2.iterator();
                while (it.hasNext()) {
                    if (!it.next().ColorUtils) {
                        return Observable.just(Boolean.FALSE);
                    }
                }
                return Observable.just(Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: renamed from: com.tbruyelle.rxpermissions2.RxPermissions$3 */
    class AnonymousClass3<T> implements ObservableTransformer<T, Permission> {
        final /* synthetic */ String[] ColorUtils;
        final /* synthetic */ RxPermissions ColorUtilsCompanion;

        @Override // io.reactivex.ObservableTransformer
        public ObservableSource<Permission> apply(Observable<T> observable) {
            return RxPermissions.IsEnabledMessage(this.ColorUtilsCompanion, observable, this.ColorUtils);
        }
    }

    /* JADX INFO: renamed from: com.tbruyelle.rxpermissions2.RxPermissions$4 */
    class AnonymousClass4<T> implements ObservableTransformer<T, Permission> {
        final /* synthetic */ RxPermissions ColorUtilsCompanion;
        final /* synthetic */ String[] FlutterError;

        @Override // io.reactivex.ObservableTransformer
        public ObservableSource<Permission> apply(Observable<T> observable) {
            return RxPermissions.IsEnabledMessage(this.ColorUtilsCompanion, observable, this.FlutterError).buffer(this.FlutterError.length).flatMap(new Function<List<Permission>, ObservableSource<Permission>>() { // from class: com.tbruyelle.rxpermissions2.RxPermissions.4.1
                AnonymousClass1() {
                }

                @Override // io.reactivex.functions.Function
                public /* synthetic */ ObservableSource<Permission> apply(List<Permission> list) throws Exception {
                    List<Permission> list2 = list;
                    if (list2.isEmpty()) {
                        return Observable.empty();
                    }
                    return Observable.just(new Permission(list2));
                }
            });
        }

        /* JADX INFO: renamed from: com.tbruyelle.rxpermissions2.RxPermissions$4$1 */
        class AnonymousClass1 implements Function<List<Permission>, ObservableSource<Permission>> {
            AnonymousClass1() {
            }

            @Override // io.reactivex.functions.Function
            public /* synthetic */ ObservableSource<Permission> apply(List<Permission> list) throws Exception {
                List<Permission> list2 = list;
                if (list2.isEmpty()) {
                    return Observable.empty();
                }
                return Observable.just(new Permission(list2));
            }
        }
    }

    /* JADX INFO: renamed from: com.tbruyelle.rxpermissions2.RxPermissions$5 */
    class AnonymousClass5 implements Function<Object, Observable<Permission>> {
        final /* synthetic */ String[] FlutterError;

        AnonymousClass5(String[] strArr) {
            strArr = strArr;
        }

        @Override // io.reactivex.functions.Function
        public /* synthetic */ Observable<Permission> apply(Object obj) throws Exception {
            return RxPermissions.IsEnabledMessageCompanion(RxPermissions.this, strArr);
        }
    }

    static /* synthetic */ RxPermissionsFragment ColorUtils(RxPermissions rxPermissions, FragmentManager fragmentManager) {
        String str = ColorUtilsCompanion;
        RxPermissionsFragment rxPermissionsFragment = (RxPermissionsFragment) fragmentManager.findFragmentByTag(str);
        if (rxPermissionsFragment != null) {
            return rxPermissionsFragment;
        }
        RxPermissionsFragment rxPermissionsFragment2 = new RxPermissionsFragment();
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        backStackRecord.ColorUtils(0, rxPermissionsFragment2, str, 1);
        backStackRecord.ColorUtilsCompanion();
        return rxPermissionsFragment2;
    }

    static /* synthetic */ Observable IsEnabledMessage(RxPermissions rxPermissions, Observable observable, String[] strArr) {
        Observable observableJust;
        Observable observableMerge;
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("RxPermissions.request/requestEach requires at least one input permission");
        }
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                observableJust = Observable.just(IsEnabledMessageCompanion);
                break;
            }
            if (!rxPermissions.FlutterError.IsEnabledMessage().ColorUtilsCompanion.containsKey(strArr[i])) {
                observableJust = Observable.empty();
                break;
            }
            i++;
        }
        if (observable == null) {
            observableMerge = Observable.just(IsEnabledMessageCompanion);
        } else {
            observableMerge = Observable.merge(observable, observableJust);
        }
        return observableMerge.flatMap(new Function<Object, Observable<Permission>>() { // from class: com.tbruyelle.rxpermissions2.RxPermissions.5
            final /* synthetic */ String[] FlutterError;

            AnonymousClass5(String[] strArr2) {
                strArr = strArr2;
            }

            @Override // io.reactivex.functions.Function
            public /* synthetic */ Observable<Permission> apply(Object obj) throws Exception {
                return RxPermissions.IsEnabledMessageCompanion(RxPermissions.this, strArr);
            }
        });
    }

    static /* synthetic */ Observable IsEnabledMessageCompanion(RxPermissions rxPermissions, String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        ArrayList arrayList2 = new ArrayList();
        for (String str : strArr) {
            boolean z = rxPermissions.FlutterError.IsEnabledMessage().IsEnabledMessage;
            FragmentActivity activity = rxPermissions.FlutterError.IsEnabledMessage().getActivity();
            if (activity == null) {
                throw new IllegalStateException("This fragment must be attached to an activity.");
            }
            if (activity.checkSelfPermission(str) == 0) {
                arrayList.add(Observable.just(new Permission(str, true, false)));
            } else {
                RxPermissionsFragment rxPermissionsFragmentIsEnabledMessage = rxPermissions.FlutterError.IsEnabledMessage();
                FragmentActivity activity2 = rxPermissionsFragmentIsEnabledMessage.getActivity();
                if (activity2 == null) {
                    throw new IllegalStateException("This fragment must be attached to an activity.");
                }
                if (activity2.getPackageManager().isPermissionRevokedByPolicy(str, rxPermissionsFragmentIsEnabledMessage.getActivity().getPackageName())) {
                    arrayList.add(Observable.just(new Permission(str, false, false)));
                } else {
                    PublishSubject<Permission> publishSubjectIsEnabledMessage = rxPermissions.FlutterError.IsEnabledMessage().ColorUtilsCompanion.get(str);
                    if (publishSubjectIsEnabledMessage == null) {
                        arrayList2.add(str);
                        publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
                        rxPermissions.FlutterError.IsEnabledMessage().ColorUtilsCompanion.put(str, publishSubjectIsEnabledMessage);
                    }
                    arrayList.add(publishSubjectIsEnabledMessage);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            String[] strArr2 = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            RxPermissionsFragment rxPermissionsFragmentIsEnabledMessage2 = rxPermissions.FlutterError.IsEnabledMessage();
            TextUtils.join(", ", strArr2);
            boolean z2 = rxPermissionsFragmentIsEnabledMessage2.IsEnabledMessage;
            rxPermissions.FlutterError.IsEnabledMessage().requestPermissions(strArr2, 42);
        }
        return Observable.concat(Observable.fromIterable(arrayList));
    }
}
