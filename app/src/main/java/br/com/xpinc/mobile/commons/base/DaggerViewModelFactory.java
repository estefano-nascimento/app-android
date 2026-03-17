package br.com.xpinc.mobile.commons.base;

import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import androidx.view.viewmodel.CreationExtras;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B0\b\u0007\u0012%\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR3\u0010\u000f\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "", "Ljava/lang/Class;", "Landroidx/lifecycle/ViewModel;", "Ljavax/inject/Provider;", "Lkotlin/jvm/JvmSuppressWildcards;", "p0", "<init>", "(Ljava/util/Map;)V", "T", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "Ljava/util/Map;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DaggerViewModelFactory implements ViewModelProvider.Factory {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Map<Class<? extends ViewModel>, Provider<ViewModel>> ColorUtils;

    @Inject
    public DaggerViewModelFactory(Map<Class<? extends ViewModel>, Provider<ViewModel>> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.ColorUtils = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    @Override // androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T extends androidx.view.ViewModel> T create(java.lang.Class<T> r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.base.DaggerViewModelFactory.IsEnabledMessageCompanion
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.base.DaggerViewModelFactory.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            java.util.Map<java.lang.Class<? extends androidx.lifecycle.ViewModel>, javax.inject.Provider<androidx.lifecycle.ViewModel>> r1 = r5.ColorUtils
            java.lang.Object r1 = r1.get(r6)
            javax.inject.Provider r1 = (javax.inject.Provider) r1
            r3 = 69
            int r3 = r3 / 0
            if (r1 != 0) goto L84
            goto L2f
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            java.util.Map<java.lang.Class<? extends androidx.lifecycle.ViewModel>, javax.inject.Provider<androidx.lifecycle.ViewModel>> r1 = r5.ColorUtils
            java.lang.Object r1 = r1.get(r6)
            javax.inject.Provider r1 = (javax.inject.Provider) r1
            if (r1 != 0) goto L84
        L2f:
            java.util.Map<java.lang.Class<? extends androidx.lifecycle.ViewModel>, javax.inject.Provider<androidx.lifecycle.ViewModel>> r1 = r5.ColorUtils
            java.util.Set r1 = r1.entrySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            int r3 = br.com.xpinc.mobile.commons.base.DaggerViewModelFactory.IsEnabledMessageCompanion
            int r3 = r3 + 111
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.base.DaggerViewModelFactory.FlutterError = r4
            int r3 = r3 % r0
        L44:
            boolean r0 = r1.hasNext()
            r3 = 0
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r1.next()
            r4 = r0
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getKey()
            java.lang.Class r4 = (java.lang.Class) r4
            boolean r4 = r6.isAssignableFrom(r4)
            if (r4 == 0) goto L44
            goto L60
        L5f:
            r0 = r3
        L60:
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r0.getValue()
            javax.inject.Provider r0 = (javax.inject.Provider) r0
            r1 = r0
            goto L6d
        L6c:
            r1 = r3
        L6d:
            if (r1 == 0) goto L70
            goto L84
        L70:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unknown model class "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L84:
            java.lang.Object r6 = r1.get()     // Catch: java.lang.Exception -> L8e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r2)     // Catch: java.lang.Exception -> L8e
            androidx.lifecycle.ViewModel r6 = (androidx.view.ViewModel) r6     // Catch: java.lang.Exception -> L8e
            return r6
        L8e:
            r6 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.base.DaggerViewModelFactory.create(java.lang.Class):androidx.lifecycle.ViewModel");
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }
        ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
