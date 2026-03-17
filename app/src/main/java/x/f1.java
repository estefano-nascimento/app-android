package x;

import android.content.Context;
import androidx.content.core.DataStore;
import androidx.content.preferences.core.PreferenceDataStoreFactory;
import androidx.content.preferences.core.Preferences;
import androidx.content.preferences.core.PreferencesKeys;
import androidx.content.preferences.core.PreferencesKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 implements d1 {
    public final CoroutineScope ColorUtilsCompanion;
    public final Lazy IsEnabledMessage;
    public final Context IsEnabledMessageCompanion;

    @Override // x.d1
    public final Object ColorUtils(String str, Continuation continuation) {
        Object objColorUtils = PreferencesKt.ColorUtils((DataStore) this.IsEnabledMessage.getValue(), new h1(str, PreferencesKeys.Messages_gKt("rdp_cdn_data"), null), continuation);
        return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // x.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof x.g1
            if (r0 == 0) goto L13
            r0 = r6
            x.g1 r0 = (x.g1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 + r2
            r0.IsEnabledMessage = r1
            goto L18
        L13:
            x.g1 r0 = new x.g1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.String r5 = r0.FlutterError
            java.lang.String r0 = r0.ColorUtils
            kotlin.ResultKt.throwOnFailure(r6)
            r2 = r5
            r5 = r0
            goto L54
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Lazy r6 = r4.IsEnabledMessage
            java.lang.Object r6 = r6.getValue()
            androidx.datastore.core.DataStore r6 = (androidx.content.core.DataStore) r6
            kotlinx.coroutines.flow.Flow r6 = r6.ColorUtilsCompanion()
            r0.ColorUtils = r5
            r2 = 0
            r0.FlutterError = r2
            r0.IsEnabledMessage = r3
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.FlutterError(r6, r0)
            if (r6 != r1) goto L54
            return r1
        L54:
            androidx.datastore.preferences.core.Preferences r6 = (androidx.content.preferences.core.Preferences) r6
            androidx.datastore.preferences.core.Preferences$Key r5 = androidx.content.preferences.core.PreferencesKeys.Messages_gKt(r5)
            java.lang.Object r5 = r6.FlutterError(r5)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L63
            r2 = r5
        L63:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: x.f1.IsEnabledMessage(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final class a extends Lambda implements Function0<DataStore<Preferences>> {
        @Override // kotlin.jvm.functions.Function0
        public final DataStore<Preferences> invoke() {
            PreferenceDataStoreFactory preferenceDataStoreFactory = PreferenceDataStoreFactory.ColorUtilsCompanion;
            f1 f1Var = f1.this;
            return PreferenceDataStoreFactory.IsEnabledMessage(null, CollectionsKt.emptyList(), f1Var.ColorUtilsCompanion, new e1(f1Var));
        }

        public a() {
            super(0);
        }
    }

    public f1(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
        this.ColorUtilsCompanion = CoroutineScopeKt.IsEnabledMessage(SupervisorKt.IsEnabledMessage().plus(Dispatchers.IsEnabledMessageCompanion()));
        this.IsEnabledMessage = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new a());
    }
}
